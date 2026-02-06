package com.example;

import net.fabricmc.api.ModInitializer;

import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.Rarity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroups;

import net.minecraft.component.type.FoodComponent;

public class ExampleMod implements ModInitializer {
	public static final String MOD_ID = "modid";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final Item puff_test = new PuffItem(new Item.Settings()
			.food(new FoodComponent.Builder()
					.nutrition(0)
					.saturationModifier(0f)
					.alwaysEdible()
					.statusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 300, 2), 0.05f)
					.statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 200, 1), 1.0f)
					.build())
			.maxCount(1)
			.maxDamage(600)
			.rarity(Rarity.EPIC)
			.fireproof()
	);

	@Override
	public void onInitialize() {

		Registry.register(Registries.ITEM, Identifier.of("modid", "puff_test"), puff_test);

		System.out.println("Objet initialisé.");

		ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(content -> {
			content.add(puff_test);
		});

		LOGGER.info("Hello Fabric world!");
	}
}