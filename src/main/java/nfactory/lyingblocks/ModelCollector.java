package nfactory.lyingblocks;

import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.MultiPartBakedModel;
import net.minecraft.resources.ResourceLocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ModelCollector {

    public static List<ResourceLocation> collect(
            Map<ResourceLocation, BakedModel> models
    ) {
        List<ResourceLocation> collectedModels = new ArrayList<>();

        for (var entry : models.entrySet()) {
            if (shouldCollect(entry.getKey(), entry.getValue())) {
                collectedModels.add(entry.getKey());
            }
        }

        return collectedModels;
    }

    private static boolean shouldCollect(ResourceLocation id, BakedModel model) {
        String variant = id.toString();

        if (variant.endsWith("#inventory")) {
            return false;
        }

        if (model instanceof MultiPartBakedModel) {
            return false;
        }

        return true;
    }
}
