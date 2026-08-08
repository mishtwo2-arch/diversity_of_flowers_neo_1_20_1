package ru.mihadge.diversity_of_flowers_neo.block;

import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import ru.mihadge.diversity_of_flowers_neo.DiversityOfFlowersNeo;
import ru.mihadge.diversity_of_flowers_neo.item.ModItems;

import java.util.function.Supplier;


public class ModBlocks {

    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, DiversityOfFlowersNeo.MODID);


    private static Block createSimpleFlower() {
        return new FlowerBlock(
                MobEffects.NIGHT_VISION,
                0,
                BlockBehaviour.Properties.copy(Blocks.DANDELION)
        );
    }

    private static Block createDoubleFlower() {
        return new DoublePlantBlock(
                BlockBehaviour.Properties.copy(Blocks.ROSE_BUSH)
        );
    }

    private static Block createSnowFlower() {
        return new ModSnowFlower(
                () -> MobEffects.NIGHT_VISION,
                0,
                BlockBehaviour.Properties.copy(Blocks.DANDELION)
        );
    }


    private static Block createEndFlower() {
        return new ModEndFlower(
                () -> MobEffects.NIGHT_VISION,
                0,
                BlockBehaviour.Properties.copy(Blocks.DANDELION)
                        .lightLevel(state -> 15)
        );
    }

    private static Block createSnowTallFlower() {
        return new ModSnowTallFlower(
                BlockBehaviour.Properties.copy(Blocks.ROSE_BUSH)
        );
    }

    public static final RegistryObject<Block> TEST =
            registerBlock("test", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_TEST =
            BLOCKS.register("potted_test",
                    () -> new FlowerPotBlock(
                            TEST.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));



    public static final RegistryObject<Block> ALMIUS =
            registerBlock("almius", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_ALMIUS =
            BLOCKS.register("potted_almius",
                    () -> new FlowerPotBlock(
                            ALMIUS.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> BLUE_ALLIUM =
            registerBlock("blue_allium", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_BLUE_ALLIUM =
            BLOCKS.register("potted_blue_allium",
                    () -> new FlowerPotBlock(
                            BLUE_ALLIUM.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> BLUE_FAGUSA =
            registerBlock("blue_fagusa", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_BLUE_FAGUSA =
            BLOCKS.register("potted_blue_fagusa",
                    () -> new FlowerPotBlock(
                            BLUE_FAGUSA.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> BLUE_MYOSOTIS =
            registerBlock("blue_myosotis", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_BLUE_MYOSOTIS =
            BLOCKS.register("potted_blue_myosotis",
                    () -> new FlowerPotBlock(
                            BLUE_MYOSOTIS.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> BLUE_PERIWINKLE =
            registerBlock("blue_periwinkle", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_BLUE_PERIWINKLE =
            BLOCKS.register("potted_blue_periwinkle",
                    () -> new FlowerPotBlock(
                            BLUE_PERIWINKLE.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> BLUE_TULIP =
            registerBlock("blue_tulip", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_BLUE_TULIP =
            BLOCKS.register("potted_blue_tulip",
                    () -> new FlowerPotBlock(
                            BLUE_TULIP.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> GREEN_FAGUSA =
            registerBlock("green_fagusa", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_GREEN_FAGUSA =
            BLOCKS.register("potted_green_fagusa",
                    () -> new FlowerPotBlock(
                            GREEN_FAGUSA.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> NIGHT_ANEMONE =
            registerBlock("night_anemone", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_NIGHT_ANEMONE =
            BLOCKS.register("potted_night_anemone",
                    () -> new FlowerPotBlock(
                            NIGHT_ANEMONE.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> ORANGE_POPPY =
            registerBlock("orange_poppy", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_ORANGE_POPPY =
            BLOCKS.register("potted_orange_poppy",
                    () -> new FlowerPotBlock(
                            ORANGE_POPPY.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> PEACH_ANEMONE =
            registerBlock("peach_anemone", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_PEACH_ANEMONE =
            BLOCKS.register("potted_peach_anemone",
                    () -> new FlowerPotBlock(
                            PEACH_ANEMONE.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> PINK_ANEMONE =
            registerBlock("pink_anemone", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_PINK_ANEMONE =
            BLOCKS.register("potted_pink_anemone",
                    () -> new FlowerPotBlock(
                            PINK_ANEMONE.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> PINK_MYOSOTIS =
            registerBlock("pink_myosotis", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_PINK_MYOSOTIS =
            BLOCKS.register("potted_pink_myosotis",
                    () -> new FlowerPotBlock(
                            PINK_MYOSOTIS.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> PINK_ORCHID =
            registerBlock("pink_orchid", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_PINK_ORCHID =
            BLOCKS.register("potted_pink_orchid",
                    () -> new FlowerPotBlock(
                            PINK_ORCHID.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> PINK_POPPY =
            registerBlock("pink_poppy", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_PINK_POPPY =
            BLOCKS.register("potted_pink_poppy",
                    () -> new FlowerPotBlock(
                            PINK_POPPY.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> PURPLE_ANEMONE =
            registerBlock("purple_anemone", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_PURPLE_ANEMONE =
            BLOCKS.register("potted_purple_anemone",
                    () -> new FlowerPotBlock(
                            PURPLE_ANEMONE.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> PURPLE_ORCHID =
            registerBlock("purple_orchid", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_PURPLE_ORCHID =
            BLOCKS.register("potted_purple_orchid",
                    () -> new FlowerPotBlock(
                            PURPLE_ORCHID.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> PURPLE_PERIWINKLE =
            registerBlock("purple_periwinkle", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_PURPLE_PERIWINKLE =
            BLOCKS.register("potted_purple_periwinkle",
                    () -> new FlowerPotBlock(
                            PURPLE_PERIWINKLE.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> PURPLE_TULIP =
            registerBlock("purple_tulip", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_PURPLE_TULIP =
            BLOCKS.register("potted_purple_tulip",
                    () -> new FlowerPotBlock(
                            PURPLE_TULIP.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> RED_FAGUSA =
            registerBlock("red_fagusa", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_RED_FAGUSA =
            BLOCKS.register("potted_red_fagusa",
                    () -> new FlowerPotBlock(
                            RED_FAGUSA.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> RED_PERIWINKLE =
            registerBlock("red_periwinkle", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_RED_PERIWINKLE =
            BLOCKS.register("potted_red_periwinkle",
                    () -> new FlowerPotBlock(
                            RED_PERIWINKLE.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> TURQUOISE_ANEMONE =
            registerBlock("turquoise_anemone", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_TURQUOISE_ANEMONE =
            BLOCKS.register("potted_turquoise_anemone",
                    () -> new FlowerPotBlock(
                            TURQUOISE_ANEMONE.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> WATER_KERALIY =
            registerBlock("water_keraliy", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_WATER_KERALIY =
            BLOCKS.register("potted_water_keraliy",
                    () -> new FlowerPotBlock(
                            WATER_KERALIY.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> WHITE_ALLIUM =
            registerBlock("white_allium", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_WHITE_ALLIUM =
            BLOCKS.register("potted_white_allium",
                    () -> new FlowerPotBlock(
                            WHITE_ALLIUM.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> WHITE_MYOSOTIS =
            registerBlock("white_myosotis", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_WHITE_MYOSOTIS =
            BLOCKS.register("potted_white_myosotis",
                    () -> new FlowerPotBlock(
                            WHITE_MYOSOTIS.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> WHITE_ORCHID =
            registerBlock("white_orchid", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_WHITE_ORCHID =
            BLOCKS.register("potted_white_orchid",
                    () -> new FlowerPotBlock(
                            WHITE_ORCHID.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> YELLOW_ANEMONE =
            registerBlock("yellow_anemone", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_YELLOW_ANEMONE =
            BLOCKS.register("potted_yellow_anemone",
                    () -> new FlowerPotBlock(
                            YELLOW_ANEMONE.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> YELLOW_ORCHID =
            registerBlock("yellow_orchid", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_YELLOW_ORCHID =
            BLOCKS.register("potted_yellow_orchid",
                    () -> new FlowerPotBlock(
                            YELLOW_ORCHID.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> YELLOW_POPPY =
            registerBlock("yellow_poppy", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_YELLOW_POPPY =
            BLOCKS.register("potted_yellow_poppy",
                    () -> new FlowerPotBlock(
                            YELLOW_POPPY.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> YELLOW_TULIP =
            registerBlock("yellow_tulip", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_YELLOW_TULIP =
            BLOCKS.register("potted_yellow_tulip",
                    () -> new FlowerPotBlock(
                            YELLOW_TULIP.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> DAURIN =
            registerBlock("daurin", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_DAURIN =
            BLOCKS.register("potted_daurin",
                    () -> new FlowerPotBlock(
                            DAURIN.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> BLUE_KIZ =
            registerBlock("blue_kiz", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_BLUE_KIZ =
            BLOCKS.register("potted_blue_kiz",
                    () -> new FlowerPotBlock(
                            BLUE_KIZ.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> MOUNTAIN_CORNFLOWER =
            registerBlock("mountain_cornflower", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_MOUNTAIN_CORNFLOWER =
            BLOCKS.register("potted_mountain_cornflower",
                    () -> new FlowerPotBlock(
                            MOUNTAIN_CORNFLOWER.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));

    public static final RegistryObject<Block> BLACK_TULIP =
            registerBlock("black_tulip", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_BLACK_TULIP =
            BLOCKS.register("potted_black_tulip",
                    () -> new FlowerPotBlock(
                            BLACK_TULIP.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));



    public static final RegistryObject<Block> AZURE_SAGE =
            registerBlock("azure_sage", ModBlocks::createDoubleFlower);


    public static final RegistryObject<Block> GOLDEN_SAGE =
            registerBlock("golden_sage", ModBlocks::createDoubleFlower);


    public static final RegistryObject<Block> SCARLET_SAGE =
            registerBlock("scarlet_sage", ModBlocks::createDoubleFlower);


    public static final RegistryObject<Block> VIOLET_SAGE =
            registerBlock("violet_sage", ModBlocks::createDoubleFlower);


    public static final RegistryObject<Block> PINK_PEONY =
            registerBlock("pink_peony", ModBlocks::createDoubleFlower);


    public static final RegistryObject<Block> RED_PEONY =
            registerBlock("red_peony", ModBlocks::createDoubleFlower);


    public static final RegistryObject<Block> WHITE_PEONY =
            registerBlock("white_peony", ModBlocks::createDoubleFlower);


    public static final RegistryObject<Block> MAGENTA_ROSE_BUSH =
            registerBlock("magenta_rose_bush", ModBlocks::createDoubleFlower);


    public static final RegistryObject<Block> ORANGE_ROSE_BUSH =
            registerBlock("orange_rose_bush", ModBlocks::createDoubleFlower);


    public static final RegistryObject<Block> PINK_ROSE_BUSH =
            registerBlock("pink_rose_bush", ModBlocks::createDoubleFlower);


    public static final RegistryObject<Block> PURPLE_ROSE_BUSH =
            registerBlock("purple_rose_bush", ModBlocks::createDoubleFlower);


    public static final RegistryObject<Block> SCARLET_ROSE =
            registerBlock("scarlet_rose", ModBlocks::createDoubleFlower);


    public static final RegistryObject<Block> WHITE_ROSE_BUSH =
            registerBlock("white_rose_bush", ModBlocks::createDoubleFlower);


    public static final RegistryObject<Block> YELLOW_ROSE_BUSH =
            registerBlock("yellow_rose_bush", ModBlocks::createDoubleFlower);


    public static final RegistryObject<Block> VEGNET =
            registerBlock("vegnet", ModBlocks::createDoubleFlower);



    public static final RegistryObject<Block> FROIDEUR =
            registerBlock("froideur", ModBlocks::createSnowFlower);


    public static final RegistryObject<Block> SNOW_DANDELION =
            registerBlock("snow_dandelion", ModBlocks::createSnowFlower);



    public static final RegistryObject<Block> ASHEN_SAGE =
            registerBlock("ashen_sage", ModBlocks::createSnowTallFlower);


    public static final RegistryObject<Block> HEART_FLOWER = BLOCKS.register(
            "heart_flower",
            () -> new RegenerationFlowerBlock(
                    BlockBehaviour.Properties.copy(Blocks.DANDELION)
            )
    );


    public static final RegistryObject<Block> MOONFLOWER =
            registerBlock("moonflower",
                    () -> new MoonFlowerBlock(
                            BlockBehaviour.Properties.copy(Blocks.ROSE_BUSH)
                    ));



    public static final RegistryObject<Block> CHRISTALIT =
            registerBlock("christalit", ModBlocks::createSimpleFlower);




    public static final RegistryObject<Block> ABYSS =
            registerBlock("abyss", ModBlocks::createEndFlower);

    public static final RegistryObject<Block> POTTED_ABYSS =
            BLOCKS.register("potted_abyss",
                    () -> new FlowerPotBlock(
                            ABYSS.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> ABYSS_S_SPROUT =
            registerBlock("abyss_s_sprout", ModBlocks::createEndFlower);

    public static final RegistryObject<Block> POTTED_ABYSS_S_SPROUT =
            BLOCKS.register("potted_abyss_s_sprout",
                    () -> new FlowerPotBlock(
                            ABYSS_S_SPROUT.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> ECLIPSE =
            registerBlock("eclipse", ModBlocks::createEndFlower);

    public static final RegistryObject<Block> POTTED_ECLIPSE =
            BLOCKS.register("potted_eclipse",
                    () -> new FlowerPotBlock(
                            ECLIPSE.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));



    public static final RegistryObject<Block> ASTER_DAISY =
            registerBlock("aster_daisy", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_ASTER_DAISY =
            BLOCKS.register("potted_aster_daisy",
                    () -> new FlowerPotBlock(
                            ASTER_DAISY.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> GLORIOSA_DAISY =
            registerBlock("gloriosa_daisy", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_GLORIOSA_DAISY =
            BLOCKS.register("potted_gloriosa_daisy",
                    () -> new FlowerPotBlock(
                            GLORIOSA_DAISY.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));


    public static final RegistryObject<Block> WHITE_POPPY =
            registerBlock("white_poppy", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_WHITE_POPPY =
            BLOCKS.register("potted_white_poppy",
                    () -> new FlowerPotBlock(
                            WHITE_POPPY.get(),
                            BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                    ));





    private static <T extends Block> RegistryObject<T> registerBlock(
            String name,
            Supplier<T> block
    ) {
        RegistryObject<T> registeredBlock = BLOCKS.register(name, block);

        ModItems.ITEMS.register(name,
                () -> new BlockItem(
                        registeredBlock.get(),
                        new Item.Properties()
                ));

        return registeredBlock;
    }


    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}