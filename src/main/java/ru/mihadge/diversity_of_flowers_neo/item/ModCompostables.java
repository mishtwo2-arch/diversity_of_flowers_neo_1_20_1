package ru.mihadge.diversity_of_flowers_neo.item;

import net.minecraft.world.level.block.ComposterBlock;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import ru.mihadge.diversity_of_flowers_neo.block.ModBlocks;
import ru.mihadge.diversity_of_flowers_neo.item.ModItems;

public class ModCompostables {

    public static void register(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            ComposterBlock.COMPOSTABLES.put(ModBlocks.ABYSS.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.ABYSS_S_SPROUT.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.ALMIUS.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.ASHEN_SAGE.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.ASTER_DAISY.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.AZURE_SAGE.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.BLACK_TULIP.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.BLUE_ALLIUM.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.BLUE_FAGUSA.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.BLUE_MYOSOTIS.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.BLUE_PERIWINKLE.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.BLUE_TULIP.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.ECLIPSE.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.GLORIOSA_DAISY.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.GOLDEN_SAGE.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.GREEN_FAGUSA.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.HEART_FLOWER.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.MAGENTA_ROSE_BUSH.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.MOONFLOWER.get(), 0.65F);
            //ComposterBlock.COMPOSTABLES.put(ModBlocks.MOON_STAR.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.NIGHT_ANEMONE.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.ORANGE_POPPY.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.ORANGE_ROSE_BUSH.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.PEACH_ANEMONE.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.PINK_ANEMONE.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.PINK_MYOSOTIS.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.PINK_ORCHID.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.PINK_PEONY.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.PINK_POPPY.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.PINK_ROSE_BUSH.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.PURPLE_ANEMONE.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.PURPLE_ORCHID.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.PURPLE_PERIWINKLE.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.PURPLE_ROSE_BUSH.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.PURPLE_TULIP.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.RED_FAGUSA.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.RED_PEONY.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.RED_PERIWINKLE.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.SCARLET_SAGE.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.SNOW_DANDELION.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.TURQUOISE_ANEMONE.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.VIOLET_SAGE.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.WATER_KERALIY.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.WHITE_ALLIUM.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.WHITE_MYOSOTIS.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.WHITE_ORCHID.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.WHITE_PEONY.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.WHITE_POPPY.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.WHITE_ROSE_BUSH.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.YELLOW_ANEMONE.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.YELLOW_ORCHID.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.YELLOW_POPPY.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.YELLOW_ROSE_BUSH.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.YELLOW_TULIP.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.VEGNET.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.DAURIN.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.BLUE_KIZ.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.CHRISTALIT.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.FROIDEUR.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.MOUNTAIN_CORNFLOWER.get(), 0.65F);
            ComposterBlock.COMPOSTABLES.put(ModBlocks.SCARLET_ROSE.get(), 0.65F);
        });
    }
}