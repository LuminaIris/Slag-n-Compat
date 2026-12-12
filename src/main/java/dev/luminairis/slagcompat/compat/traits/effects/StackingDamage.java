package dev.luminairis.slagcompat.compat.traits.effects;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.lopyluna.slag.content.traits.Trait;
import dev.lopyluna.slag.content.traits.TraitEffect;
import dev.lopyluna.slag.content.traits.Traits;
import dev.luminairis.slagcompat.SlagCompat;
import dev.luminairis.slagcompat.compat.mobeffect.AllCompatMobEffects;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import java.util.List;
import java.util.Optional;

@SuppressWarnings("unused")
public record StackingDamage(int maxStacks, int stackDuration, Optional<Float> damagePerStack, Optional<Float> damageMultiplierPerStack, Optional<List<TagKey<EntityType<?>>>> targetTypes) implements TraitEffect, IDamageEffect {
    public static final MapCodec<StackingDamage> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Codec.INT.fieldOf("max_stacks").forGetter(StackingDamage::maxStacks),
            Codec.INT.fieldOf("stack_duration").forGetter(StackingDamage::stackDuration),
            Codec.FLOAT.optionalFieldOf("damage_per_stack").forGetter(StackingDamage::damagePerStack),
            Codec.FLOAT.optionalFieldOf("damage_multiplier_per_stack").forGetter(StackingDamage::damageMultiplierPerStack),
            TagKey.codec(Registries.ENTITY_TYPE).listOf().optionalFieldOf("target_types").forGetter(StackingDamage::targetTypes)
    ).apply(instance, StackingDamage::new));

    public static StackingDamage damageOnly(int maxStacks, int stackDuration, float damagePerStack) {
        return new StackingDamage(maxStacks, stackDuration, Optional.of(damagePerStack), Optional.empty(), Optional.empty());
    }
    public static StackingDamage damageOnly(int maxStacks, int stackDuration, float damagePerStack, List<TagKey<EntityType<?>>> targetTypes) {
        return new StackingDamage(maxStacks, stackDuration, Optional.of(damagePerStack), Optional.empty(), Optional.of(targetTypes));
    }
    public static StackingDamage damageMultiplierOnly(int maxStacks, int stackDuration, float damageMultiplierPerStack) {
        return new StackingDamage(maxStacks, stackDuration, Optional.empty(), Optional.of(damageMultiplierPerStack), Optional.empty());
    }
    public static StackingDamage damageMultiplierOnly(int maxStacks, int stackDuration, float damageMultiplierPerStack, List<TagKey<EntityType<?>>> targetTypes) {
        return new StackingDamage(maxStacks, stackDuration, Optional.empty(), Optional.of(damageMultiplierPerStack), Optional.of(targetTypes));
    }
    public static StackingDamage damageAndMultiplier(int maxStacks, int stackDuration, float damagePerStack, float damageMultiplierPerStack) {
        return new StackingDamage(maxStacks, stackDuration, Optional.of(damagePerStack), Optional.of(damageMultiplierPerStack), Optional.empty());
    }
    public static StackingDamage damageAndMultiplier(int maxStacks, int stackDuration, float damagePerStack, float damageMultiplierPerStack, List<TagKey<EntityType<?>>> targetTypes) {
        return new StackingDamage(maxStacks, stackDuration, Optional.of(damagePerStack), Optional.of(damageMultiplierPerStack), Optional.of(targetTypes));
    }

    @Override
    public MapCodec<? extends TraitEffect> codec() {
        return CODEC;
    }

    @Override
    public void collect(Trait trait, Traits.Builder builder) {
        builder.hurtEnemy(trait, this);
    }

    @Override
    public void onHurtEnemy(Trait trait, ItemStack stack, LivingEntity target, LivingEntity attacker) {
        int stacks = -1;
        if (target.hasEffect(AllCompatMobEffects.DAMAGE_STACK)) {
            var effect = target.getEffect(AllCompatMobEffects.DAMAGE_STACK);
            if (effect != null) {
                stacks = effect.getAmplifier();
            }
        }
        SlagCompat.LOGGER.info("stacks: " + stacks);
        if (stacks >= maxStacks - 1) {
            target.addEffect(new MobEffectInstance(AllCompatMobEffects.DAMAGE_STACK, stackDuration, stacks, false, true, false));
        } else {
            target.addEffect(new MobEffectInstance(AllCompatMobEffects.DAMAGE_STACK, stackDuration, stacks + 1, false, true, false));
        }
    }

    @Override
    public float calculateBonusDamage(Trait trait, ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (attacker instanceof Player player && player.getAttackStrengthScale(0) != 1.0F) return 0f;
        if (target.hasEffect(AllCompatMobEffects.DAMAGE_STACK)) {
            var effect = target.getEffect(AllCompatMobEffects.DAMAGE_STACK);
            if (effect != null) {
                if (targetTypes.isPresent()) {
                    for (TagKey<EntityType<?>> tag : targetTypes.get()) {
                        if (target.getType().is(tag)) {
                            return damagePerStack.orElse(0f) * effect.getAmplifier();
                        }
                    }
                } else {
                    return damagePerStack.orElse(0f) * effect.getAmplifier();
                }
            }
        }
        return 0f;
    }

    @Override
    public float calculateDamageMultiplier(Trait trait, ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (attacker instanceof Player player && player.getAttackStrengthScale(0) != 1.0F) return 1f;
        if (target.hasEffect(AllCompatMobEffects.DAMAGE_STACK)) {
            var effect = target.getEffect(AllCompatMobEffects.DAMAGE_STACK);
            if (effect != null) {
                if (targetTypes.isPresent()) {
                    for (TagKey<EntityType<?>> tag : targetTypes.get()) {
                        if (target.getType().is(tag)) {
                            return 1f + (damageMultiplierPerStack.orElse(0f) * effect.getAmplifier());
                        }
                    }
                } else {
                    return 1f + (damageMultiplierPerStack.orElse(0f) * effect.getAmplifier());
                }
            }
        }
        return 1f;
    }
}
