package dev.luminairis.slagcompat.compat.fluids.eternal_starlight;

import com.tterrag.registrate.util.entry.FluidEntry;
import dev.lopyluna.slag.register.AllFluids;
import dev.lopyluna.slag.register.AllFluids.LavaLikeFluid;
import dev.luminairis.slagcompat.compat.fluids.CompatFluid;
import java.util.List;

import static dev.luminairis.slagcompat.SlagCompat.REG;

@SuppressWarnings("unused")
public class EternalStarlightFluids extends CompatFluid {
    public static FluidEntry<LavaLikeFluid.Flowing> MOLTEN_DEEPSILVER =
            newCompatMoltenFluid(REG, "Deepsilver", () -> 0xFFFFFF).register();
    public static FluidEntry<LavaLikeFluid.Flowing> MOLTEN_GLACITE =
            newCompatMoltenFluid(REG, "Glacite", () -> 0xFFFFFF).register();
    public static FluidEntry<LavaLikeFluid.Flowing> MOLTEN_THERMAL_SPRINGSTONE =
            newCompatMoltenFluid(REG, "Thermal Springstone", () -> 0xFFFFFF).register();
    public static FluidEntry<LavaLikeFluid.Flowing> MOLTEN_MALARITE =
            newCompatMoltenFluid(REG, "Malarite", () -> 0xFFFFFF).register();
    public static FluidEntry<LavaLikeFluid.Flowing> MOLTEN_STARLIT_DIAMOND =
            newCompatMoltenFluid(REG, "Starlit Diamond", () -> 0xFFFFFF).register();
    public static FluidEntry<LavaLikeFluid.Flowing> MOLTEN_STARFIRE =
            newCompatMoltenFluid(REG, "Starfire", () -> 0xFFFFFF).register();
    public static FluidEntry<LavaLikeFluid.Flowing> MOLTEN_FLOWGLAZE =
            newCompatMoltenFluid(REG, "Flowglaze", () -> 0xFFFFFF).register();
    public static FluidEntry<LavaLikeFluid.Flowing> MOLTEN_AMARAMBER =
            newCompatMoltenFluid(REG, "Amaramber", () -> 0xFFFFFF).register();
    public static FluidEntry<LavaLikeFluid.Flowing> MOLTEN_AETHERSENT =
            newCompatMoltenFluid(REG, "Aethersent", () -> 0xFFFFFF).register();
    public static FluidEntry<LavaLikeFluid.Flowing> MOLTEN_GOLEM_STEEL =
            newCompatMoltenFluid(REG, "Golem Steel", () -> 0xFFFFFF).register();
    public static FluidEntry<LavaLikeFluid.Flowing> MOLTEN_UNREALIUM =
            newCompatMoltenFluid(REG, "Unrealium", () -> 0xFFFFFF).register();
    public static FluidEntry<LavaLikeFluid.Flowing> MOLTEN_SOUL_DEW =
            newCompatMoltenFluid(REG, "Soul Dew", () -> 0xFFFFFF).register();

    public static void register() {
        registerFluids(List.of(MOLTEN_DEEPSILVER, MOLTEN_GLACITE, MOLTEN_THERMAL_SPRINGSTONE, MOLTEN_MALARITE, MOLTEN_STARLIT_DIAMOND,
                MOLTEN_STARFIRE, MOLTEN_FLOWGLAZE, MOLTEN_AMARAMBER, MOLTEN_AETHERSENT, MOLTEN_GOLEM_STEEL, MOLTEN_UNREALIUM, MOLTEN_SOUL_DEW),
                "eternal_starlight");
    }
}
