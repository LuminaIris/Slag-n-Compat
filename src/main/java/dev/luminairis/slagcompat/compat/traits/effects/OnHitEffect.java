package dev.luminairis.slagcompat.compat.traits.effects;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.lopyluna.slag.content.traits.Trait;
import dev.lopyluna.slag.content.traits.TraitEffect;
import dev.lopyluna.slag.content.traits.Traits;
import dev.luminairis.slagcompat.SlagCompat;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import java.util.Optional;

@SuppressWarnings("unused")
public record OnHitEffect(Holder<MobEffect> effect, int duration, int amplifier, Optional<Boolean> isAmbient, Optional<Boolean> isVisible, Optional<Boolean> isIconVisible, String effectTarget) implements TraitEffect {
    public static MapCodec<OnHitEffect> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            MobEffect.CODEC.fieldOf("effect").forGetter(OnHitEffect::effect),
            Codec.INT.fieldOf("duration").forGetter(OnHitEffect::duration),
            Codec.INT.fieldOf("amplifier").forGetter(OnHitEffect::amplifier),
            Codec.BOOL.optionalFieldOf("is_ambient").forGetter(OnHitEffect::isAmbient),
            Codec.BOOL.optionalFieldOf("is_visible").forGetter(OnHitEffect::isVisible),
            Codec.BOOL.optionalFieldOf("is_icon_visible").forGetter(OnHitEffect::isIconVisible),
            Codec.STRING.fieldOf("effect_target").forGetter(OnHitEffect::effectTarget)
    ).apply(instance, OnHitEffect::new));

    public static final String SELF = "self";
    public static final String TARGET = "target";

    public OnHitEffect(Holder<MobEffect> effect, int duration, int amplifier, String effectTarget) {
        this(effect, duration, amplifier, Optional.empty(), Optional.empty(), Optional.empty(), effectTarget);
    }

    public OnHitEffect(Holder<MobEffect> effect, int duration, int amplifier, boolean isAmbient, boolean isVisible, boolean isIconVisible, String effectTarget) {
        this(effect, duration, amplifier, Optional.of(isAmbient), Optional.of(isVisible), Optional.of(isIconVisible), effectTarget);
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
        if (effectTarget.equals(SELF)) {
            attacker.addEffect(new MobEffectInstance(effect, duration, amplifier, isAmbient.orElse(false), isVisible.orElse(true), isIconVisible.orElse(true)));
        } else if (effectTarget.equals(TARGET)) {
            target.addEffect(new MobEffectInstance(effect, duration, amplifier, isAmbient.orElse(false), isVisible.orElse(true), isIconVisible.orElse(true)));
        } else {
            SlagCompat.LOGGER.warn("Invalid target set for OnHitEffect on trait {}", trait.id());
        }
    }
}
