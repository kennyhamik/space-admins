package com.arizona.space.model;

public record AdminInfo(
        String nick,
        String tag,
        String server,
        String role,
        int level,
        String vk,
        String forum
) {}
