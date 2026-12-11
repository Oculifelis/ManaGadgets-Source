package dev.oculifelis.managadgets;

import vazkii.botania.api.mana.ManaItem;

/** Loaded only when the upstream snapshot API is present. */
final class SnapshotMana {
    private SnapshotMana() {
    }

    static ManaSource create() {
        return new StandardMana(stack -> ManaItem.LOOKUP.find(stack));
    }
}
