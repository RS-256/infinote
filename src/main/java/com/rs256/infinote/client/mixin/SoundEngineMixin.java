package com.rs256.infinote.client.mixin;

import com.rs256.infinote.Infinote;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundEngine;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(SoundEngine.class)
public abstract class SoundEngineMixin {

    @Redirect(
            method = "play",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/sounds/SoundEngine;calculatePitch(Lnet/minecraft/client/resources/sounds/SoundInstance;)F"
            )
    )
    private float infinote_clamp(SoundEngine instance, SoundInstance soundInstance) {
        //? if <=26.3 {
        /*return Mth.clamp(soundInstance.getPitch(), 0.03125f, 32.0f);
        *///?} else {
        return Math.clamp(soundInstance.getPitch(), 0.03125f, 32.0f);
        //?}
    }
}