package nfactory.lyingblocks;

import net.minecraft.resources.ResourceLocation;

import java.util.*;

public class ModelShuffler {
    public static Map<ResourceLocation, ResourceLocation> shuffle(List<ResourceLocation> models) {
        List<ResourceLocation> shuffledModels = new ArrayList<>(models);
        Collections.shuffle(shuffledModels);

        Map<ResourceLocation, ResourceLocation> result = new HashMap<>();

        for (int i = 0; i < shuffledModels.size(); i++) {
            result.put(models.get(i), shuffledModels.get(i));
        }

        return result;
    }
}
