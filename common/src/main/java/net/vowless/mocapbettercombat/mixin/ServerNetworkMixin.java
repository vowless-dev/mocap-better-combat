package net.vowless.mocapbettercombat.mixin;

import net.bettercombat.network.ServerNetwork;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.vowless.mocapbettercombat.MocapBetterCombat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ServerNetwork.class, remap = false)
public class ServerNetworkMixin
{
	// receiver of the packet, it has the same name on both loaders
	@Inject(method = "lambda$initializeHandlers$3", at = @At("HEAD"))
	private static void atReceive(MinecraftServer server, ServerPlayer player, ServerGamePacketListenerImpl listener,
								  FriendlyByteBuf buffer, @Coerce Object sender, CallbackInfo ci)
	{
		MocapBetterCombat.onAttackAnimation(buffer, player);
	}
}
