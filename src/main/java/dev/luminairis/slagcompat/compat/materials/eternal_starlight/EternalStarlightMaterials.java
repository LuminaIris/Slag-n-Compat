package dev.luminairis.slagcompat.compat.materials.eternal_starlight;

import cn.leolezury.eternalstarlight.common.registry.ESItems;
import dev.lopyluna.slag.content.types.MaterialType;
import dev.lopyluna.slag.register.AllTags;
import dev.lopyluna.slag.register.AllTraits;
import dev.luminairis.slagcompat.SlagCompat;
import dev.luminairis.slagcompat.compat.fluids.eternal_starlight.EternalStarlightFluids;
import dev.luminairis.slagcompat.compat.materials.AllCompatMaterials;
import dev.luminairis.slagcompat.compat.materials.CompatMaterial;
import dev.luminairis.slagcompat.compat.traits.eternal_starlight.EternalStarlightTraits;
import dev.luminairis.slagcompat.compat.traits.general.GeneralTraits;
import net.minecraft.world.item.crafting.Ingredient;

/**
 * Materials: Deepsilver, Glacite, Thermal Springstone, Malarite, Starlit Diamond
 *          Starfire, Flowglaze, Amaramber, Aethersent, Golem Steel, Unrealium
 */
@SuppressWarnings("unused")
public class EternalStarlightMaterials extends CompatMaterial {

    public static MaterialType DEEPSILVER = register(new MaterialType.Builder(id("deepsilver"), () -> Ingredient.of(AllTags.itemC("ingots/deepsilver"))).setSortOrder(sortOrder)
            .trait(AllTraits.ATTACK_DAMAGE, 5f)
            .trait(AllTraits.DURABILITY, 800f)
            .trait(AllTraits.MINING_TIER, 4)
            .trait(AllTraits.MINING_SPEED, 12f)
            .trait(AllTraits.ENCHANTABILITY, 10f)
            .trait(AllTraits.ARMOR, 6f)
            .trait(AllTraits.ARMOR_TOUGHNESS, 0.5f)
            .trait(AllTraits.KNOCKBACK_RESISTANCE, 0.2f)
            .trait(GeneralTraits.SPEED, 0.01f)
            .setTexture("base")
            .moltenFluid(EternalStarlightFluids.MOLTEN_DEEPSILVER::getSource)
            .modLoaded("eternal_starlight")
            .register(), INGOTS, false);

    public static MaterialType GLACITE = register(new MaterialType.Builder(id("glacite"), () -> Ingredient.of(AllTags.itemC("gems/glacite"))).setSortOrder(sortOrder)
            .trait(AllTraits.ATTACK_DAMAGE, 5.5f)
            .trait(AllTraits.DURABILITY, 500f)
            .trait(AllTraits.MINING_TIER, 4)
            .trait(AllTraits.MINING_SPEED, 7f)
            .trait(AllTraits.ENCHANTABILITY, 10f)
            .trait(AllTraits.ARMOR, 7f)
            .trait(AllTraits.ARMOR_TOUGHNESS, 0.5f)
            .trait(EternalStarlightTraits.COLD_RESISTENCE, 0.25f)
            .trait(GeneralTraits.FREEZING)
            .setTexture("shiny")
            .moltenFluid(EternalStarlightFluids.MOLTEN_GLACITE::getSource)
            .modLoaded("eternal_starlight")
            .register(), GEMS, false);

    public static MaterialType THERMAL_SPRINGSTONE = register(new MaterialType.Builder(id("thermal_springstone"), () -> Ingredient.of(AllTags.itemC("ingots/thermal_springstone"))).setSortOrder(sortOrder)
            .trait(AllTraits.ATTACK_DAMAGE, 5f)
            .trait(AllTraits.DURABILITY, 400f)
            .trait(AllTraits.MINING_TIER, 4)
            .trait(AllTraits.MINING_SPEED, 7f)
            .trait(AllTraits.ENCHANTABILITY, 10f)
            .trait(AllTraits.ARMOR, 7f)
            .trait(AllTraits.ARMOR_TOUGHNESS, 0.5f)
            .trait(EternalStarlightTraits.FIRE_RESISTENCE, 0.25f)
            .trait(EternalStarlightTraits.COLD_RESISTENCE, 0.1f)
            .trait(AllTraits.FIRE_RESISTANT)
            .trait(GeneralTraits.IGNITING)
            .setTexture("soft")
            .moltenFluid(EternalStarlightFluids.MOLTEN_THERMAL_SPRINGSTONE::getSource)
            .modLoaded("eternal_starlight")
            .register(), INGOTS, false);

