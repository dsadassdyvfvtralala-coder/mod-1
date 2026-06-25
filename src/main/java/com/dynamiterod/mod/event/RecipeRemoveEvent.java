package com.dynamiterod.mod.event;

import com.dynamiterod.mod.DynamiteRodMod;
import com.dynamiterod.mod.item.ModItems;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.server.ServerLifecycleHooks;

@Mod.EventBusSubscriber(modid = DynamiteRodMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class RecipeRemoveEvent {

    /**
     * Удаляем все рецепты, выдающие DynamiteRod, при старте сервера.
     * Это гарантирует, что предмет нельзя скрафтить.
     */
    @SubscribeEvent
    public static void onServerStarted(ServerStartedEvent event) {
        var recipeManager = ServerLifecycleHooks.getCurrentServer().getRecipeManager();
        recipeManager.getRecipes().removeIf(recipe -> {
            try {
                return recipe.getResultItem(
                        ServerLifecycleHooks.getCurrentServer().registryAccess()
                ).getItem() == ModItems.DYNAMITE_ROD.get();
            } catch (Exception e) {
                return false;
            }
        });
    }
}
