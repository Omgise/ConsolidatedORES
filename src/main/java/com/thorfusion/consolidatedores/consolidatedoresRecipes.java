package com.thorfusion.consolidatedores;

import cpw.mods.fml.common.Loader;
import java.util.List;
import mekanism.api.recipe.RecipeHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraftforge.oredict.OreDictionary;

public class consolidatedoresRecipes {
    public static void init() {
        boolean mekanism = Loader.isModLoaded("Mekanism");
        for (consolidatedoresTypes type : consolidatedoresTypes.values()) {
            int meta = type.ordinal();
            String metal = type.getOredictName();
            ItemStack nuggets = output("nugget" + metal, 3);
            ItemStack clumps = mekanism ? output("clump" + metal, 3) : null;
            ItemStack ingot = mekanism ? output("ingot" + metal, 1) : null;

            for (ItemStack input : new ItemStack[] {
                    new ItemStack(consolidatedoresItems.Raw, 1, meta),
                    new ItemStack(consolidatedoresBlocks.OreBlockPoor, 1, meta),
                    new ItemStack(consolidatedoresBlocks.OreBlockPoorDeepslate, 1, meta)}) {
                if (nuggets != null) {
                    FurnaceRecipes.smelting().func_151394_a(input.copy(), nuggets.copy(), 1.0F);
                }
                input.stackSize = 2;
                if (clumps != null) {
                    RecipeHelper.addPurificationChamberRecipe(input.copy(), clumps.copy());
                }
                if (ingot != null) {
                    RecipeHelper.addEnrichmentChamberRecipe(input.copy(), ingot.copy());
                }
            }
        }

        if (mekanism) {
            ItemStack dust = output("dustCinnabar", 2);
            if (dust != null) {
                for (ItemStack ore : OreDictionary.getOres("oreCinnabar")) {
                    ItemStack input = ore.copy();
                    input.stackSize = 1;
                    RecipeHelper.addEnrichmentChamberRecipe(input, dust.copy());
                }
            }
        }
    }

    // A pack may supply a clump for a metal without supplying its ingot or nugget.
    private static ItemStack output(String key, int count) {
        List<ItemStack> entries = OreDictionary.getOres(key);
        if (entries.isEmpty()) {
            return null;
        }
        ItemStack result = entries.get(0).copy();
        result.stackSize = count;
        return result;
    }
}