    public static MaterialType MALARITE = register(new MaterialType.Builder(id("malarite"), () -> Ingredient.of(AllTags.itemC("gems/malarite"))).setSortOrder(sortOrder)
            .trait(AllTraits.ATTACK_DAMAGE, 5f)
            .trait(AllTraits.DURABILITY, 400f)
            .trait(AllTraits.MINING_TIER, 4)
            .trait(AllTraits.MINING_SPEED, 6f)
            .trait(AllTraits.ENCHANTABILITY, 10f)
            .trait(AllTraits.ARMOR, 6f)
            .trait(AllTraits.ARMOR_TOUGHNESS, 0.5f)
            .trait(EternalStarlightTraits.PUNGENT)
            .setTexture("soft")
            .moltenFluid(EternalStarlightFluids.MOLTEN_MALARITE::getSource)
            .modLoaded("eternal_starlight")
            .register(), GEMS, false);

    public static MaterialType STARLIT_DIAMOND = register(new MaterialType.Builder(id("starlit_diamond"), () -> Ingredient.of(AllTags.itemC("gems/starlit_diamond"))).setSortOrder(sortOrder)
            .trait(AllTraits.ATTACK_DAMAGE, 7f)
            .trait(AllTraits.DURABILITY, 2500f)
            .trait(AllTraits.MINING_TIER, 5)
            .trait(AllTraits.MINING_SPEED, 9f)
            .trait(AllTraits.ENCHANTABILITY, 4f)
            .trait(AllTraits.ARMOR, 8f)
            .trait(AllTraits.ARMOR_TOUGHNESS, 3f)
            .trait(AllTraits.KNOCKBACK_RESISTANCE, 0.1f)
            .setTexture("shiny")
            .moltenFluid(EternalStarlightFluids.MOLTEN_STARLIT_DIAMOND::getSource)
            .modLoaded("eternal_starlight")
            .register(), GEMS, false);

    public static MaterialType STARFIRE = register(new MaterialType.Builder(id("starfire"), () -> Ingredient.of(ESItems.STARFIRE.get())).setSortOrder(sortOrder)
            .trait(AllTraits.ATTACK_DAMAGE, 5.5f)
            .trait(AllTraits.DURABILITY, 1000f)
            .trait(AllTraits.MINING_TIER, 5)
            .trait(AllTraits.MINING_SPEED, 8.5f)
            .trait(AllTraits.ENCHANTABILITY, 15f)
            .trait(AllTraits.ARMOR, 7f)
            .trait(EternalStarlightTraits.STARSEAR)
            .setTexture("base")
            .moltenFluid(EternalStarlightFluids.MOLTEN_STARFIRE::getSource)
            .modLoaded("eternal_starlight")
            .register(), MISC, false);

    public static MaterialType FLOWGLAZE = register(new MaterialType.Builder(id("flowglaze"), () -> Ingredient.of(ESItems.FLOWGLAZE.get())).setSortOrder(sortOrder)
            .trait(AllTraits.ATTACK_DAMAGE, 5.5f)
            .trait(AllTraits.DURABILITY, 1000f)
            .trait(AllTraits.MINING_TIER, 5)
            .trait(AllTraits.MINING_SPEED, 8.5f)
            .trait(AllTraits.ENCHANTABILITY, 15f)
            .trait(AllTraits.ARMOR, 7f)
            .trait(EternalStarlightTraits.FRENZY)
            .setTexture("shiny")
            .moltenFluid(EternalStarlightFluids.MOLTEN_FLOWGLAZE::getSource)
            .modLoaded("eternal_starlight")
            .register(), BLOCKS, false);

