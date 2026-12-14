package de.pv7x.styles.mixin;

import de.pv7x.styles.Pv7xStylesClient;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public class MinecraftClientMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void pv7x$openMenu(CallbackInfo ci) {
        MinecraftClient client = (MinecraftClient) (Object) this;
        boolean down = Pv7xStylesClient.isMenuKeyDown(client);
        if (down && !Pv7xStylesClient.keyWasDown) {
            Pv7xStylesClient.toggleMenu(client);
        }
        Pv7xStylesClient.keyWasDown = down;
    }
}
