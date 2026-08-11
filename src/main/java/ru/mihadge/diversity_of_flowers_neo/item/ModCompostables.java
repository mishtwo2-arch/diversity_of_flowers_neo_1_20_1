package ru.mihadge.diversity_of_flowers_neo.item;

import net.minecraft.world.level.block.ComposterBlock;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import ru.mihadge.diversity_of_flowers_neo.block.ModBlocks;

public class ModCompostables {

    public static void register(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            ComposterBlock.COMPOSTABLES.put(ModBlocks.ABYSS.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.ABYSS_S_SPROUT.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.ALMIUS.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.ASHEN_SAGE.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.ASTER_DAISY.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.AZURE_SAGE.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.BLACK_TULIP.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.BLUE_ALLIUM.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.BLUE_FAGUSA.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.BLUE_MYOSOTIS.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.BLUE_PERIWINKLE.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.BLUE_TULIP.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.ECLIPSE.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.GLORIOSA_DAISY.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.GOLDEN_SAGE.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.GREEN_FAGUSA.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.HEART_FLOWER.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.MAGENTA_ROSE_BUSH.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.MOONFLOWER.get().asItem(), 0.65F);
            // ComposterBlock.COMPOSTABLES.put(ModBlocks.MOON_STAR.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.NIGHT_ANEMONE.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.ORANGE_POPPY.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.ORANGE_ROSE_BUSH.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.PEACH_ANEMONE.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.PINK_ANEMONE.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.PINK_MYOSOTIS.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.PINK_ORCHID.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.PINK_PEONY.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.PINK_POPPY.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.PINK_ROSE_BUSH.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.PURPLE_ANEMONE.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.PURPLE_ORCHID.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.PURPLE_PERIWINKLE.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.PURPLE_ROSE_BUSH.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.PURPLE_TULIP.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.RED_FAGUSA.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.RED_PEONY.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.RED_PERIWINKLE.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.SCARLET_SAGE.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.SNOW_DANDELION.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.TURQUOISE_ANEMONE.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.VIOLET_SAGE.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.WATER_KERALIY.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.WHITE_ALLIUM.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.WHITE_MYOSOTIS.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.WHITE_ORCHID.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.WHITE_PEONY.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.WHITE_POPPY.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.WHITE_ROSE_BUSH.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.YELLOW_ANEMONE.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.YELLOW_ORCHID.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.YELLOW_POPPY.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.YELLOW_ROSE_BUSH.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.YELLOW_TULIP.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.VEGNET.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.DAURIN.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.BLUE_KIZ.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.CHRISTALIT.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.FROIDEUR.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.MOUNTAIN_CORNFLOWER.get().asItem(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.SCARLET_ROSE.get().asItem(), 0.65F);
        });
    }
}