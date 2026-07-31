package com.modnami.item;

import java.util.function.Function;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;

import com.modnami.Modnami;

public class ModItems {
	// Base attack damage/speed per tool type, before the tier's bonus is added.
	// Final tooltip damage = 1 (bare hand) + base + tier.getAttackDamageBonus().
	private static final int SWORD_BASE_DAMAGE = 3;
	private static final float SWORD_BASE_SPEED = -2.4f;
	private static final float PICKAXE_BASE_DAMAGE = 1.0f;
	private static final float PICKAXE_BASE_SPEED = -2.8f;
	private static final float AXE_BASE_DAMAGE = 5.0f;
	private static final float AXE_BASE_SPEED = -3.0f;
	private static final float SHOVEL_BASE_DAMAGE = 1.5f;
	private static final float SHOVEL_BASE_SPEED = -3.0f;
	private static final float HOE_BASE_DAMAGE = 0.0f;
	private static final float HOE_BASE_SPEED = -1.0f;

	// Raw materials, mined directly from the ores.
	public static final Item RAW_TENEBRITE = register("raw_tenebrite", Item::new, new Item.Properties());
	public static final Item RAW_SOLARITE = register("raw_solarite", Item::new, new Item.Properties());

	// Ingots, smelted from the raw materials.
	public static final Item TENEBRITE_INGOT = register("tenebrite_ingot", Item::new, new Item.Properties());
	public static final Item SOLARITE_INGOT = register("solarite_ingot", Item::new, new Item.Properties());

	// Tenebrite tools: slow but extremely durable and hard-hitting.
	public static final Item TENEBRITE_SWORD = register("tenebrite_sword", p -> new SwordItem(ModToolTiers.TENEBRITE, p), swordProperties(ModToolTiers.TENEBRITE));
	public static final Item TENEBRITE_PICKAXE = register("tenebrite_pickaxe", p -> new PickaxeItem(ModToolTiers.TENEBRITE, p), diggerProperties(ModToolTiers.TENEBRITE, PICKAXE_BASE_DAMAGE, PICKAXE_BASE_SPEED));
	public static final Item TENEBRITE_AXE = register("tenebrite_axe", p -> new AxeItem(ModToolTiers.TENEBRITE, p), diggerProperties(ModToolTiers.TENEBRITE, AXE_BASE_DAMAGE, AXE_BASE_SPEED));
	public static final Item TENEBRITE_SHOVEL = register("tenebrite_shovel", p -> new ShovelItem(ModToolTiers.TENEBRITE, p), diggerProperties(ModToolTiers.TENEBRITE, SHOVEL_BASE_DAMAGE, SHOVEL_BASE_SPEED));
	public static final Item TENEBRITE_HOE = register("tenebrite_hoe", p -> new HoeItem(ModToolTiers.TENEBRITE, p), diggerProperties(ModToolTiers.TENEBRITE, HOE_BASE_DAMAGE, HOE_BASE_SPEED));

	// Solarite tools: fast and enchant easily, but fragile and weak on impact.
	public static final Item SOLARITE_SWORD = register("solarite_sword", p -> new SwordItem(ModToolTiers.SOLARITE, p), swordProperties(ModToolTiers.SOLARITE));
	public static final Item SOLARITE_PICKAXE = register("solarite_pickaxe", p -> new PickaxeItem(ModToolTiers.SOLARITE, p), diggerProperties(ModToolTiers.SOLARITE, PICKAXE_BASE_DAMAGE, PICKAXE_BASE_SPEED));
	public static final Item SOLARITE_AXE = register("solarite_axe", p -> new AxeItem(ModToolTiers.SOLARITE, p), diggerProperties(ModToolTiers.SOLARITE, AXE_BASE_DAMAGE, AXE_BASE_SPEED));
	public static final Item SOLARITE_SHOVEL = register("solarite_shovel", p -> new ShovelItem(ModToolTiers.SOLARITE, p), diggerProperties(ModToolTiers.SOLARITE, SHOVEL_BASE_DAMAGE, SHOVEL_BASE_SPEED));
	public static final Item SOLARITE_HOE = register("solarite_hoe", p -> new HoeItem(ModToolTiers.SOLARITE, p), diggerProperties(ModToolTiers.SOLARITE, HOE_BASE_DAMAGE, HOE_BASE_SPEED));

	// Tenebrite armor: heavy defense and knockback resistance. Durability well above netherite.
	public static final Item TENEBRITE_HELMET = register("tenebrite_helmet", p -> new ArmorItem(ModArmorMaterials.TENEBRITE, ArmorItem.Type.HELMET, p), new Item.Properties().durability(495));
	public static final Item TENEBRITE_CHESTPLATE = register("tenebrite_chestplate", p -> new ArmorItem(ModArmorMaterials.TENEBRITE, ArmorItem.Type.CHESTPLATE, p), new Item.Properties().durability(720));
	public static final Item TENEBRITE_LEGGINGS = register("tenebrite_leggings", p -> new ArmorItem(ModArmorMaterials.TENEBRITE, ArmorItem.Type.LEGGINGS, p), new Item.Properties().durability(675));
	public static final Item TENEBRITE_BOOTS = register("tenebrite_boots", p -> new ArmorItem(ModArmorMaterials.TENEBRITE, ArmorItem.Type.BOOTS, p), new Item.Properties().durability(585));

	// Solarite armor: light and easy to enchant, but offers less protection and wears out fast.
	public static final Item SOLARITE_HELMET = register("solarite_helmet", p -> new ArmorItem(ModArmorMaterials.SOLARITE, ArmorItem.Type.HELMET, p), new Item.Properties().durability(99));
	public static final Item SOLARITE_CHESTPLATE = register("solarite_chestplate", p -> new ArmorItem(ModArmorMaterials.SOLARITE, ArmorItem.Type.CHESTPLATE, p), new Item.Properties().durability(144));
	public static final Item SOLARITE_LEGGINGS = register("solarite_leggings", p -> new ArmorItem(ModArmorMaterials.SOLARITE, ArmorItem.Type.LEGGINGS, p), new Item.Properties().durability(135));
	public static final Item SOLARITE_BOOTS = register("solarite_boots", p -> new ArmorItem(ModArmorMaterials.SOLARITE, ArmorItem.Type.BOOTS, p), new Item.Properties().durability(117));

	private static Item.Properties swordProperties(Tier tier) {
		return new Item.Properties()
				.durability(tier.getUses())
				.attributes(SwordItem.createAttributes(tier, SWORD_BASE_DAMAGE, SWORD_BASE_SPEED));
	}

	private static Item.Properties diggerProperties(Tier tier, float baseDamage, float baseSpeed) {
		return new Item.Properties()
				.durability(tier.getUses())
				.attributes(DiggerItem.createAttributes(tier, baseDamage, baseSpeed));
	}

	private static Item register(String name, Function<Item.Properties, Item> factory, Item.Properties settings) {
		return Registry.register(BuiltInRegistries.ITEM, Modnami.id(name), factory.apply(settings));
	}

	public static void initialize() {
	}
}
