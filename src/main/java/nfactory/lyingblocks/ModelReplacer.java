package nfactory.lyingblocks;

import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;

import java.util.HashMap;
import java.util.Map;

public class ModelReplacer {
    public static  void replace(Map<ResourceLocation, BakedModel> models, Map<ResourceLocation, ResourceLocation> mapping) {

        Map<ResourceLocation, BakedModel> originalModels = new HashMap<>(models);

        for (var entry : mapping.entrySet()) {
            ResourceLocation source = entry.getKey();
            ResourceLocation target = entry.getValue();

            models.put(source, originalModels.get(target));

            LyingBlocks.LOGGER.info("Replacing {} with {}", source, target);
        }

        LyingBlocks.LOGGER.info("Replaced {} mappings", mapping.size());
    }
}
