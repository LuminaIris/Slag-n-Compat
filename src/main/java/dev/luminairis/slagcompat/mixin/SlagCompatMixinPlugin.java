package dev.luminairis.slagcompat.mixin;

import dev.luminairis.slagcompat.SlagCompat;
import me.fallenbreath.conditionalmixin.api.checker.RestrictionChecker;
import me.fallenbreath.conditionalmixin.api.checker.RestrictionCheckers;
import me.fallenbreath.conditionalmixin.api.mixin.RestrictiveMixinConfigPlugin;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import java.util.List;
import java.util.Set;

public class SlagCompatMixinPlugin extends RestrictiveMixinConfigPlugin {
    private final RestrictionChecker restrictionChecker = RestrictionCheckers.memorized();

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        return restrictionChecker.checkRestriction(mixinClassName);
    }

    @Override
    protected void onRestrictionCheckFailed(String mixinClassName, String reason) {
        SlagCompat.LOGGER.info("Slag n' Compat mixin " + mixinClassName + " did not load for reason: " + reason);
    }

    @Override public void onLoad(String mixinPackage) {}
    @Override public String getRefMapperConfig() { return null; }
    @Override public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {}
    @Override public List<String> getMixins() { return null; }
    @Override public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
    @Override public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
}
