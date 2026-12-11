package dev.oculifelis.managadgets;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

interface ManaSource {
    int available(ItemStack gadget, Player player);

    boolean pay(ItemStack gadget, Player player, int mana);

    long capacity(Player player);
}
