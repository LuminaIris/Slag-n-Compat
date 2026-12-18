package dev.luminairis.slagcompat.compat.fluids;

import com.tterrag.registrate.builders.FluidBuilder;
import com.tterrag.registrate.util.entry.FluidEntry;
import dev.lopyluna.slag.SlagEmbers;
import dev.lopyluna.slag.content.utils.Registration;
import dev.lopyluna.slag.register.AllFluids.*;
import dev.lopyluna.slag.register.AllTags;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.pathfinder.PathType;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import java.util.List;
import java.util.Locale;
import java.util.function.Supplier;

import static dev.luminairis.slagcompat.SlagCompat.LOGGER;

public class CompatFluid {
    protected static void registerFluids(List<FluidEntry<LavaLikeFluid.Flowing>> fluids, String modid) {
        AllCompatFluids.ALL_COMPAT_FLUIDS.addAll(fluids);
        if (ModList.get().isLoaded(modid)) {
            LOGGER.info("Registering fluids for mod: " + modid);
        } else {
            AllCompatFluids.HIDDEN_COMPAT_FLUIDS.addAll(fluids);
            LOGGER.info("Registering hidden fluids for uninstalled mod: " + modid);
        }
    }

    /**
     * Same as AllFluids.newMoltenFluid, except registered on the namespace of the registration's mod id rather than slag
     */
    public static FluidBuilder<LavaLikeFluid.Flowing, Registration> newCompatMoltenFluid(Registration reg, String type, Supplier<Integer> hexColor) {
        var name = "Molten " + type;
        String id = name.toLowerCase(Locale.ROOT).replace(" ", "_");
        return compatFluidLavaLike(reg, id, TintableFluidType.create(hexColor.get(), () -> 0.025f))
                .lang(name)
                .renderType(() -> RenderType::solid)
                .properties(b -> b
                        .lightLevel(12)
                        .viscosity(6000)
                        .density(1600)
                        .temperature(1000)
                        .canSwim(false)
                        .canDrown(false)
                        .pathType(PathType.LAVA)
                        .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL_LAVA)
                        .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY_LAVA)
                ).fluidProperties(p -> p.levelDecreasePerBlock(2)
                        .tickRate(10)
                        .slopeFindDistance(3)
                        .explosionResistance(100f))
                .tag(AllTags.fluidC(id), FluidTags.LAVA)
                .source(CompatSource::new)
                .bucket()
                .tag(AllTags.itemC("buckets/" + id))
                .build()
                .block()
                .tag(AllTags.HEATED_FLUIDS)
                .build();
    }

    public static FluidBuilder<LavaLikeFluid.Flowing, Registration> compatFluidLavaLike(Registration reg, String name, FluidBuilder.FluidTypeFactory typeFactory) {
        return reg.<LavaLikeFluid.Flowing>fluid(name, SlagEmbers.loc(reg.getModid(), "fluid/" + name + "_still"), SlagEmbers.loc(reg.getModid(), "fluid/" + name + "_flow"), typeFactory, CompatFlowing::new).tag(AllTags.HOT_FLUIDS);
    }

    /**
     * LavaLikeFluid.Flowing is protected so i need to extend it
     */
    public static class CompatFlowing extends LavaLikeFluid.Flowing {
        public CompatFlowing(BaseFlowingFluid.Properties properties) {
            super(properties);
        }
    }

    /**
     * LavaLikeFluid.Source is protected so i need to extend it
     */
    public static class CompatSource extends LavaLikeFluid.Source {
        public CompatSource(BaseFlowingFluid.Properties properties) {
            super(properties);
        }
    }
}
