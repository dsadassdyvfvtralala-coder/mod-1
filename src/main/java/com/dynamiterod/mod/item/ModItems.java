package com.dynamiterod.mod.item;

import com.dynamiterod.mod.DynamiteRodMod;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, DynamiteRodMod.MOD_ID);

    public static final RegistryObject<Item> DYNAMITE_ROD =
            ITEMS.register("dynamite_rod", DynamiteRodItem::new);

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
