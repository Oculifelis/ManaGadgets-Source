package dev.oculifelis.managadgets;

import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.fml.ModList;
import java.nio.file.Files;

/** The few things that differ between Forge 1.20.1 and NeoForge 1.21.1. */
public final class Platform {
    // Both implementations register as botania. Detect the API in the loaded mod file.
    static final boolean REVIVED = Files.exists(ModList.get().getModFileById("botania").getFile()
            .findResource("velrondevs/botania/api/mana/ManaItemHandler.class"));
    static final ManaSource MANA = REVIVED ? new RevivedMana() : SnapshotMana.create();

    private Platform() {
    }

    public static Mode mode() {
        return ManaGadgetsConfig.mode();
    }

    public static double manaPerFe() {
        return ManaGadgetsConfig.manaPerFe();
    }

    public static boolean tryPayFe(ItemStack gadget, int cost) {
        var battery = gadget.getCapability(net.neoforged.neoforge.capabilities.Capabilities.EnergyStorage.ITEM);
        return battery != null && battery.extractEnergy(cost, true) == cost
                && battery.extractEnergy(cost, false) == cost;
    }

    public static boolean isClient() {
        return FMLEnvironment.dist.isClient();
    }
}
