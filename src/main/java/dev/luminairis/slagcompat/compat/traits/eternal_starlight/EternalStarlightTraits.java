package dev.luminairis.slagcompat.compat.traits.eternal_starlight;

import cn.leolezury.eternalstarlight.common.entity.projectile.AethersentMeteor;
import cn.leolezury.eternalstarlight.common.entity.projectile.EnergySpark;
import cn.leolezury.eternalstarlight.common.registry.ESAttributes;
import cn.leolezury.eternalstarlight.common.registry.ESItems;
import cn.leolezury.eternalstarlight.common.registry.ESMobEffects;
import cn.leolezury.eternalstarlight.common.util.SpecialItemCooldown;
import dev.lopyluna.slag.SlagEmbers;
import dev.lopyluna.slag.content.traits.TraitType;
import dev.lopyluna.slag.content.traits.effects.AttributeEffect;
import dev.luminairis.slagcompat.SlagCompat;
import dev.luminairis.slagcompat.compat.traits.CompatTrait;
import dev.luminairis.slagcompat.compat.traits.effects.OnHitAbility;
import dev.luminairis.slagcompat.compat.traits.effects.OnHitEffect;
import dev.luminairis.slagcompat.compat.traits.effects.StackingDamage;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class EternalStarlightTraits extends CompatTrait {
    public static final TraitType FIRE_RESISTENCE = register(new TraitType.Builder("eternal_starlight/fire_resistence").modLoaded("eternal_starlight").hidden()
            .effect(AttributeEffect.equipped(ESAttributes.FIRE_RESISTANCE.asHolder(), SlagEmbers.locMC("armor"))));
    public static final TraitType COLD_RESISTENCE = register(new TraitType.Builder("eternal_starlight/cold_resistence").modLoaded("eternal_starlight").hidden()
            .effect(AttributeEffect.equipped(ESAttributes.COLD_RESISTANCE.asHolder(), SlagEmbers.locMC("armor"))));
    public static final TraitType METEOR_COUNTERATTACK_CHANCE = register(new TraitType.Builder("eternal_starlight/meteor_counterattack_chance").modLoaded("eternal_starlight").hidden()
            .effect(AttributeEffect.equipped(ESAttributes.METEOR_COUNTERATTACK_CHANCE.asHolder(), SlagEmbers.locMC("armor"))));
    public static final TraitType ENEMY_FOLLOW_RANGE = register(new TraitType.Builder("eternal_starlight/enemy_follow_range").modLoaded("eternal_starlight").hidden()
            .effect(AttributeEffect.equipped(ESAttributes.ENEMY_FOLLOW_RANGE_MULTIPLIER.asHolder(), SlagEmbers.locMC("armor"))));
    public static final TraitType PUNGENT = register(new TraitType.Builder("eternal_starlight/pungent").modLoaded("eternal_starlight").color(0x733B96)
            .effects(
                    new OnHitEffect(MobEffects.POISON, 80, 1, OnHitEffect.TARGET),
                    new OnHitEffect(MobEffects.CONFUSION, 120, 0, OnHitEffect.TARGET)
            ));
    public static final TraitType STARSEAR = register(new TraitType.Builder("eternal_starlight/starsear").modLoaded("eternal_starlight").color(0xFC0F61)
            .effect(new OnHitEffect(ESMobEffects.STARFIRE.asHolder(), 60, 0, OnHitEffect.TARGET)));
    public static final TraitType FLOWGLAZE_FRENZY = register(new TraitType.Builder("eternal_starlight/flowglaze_frenzy").modLoaded("eternal_starlight").color(0xFFFFFF)
            .effect(StackingDamage.damageMultiplierOnly(4, 120, 0.1f)));
    public static final TraitType METEOR_SHOWER = register(new TraitType.Builder("eternal_starlight/meteor_shower").modLoaded("eternal_starlight").color(0xB224FF)
            .effect(new OnHitAbility("slagcompat:eternal_starlight/meteor_shower")));
    public static final TraitType ENERGIZED = register(new TraitType.Builder("eternal_starlight/energized").modLoaded("eternal_starlight").color(0x86879C)
            .effect(new OnHitAbility("slagcompat:eternal_starlight/energized")));

    public static void register() {
        OnHitAbility.registerOperation("slagcompat:eternal_starlight/meteor_shower", EternalStarlightTraits::meteorShower);
        OnHitAbility.registerOperation("slagcompat:eternal_starlight/energized", EternalStarlightTraits::energySparks);
        SlagCompat.LOGGER.info("Registering traits for mod: eternal_starlight");
    }

    private static void meteorShower(ItemStack stack, LivingEntity target, LivingEntity attacker, List<String> args) {
        double range = 20;
        Vec3 eyePosition = attacker.getEyePosition();
        Vec3 viewVector = attacker.getViewVector(1.0F);
        Vec3 vec3 = eyePosition.add(viewVector.x * range, viewVector.y * range, viewVector.z * range);
        AABB aabb = attacker.getBoundingBox().expandTowards(viewVector.scale(range)).inflate(1.0D, 1.0D, 1.0D);
        EntityHitResult entityHitResult = ProjectileUtil.getEntityHitResult(attacker, eyePosition, vec3, aabb, (entity1) -> !entity1.isSpectator() && entity1 instanceof LivingEntity, range * range);
        if (entityHitResult != null && entityHitResult.getEntity() instanceof LivingEntity livingEntity && livingEntity.level() instanceof ServerLevel serverLevel) {
            Vec3 location = livingEntity.position();
            AethersentMeteor.createMeteorShower(serverLevel, attacker, livingEntity, location.x, location.y, location.z, 30, 60);
            return;
        }
        if (attacker.level() instanceof ServerLevel serverLevel) {
            Vec3 location = eyePosition.add(viewVector.x * 10, viewVector.y * 10, viewVector.z * 10);
            AethersentMeteor.createMeteorShower(serverLevel, attacker, null, location.x, location.y, location.z, 30, 60);
        }
    }

    private static void energySparks(ItemStack stack, LivingEntity target, LivingEntity attacker, List<String> args) {
        Level level = attacker.level();
        if (!level.isClientSide && !SpecialItemCooldown.isOnCooldown(attacker, stack.getItem())) {
            for (int i = 0; i < attacker.getRandom().nextInt(5, 8); i++) {
                EnergySpark spark = new EnergySpark(level, attacker);
                spark.setPos(target.position().add(0, target.getBbHeight() / 2, 0));
                spark.setTarget(target);
                Vec3 movement = new Vec3(attacker.getRandom().nextFloat() - 0.5, attacker.getRandom().nextFloat() - 0.5, attacker.getRandom().nextFloat() - 0.5);
                spark.shoot(movement.x, movement.y, movement.z, 0.1f, 0.2f);
                level.addFreshEntity(spark);
            }
            SpecialItemCooldown.setCooldown(attacker, stack.getItem(), 75);
        }
    }
}
