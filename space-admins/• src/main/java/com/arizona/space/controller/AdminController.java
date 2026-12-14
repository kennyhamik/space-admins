package com.arizona.space.controller;

import com.arizona.space.model.AdminInfo;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@RestController
@RequestMapping("/api/admins")
public class AdminController {

    private static final String ADMIN_PASSWORD = "space2026";
    private final File dbFile = new File("admins_db.json");
    private final ObjectMapper mapper = new ObjectMapper();
    private final List<AdminInfo> admins = new CopyOnWriteArrayList<>();

    @PostConstruct
    public void init() {
        if (dbFile.exists()) {
            try {
                List<AdminInfo> saved = mapper.readValue(dbFile, new TypeReference<>() {});
                admins.addAll(saved);
                return;
            } catch (Exception ignored) {}
        }
        admins.addAll(List.of(
                new AdminInfo("Shamil_Mayakov", "[Mayakov]", "Space [32]", "ГА", 6, "https://vk.com/id434979834", "https://forum.arizona-rp.com/members/609713/"),
                new AdminInfo("Julian_Akamatsu", "[Julian]", "Space [32]", "ЗГА", 6, "https://vk.com/id709707367", "https://forum.arizona-rp.com/members/823901/"),
                new AdminInfo("Santiago_Outside", "[S.Outside]", "Space [32]", "Куратор", 5, "https://vk.com/id516198829", "https://forum.arizona-rp.com/members/605888/"),
                new AdminInfo("Alexey_Masfo", "[Masfo]", "Space [32]", "Старший куратор", 5, "https://vk.com/id252055308", "https://forum.arizona-rp.com/members/2017155/"),
                new AdminInfo("Tommy_Florence", "[T.Florence]", "Space [32]", "Куратор", 5, "https://vk.com/id479254461", "https://forum.arizona-rp.com/members/2179973/"),
                new AdminInfo("Arti_Foot", "[Арти]", "Space [32]", "Куратор тех. части", 5, "https://vk.com/id826053093", "https://forum.arizona-rp.com/members/2101240/"),
                new AdminInfo("Michael_Heiliger", "[M.Heiliger]", "Space [32]", "Куратор Event", 5, "https://vk.com/id786326121", "https://forum.arizona-rp.com/members/1496160/")
        ));
        saveToFile();
    }

    private void saveToFile() {
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(dbFile, admins);
        } catch (Exception ignored) {}
    }

    @GetMapping
    public List<AdminInfo> getAllAdmins() {
        return admins;
    }

    @PostMapping("/import")
    public ResponseEntity<?> importFromBBCode(@RequestBody Map<String, String> payload) {
        String pass = payload.getOrDefault("password", "");
        if (!ADMIN_PASSWORD.equals(pass)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of("error", "Неверный пароль!"));
        }
        String serverName = payload.getOrDefault("server", "Space [32]").trim();
        String rawBb = payload.getOrDefault("bbCode", "");

        List<AdminInfo> parsed = parseBB(rawBb, serverName);
        if (!parsed.isEmpty()) {
            admins.removeIf(a -> a.server().equalsIgnoreCase(serverName));
            admins.addAll(parsed);
            saveToFile();
        }
        return ResponseEntity.ok(admins);
    }

    private List<AdminInfo> parseBB(String raw, String serverName) {
        List<AdminInfo> result = new ArrayList<>();
        Pattern urlPattern = Pattern.compile("\\[URL\\s*=\\s*['\"]?([^'\"\\]]+)['\"]?\\]([\\s\\S]*?)\\[/URL\\]", Pattern.CASE_INSENSITIVE);
        Pattern tagPattern = Pattern.compile("\\[([^\\]]+)\\]");

        for (String origLine : raw.split("\\r?\\n")) {
            String cleanLine = origLine.replaceAll("\\[/?(COLOR|SIZE|B|I|U|FONT|PLAIN|CENTER|LEFT|RIGHT|SPOILER)[^\\]]*\\]", "").trim();
            if (cleanLine.isEmpty()) continue;

            Matcher m = urlPattern.matcher(cleanLine);
            List<String[]> urls = new ArrayList<>();
            while (m.find()) {
                urls.add(new String[]{m.group(1).trim(), m.group(2).trim()});
            }
            if (urls.isEmpty()) continue;

            String vk = urls.get(0)[0].replace("http://vk.ru/", "https://vk.com/");
            String firstText = urls.get(0)[1].replaceAll("\\[/?(COLOR|SIZE|B|I|U|FONT|PLAIN)[^\\]]*\\]", "").trim();

            String tag = "";
            Matcher tagM = tagPattern.matcher(firstText);
            if (tagM.find()) {
                tag = "[" + tagM.group(1).trim() + "]";
                firstText = firstText.replace(tagM.group(0), "").trim();
            }

            String nick = firstText.replaceAll("\\[[^\\]]*\\]", "").trim();
            String forum = urls.size() > 1 ? urls.get(1)[0] : "https://forum.arizona-rp.com";
            String role = urls.size() > 1
                    ? urls.get(1)[1].replaceAll("\\[[^\\]]*\\]", "").trim()
                    : cleanLine.replaceAll("\\[URL[\\s\\S]*?\\[/URL\\]", "").replaceAll("^[\\s\\-–—:|]+", "").trim();

            if (!nick.isEmpty() && !nick.startsWith("http")) {
                result.add(new AdminInfo(nick, tag, serverName, role.isEmpty() ? "Администратор" : role, detectLevel(role, origLine), vk, forum));
            }
        }
        return result;
    }

    private int detectLevel(String role, String rawLine) {
        String r = role.toLowerCase();
        String raw = rawLine.toLowerCase();
        if (r.equals("га") || r.equals("зга") || r.contains("главный администратор")) return 6;
        if (r.contains("куратор") || raw.contains("rgb(169, 69, 202)")) return 5;
        if (raw.contains("rgb(87, 64, 221)") || r.contains("гс ") || r.contains("згс ") || r.contains("тех")) return 4;
        if (raw.contains("rgb(249, 114, 35)") || r.contains("следящий")) return 3;
        if (raw.contains("rgb(84, 172, 210)")) return 2;
        if (raw.contains("rgb(135, 207, 211)")) return 1;
        return 3;
    }
}
