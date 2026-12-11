package dev.oculifelis.managadgets;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import vazkii.botania.api.mana.ManaItem;
import vazkii.botania.api.mana.ManaItemHandler;
import java.util.function.Function;

final class StandardMana implements ManaSource {

    private final Function<ItemStack, ManaItem> lookup;

    StandardMana(Function<ItemStack, ManaItem> lookup) {
        this.lookup = lookup;
    }

    @Override
    public int available(ItemStack gadget, Player player) {
        return ManaItemHandler.instance().requestMana(gadget, player, Integer.MAX_VALUE, false);
    }

    @Override
    public boolean pay(ItemStack gadget, Player player, int mana) {
        return ManaItemHandler.instance().requestManaExact(gadget, player, mana, true);
    }

    @Override
    public long capacity(Player player) {
        var handler = ManaItemHandler.instance();
        long total = 0;
        for (ItemStack stack : handler.getManaItems(player)) total += capacity(stack);
        for (ItemStack stack : handler.getManaAccesories(player)) total += capacity(stack);
        return total;
    }

    private int capacity(ItemStack stack) {
        ManaItem item = lookup.apply(stack);
        return item == null ? 0 : Math.max(0, item.getMaxMana());
    }
}
