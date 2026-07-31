package com.modnami;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.modnami.block.ModBlocks;
import com.modnami.item.ModArmorMaterials;
import com.modnami.item.ModItems;
import com.modnami.worldgen.ModWorldGeneration;

public class Modnami implements ModInitializer {
	public static final String MOD_ID = "modnami";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		ModArmorMaterials.initialize();
		ModItems.initialize();
		ModBlocks.initialize();
		ModWorldGeneration.initialize();

		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.BUILDING_BLOCKS).register(entries -> {
			entries.accept(ModBlocks.TENEBRITE_ORE);
			entries.accept(ModBlocks.SOLARITE_ORE);
		});

		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register(entries -> {
			entries.accept(ModItems.RAW_TENEBRITE);
			entries.accept(ModItems.TENEBRITE_INGOT);
			entries.accept(ModItems.RAW_SOLARITE);
			entries.accept(ModItems.SOLARITE_INGOT);
		});

		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register(entries -> {
			entries.accept(ModItems.TENEBRITE_SWORD);
			entries.accept(ModItems.TENEBRITE_HELMET);
			entries.accept(ModItems.TENEBRITE_CHESTPLATE);
			entries.accept(ModItems.TENEBRITE_LEGGINGS);
			entries.accept(ModItems.TENEBRITE_BOOTS);
			entries.accept(ModItems.SOLARITE_SWORD);
			entries.accept(ModItems.SOLARITE_HELMET);
			entries.accept(ModItems.SOLARITE_CHESTPLATE);
			entries.accept(ModItems.SOLARITE_LEGGINGS);
			entries.accept(ModItems.SOLARITE_BOOTS);
		});

		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(entries -> {
			entries.accept(ModItems.TENEBRITE_PICKAXE);
			entries.accept(ModItems.TENEBRITE_AXE);
			entries.accept(ModItems.TENEBRITE_SHOVEL);
			entries.accept(ModItems.TENEBRITE_HOE);
			entries.accept(ModItems.SOLARITE_PICKAXE);
			entries.accept(ModItems.SOLARITE_AXE);
			entries.accept(ModItems.SOLARITE_SHOVEL);
			entries.accept(ModItems.SOLARITE_HOE);
		});

		LOGGER.info("Hello Fabric world!");
	}

	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}
}
