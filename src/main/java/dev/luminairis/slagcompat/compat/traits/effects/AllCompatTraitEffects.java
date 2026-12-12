package dev.luminairis.slagcompat.compat.traits.effects;

import com.mojang.serialization.MapCodec;
import dev.lopyluna.slag.content.traits.TraitEffect;
import dev.luminairis.slagcompat.SlagCompat;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import java.util.function.Supplier;

import static dev.lopyluna.slag.register.AllTraitEffects.REGISTRY_KEY;

@SuppressWarnings("unused")
public class AllCompatTraitEffects {
    private static final DeferredRegister<MapCodec<? extends  TraitEffect>> EFFECTS = DeferredRegister.create(REGISTRY_KEY, SlagCompat.MODID);

    public static Holder<OnHitAbility> ON_HIT_ABILITY = register("on_hit_ability", () -> OnHitAbility.CODEC);
    public static Holder<OnHitEffect> ON_HIT_EFFECT = register("on_hit_effect", () -> OnHitEffect.CODEC);
    public static Holder<BonusDamage> BONUS_DAMAGE = register("bonus_damage", () -> BonusDamage.CODEC);
    public static Holder<StackingDamage> STACKING_DAMAGE = register("stacking_damage", () -> StackingDamage.CODEC);

    private static <T extends TraitEffect> Holder<T> register(String name, Supplier<MapCodec<T>> codec) {
        return new Holder<>(EFFECTS.register(name, codec));
    }

    public static void register(IEventBus bus) {
        EFFECTS.register(bus);
    }

    public record Holder<A extends TraitEffect>(DeferredHolder<MapCodec<? extends TraitEffect>, MapCodec<A>> holder) implements Supplier<MapCodec<A>> {
        @Override public MapCodec<A> get() { return holder.get(); }
    }
}
