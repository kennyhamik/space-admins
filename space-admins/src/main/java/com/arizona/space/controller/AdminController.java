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
                new AdminInfo("Shamil_Mayakov", "[Mayakov]", "Space [32]", "ГА", 6, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Julian_Akamatsu", "[Julian]", "Space [32]", "ЗГА", 6, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Santiago_Outside", "[S.Outside]", "Space [32]", "Куратор", 5, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Alexey_Masfo", "[Masfo]", "Space [32]", "Старший куратор", 5, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Tommy_Florence", "[T.Florence]", "Space [32]", "Куратор", 5, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Arti_Foot", "[Арти]", "Space [32]", "Куратор тех. части", 5, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Michael_Heiliger", "[M.Heiliger]", "Space [32]", "Куратор Event", 5, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Woody_Heart", "[Харт]", "Space [32]", "ГС Слетов | Глава Логеров", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Pasha_Overdose", "[Pasha]", "Space [32]", "Технический администратор | Следящий МЗ", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Kenny_Hamilton", "[Хамильтон]", "Space [32]", "Следящий Мафий / Маппинг", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Tinker_Overdose", "[Tinker]", "Space [32]", "ГС Хелперов | Логер | Tech. Access", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Vance_Cade", "[Вэнс]", "Space [32]", "СХ | Логер | Tech. Access", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Dexie_France", "[Dexie]", "Space [32]", "ГС ГОС", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Oda_Reverra", "[O.Reverra]", "Space [32]", "ГС МЗ | Логер", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Marley_France", "[M.France]", "Space [32]", "ПСХ | Логер", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Miles_Upsher", "[Upsher]", "Space [32]", "ГС ЦА | Логер", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Ryan_Taylor", "[Taylor]", "Space [32]", "Администратор", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Doni_Kitty", "[Kitty]", "Space [32]", "ЗГС Слётов | ГС ЖБ Гражданские", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Maksim_Lakusta", "[Lakusta]", "Space [32]", "СХ | Логер | Tech. Access", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Kirill_Heinz", "[Heinz]", "Space [32]", "СМП | Следящий МЮ | ЦА | ЖБ. Гражд | Маппинг", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Nick_Reason", "[NiReason]", "Space [32]", "Следящий МЮ", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Isaac_Reason", "[Isaac.R]", "Space [32]", "ЗГС МО | Следящий Слёты | tiktok", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Antonio_Sweetness", "[Antonio]", "Space [32]", "ГС МО | Логер", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Yaroslav_Reason", "[YaReason]", "Space [32]", "ЗГС МЮ", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Maxim_Dope", "[Dope]", "Space [32]", "ГС СМП", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Drake_Soul", "[D.Soul]", "Space [32]", "ЗГС МЗ", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Andrew_Akiyama", "[akiy]", "Space [32]", "Следящий МЮ | Пом. Event", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Rin_Bellerose", "[роза]", "Space [32]", "ЗГС ЦА | Главный редактор группы ВК", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Vitaly_Reason", "[VReason]", "Space [32]", "ЗГС СМП | Слеты | Пом.Event | Маппинг", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Alexander_Nemets", "[Немец]", "Space [32]", "ГС МЮ", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Kirill_Miller", "[K.Miller]", "Space [32]", "Следящий МО | Слёты | Пом.Event", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Dan_Likir", "[Likir]", "Space [32]", "Следящий МЮ", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Moon_Cripson", "[moon]", "Space [32]", "Следящий ЦА | МЮ | ЖБ Гражданские", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Moncler_Beer", "[Beer]", "Space [32]", "Администратор", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Vladimir_Reason", "[Reason]", "Space [32]", "Помощник ЦА", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Leonardo_Lombardo", "[Leo]", "Space [32]", "Следящий МЮ/МО | Пом.Event | ЖБ Гражданские | Маппинг", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Santiago_Jimenez", "[Jimenez]", "Space [32]", "Следящий МЗ/МО | ЖБ Гражданские", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Dominic_Agressor", "[Agressor]", "Space [32]", "Следящий ЦА | Пом. Event", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Karl_Florence", "[K.Florence]", "Space [32]", "Врио ЗГС НО | Слеты | Логер", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Bee_Mayakov", "[Пчелка]", "Space [32]", "Следящий ЦА | ЖБ Гражданские", 4, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Aslanchik_Nakata", "[A.Nakata]", "Space [32]", "Следящий Мафий", 3, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Charles_Reason", "[Charles.R]", "Space [32]", "Следящий МО | МЮ", 3, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Ruggieri_Bossi", "[Boss]", "Space [32]", "ЖБ Гражданские", 3, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Anuicho_Collantes", "[Ануичо]", "Space [32]", "Следящий Мафии", 3, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Trent_Lane", "[T.Lanе]", "Space [32]", "ГС Маппинг | Следящий МЗ | ЖБ гражданские", 3, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Anna_Hight", "[A.Hight]", "Space [32]", "Следящий МЗ", 3, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Adolf_Einstein", "[Adolf]", "Space [32]", "Следящий МЮ", 3, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Anthony_Shelby", "[A.Sh]", "Space [32]", "ЗГС Мафий | ЖБ Гражданские | Маппинг", 3, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Extoro_Wice", "[E.WiCE]", "Space [32]", "Следящий МЮ | ЦА", 3, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Vitaly_Crips", "[Виталя]", "Space [32]", "Следящий МЮ | ЖБ Гражд.", 3, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Roman_Fluxxwave", "[fluxx]", "Space [32]", "Следящий МО", 3, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Sloan_Lopez", "[Sloan]", "Space [32]", "Следящий СМП | Следящий гетто", 3, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Skiper_Extazzy", "[шкип]", "Space [32]", "Следящий МО", 3, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Rimuru_Northside", "[Норт]", "Space [32]", "Следящий Гетто | Слёты", 3, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Angel_France", "[A.France]", "Space [32]", "ЖБ гражд. | Следящий МО | СМП | Маппинг", 3, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Perry_Mason", "[Mason]", "Space [32]", "Помощник МЗ | Следящий ЦА | Маппинг", 3, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Enno_Balenci", "[Enno]", "Space [32]", "Следящий МЮ", 3, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Illusion_Fade", "[Fade]", "Space [32]", "ЗГС Гетто", 3, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Fresco_Swag", "[Fresco]", "Space [32]", "Следящий НО | СМП", 3, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Jiu_Tae", "[Jiutae]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Victor_Burov", "[Burov]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Daria_Owl", "[Owl]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Klaus_Cripson", "[xklaus]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Anvarka_Minamato", "[xMinamato]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Hogvort_Reason", "[H.Reason]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Zakhary_Kalashov", "[Захарий]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Plumen_Nevada", "[Nevada]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Unique_Destiny", "[Юник]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Urcik_Heart", "[Heart]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Anselmo_Finesse", "[Finesse]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Nestero_Miyadzaki", "[Miyadzaki]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Fenny_Zaycev", "[Феня]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Summer_Love", "[Love]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Nevermore_Dark", "[Nevermore]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Donald_Larpov", "[larp]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Aokigahari_Dark", "[Dark]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Blaze_Hayashito", "[Blazik]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Vuddie_Shelby", "[Vuddie]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Vasek_Peregovori", "[Peregovori]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Heart_Wain", "[wain]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Innocenty_Crips", "[I.Crips]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Bob_Samper", "[B.Samper]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Viole_Damour", "[Viole]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Vamos_Coralia", "[Vamos]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Lev_Farmila", "[Farmila]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Desert_Sincerely", "[sincerely]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Arseny_Sky", "[sky]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Pit_Cripson", "[Питбуль]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Der_Bent", "[Дербент]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Akira_Space", "[A.Space]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Paco_Alvarez", "[paco]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Akuma_Dispersize", "[акума]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Celestial_Emberheart", "[Cstial]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Follow_Jan", "[Follow]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Landon_Jeans", "[jeans]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Grigoriy_Paradise", "[G.dise]", "Space [32]", "Хелпер", 2, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Royal_Lacosta", "[R.Lacosta]", "Space [32]", "Хелпер", 1, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Prime_Floch", "[floch]", "Space [32]", "Хелпер", 1, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Leo_Overdose", "[L.Overdose]", "Space [32]", "Хелпер", 1, "https://vk.com", "https://arizona-rp.com"),
                new AdminInfo("Konstantin_Great", "[Great]", "Space [32]", "Хелпер", 1, "https://vk.com", "https://arizona-rp.com")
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
        String pass = payload.getOrDefault("password", "").trim();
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

            String vk = urls.get(0)[0].replace("http://vk.ru", "https://vk.com");
            String firstText = urls.get(0)[1].replaceAll("\\[/?(COLOR|SIZE|B|I|U|FONT|PLAIN)[^\\]]*\\]", "").trim();

            String tag = "";
            Matcher tagM = tagPattern.matcher(firstText);
            if (tagM.find()) {
                tag = "[" + tagM.group(1).trim() + "]";
                firstText = firstText.replace(tagM.group(0), "").trim();
            }

            String nick = firstText.replaceAll("\\[[^\\]]*\\]", "").trim();
            String forum = urls.size() > 1 ? urls.get(1)[0] : "https://arizona-rp.com";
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
