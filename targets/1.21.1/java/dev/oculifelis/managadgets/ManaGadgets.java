package dev.oculifelis.managadgets;

import com.direwolf20.buildinggadgets2.common.items.BaseGadget;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

@Mod(ManaGadgets.ID)
public final class ManaGadgets {
    public static final String ID = "managadgets";

    public ManaGadgets(IEventBus modBus, ModContainer container) {
        container.registerConfig(ModConfig.Type.COMMON, ManaGadgetsConfig.SPEC);
        if (Platform.REVIVED) {
            modBus.addListener(AddPackFindersEvent.class, event -> event.addPackFinders(
                    ResourceLocation.fromNamespaceAndPath(ID, "revived_recipes"), PackType.SERVER_DATA,
                    Component.literal("Mana Gadgets recipes for Botania Revived"), PackSource.BUILT_IN,
                    true, Pack.Position.TOP));
        }
        if (FMLEnvironment.dist.isClient()) {
            NeoForge.EVENT_BUS.addListener(ItemTooltipEvent.class, ManaGadgets::onTooltip);
        }
    }

    private static void onTooltip(ItemTooltipEvent event) {
        if (event.getItemStack().getItem() instanceof BaseGadget) {
            ManaDisplay.tooltip(event.getItemStack(), event.getEntity(), event.getToolTip());
        }
    }
}
