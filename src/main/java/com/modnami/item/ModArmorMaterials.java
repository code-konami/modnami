package com.modnami.item;

import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

import com.modnami.Modnami;

public class ModArmorMaterials {
	// Heavy defense and knockback resistance, at the cost of enchantability.
	public static final Holder<ArmorMaterial> TENEBRITE = register(
			"tenebrite",
			Map.of(
					ArmorItem.Type.HELMET, 4,
					ArmorItem.Type.CHESTPLATE, 9,
					ArmorItem.Type.LEGGINGS, 7,
					ArmorItem.Type.BOOTS, 4,
					ArmorItem.Type.BODY, 13),
			12,
			SoundEvents.ARMOR_EQUIP_NETHERITE,
			4.5f,
			0.2f,
			() -> Ingredient.of(ModItems.TENEBRITE_INGOT));

	// Light armor that enchants easily, but offers less defense and no toughness.
	public static final Holder<ArmorMaterial> SOLARITE = register(
			"solarite",
			Map.of(
					ArmorItem.Type.HELMET, 2,
					ArmorItem.Type.CHESTPLATE, 5,
					ArmorItem.Type.LEGGINGS, 4,
					ArmorItem.Type.BOOTS, 2,
					ArmorItem.Type.BODY, 7),
			30,
			SoundEvents.ARMOR_EQUIP_GOLD,
			0.0f,
			0.0f,
			() -> Ingredient.of(ModItems.SOLARITE_INGOT));

	private static Holder<ArmorMaterial> register(String name, Map<ArmorItem.Type, Integer> defense, int enchantmentValue, Holder<SoundEvent> equipSound, float toughness, float knockbackResistance, Supplier<Ingredient> repairIngredient) {
		List<ArmorMaterial.Layer> layers = List.of(new ArmorMaterial.Layer(Modnami.id(name)));
		return Registry.registerForHolder(
				BuiltInRegistries.ARMOR_MATERIAL,
				Modnami.id(name),
				new ArmorMaterial(defense, enchantmentValue, equipSound, repairIngredient, layers, toughness, knockbackResistance));
	}

	public static void initialize() {
	}
}
