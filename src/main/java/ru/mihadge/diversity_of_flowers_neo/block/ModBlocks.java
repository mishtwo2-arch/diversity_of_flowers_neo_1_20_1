package ru.mihadge.diversity_of_flowers_neo.block;

import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FlowerBlock;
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


    public static final RegistryObject<Block> TEST =
            registerBlock("test",
                    () -> new FlowerBlock(
                            MobEffects.NIGHT_VISION,
                            8,
                            BlockBehaviour.Properties.copy(Blocks.DANDELION)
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