package dev.luminairis.slagcompat;

import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

public class SlagCompatConfig {
    public static final SlagCompatConfig CONFIG;
    public static final ModConfigSpec CONFIG_SPEC;

    public final ModConfigSpec.IntValue miningTiers;

    private SlagCompatConfig(ModConfigSpec.Builder builder) {
        miningTiers = builder.comment("Determines how many mining tiers should be checked. Mining tier breakable blocks are defined using the tag 'slagcompat:incorrect_for_tier_x_tool' where x is the mining tier. All tiers from 1 to x will be checked. Increasing this may cause lag when using modular tools.")
                .defineInRange("MiningTiers", 20, 6, 1000);
    }

    static {
        Pair<SlagCompatConfig, ModConfigSpec> pair = new ModConfigSpec.Builder().configure(SlagCompatConfig::new);
        CONFIG = pair.getLeft();
        CONFIG_SPEC = pair.getRight();
    }
}
