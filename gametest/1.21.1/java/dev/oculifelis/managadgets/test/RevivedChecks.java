package dev.oculifelis.managadgets.test;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.Level;
import velrondevs.botania.api.mana.ManaItem;
import velrondevs.botania.api.recipe.RunicAltarRecipe;
import net.minecraft.world.SimpleContainer;
import velrondevs.botania.api.BotaniaCapabilities;
import velrondevs.botania.api.recipe.ContainerRecipeInput;

final class RevivedChecks {
    static ManaItem mana(ItemStack stack) {
        return stack.getCapability(BotaniaCapabilities.MANA_ITEM);
    }

    static boolean matches(Recipe<?> recipe, ItemStack[] stacks, Level level) {
        return ((RunicAltarRecipe) recipe).matches(new ContainerRecipeInput(new SimpleContainer(stacks)), level);
    }
}
