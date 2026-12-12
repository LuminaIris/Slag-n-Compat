package dev.luminairis.slagcompat.compat.traits.eternal_starlight;

import dev.lopyluna.slag.content.traits.TraitType;
import dev.luminairis.slagcompat.SlagCompat;
import dev.luminairis.slagcompat.compat.traits.CompatTrait;
import dev.luminairis.slagcompat.compat.traits.effects.StackingDamage;

public class EternalStarlightTraits extends CompatTrait {

    public static final TraitType FLOWGLAZE_FRENZY = register(new TraitType.Builder("flowglaze_frenzy").modLoaded("eternal_starlight").color(0xFFFFFF)
            .effect(StackingDamage.damageMultiplierOnly(4, 120, 0.1f)));

    public static void register() {
        SlagCompat.LOGGER.info("Registering traits for mod: eternal_starlight");
    }
}
