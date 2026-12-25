package net.vowless.mocapbettercombat.mixin;

import net.bettercombat.network.Packets;
import net.bettercombat.network.ServerNetwork;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.vowless.mocapbettercombat.MocapBetterCombat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ServerNetwork.class, remap = false)
public class ServerNetworkMixin
{
	@Inject(method = "handleAttackAnimation", at = @At("HEAD"))
	private static void atHandleAttackAnimation(Packets.AttackAnimation packet, MinecraftServer server, ServerPlayer player, CallbackInfo ci)
	{
		MocapBetterCombat.onAttackAnimation(packet, player);
	}
}
