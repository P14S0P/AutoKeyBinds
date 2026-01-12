package com.piasop.autokeybinds;

import java.util.Set;

public final class ForbiddenKeys {

    private static final Set<String> FORBIDDEN_COMBOS = Set.of(
            "ALT+TAB",
            "ALT+SHIFT+TAB",
            "ALT+F4",
            "CTRL+ALT+DELETE",
            "WIN",
            "WIN+TAB"
    );

    private static final Set<String> FORBIDDEN_BASE_KEYS = Set.of(
            "W","A","S","D"
    );

    public static boolean isForbidden(String baseKey, Set<String> modifiers) {

        // Nunca WASD con nada
        if (FORBIDDEN_BASE_KEYS.contains(baseKey)) return true;

        // Nunca mouse
        if (baseKey.startsWith("MOUSE")) return true;

        String combo = String.join("+", modifiers);
        if (!combo.isEmpty()) combo += "+";
        combo += baseKey;

        for (String forbidden : FORBIDDEN_COMBOS) {
            if (combo.contains(forbidden)) return true;
        }

        return false;
    }
}
