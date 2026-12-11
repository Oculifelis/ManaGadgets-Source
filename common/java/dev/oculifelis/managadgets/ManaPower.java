package dev.oculifelis.managadgets;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

/** Turns the player's carried mana into the FE numbers Building Gadgets works with. */
public final class ManaPower {
    private ManaPower() {
    }

    /** FE the gadget reports as stored, given what its own battery holds. */
    public static int stored(ItemStack gadget, Player player, int feStored) {
        Mode mode = Platform.mode();
        if (mode == Mode.FE_ONLY || player == null) return feStored;
        int fromMana = toFe(availableMana(gadget, player), Platform.manaPerFe());
        return mode == Mode.MANA_ONLY ? fromMana : Math.max(feStored, fromMana);
    }

    /** Commits one full payment from the preferred source, without combining balances. */
    public static boolean pay(ItemStack gadget, Player player, int feCost) {
        Mode mode = Platform.mode();
        if (mode == Mode.FE_ONLY || player == null) return false;
        int mana = toMana(feCost, Platform.manaPerFe());
        if (mana <= 0) return true;
        boolean paid = Platform.MANA.pay(gadget, player, mana);
        return paid || (mode == Mode.MANA_FIRST && Platform.tryPayFe(gadget, feCost));
    }

    public static int availableMana(ItemStack gadget, Player player) {
        return Platform.MANA.available(gadget, player);
    }

    /** Mana capacity of everything the player carries that gadgets can draw on. */
    public static long carriedCapacity(Player player) {
        return Platform.MANA.capacity(player);
    }

    static int toFe(long mana, double manaPerFe) {
        if (manaPerFe <= 0) return Integer.MAX_VALUE;
        double fe = Math.floor(mana / manaPerFe);
        return fe >= Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) fe;
    }

    static int toMana(int fe, double manaPerFe) {
        if (manaPerFe <= 0 || fe <= 0) return 0;
        double mana = Math.ceil(fe * manaPerFe - 1e-9);
        return mana >= Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) mana;
    }

}
