package dev.iamgabriel.colorfulanvil.mixin;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.serialization.JsonOps;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.json.JSONComponentSerializer;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.StringUtil;
import net.minecraft.world.inventory.AnvilMenu;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AnvilMenu.class)
public class AnvilMenuMixin {
    @Unique
    private static final MiniMessage MINI_MESSAGE = MiniMessage.builder().strict(false).build();

    @ModifyReturnValue(method = "validateName", at = @At("RETURN"))
    private static @Nullable String colorfulanvil$removeCharLimit(String original, String name) {
        if (original != null) {
            return original;
        }
        String filteredName = StringUtil.filterText(name);
        return filteredName.length() <= 256 ? filteredName : null;
    }

    @WrapOperation(method = {"createResult", "setItemName"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/network/chat/Component;literal(Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;"))
    public MutableComponent colorfulanvil$parseMiniMessageName(String text, Operation<MutableComponent> original) {
        if (text == null || !text.contains("<")) {
            return original.call(text);
        }

        try {
            Component component = MINI_MESSAGE.deserialize(text);
            String minecraftJson = JSONComponentSerializer.json().serialize(component);
            JsonElement jsonElement = JsonParser.parseString(minecraftJson);
            net.minecraft.network.chat.Component mcComponent = ComponentSerialization.CODEC.parse(JsonOps.INSTANCE, jsonElement).result().orElse(null);
            return mcComponent != null ? mcComponent.copy() : original.call(text);
        } catch (Exception e) {
            return original.call(text);
        }
    }
}
