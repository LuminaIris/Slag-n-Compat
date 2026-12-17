package dev.luminairis.slagcompat.datagen;

import dev.lopyluna.slag.SlagEmbers;
import dev.lopyluna.slag.content.blocks.melter.MelterBE;
import dev.lopyluna.slag.content.conditions.CastOnlyCondition;
import dev.lopyluna.slag.content.datagen.AlloyingRecipeBuilder;
import dev.lopyluna.slag.content.datagen.BasinCastingRecipeBuilder;
import dev.lopyluna.slag.content.datagen.MeltingRecipeBuilder;
import dev.lopyluna.slag.content.datagen.TableCastingRecipeBuilder;
import dev.lopyluna.slag.content.types.Incompatible;
import dev.lopyluna.slag.content.types.MaterialType;
import dev.lopyluna.slag.content.types.PartType;
import dev.lopyluna.slag.register.*;
import dev.luminairis.slagcompat.SlagCompat;
import dev.luminairis.slagcompat.compat.fluids.eternal_starlight.EternalStarlightFluids;
import dev.luminairis.slagcompat.compat.fluids.mekanism.MekanismFluids;
import dev.luminairis.slagcompat.compat.materials.AllCompatMaterials;
import dev.luminairis.slagcompat.compat.materials.CompatMaterial;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;
import net.neoforged.neoforge.common.conditions.ModLoadedCondition;
import org.jetbrains.annotations.NotNull;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import static dev.lopyluna.slag.content.datagen.AlloyingRecipeBuilder.fluid;

public class CompatRecipeDatagen extends RecipeProvider implements IConditionBuilder {

    public CompatRecipeDatagen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(@NotNull RecipeOutput recipeOutput) {
        for (MaterialType m : AllCompatMaterials.COMPAT_MATERIALS) {
            genRecipesForMaterial(m, recipeOutput);
        }

        // alloying recipes
        AlloyingRecipeBuilder.create(MekanismFluids.MOLTEN_REFINED_OBSIDIAN.getSource(), MelterBE.NUGGET_SIZE, fluid(AllFluids.MOLTEN_OBSIDIAN.getSource(), MelterBE.NUGGET_SIZE), fluid(AllFluids.MOLTEN_DIAMOND.getSource(), MelterBE.NUGGET_SIZE), fluid(AllFluids.MOLTEN_OSMIUM.getSource(), MelterBE.NUGGET_SIZE))
                .unlockedBy("has_obsidian", has(Items.OBSIDIAN))
                .unlockedBy("has_diamond", has(Items.DIAMOND))
                .unlockedBy("has_osmium", has(AllTags.itemC("ingots/osmium")))
                .save(recipeOutput.withConditions(new ModLoadedCondition("mekanism"), AllTags.present(AllTags.itemC("ingots/osmium"))), SlagEmbers.loc(SlagCompat.MODID, "alloying/refined_obsidian"));
        AlloyingRecipeBuilder.create(MekanismFluids.MOLTEN_REFINED_GLOWSTONE.getSource(), MelterBE.NUGGET_SIZE, fluid(AllFluids.MOLTEN_GLOWSTONE.getSource(), MelterBE.NUGGET_SIZE), fluid(AllFluids.MOLTEN_OSMIUM.getSource(), MelterBE.NUGGET_SIZE))
                .unlockedBy("has_glowstone", has(Items.GLOWSTONE_DUST))
                .unlockedBy("has_osmium", has(AllTags.itemC("ingots/osmium")))
                .save(recipeOutput.withConditions(new ModLoadedCondition("mekanism"), AllTags.present(AllTags.itemC("ingots/osmium"))), SlagEmbers.loc(SlagCompat.MODID, "alloying/refined_glowstone"));
        AlloyingRecipeBuilder.create(EternalStarlightFluids.MOLTEN_UNREALIUM.getSource(), MelterBE.INGOT_SIZE,
                fluid(EternalStarlightFluids.MOLTEN_DEEPSILVER.getSource(), MelterBE.NUGGET_SIZE), fluid(EternalStarlightFluids.MOLTEN_GOLEM_STEEL.getSource(), MelterBE.NUGGET_SIZE), fluid(EternalStarlightFluids.MOLTEN_MALARITE.getSource(), MelterBE.NUGGET_SIZE), fluid(EternalStarlightFluids.MOLTEN_SOUL_DEW.getSource(), MelterBE.NUGGET_SIZE))
                .unlockedBy("has_deepsilver_ingot", has(AllTags.itemC("ingots/deepsilver")))
                .unlockedBy("has_golem_steel_ingot", has(AllTags.itemC("ingots/golem_steel")))
                .unlockedBy("has_malarite_gem", has(AllTags.itemC("gems/malarite")))
                .save(recipeOutput.withConditions(new ModLoadedCondition("eternal_starlight")), SlagEmbers.loc(SlagCompat.MODID, "alloying/unrealium"));
        AlloyingRecipeBuilder.create(EternalStarlightFluids.MOLTEN_GOLEM_STEEL.getSource(), MelterBE.INGOT_SIZE,
                fluid(EternalStarlightFluids.MOLTEN_DEEPSILVER.getSource(), MelterBE.INGOT_SIZE * 3), fluid(EternalStarlightFluids.MOLTEN_GOLEM_STEEL.getSource(), MelterBE.NUGGET_SIZE * 2))
                .unlockedBy("has_golem_steel_ingot", has(AllTags.itemC("ingots/golem_steel")))
                .save(recipeOutput.withConditions(new ModLoadedCondition("eternal_starlight")), SlagEmbers.loc(SlagCompat.MODID, "alloying/golem_steel"));

        // recipes that use specific mod items
        if (ModList.get().isLoaded("eternal_starlight")) {
            var soulDew = BuiltInRegistries.ITEM.get(ResourceLocation.parse("eternal_starlight:soul_dew"));
            MeltingRecipeBuilder.create(EternalStarlightFluids.MOLTEN_SOUL_DEW.getSource(), MelterBE.INGOT_SIZE, soulDew)
                    .unlockedBy("has_soul_dew", has(soulDew))
                    .save(recipeOutput.withConditions(new ModLoadedCondition("eternal_starlight")), SlagEmbers.loc(SlagCompat.MODID, "melting/soul_dew"));
            TableCastingRecipeBuilder.create(soulDew, 1, EternalStarlightFluids.MOLTEN_SOUL_DEW.getSource(), MelterBE.INGOT_SIZE, AllTags.CAST_BALLS)
                    .unlockedBy("has_soul_dew", has(soulDew))
                    .save(recipeOutput.withConditions(new ModLoadedCondition("eternal_starlight")), SlagEmbers.loc(SlagCompat.MODID, "casting/table/soul_dew"));
        }
    }

