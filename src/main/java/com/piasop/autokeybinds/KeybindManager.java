package com.piasop.autokeybinds;

import java.util.*;

public final class KeybindManager {

    public static void process() {

        Map<String, String> current = KeybindScanner.readKeybinds();
        PersistentConfig.AppliedData appliedData = PersistentConfig.load();

        Set<String> used = new HashSet<>(current.values());
        Map<String, String> result = new LinkedHashMap<>(current);

        for (Map.Entry<String, String> entry : current.entrySet()) {

            String id = entry.getKey();
            String value = entry.getValue();

            // Nunca tocar vanilla
            if (Util.isVanillaKeybind(id)) continue;

            // Ya fue tratado antes
            if (appliedData.changed.containsKey(id)) continue;

            // Solo unknown
            if (!value.endsWith("unknown")) continue;

            Optional<String> replacement = Util.findFreeKeybind(used);

            if (replacement.isEmpty()) break;

            result.put(id, replacement.get());
            used.add(replacement.get());

            appliedData.changed.put(id, new PersistentConfig.Change(value, replacement.get()));
        }

        KeybindScanner.writeKeybinds(result);
        PersistentConfig.save(appliedData);
    }
}
