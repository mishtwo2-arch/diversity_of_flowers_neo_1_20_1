package ru.mihadge.diversity_of_flowers_neo.worldgen;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import ru.mihadge.diversity_of_flowers_neo.DiversityOfFlowersNeo;
import ru.mihadge.diversity_of_flowers_neo.worldgen.AbyssFeature;
import ru.mihadge.diversity_of_flowers_neo.worldgen.AmethystFlowerFeature;

public class ModFeatures {

    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(Registries.FEATURE, DiversityOfFlowersNeo.MODID);

    public static final RegistryObject<Feature<?>> ABYSS_FEATURE =
            FEATURES.register(
                    "abyss_feature",
                    () -> new AbyssFeature(NoneFeatureConfiguration.CODEC)
            );

    public static final RegistryObject<Feature<?>> AMETHYST_FLOWER_FEATURE =
            FEATURES.register(
                    "amethyst_flower_feature",
                    () -> new AmethystFlowerFeature(NoneFeatureConfiguration.CODEC)
            );

    public static void register(IEventBus eventBus) {
        FEATURES.register(eventBus);
    }
}