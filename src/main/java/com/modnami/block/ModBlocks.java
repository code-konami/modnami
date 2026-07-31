package com.modnami.block;

import java.util.function.Function;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

import com.modnami.Modnami;

public class ModBlocks {
	// Found deep underground; tough to break, requires a netherite-tier pickaxe or better.
	public static final Block TENEBRITE_ORE = registerBlock("tenebrite_ore", Block::new,
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.COLOR_BLACK)
					.sound(SoundType.DEEPSLATE)
					.strength(6.0f, 8.0f)
					.requiresCorrectToolForDrops());

	// Found near the surface; softer and quicker to mine than most ores.
	public static final Block SOLARITE_ORE = registerBlock("solarite_ore", Block::new,
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.COLOR_YELLOW)
					.sound(SoundType.STONE)
					.strength(3.0f, 3.0f)
					.requiresCorrectToolForDrops());

	private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties settings) {
		Block block = factory.apply(settings);
		Registry.register(BuiltInRegistries.BLOCK, Modnami.id(name), block);
		registerBlockItem(name, block);
		return block;
	}

	private static Item registerBlockItem(String name, Block block) {
		return Registry.register(BuiltInRegistries.ITEM, Modnami.id(name), new BlockItem(block, new Item.Properties()));
	}

	public static void initialize() {
	}
}
