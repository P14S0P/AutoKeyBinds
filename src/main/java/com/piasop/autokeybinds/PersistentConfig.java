package com.piasop.autokeybinds;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.nio.file.*;
import java.util.*;

public final class PersistentConfig {

    private static final Path FILE = Path.of("config/autokeybinds/applied_keybinds.json");
    private static final Gson GSON = new Gson();

    public static class Change {
        public String before;
        public String after;

        public Change(String before, String after) {
            this.before = before;
            this.after = after;
        }
    }

    public static class AppliedData {
        public Map<String, Change> changed = new HashMap<>();
    }

    public static AppliedData load() {
        if (!Files.exists(FILE)) return new AppliedData();
        try {
            Type t = new TypeToken<AppliedData>(){}.getType();
            return GSON.fromJson(Files.readString(FILE), t);
        } catch (Exception e) {
            return new AppliedData();
        }
    }

    public static void save(AppliedData data) {
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, GSON.toJson(data));
        } catch (Exception ignored) {}
    }
}
