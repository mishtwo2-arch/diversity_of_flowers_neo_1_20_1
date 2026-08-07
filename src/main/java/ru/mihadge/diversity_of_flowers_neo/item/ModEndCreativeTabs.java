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

public class ModEndCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS_END =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, DiversityOfFlowersNeo.MODID);


    public static final RegistryObject<CreativeModeTab> FLOWERS_TAB =
            CREATIVE_TABS_END.register("flowers_tab_end", () ->
                    CreativeModeTab.builder()
                            .title(Component.literal("Diversity of Flowers End"))
                            .icon(() -> new ItemStack(ModBlocks.ABYSS.get()))
                            .displayItems((parameters, output) -> {

                                output.accept(ModBlocks.ABYSS.get());
                                output.accept(ModBlocks.ABYSS_S_SPROUT.get());
                                output.accept(ModBlocks.ECLIPSE.get());

                            })
                            .build()
            );


    public static void register(IEventBus eventBus) {
        CREATIVE_TABS_END.register(eventBus);
    }
}