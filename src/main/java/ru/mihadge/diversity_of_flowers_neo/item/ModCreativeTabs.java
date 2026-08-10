package ru.mihadge.diversity_of_flowers_neo.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import ru.mihadge.diversity_of_flowers_neo.DiversityOfFlowersNeo;
import ru.mihadge.diversity_of_flowers_neo.block.ModBlocks;

public class ModCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, DiversityOfFlowersNeo.MODID);


    public static final RegistryObject<CreativeModeTab> FLOWERS_TAB =
            CREATIVE_TABS.register("flowers_tab", () ->
                    CreativeModeTab.builder()
                            .title(Component.literal("Diversity of Flowers"))
                            .icon(() -> new ItemStack(ModBlocks.PURPLE_ANEMONE.get()))
                            .displayItems((parameters, output) -> {

                                //output.accept(ModBlocks.TEST.get());
                                output.accept(ModBlocks.ASTER_DAISY.get());
                                output.accept(ModBlocks.GLORIOSA_DAISY.get());
                                output.accept(ModBlocks.BLUE_ALLIUM.get());
                                output.accept(ModBlocks.WHITE_ALLIUM.get());
                                output.accept(ModBlocks.NIGHT_ANEMONE.get());
                                output.accept(ModBlocks.PEACH_ANEMONE.get());
                                output.accept(ModBlocks.PINK_ANEMONE.get());
                                output.accept(ModBlocks.PURPLE_ANEMONE.get());
                                output.accept(ModBlocks.TURQUOISE_ANEMONE.get());
                                output.accept(ModBlocks.YELLOW_ANEMONE.get());
                                output.accept(ModBlocks.BLUE_FAGUSA.get());
                                output.accept(ModBlocks.GREEN_FAGUSA.get());
                                output.accept(ModBlocks.RED_FAGUSA.get());
                                output.accept(ModBlocks.BLUE_KIZ.get());
                                output.accept(ModBlocks.BLUE_MYOSOTIS.get());
                                output.accept(ModBlocks.PINK_MYOSOTIS.get());
                                output.accept(ModBlocks.WHITE_MYOSOTIS.get());
                                output.accept(ModBlocks.PINK_ORCHID.get());
                                output.accept(ModBlocks.PURPLE_ORCHID.get());
                                output.accept(ModBlocks.WHITE_ORCHID.get());
                                output.accept(ModBlocks.YELLOW_ORCHID.get());
                                output.accept(ModBlocks.BLUE_PERIWINKLE.get());
                                output.accept(ModBlocks.PURPLE_PERIWINKLE.get());
                                output.accept(ModBlocks.RED_PERIWINKLE.get());
                                output.accept(ModBlocks.ORANGE_POPPY.get());
                                output.accept(ModBlocks.PINK_POPPY.get());
                                output.accept(ModBlocks.YELLOW_POPPY.get());
                                output.accept(ModBlocks.WHITE_POPPY.get());
                                output.accept(ModBlocks.BLUE_TULIP.get());
                                output.accept(ModBlocks.BLACK_TULIP.get());
                                output.accept(ModBlocks.PURPLE_TULIP.get());
                                output.accept(ModBlocks.YELLOW_TULIP.get());
                                output.accept(ModBlocks.ALMIUS.get());
                                output.accept(ModBlocks.DAURIN.get());
                                output.accept(ModBlocks.MOUNTAIN_CORNFLOWER.get());
                                output.accept(ModBlocks.WATER_KERALIY.get());

                                output.accept(ModBlocks.AZURE_SAGE.get());
                                output.accept(ModBlocks.GOLDEN_SAGE.get());
                                output.accept(ModBlocks.SCARLET_SAGE.get());
                                output.accept(ModBlocks.VIOLET_SAGE.get());
                                output.accept(ModBlocks.PINK_PEONY.get());
                                output.accept(ModBlocks.RED_PEONY.get());
                                output.accept(ModBlocks.WHITE_PEONY.get());
                                output.accept(ModBlocks.MAGENTA_ROSE_BUSH.get());
                                output.accept(ModBlocks.ORANGE_ROSE_BUSH.get());
                                output.accept(ModBlocks.PINK_ROSE_BUSH.get());
                                output.accept(ModBlocks.PURPLE_ROSE_BUSH.get());
                                output.accept(ModBlocks.SCARLET_ROSE.get());
                                output.accept(ModBlocks.WHITE_ROSE_BUSH.get());
                                output.accept(ModBlocks.YELLOW_ROSE_BUSH.get());
                                output.accept(ModBlocks.VEGNET.get());

                                output.accept(ModBlocks.FROIDEUR.get());
                                output.accept(ModBlocks.SNOW_DANDELION.get());
                                output.accept(ModBlocks.ASHEN_SAGE.get());

                                output.accept(ModItems.HEART_FLOWER_ITEM.get());

                                output.accept(ModBlocks.MOONFLOWER.get());

                                output.accept(ModBlocks.CHRISTALIT.get());




                            })
                            .build()
            );


    public static void register(IEventBus eventBus) {
        CREATIVE_TABS.register(eventBus);
    }
}