package com.houdert6.example;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import org.bukkit.NamespacedKey;
import org.bukkit.persistence.PersistentDataType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
public class ExampleMixin {
    // Called when a sign editor is opened
    @Inject(at = @At("HEAD"), method = "openTextEdit", cancellable = true, remap = false)
    public void onEditSign(SignBlockEntity signEntity, boolean isFrontText, CallbackInfo ci) {
        // Make the sign say hi
        signEntity.setText(signEntity.getFrontText().setMessage(1, Component.nullToEmpty("hi")), true);
        signEntity.setChanged();
        // Add something to the sign's PersistentDataContainer and send a message in chat to show off some Bukkit/Paper APIs
        signEntity.persistentDataContainer.set(new NamespacedKey("examplemixin", "hi"), PersistentDataType.STRING, "hi from a mixin :D");
        ((ServerPlayer)(Object)this).getBukkitEntity().sendMessage(net.kyori.adventure.text.Component.text("hi"));
        ci.cancel();
    }
}