    private void genRecipesForMaterial(MaterialType material, RecipeOutput recipeOutput) {
        String name = material.id.getPath();
        String form = AllCompatMaterials.MATERIAL_FORM.get(name);

        // only generate these recipes if material has a molten fluid
        if (material.moltenFluid != null && material.moltenFluid.get() != null) {
            Fluid molten = material.moltenFluid.get();

            // MELTING RECIPES
            if (form.equals(CompatMaterial.INGOTS) || form.equals(CompatMaterial.GEMS)) {
                generateMeltingRecipe(name + "_blocks", molten, MelterBE.BLOCK_SIZE, AllTags.itemC("storage_blocks/" + name), recipeOutput);
                generateMeltingRecipe(name + "_" + form, molten, MelterBE.INGOT_SIZE, AllTags.itemC(form + "/" + name), recipeOutput);
                generateMeltingRecipe(name + "_nuggets", molten, MelterBE.NUGGET_SIZE, AllTags.itemC("nuggets/" + name), recipeOutput);
                generateMeltingRecipe(name + "_plates", molten, MelterBE.INGOT_SIZE, AllTags.itemC("plates/" + name), recipeOutput);
                generateMeltingRecipe(name + "_rods", molten, MelterBE.INGOT_SIZE / 2, AllTags.itemC("rods/" + name), recipeOutput);
                generateMeltingRecipe(name + "_dusts", molten, MelterBE.INGOT_SIZE, AllTags.itemC("dusts/" + name), recipeOutput);
                generateMeltingRecipe(name + "_wires", molten, MelterBE.INGOT_SIZE / 4, AllTags.itemC("wires/" + name), recipeOutput);
                if (AllCompatMaterials.MATERIAL_HAS_RAW.get(name)) {
                    generateMeltingRecipe("raw_" + name + "_blocks", molten, MelterBE.BLOCK_SIZE + MelterBE.INGOT_SIZE * 3, AllTags.itemC("storage_blocks/raw_" + name), recipeOutput);
                    generateMeltingRecipe("raw_" + name + "_materials", molten, MelterBE.INGOT_SIZE + MelterBE.NUGGET_SIZE * 3, AllTags.itemC("raw_materials/" + name), recipeOutput);
                    generateMeltingRecipe(name + "_ores", molten, MelterBE.INGOT_SIZE + MelterBE.NUGGET_SIZE * 3, AllTags.itemC("ores/" + name), recipeOutput);
                    generateMeltingRecipe(name + "_clumps", molten, MelterBE.INGOT_SIZE + MelterBE.NUGGET_SIZE * 3, AllTags.itemC("clumps/" + name), recipeOutput);
                }
            } else if (form.equals(CompatMaterial.BLOCKS)) {
                var item = material.repairMaterials.get().getItems()[0].getItem();
                MeltingRecipeBuilder.create(molten, MelterBE.BLOCK_SIZE, item)
                        .unlockedBy("has_" + item, has(item))
                        .save(recipeOutput, SlagEmbers.loc(SlagCompat.MODID, "melting/" + item.toString().split(":")[1]));
            }
            else {
                var item = material.repairMaterials.get().getItems()[0].getItem();
                MeltingRecipeBuilder.create(molten, MelterBE.INGOT_SIZE, item)
                        .unlockedBy("has_" + item, has(item))
                        .save(recipeOutput, SlagEmbers.loc(SlagCompat.MODID, "melting/" + item.toString().split(":")[1]));
            }

            // CASTING RECIPES
            if (form.equals(CompatMaterial.INGOTS) || form.equals(CompatMaterial.GEMS)) {
                String key;
                TagKey<Item> cast;
                if (form.equals(CompatMaterial.INGOTS)) {
                    key = "ingot";
                    cast = AllTags.CAST_INGOTS;
                } else {
                    key = "gem";
                    cast = AllTags.CAST_GEMS;
                }
                generateTableCastingRecipe(key, name, molten, MelterBE.INGOT_SIZE, cast, recipeOutput);
                generateTableCastingRecipe("nugget", name, molten, MelterBE.NUGGET_SIZE, AllTags.CAST_NUGGETS, recipeOutput);
                generateTableCastingRecipe("dust", name, molten, MelterBE.INGOT_SIZE, AllTags.CAST_DUSTS, recipeOutput);
                generateTableCastingRecipe("rod", name, molten, MelterBE.INGOT_SIZE / 2, AllTags.CAST_RODS, recipeOutput);
                generateBasinCastingRecipe(name, molten, recipeOutput);
            }
            else if (form.equals(CompatMaterial.BLOCKS)) {
                var item = material.repairMaterials.get().getItems()[0].getItem();
                BasinCastingRecipeBuilder.create(item, 1, molten, MelterBE.BLOCK_SIZE)
                        .unlockedBy("has_" + item, has(item))
                        .save(recipeOutput, SlagEmbers.loc(SlagCompat.MODID, "casting/basin/" + item.toString().split(":")[1]));
                generateTableCastingRecipe("dust", name, molten, MelterBE.INGOT_SIZE, AllTags.CAST_DUSTS, recipeOutput);
            }
            else {
                var item = material.repairMaterials.get().getItems()[0].getItem();
                TableCastingRecipeBuilder.create(item, 1, molten, MelterBE.INGOT_SIZE, AllTags.CAST_DUSTS)
                        .unlockedBy("has_" + item, has(item))
                        .save(recipeOutput, SlagEmbers.loc(SlagCompat.MODID, "casting/table/" + item.toString().split(":")[1]));
            }
        }

        // DYNAMIC PART RECIPES
        generateDynamicPartRecipesForCompatMaterial(material, recipeOutput);
    }

