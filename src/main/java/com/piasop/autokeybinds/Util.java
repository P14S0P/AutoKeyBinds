package com.piasop.autokeybinds;

import java.util.*;

public final class Util {

    private static final Set<String> VANILLA_KEYBINDS = Set.of(
            "key_key.attack",
            "key_key.use",
            "key_key.forward",
            "key_key.left",
            "key_key.back",
            "key_key.right",
            "key_key.jump",
            "key_key.sneak",
            "key_key.sprint",
            "key_key.drop",
            "key_key.inventory",
            "key_key.chat",
            "key_key.playerlist",
            "key_key.pickItem",
            "key_key.command",
            "key_key.socialInteractions",
            "key_key.screenshot",
            "key_key.togglePerspective",
            "key_key.smoothCamera",
            "key_key.fullscreen",
            "key_key.spectatorOutlines",
            "key_key.swapOffhand",
            "key_key.saveToolbarActivator",
            "key_key.loadToolbarActivator",
            "key_key.advancements",
            "key_key.hotbar.1",
            "key_key.hotbar.2",
            "key_key.hotbar.3",
            "key_key.hotbar.4",
            "key_key.hotbar.5",
            "key_key.hotbar.6",
            "key_key.hotbar.7",
            "key_key.hotbar.8",
            "key_key.hotbar.9"
    );

    private static final List<String> BASE_KEYS = List.of(
            "B","C","E","F","G","H","I","J","K","L","M",
            "N","O","P","Q","R","T","U","V","X","Y","Z"
    );

    private static final List<Set<String>> MODIFIERS = List.of(
            Set.of(),
            Set.of("SHIFT"),
            Set.of("CTRL"),
            Set.of("ALT")
    );

    public static boolean isVanillaKeybind(String id) {
        return VANILLA_KEYBINDS.contains(id);
    }

    public static Optional<String> findFreeKeybind(Set<String> used) {

        for (String base : BASE_KEYS) {
            for (Set<String> mods : MODIFIERS) {

                if (ForbiddenKeys.isForbidden(base, mods)) continue;

                String formatted = format(base, mods);
                if (used.contains(formatted)) continue;

                return Optional.of(formatted);
            }
        }
        return Optional.empty();
    }

    private static String format(String base, Set<String> mods) {
        if (mods.isEmpty())
            return "key.keyboard." + base.toLowerCase();
        return "key.keyboard." + base.toLowerCase() + ":" + String.join("+", mods);
    }
}
