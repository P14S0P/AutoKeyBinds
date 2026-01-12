package com.piasop.autokeybinds;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public final class KeybindScanner {

    private static final Path OPTIONS = Path.of("options.txt");

    public static Map<String, String> readKeybinds() {
        Map<String, String> map = new LinkedHashMap<>();

        try {
            for (String line : Files.readAllLines(OPTIONS)) {
                if (!line.startsWith("key_")) continue;
                String[] split = line.split(":", 2);
                map.put(split[0], split[1]);
            }
        } catch (IOException ignored) {}

        return map;
    }

    public static void writeKeybinds(Map<String, String> map) {
        try {
            List<String> out = new ArrayList<>();
            for (Map.Entry<String, String> e : map.entrySet()) {
                out.add(e.getKey() + ":" + e.getValue());
            }
            Files.write(OPTIONS, out);
        } catch (IOException ignored) {}
    }
}
