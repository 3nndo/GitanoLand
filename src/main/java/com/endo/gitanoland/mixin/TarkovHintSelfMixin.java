package com.endo.gitanoland.mixin;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * TarkovCraft Core 2.11.2 se cae con "Player and target cannot be the same entity" cuando la entidad bajo la mira es el propio
 * jugador (pasa con camaras en tercera persona como Shoulder Surfing). Si apunta a si mismo, no se calcula la pista.
 */
@Pseudo
@Mixin(targets = "tnt.tarkovcraft.core.client.hint.EntityInteractHint", remap = false)
public abstract class TarkovHintSelfMixin {
    @Inject(method = "tick", at = @At("HEAD"), cancellable = true, require = 0, remap = false)
    private void gitanoland$notSelf(Minecraft mc, CallbackInfo ci) {
        if (mc.player == null || mc.crosshairPickEntity == mc.player) ci.cancel();
    }
}
