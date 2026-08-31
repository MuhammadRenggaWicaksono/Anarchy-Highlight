package com.anarchy_highlight.mixin;

import com.anarchy_highlight.client.FriendManager;
import com.anarchy_highlight.client.HighlightClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityMixin {

    @Inject(method = "isGlowing", at = @At("HEAD"), cancellable = true)
    private void applyHoldGlowing(CallbackInfoReturnable<Boolean> cir) {
        // Cek jika keybind ditekan DAN entitas adalah pemain lain
        if (HighlightClient.highlightKey != null && HighlightClient.highlightKey.isPressed()) {
            if ((Object) this instanceof PlayerEntity player && player != MinecraftClient.getInstance().player) {
                cir.setReturnValue(true);
            }
        }
    }

    @Inject(method = "getTeamColorValue", at = @At("HEAD"), cancellable = true)
    private void applyAllianceColor(CallbackInfoReturnable<Integer> cir) {
        if (HighlightClient.highlightKey != null && HighlightClient.highlightKey.isPressed()) {
            if ((Object) this instanceof PlayerEntity player && player != MinecraftClient.getInstance().player) {
                String name = player.getName().getString();
                // Hijau jika teman, Merah jika musuh
                cir.setReturnValue(FriendManager.isFriend(name) ? 0x00FF00 : 0xFF0000);
            }
        }
    }
}
