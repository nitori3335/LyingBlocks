package nfactory.lyingblocks;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Map;

@Mod.EventBusSubscriber(modid = LyingBlocks.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class LyingBlocksEvent {

    @SubscribeEvent
    public static void onModelBake(ModelEvent.ModifyBakingResult event) {
        var collectedModels = ModelCollector.collect(event.getModels());

        Map<ResourceLocation, ResourceLocation> mapping =
                ModelShuffler.shuffle(collectedModels);

        ModelReplacer.replace(event.getModels(), mapping);

        LyingBlocks.LOGGER.info("Generated {} mappings", mapping.size());

        mapping.entrySet().stream().limit(20).forEach(entry ->
                LyingBlocks.LOGGER.info("{} -> {}", entry.getKey(), entry.getValue()));
    }
}
