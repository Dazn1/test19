package com.example.runecooldown.mixin;

import com.example.runecooldown.AbilityTracker;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.MessageType;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.util.Util;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Reads every message the server sends (chat, system and action bar) before any client mod can change it,
 * so we notice when you use an ability even if the message is not shown in the chat.
 * require = 0: if the method changes, the mod keeps working without this feature.
 */
@Mixin(ClientPlayNetworkHandler.class)
public class ClientPlayNetworkHandlerMixin {
	@Inject(method = "onGameMessage", at = @At("HEAD"), require = 0)
	private void runecooldown$onGameMessage(GameMessageS2CPacket packet, CallbackInfo ci) {
		try {
			// the handler first runs on the network thread, then again on the game thread: use only the second one
			if (!MinecraftClient.getInstance().isOnThread()) {
				return;
			}
			// Many plugins send their messages as chat type, but with the empty (nil) sender: those are the server's own
			// messages, not a player talking. Only a message with a real player as sender is player chat.
			boolean fromServer = packet.getType() != MessageType.CHAT || Util.NIL_UUID.equals(packet.getSender());
			AbilityTracker.onPacketMessage(packet.getMessage().getString(), fromServer);
		} catch (Throwable ignored) {
			// never break the chat
		}
	}

	/**
	 * Counts the hits you take (damage status of your own player) for the charge abilities such as Critical Charge.
	 * require = 0: if the method changes, the mod keeps working without this feature.
	 */
	@Inject(method = "onEntityStatus", at = @At("HEAD"), require = 0)
	private void runecooldown$onEntityStatus(EntityStatusS2CPacket packet, CallbackInfo ci) {
		try {
			MinecraftClient mc = MinecraftClient.getInstance();
			if (!mc.isOnThread() || mc.player == null || mc.world == null) {
				return;
			}
			int status = packet.getStatus();
			// 2 = hurt, 33 = thorns, 36 = drowning, 37 = burning, 44 = sweet berry bush
			if (status != 2 && status != 33 && status != 36 && status != 37 && status != 44) {
				return;
			}
			Entity entity = packet.getEntity(mc.world);
			if (entity == mc.player) {
				AbilityTracker.onPlayerHurt();
			}
		} catch (Throwable ignored) {
			// never break the network handling
		}
	}
}
