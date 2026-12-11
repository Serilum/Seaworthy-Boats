package com.serilum.seaworthyboats;

import com.serilum.collective.functions.CreativeModeTabFunctions;
import com.serilum.collective.globalcallbacks.CollectiveGuiCallback;
import com.serilum.collective.services.Services;
import com.serilum.seaworthyboats.block.ShipyardBlock;
import com.serilum.seaworthyboats.config.ConfigHandler;
import com.serilum.seaworthyboats.data.SeaworthyBlocks;
import com.serilum.seaworthyboats.events.GUIEvent;
import com.serilum.seaworthyboats.util.Reference;

import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import com.serilum.collective.translations.ServerTranslationPack;

public class ModCommon {

	public static void init() {
		ServerTranslationPack.requireClientTranslations(Reference.NAME);
		ConfigHandler.initConfig();
		load();
	}

	private static void load() {
		if (Services.MODLOADER.isClientSide()) {
			CollectiveGuiCallback.ON_GUI_RENDER.register((GUIEvent::renderOverlay));
		}
	}

	public static void registerAssets(Object modEventBusObject) {
		ResourceKey<CreativeModeTab> tabKey = CreativeModeTabFunctions.getCreativeModeTabResourceKey("functional_blocks");

		Services.REGISTERBLOCK.registerBlockWithItem(
			modEventBusObject,
			Identifier.fromNamespaceAndPath(Reference.MOD_ID, "shipyard"),
			(properties) -> new ShipyardBlock(properties),
			BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(2.5F, 3.0F).sound(BlockSoundSets.WOOD),
			tabKey,
			true
		);
	}

	public static void setAssets() {
		SeaworthyBlocks.SHIPYARD = (ShipyardBlock)Services.REGISTERBLOCK.getRegisteredBlockWithItem(
			Identifier.fromNamespaceAndPath(Reference.MOD_ID, "shipyard")
		);
	}
}