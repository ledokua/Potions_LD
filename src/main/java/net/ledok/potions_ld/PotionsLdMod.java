package net.ledok.potions_ld;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.ledok.potions_ld.blocks.entity.AlchemyTableBlockEntity;
import net.ledok.potions_ld.blocks.entity.BlockEntityTypeRegistry;
import net.ledok.potions_ld.config.PotionsLdConfig;
import net.ledok.potions_ld.registry.BlockRegistry;
import net.ledok.potions_ld.registry.EffectRegistry;
import net.ledok.potions_ld.registry.ItemGroupRegistry;
import net.ledok.potions_ld.registry.ItemRegistry;
import net.ledok.potions_ld.registry.RecipeRegistry;
import net.ledok.potions_ld.screen.ScreenHandlerTypeRegistry;
import net.ledok.potions_ld.world.ModBiomeModifications;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PotionsLdMod implements ModInitializer {
    public static final String MOD_ID = "potions_ld";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        PotionsLdConfig.load();

        // Items must be registered before blocks that use them
        ItemRegistry.initialize();
        BlockRegistry.initialize();
        BlockEntityTypeRegistry.initialize();
        EffectRegistry.initialize();
        RecipeRegistry.initialize();
        ScreenHandlerTypeRegistry.initialize();
        ModBiomeModifications.initialize();

        ItemGroupRegistry.initialize();

        // Alchemy tables cache their recipe lookup; a datapack reload invalidates those caches.
        ServerLifecycleEvents.END_DATA_PACK_RELOAD.register((server, resourceManager, success) ->
                AlchemyTableBlockEntity.RECIPE_GENERATION.incrementAndGet());
    }
}
