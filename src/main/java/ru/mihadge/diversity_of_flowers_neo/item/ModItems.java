package ru.mihadge.diversity_of_flowers_neo.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import ru.mihadge.diversity_of_flowers_neo.DiversityOfFlowersNeo;
import ru.mihadge.diversity_of_flowers_neo.Util.IsFoil;
import ru.mihadge.diversity_of_flowers_neo.block.ModBlocks;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.world.food.FoodProperties;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, DiversityOfFlowersNeo.MODID);

    public static final RegistryObject<Item> HEART_FLOWER_ITEM =
            ITEMS.register("heart_flower",
                    () -> new BlockItem(
                            ModBlocks.HEART_FLOWER.get(),
                            new Item.Properties()
                                    .stacksTo(1)
                                    .food(
                                            new FoodProperties.Builder()
                                                    .nutrition(0)
                                                    .saturationMod(0.2F)
                                                    .effect(() -> new MobEffectInstance(
                                                            MobEffects.REGENERATION,
                                                            44 * 20,
                                                            1
                                                    ), 1.0F)
                                                    .alwaysEat()
                                                    .build()
                                    )));

    public static final RegistryObject<Item> MOON_STAR =
            ITEMS.register("moon_star",
                    () -> new IsFoil(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}