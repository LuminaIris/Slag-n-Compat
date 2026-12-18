package dev.luminairis.slagcompat.compat.traits;

import dev.lopyluna.slag.content.traits.TraitType;
import dev.lopyluna.slag.register.AllDynamicTypes;
import dev.luminairis.slagcompat.SlagCompat;
import net.minecraft.resources.ResourceLocation;

public class CompatTrait {
    private static int order = 1000;

    protected static ResourceLocation id(String id) {
        return ResourceLocation.fromNamespaceAndPath(SlagCompat.MODID, id);
    }

    protected static TraitType register(TraitType.Builder builder) {
        TraitType trait = builder.sortOrder(order).register();
        AllCompatTraits.COMPAT_TRAITS.add(trait);
        order += 10;
//        return AllDynamicTypes.registerTrait(trait);
        return trait;
    }
}
