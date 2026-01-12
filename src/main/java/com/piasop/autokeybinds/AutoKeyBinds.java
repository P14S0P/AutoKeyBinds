package com.piasop.autokeybinds;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(AutoKeyBinds.MODID)
public class AutoKeyBinds {

    public static final String MODID = "autokeybinds";

    public AutoKeyBinds() {
        FMLJavaModLoadingContext.get().getModEventBus()
                .addListener(this::onClientSetup);
    }

    private void onClientSetup(final FMLClientSetupEvent event) {
        KeybindManager.process();
    }
}
