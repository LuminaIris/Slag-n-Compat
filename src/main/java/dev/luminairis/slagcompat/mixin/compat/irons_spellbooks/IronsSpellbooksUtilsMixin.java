package dev.luminairis.slagcompat.mixin.compat.irons_spellbooks;

import dev.lopyluna.slag.content.items.modular.ModularItem;
import io.redspace.ironsspellbooks.api.util.Utils;
import me.fallenbreath.conditionalmixin.api.annotation.Condition;
import me.fallenbreath.conditionalmixin.api.annotation.Restriction;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@SuppressWarnings("unused")
@Restriction(require = {@Condition("irons_spellbooks")})
@Mixin(Utils.class)
public abstract class IronsSpellbooksUtilsMixin {
    @Inject(method = "canImbue", at = @At("RETURN"), cancellable = true)
    private static void canImbue(ItemStack itemStack, CallbackInfoReturnable<Boolean> cir) {
        if (itemStack.getItem() instanceof ModularItem modular) {
            if (modular.getModularType(itemStack) != null) {
                cir.setReturnValue(true);
                return;
            }
            cir.setReturnValue(false);
            return;
        }
    }

    @Inject(method = "canBeUpgraded", at = @At("RETURN"), cancellable = true)
    private static void canBeUpgraded(ItemStack itemStack, CallbackInfoReturnable<Boolean> cir) {
        if (itemStack.getItem() instanceof ModularItem modular) {
            if (modular.getModularType(itemStack) != null) {
                cir.setReturnValue(true);
                return;
            }
            cir.setReturnValue(false);
            return;
        }
    }
}