    public static MaterialType AMARAMBER = register(new MaterialType.Builder(id("amaramber"), () -> Ingredient.of(AllTags.itemC("ingots/amaramber"))).setSortOrder(sortOrder)
            .trait(AllTraits.ATTACK_DAMAGE, 5f)
            .trait(AllTraits.DURABILITY, 250f)
            .trait(AllTraits.MINING_TIER, 4)
            .trait(AllTraits.MINING_SPEED, 6f)
            .trait(AllTraits.ENCHANTABILITY, 14f)
            .trait(AllTraits.ARMOR, 5.4f)
            .setTexture("metal")
            .moltenFluid(EternalStarlightFluids.MOLTEN_AMARAMBER::getSource)
            .modLoaded("eternal_starlight")
            .register(), INGOTS, true);

    public static MaterialType AETHERSENT = register(new MaterialType.Builder(id("aethersent"), () -> Ingredient.of(AllTags.itemC("ingots/aethersent"))).setSortOrder(sortOrder)
            .trait(AllTraits.ATTACK_DAMAGE, 4f)
            .trait(AllTraits.DURABILITY, 1750f)
            .trait(AllTraits.MINING_TIER, 5)
            .trait(AllTraits.MINING_SPEED, 12f)
            .trait(AllTraits.ENCHANTABILITY, 35f)
            .trait(AllTraits.ARMOR, 7.5f)
            .trait(EternalStarlightTraits.METEOR_COUNTERATTACK_CHANCE, 0.25f)
            .trait(EternalStarlightTraits.METEOR_SHOWER)
            .setTexture("shiny")
            .moltenFluid(EternalStarlightFluids.MOLTEN_AETHERSENT::getSource)
            .modLoaded("eternal_starlight")
            .register(), INGOTS, true);

    public static MaterialType GOLEM_STEEL = register(new MaterialType.Builder(id("golem_steel"), () -> Ingredient.of(AllTags.itemC("ingots/golem_steel"))).setSortOrder(sortOrder)
            .trait(AllTraits.ATTACK_DAMAGE, 6f)
            .trait(AllTraits.DURABILITY, 1000f)
            .trait(AllTraits.MINING_TIER, 5)
            .trait(AllTraits.MINING_SPEED, 7.5f)
            .trait(AllTraits.ENCHANTABILITY, 22f)
            .trait(AllTraits.ARMOR, 7f)
            .trait(AllTraits.ARMOR_TOUGHNESS, 5f)
            .trait(AllTraits.KNOCKBACK_RESISTANCE, 0.1f)
            .trait(EternalStarlightTraits.ENERGIZED)
            .setTexture("metal")
            .moltenFluid(EternalStarlightFluids.MOLTEN_GOLEM_STEEL::getSource)
            .modLoaded("eternal_starlight")
            .register(), INGOTS, true);

    public static MaterialType UNREALIUM = register(new MaterialType.Builder(id("unrealium"), () -> Ingredient.of(AllTags.itemC("ingots/unrealium"))).setSortOrder(sortOrder)
            .trait(AllTraits.ATTACK_DAMAGE, 7f)
            .trait(AllTraits.DURABILITY, 1200f)
            .trait(AllTraits.MINING_TIER, 5)
            .trait(AllTraits.MINING_SPEED, 15f)
            .trait(AllTraits.ENCHANTABILITY, 22f)
            .trait(AllTraits.ARMOR, 8f)
            .trait(AllTraits.ARMOR_TOUGHNESS, 0.5f)
            .trait(AllTraits.KNOCKBACK_RESISTANCE, -0.05f)
            .trait(GeneralTraits.SPEED, 0.05f)
            .trait(EternalStarlightTraits.ENEMY_FOLLOW_RANGE, -0.15f)
            .setTexture("soft")
            .moltenFluid(EternalStarlightFluids.MOLTEN_UNREALIUM::getSource)
            .modLoaded("eternal_starlight")
            .register(), INGOTS, true);

    public static void register() {
        AllCompatMaterials.BLOCK_COMPAT_MATERIALS.add(FLOWGLAZE);
        SlagCompat.LOGGER.info("Registering materials for mod: eternal_starlight");
    }
}
