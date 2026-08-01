package ru.mihadge.diversity_of_flowers_neo.item;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import ru.mihadge.diversity_of_flowers_neo.DiversityOfFlowersNeo;
import ru.mihadge.diversity_of_flowers_neo.block.ModBlocks;

@Mod.EventBusSubscriber(modid = DiversityOfFlowersNeo.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModCreativeModeTabs {

    @SubscribeEvent
    public static void addCreativeContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            event.accept(ModBlocks.TEST.get());
        }
    }
}