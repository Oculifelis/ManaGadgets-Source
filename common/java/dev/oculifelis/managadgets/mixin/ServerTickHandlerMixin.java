package dev.oculifelis.managadgets.mixin;

import com.direwolf20.buildinggadgets2.common.events.ServerTickHandler;
import dev.oculifelis.managadgets.GadgetUser;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Building Gadgets queues a block after its void payment method returns, so reject an unsuccessful debit here. */
@Mixin(value = ServerTickHandler.class, remap = false)
public abstract class ServerTickHandlerMixin {
    @Inject(method = "addToMap", at = @At("HEAD"), cancellable = true, remap = false)
    private static void managadgets$requirePayment(CallbackInfo ci) {
        if (GadgetUser.rejectUnpaidWork()) ci.cancel();
    }
}
