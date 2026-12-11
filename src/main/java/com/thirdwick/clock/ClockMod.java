package com.thirdwick.clock;

import com.thirdwick.clock.config.ClockConfig;
import com.thirdwick.clock.timer.ClockController;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@Mod(modid = ClockMod.MOD_ID, name = ClockMod.NAME, version = ClockMod.VERSION, clientSideOnly = true)
public final class ClockMod {
    public static final String MOD_ID = "clockbytarot";
    public static final String NAME = "Clock";
    public static final String VERSION = "1.0.0";

    public static ClockConfig config;

    @Mod.EventHandler
    public void onInitialize(FMLInitializationEvent event) {
        config = new ClockConfig();
        MinecraftForge.EVENT_BUS.register(ClockController.INSTANCE);
    }
}
