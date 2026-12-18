package dev.luminairis.slagcompat.compat.traits.general;

import dev.lopyluna.slag.SlagEmbers;
import dev.lopyluna.slag.content.traits.TraitType;
import dev.lopyluna.slag.content.traits.effects.AttributeEffect;
import dev.lopyluna.slag.content.traits.effects.ComponentsEffect;
import dev.luminairis.slagcompat.SlagCompat;
import dev.luminairis.slagcompat.compat.traits.CompatTrait;
import dev.luminairis.slagcompat.compat.traits.effects.BonusDamage;
import dev.luminairis.slagcompat.compat.traits.effects.BonusDamage.AttributeTarget;
import dev.luminairis.slagcompat.compat.traits.effects.OnHitAbility;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Unbreakable;
import java.util.List;

@SuppressWarnings("unused")
public class GeneralTraits extends CompatTrait {
    public static final TraitType SPEED = register(new TraitType.Builder(id("speed")).hidden()
            .effect(AttributeEffect.equipped(Attributes.MOVEMENT_SPEED, SlagEmbers.locMC("armor"))));
    public static final TraitType IGNITING = register(new TraitType.Builder(id("igniting")).color(0xF23800)
            .effect(new OnHitAbility("slagcompat:igniting", List.of("120"))));
    public static final TraitType FREEZING = register(new TraitType.Builder(id("freezing")).color(0x9CDEFF)
            .effect(new OnHitAbility("slagcompat:freezing", List.of("160"))));
    public static final TraitType ARMORSLAYER = register(new TraitType.Builder(id("armorslayer")).color(0xC9D6C5)
            .effect(BonusDamage.attributeDamageOnly(Attributes.ARMOR.getKey(), 0.4f, AttributeTarget.TARGET)));
    public static final TraitType UNBREAKABLE = register(new TraitType.Builder(id("unbreakable")).color(0x5555FF)
            .effect(new ComponentsEffect(DataComponentPatch.builder().set(DataComponents.UNBREAKABLE, new Unbreakable(false)).build())));

    public static void register() {
        OnHitAbility.registerOperation("slagcompat:igniting", GeneralTraits::igniteTarget);
        OnHitAbility.registerOperation("slagcompat:freezing", GeneralTraits::freezeTarget);
        SlagCompat.LOGGER.info("Registering general compat traits");
    }

    private static void igniteTarget(ItemStack stack, LivingEntity target, LivingEntity attacker, List<String> args) {
        int duration;
        try {
            duration = Integer.parseInt(args.getFirst());
        } catch (NumberFormatException e) {
            SlagCompat.LOGGER.error("Cannot run onHitAbility 'igniteTarget', incorrect args\n{}", String.valueOf(e));
            return;
        }
        target.igniteForTicks(duration);
    }

    private static void freezeTarget(ItemStack stack, LivingEntity target, LivingEntity attacker, List<String> args) {
        int duration;
        try {
            duration = Integer.parseInt(args.getFirst());
        } catch (NumberFormatException e) {
            SlagCompat.LOGGER.error("Cannot run onHitAbility 'freezeTarget', incorrect args\n{}", String.valueOf(e));
            return;
        }
        if (target.canFreeze()) {
            target.setTicksFrozen(target.getTicksRequiredToFreeze() + duration);
        }
    }
}