    private void generateMeltingRecipe(String name, Fluid molten, int mb, TagKey<Item> tag, RecipeOutput recipeOutput) {
        MeltingRecipeBuilder.create(molten, mb, tag)
                .unlockedBy("has_meltable_" + name, has(tag))
                .save(recipeOutput.withConditions(AllTags.present(tag)), SlagEmbers.loc(SlagCompat.MODID, "melting/" + name));
    }


    private void generateTableCastingRecipe(String key, String type, Fluid molten, int mb, TagKey<Item> castType, RecipeOutput recipeOutput) {
        var result = AllTags.itemC(key + "s/" + type);
        TableCastingRecipeBuilder.create(result, 1, molten, mb, castType)
                .unlockedBy("has_" + key, has(result))
                .save(recipeOutput.withConditions(AllTags.present(result)), SlagEmbers.loc(SlagCompat.MODID, "casting/table/" + type + "_" + key));
    }

    private void generateBasinCastingRecipe(String type, Fluid molten, RecipeOutput recipeOutput) {
        var result = AllTags.itemC("storage_blocks/" + type);
        BasinCastingRecipeBuilder.create(result, 1, molten, MelterBE.BLOCK_SIZE)
                .unlockedBy("has_block", has(result))
                .save(recipeOutput.withConditions(AllTags.present(result)), SlagEmbers.loc(SlagCompat.MODID, "casting/basin/" + type + "_block"));
    }

