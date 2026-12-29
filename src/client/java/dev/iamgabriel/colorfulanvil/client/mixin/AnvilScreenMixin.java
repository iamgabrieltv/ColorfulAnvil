package dev.iamgabriel.colorfulanvil.client.mixin;

import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.inventory.AnvilScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AnvilScreen.class)
public class AnvilScreenMixin {
    @Shadow private EditBox name;

    @Inject(method = "subInit", at = @At("TAIL"))
    private void colorfulanvil$removeCharLimit(CallbackInfo callbackInfo) {
        this.name.setMaxLength(256);
    }
}
