package dev.oculifelis.managadgets.test;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.Level;
import vazkii.botania.api.mana.ManaItem;
import vazkii.botania.api.recipe.RunicAltarRecipe;
import vazkii.botania.common.crafting.recipe.StacksProcessingRecipeInput;

final class SnapshotChecks {
    static ManaItem mana(ItemStack stack) {
        return ManaItem.LOOKUP.find(stack);
    }

    static boolean matches(Recipe<?> recipe, ItemStack[] stacks, Level level) {
        return ((RunicAltarRecipe) recipe).matches(new StacksProcessingRecipeInput(stacks), level);
    }
}
