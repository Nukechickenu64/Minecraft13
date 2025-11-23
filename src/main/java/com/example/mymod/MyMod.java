package com.example.mymod;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(MyMod.MODID)
public class MyMod {
    public static final String MODID = "mymod";
    private static final Logger LOGGER = LogManager.getLogger();

    public MyMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        bus.addListener(this::setup);
        // Register mod deferred registers
        ModItems.register(bus);
        ModBlocks.register(bus);
    }

    private void setup(final FMLCommonSetupEvent event) {
        LOGGER.info("Hello from MyMod (1.16.5 base)!");
    }
}
