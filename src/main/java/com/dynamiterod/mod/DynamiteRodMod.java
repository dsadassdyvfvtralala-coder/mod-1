package com.dynamiterod.mod;

import com.dynamiterod.mod.item.ModItems;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(DynamiteRodMod.MOD_ID)
public class DynamiteRodMod {
    public static final String MOD_ID = "dynamiterod";

    public DynamiteRodMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.register(modEventBus);
        MinecraftForge.EVENT_BUS.register(this);
    }
}