    private void generateDynamicPartRecipesForCompatMaterial(MaterialType material, RecipeOutput recipeOutput) {
        var item = AllItems.DYNAMIC_PART.get();
        for (var part : AllDynamicTypes.getAllParts()) {
            var partID = part.id.getPath();
            var matID = material.id.getPath();
            if (!Incompatible.compatible(material, part)) continue;
            var output = withConditions(recipeOutput, material, part);
            var castable = castSize(material, part) > 0 && getCast(part) != null;
            var paperOutput = castable ? withConditions(recipeOutput, material, part, new CastOnlyCondition(miningTier(material))) : output;
            var stack = item.getDefaultInstance();
            item.setMaterialType(stack, material);
            item.setPartType(stack, part);

            // part crafting with paper
            if (material.moltenFluid.get() == null || !AllCompatMaterials.ONE_INGOT_COMPAT_MATERIALS.contains(material)) {
                buildPattern(ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, stack), part)
                        .define('M', material.repairMaterials.get())
                        .define('R', Items.PAPER)
                        .unlockedBy("has_paper", has(Items.PAPER))
                        .save(paperOutput, SlagEmbers.loc(SlagCompat.MODID, "crafting/parts/" + partID + "_" + matID));
            }

            // casting + melting
            var molten = material.moltenFluid.get();
            if (molten != null) {
                var cast = getCast(part);
                var size = castSize(material, part);

                if (size > 0) {
                    // part casting
                    if (cast != null) TableCastingRecipeBuilder.create(stack, molten, size, cast)
                            .unlockedBy("has_table", has(AllBlocks.TABLE.get()))
                            .save(output, SlagEmbers.loc(SlagCompat.MODID, "casting/table/" + partID + "_" + matID));
                    // part melting
                    MeltingRecipeBuilder.create(molten, size, stack)
                            .unlockedBy("has_melter", has(AllBlocks.MELTER.get()))
                            .save(output, SlagEmbers.loc(SlagCompat.MODID, "melting/" + partID + "_" + matID));
                }
            }
        }
    }

    // helper methods for dynamic part generation
    private RecipeOutput withConditions(RecipeOutput recipeOutput, MaterialType material, PartType part, ICondition... extra) {
        var conditions = new ArrayList<>(material.conditions);
        conditions.addAll(part.conditions);
        conditions.addAll(List.of(extra));
        return conditions.isEmpty() ? recipeOutput : recipeOutput.withConditions(conditions.toArray(ICondition[]::new));
    }

    private int castSize(MaterialType material, PartType part) {
        var fluid = material.moltenFluid.get();
        if (fluid == null) return 0;
        var size = AllCompatMaterials.BLOCK_COMPAT_MATERIALS.contains(material) ? MelterBE.BLOCK_SIZE : MelterBE.INGOT_SIZE;
        size *= getSize(part);
        if (size > 0 && AllCompatMaterials.ONE_INGOT_COMPAT_MATERIALS.contains(material)) size = MelterBE.INGOT_SIZE;
        return size;
    }

    private float miningTier(MaterialType material) {
        for (var trait : material.traits) if (trait.trait().equals(AllTraits.MINING_TIER.id)) return trait.value().orElse(0f);
        return 0;
    }

    private int getSize(PartType part) {
        return switch (part.id.getPath()) {
            // update if i ever add any of my own part types
            default -> AllItems.getSize(part);
        };
    }

    private TagKey<Item> getCast(PartType part) {
        return switch (part.id.getPath()) {
            // update if i ever add any of my own part types
            default -> AllItems.getCast(part);
        };
    }

    private ShapedRecipeBuilder buildPattern(ShapedRecipeBuilder value, PartType part) {
        return switch (part.id.getPath()) {
            // update if i ever add any of my own part types
            default -> AllItems.buildPattern(value, part);
        };
    }
}
