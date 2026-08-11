package ru.mihadge.diversity_of_flowers_neo;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;

import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Set;

@Mod.EventBusSubscriber(modid = "diversity_of_flowers_neo")
public class NewFloraTracker {

    private static final Set<String> FLOWERS = Set.of(
            "diversity_of_flowers_neo:abyss",
            "diversity_of_flowers_neo:abyss_s_sprout"
    );

    private static final ResourceLocation ADV_ID =
            ResourceLocation.fromNamespaceAndPath(
                    "diversity_of_flowers_neo",
                    "new_flora"
            );

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {

        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        if (!(event.player instanceof ServerPlayer player)) {
            return;
        }

        if (player.level().isClientSide) {
            return;
        }

        CompoundTag data = player.getPersistentData();

        CompoundTag tag;

        if (!data.contains("flowers_collected")) {
            tag = new CompoundTag();
            data.put("flowers_collected", tag);
        } else {
            tag = data.getCompound("flowers_collected");
        }

        var adv =
                player.server.getAdvancements().getAdvancement(ADV_ID);

        if (adv == null) {
            return;
        }

        var progress =
                player.getAdvancements().getOrStartProgress(adv);

        for (String id : FLOWERS) {

            int separator = id.indexOf(":");

            if (separator == -1) {
                continue;
            }

            String namespace =
                    id.substring(0, separator);

            String path =
                    id.substring(separator + 1);

            ResourceLocation target =
                    ResourceLocation.fromNamespaceAndPath(
                            namespace,
                            path
                    );

            boolean hasItem = false;

            for (ItemStack stack : player.getInventory().items) {

                if (stack.isEmpty()) {
                    continue;
                }

                ResourceLocation rl =
                        BuiltInRegistries.ITEM.getKey(stack.getItem());

                if (rl != null && rl.equals(target)) {
                    hasItem = true;
                    break;
                }
            }

            if (!hasItem) {
                continue;
            }

            String criterion = path;

            if (progress.getCriterion(criterion) != null
                    && !progress.getCriterion(criterion).isDone()) {

                player.getAdvancements().award(
                        adv,
                        criterion
                );

                System.out.println(
                        "Awarded criterion: " + criterion
                );
            }
        }
    }
}