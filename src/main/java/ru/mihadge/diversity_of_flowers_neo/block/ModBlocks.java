package ru.mihadge.diversity_of_flowers_neo.block;

import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import ru.mihadge.diversity_of_flowers_neo.DiversityOfFlowersNeo;
import ru.mihadge.diversity_of_flowers_neo.item.ModItems;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;


public class ModBlocks {

    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, DiversityOfFlowersNeo.MODID);

    private static final Map<RegistryObject<Block>, RegistryObject<Block>> POTTED_FLOWERS =
            new LinkedHashMap<>();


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
            registerPottedFlower(TEST);



    public static final RegistryObject<Block> ALMIUS =
            registerBlock("almius", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_ALMIUS =
            registerPottedFlower(ALMIUS);


    public static final RegistryObject<Block> BLUE_ALLIUM =
            registerBlock("blue_allium", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_BLUE_ALLIUM =
            registerPottedFlower(BLUE_ALLIUM);


    public static final RegistryObject<Block> BLUE_FAGUSA =
            registerBlock("blue_fagusa", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_BLUE_FAGUSA =
            registerPottedFlower(BLUE_FAGUSA);


    public static final RegistryObject<Block> BLUE_MYOSOTIS =
            registerBlock("blue_myosotis", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_BLUE_MYOSOTIS =
            registerPottedFlower(BLUE_MYOSOTIS);


    public static final RegistryObject<Block> BLUE_PERIWINKLE =
            registerBlock("blue_periwinkle", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_BLUE_PERIWINKLE =
            registerPottedFlower(BLUE_PERIWINKLE);


    public static final RegistryObject<Block> BLUE_TULIP =
            registerBlock("blue_tulip", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_BLUE_TULIP =
            registerPottedFlower(BLUE_TULIP);


    public static final RegistryObject<Block> GREEN_FAGUSA =
            registerBlock("green_fagusa", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_GREEN_FAGUSA =
            registerPottedFlower(GREEN_FAGUSA);


    public static final RegistryObject<Block> NIGHT_ANEMONE =
            registerBlock("night_anemone", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_NIGHT_ANEMONE =
            registerPottedFlower(NIGHT_ANEMONE);


    public static final RegistryObject<Block> ORANGE_POPPY =
            registerBlock("orange_poppy", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_ORANGE_POPPY =
            registerPottedFlower(ORANGE_POPPY);


    public static final RegistryObject<Block> PEACH_ANEMONE =
            registerBlock("peach_anemone", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_PEACH_ANEMONE =
            registerPottedFlower(PEACH_ANEMONE);


    public static final RegistryObject<Block> PINK_ANEMONE =
            registerBlock("pink_anemone", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_PINK_ANEMONE =
            registerPottedFlower(PINK_ANEMONE);


    public static final RegistryObject<Block> PINK_MYOSOTIS =
            registerBlock("pink_myosotis", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_PINK_MYOSOTIS =
            registerPottedFlower(PINK_MYOSOTIS);


    public static final RegistryObject<Block> PINK_ORCHID =
            registerBlock("pink_orchid", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_PINK_ORCHID =
            registerPottedFlower(PINK_ORCHID);


    public static final RegistryObject<Block> PINK_POPPY =
            registerBlock("pink_poppy", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_PINK_POPPY =
            registerPottedFlower(PINK_POPPY);


    public static final RegistryObject<Block> PURPLE_ANEMONE =
            registerBlock("purple_anemone", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_PURPLE_ANEMONE =
            registerPottedFlower(PURPLE_ANEMONE);


    public static final RegistryObject<Block> PURPLE_ORCHID =
            registerBlock("purple_orchid", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_PURPLE_ORCHID =
            registerPottedFlower(PURPLE_ORCHID);


    public static final RegistryObject<Block> PURPLE_PERIWINKLE =
            registerBlock("purple_periwinkle", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_PURPLE_PERIWINKLE =
            registerPottedFlower(PURPLE_PERIWINKLE);


    public static final RegistryObject<Block> PURPLE_TULIP =
            registerBlock("purple_tulip", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_PURPLE_TULIP =
            registerPottedFlower(PURPLE_TULIP);


    public static final RegistryObject<Block> RED_FAGUSA =
            registerBlock("red_fagusa", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_RED_FAGUSA =
            registerPottedFlower(RED_FAGUSA);


    public static final RegistryObject<Block> RED_PERIWINKLE =
            registerBlock("red_periwinkle", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_RED_PERIWINKLE =
            registerPottedFlower(RED_PERIWINKLE);


    public static final RegistryObject<Block> TURQUOISE_ANEMONE =
            registerBlock("turquoise_anemone", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_TURQUOISE_ANEMONE =
            registerPottedFlower(TURQUOISE_ANEMONE);


    public static final RegistryObject<Block> WATER_KERALIY =
            registerBlock("water_keraliy", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_WATER_KERALIY =
            registerPottedFlower(WATER_KERALIY);


    public static final RegistryObject<Block> WHITE_ALLIUM =
            registerBlock("white_allium", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_WHITE_ALLIUM =
            registerPottedFlower(WHITE_ALLIUM);


    public static final RegistryObject<Block> WHITE_MYOSOTIS =
            registerBlock("white_myosotis", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_WHITE_MYOSOTIS =
            registerPottedFlower(WHITE_MYOSOTIS);


    public static final RegistryObject<Block> WHITE_ORCHID =
            registerBlock("white_orchid", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_WHITE_ORCHID =
            registerPottedFlower(WHITE_ORCHID);


    public static final RegistryObject<Block> YELLOW_ANEMONE =
            registerBlock("yellow_anemone", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_YELLOW_ANEMONE =
            registerPottedFlower(YELLOW_ANEMONE);


    public static final RegistryObject<Block> YELLOW_ORCHID =
            registerBlock("yellow_orchid", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_YELLOW_ORCHID =
            registerPottedFlower(YELLOW_ORCHID);


    public static final RegistryObject<Block> YELLOW_POPPY =
            registerBlock("yellow_poppy", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_YELLOW_POPPY =
            registerPottedFlower(YELLOW_POPPY);


    public static final RegistryObject<Block> YELLOW_TULIP =
            registerBlock("yellow_tulip", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_YELLOW_TULIP =
            registerPottedFlower(YELLOW_TULIP);


    public static final RegistryObject<Block> DAURIN =
            registerBlock("daurin", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_DAURIN =
            registerPottedFlower(DAURIN);


    public static final RegistryObject<Block> BLUE_KIZ =
            registerBlock("blue_kiz", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_BLUE_KIZ =
            registerPottedFlower(BLUE_KIZ);


    public static final RegistryObject<Block> MOUNTAIN_CORNFLOWER =
            registerBlock("mountain_cornflower", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_MOUNTAIN_CORNFLOWER =
            registerPottedFlower(MOUNTAIN_CORNFLOWER);

    public static final RegistryObject<Block> BLACK_TULIP =
            registerBlock("black_tulip", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_BLACK_TULIP =
            registerPottedFlower(BLACK_TULIP);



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

    public static final RegistryObject<Block> POTTED_FROIDEUR =
            registerPottedFlower(FROIDEUR);


    public static final RegistryObject<Block> SNOW_DANDELION =
            registerBlock("snow_dandelion", ModBlocks::createSnowFlower);

    public static final RegistryObject<Block> POTTED_SNOW_DANDELION =
            registerPottedFlower(SNOW_DANDELION);



    public static final RegistryObject<Block> ASHEN_SAGE =
            registerBlock("ashen_sage", ModBlocks::createSnowTallFlower);


    public static final RegistryObject<Block> HEART_FLOWER = BLOCKS.register(
            "heart_flower",
            () -> new RegenerationFlowerBlock(
                    BlockBehaviour.Properties.copy(Blocks.DANDELION)
            )
    );

    public static final RegistryObject<Block> POTTED_HEART_FLOWER =
            registerPottedFlower(HEART_FLOWER);


    public static final RegistryObject<Block> MOONFLOWER =
            registerBlock("moonflower",
                    () -> new MoonFlowerBlock(
                            BlockBehaviour.Properties.copy(Blocks.ROSE_BUSH)
                    ));



    public static final RegistryObject<Block> CHRISTALIT =
            registerBlock("christalit", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_CHRISTALIT =
            registerPottedFlower(CHRISTALIT);




    public static final RegistryObject<Block> ABYSS =
            registerBlock("abyss", ModBlocks::createEndFlower);

    public static final RegistryObject<Block> POTTED_ABYSS =
            registerPottedFlower(ABYSS);


    public static final RegistryObject<Block> ABYSS_S_SPROUT =
            registerBlock("abyss_s_sprout", ModBlocks::createEndFlower);

    public static final RegistryObject<Block> POTTED_ABYSS_S_SPROUT =
            registerPottedFlower(ABYSS_S_SPROUT);


    public static final RegistryObject<Block> ECLIPSE =
            registerBlock("eclipse", ModBlocks::createEndFlower);

    public static final RegistryObject<Block> POTTED_ECLIPSE =
            registerPottedFlower(ECLIPSE);



    public static final RegistryObject<Block> ASTER_DAISY =
            registerBlock("aster_daisy", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_ASTER_DAISY =
            registerPottedFlower(ASTER_DAISY);


    public static final RegistryObject<Block> GLORIOSA_DAISY =
            registerBlock("gloriosa_daisy", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_GLORIOSA_DAISY =
            registerPottedFlower(GLORIOSA_DAISY);


    public static final RegistryObject<Block> WHITE_POPPY =
            registerBlock("white_poppy", ModBlocks::createSimpleFlower);

    public static final RegistryObject<Block> POTTED_WHITE_POPPY =
            registerPottedFlower(WHITE_POPPY);





    private static RegistryObject<Block> registerPottedFlower(RegistryObject<Block> flower) {
        RegistryObject<Block> potted = BLOCKS.register("potted_" + flower.getId().getPath(),
                () -> new FlowerPotBlock(
                        () -> (FlowerPotBlock) Blocks.FLOWER_POT,
                        flower,
                        BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                ));
        POTTED_FLOWERS.put(flower, potted);
        return potted;
    }

    private static void registerPottedPlants(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            FlowerPotBlock emptyPot = (FlowerPotBlock) Blocks.FLOWER_POT;
            POTTED_FLOWERS.forEach((flower, potted) -> emptyPot.addPlant(flower.getId(), potted));
        });
    }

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
        eventBus.addListener(ModBlocks::registerPottedPlants);
    }
}
