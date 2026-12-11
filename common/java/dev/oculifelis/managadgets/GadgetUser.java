package dev.oculifelis.managadgets;

import java.util.ArrayDeque;
import net.minecraft.world.entity.player.Player;

/**
 * The player whose gadget is working right now. Building Gadgets' energy helpers only get the gadget stack, so the
 * methods that do have the player (build, exchange, remove, cut, undo, the previews) push it here while they run.
 */
public final class GadgetUser {
    private static final class Use {
        final Player player;
        boolean paymentFailed;

        Use(Player player) { this.player = player; }
    }

    private static final ThreadLocal<ArrayDeque<Use>> STACK = ThreadLocal.withInitial(ArrayDeque::new);

    private GadgetUser() {
    }

    public static void push(Player player) {
        ArrayDeque<Use> stack = STACK.get();
        if (stack.size() > 16) stack.clear(); // something threw past a pop; start clean
        stack.push(new Use(player));
    }

    public static void pop() {
        ArrayDeque<Use> stack = STACK.get();
        if (!stack.isEmpty()) stack.pop();
    }

    public static Player current() {
        Use use = STACK.get().peek();
        return use == null ? null : use.player;
    }

    public static void recordPayment(boolean paid) {
        STACK.get().element().paymentFailed = !paid;
    }

    public static boolean rejectUnpaidWork() {
        Use use = STACK.get().peek();
        if (use == null || !use.paymentFailed) return false;
        use.paymentFailed = false;
        return true;
    }
}
