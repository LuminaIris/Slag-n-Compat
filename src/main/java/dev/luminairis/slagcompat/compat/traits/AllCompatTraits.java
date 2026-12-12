package dev.luminairis.slagcompat.compat.traits;

import dev.lopyluna.slag.content.traits.TraitType;
import dev.luminairis.slagcompat.compat.traits.eternal_starlight.EternalStarlightTraits;
import dev.luminairis.slagcompat.compat.traits.general.GeneralTraits;
import dev.luminairis.slagcompat.compat.traits.iceandfire.IceAndFireTraits;
import dev.luminairis.slagcompat.compat.traits.irons_spellbooks.IronsSpellbooksTraits;
import net.neoforged.fml.ModList;
import java.util.ArrayList;
import java.util.List;

public class AllCompatTraits {
    public static final List<TraitType> COMPAT_TRAITS = new ArrayList<>();

    public static void register() {
        if (ModList.get().isLoaded("iceandfire")) {
            IceAndFireTraits.register();
        }
        if (ModList.get().isLoaded("irons_spellbooks")) {
            IronsSpellbooksTraits.register();
        }
        if (ModList.get().isLoaded("eternal_starlight")) {
            EternalStarlightTraits.register();
        }
        GeneralTraits.register();
    }
}
