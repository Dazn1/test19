package com.example.runecooldown.mixin;

import com.example.runecooldown.AbilityTracker;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Notices when you type /binds, so the mod knows the binds screen was requested
 * (and can tell "binds are empty" apart from "binds not opened").
 * require = 0: if the method changes, the mod keeps working without this feature.
 */
@Mixin(ClientPlayerEntity.class)
public class ClientPlayerEntityMixin {
	@Inject(method = "sendChatMessage(Ljava/lang/String;)V", at = @At("HEAD"), require = 0)
	private void runecooldown$onSend(String message, CallbackInfo ci) {
		try {
			if (message != null) {
				String m = message.trim().toLowerCase();
				if (m.equals("/binds") || m.startsWith("/binds ")) {
					AbilityTracker.onBindsCommand();
				}
			}
		} catch (Throwable ignored) {
			// never break the chat
		}
	}
}
