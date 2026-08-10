package ru.mihadge.diversity_of_flowers_neo.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import ru.mihadge.diversity_of_flowers_neo.DiversityOfFlowersNeo;
import ru.mihadge.diversity_of_flowers_neo.block.ModBlocks;

public class ModItemCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_ITEM_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, DiversityOfFlowersNeo.MODID);


    public static final RegistryObject<CreativeModeTab> DIVERSITY_OF_FLOWERS_NEO_ITEMS_TAB =
            CREATIVE_ITEM_MODE_TABS.register("diversity_of_flowers_neo_items", () ->
                    CreativeModeTab.builder()
                            .title(Component.literal("Diversity of Flowers Items"))
                            .icon(() -> new ItemStack(ModItems.MOON_STAR.get()))
                            .displayItems((parameters, output) -> {

                                output.accept(ModItems.MOON_STAR.get());

                            })
                            .build()
            );


    public static void register(IEventBus eventBus) {
        CREATIVE_ITEM_MODE_TABS.register(eventBus);
    }
}