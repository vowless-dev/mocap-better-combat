package net.vowless.mocapbettercombat;

import io.netty.buffer.Unpooled;
import net.bettercombat.network.Packets;
import net.bettercombat.network.ServerNetwork;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.mt1006.mocap.api.v1.extension.MocapRecordingData;
import net.mt1006.mocap.api.v1.extension.actions.MocapAction;
import net.mt1006.mocap.api.v1.extension.actions.MocapActionContext;

/** Stores the whole animation packet, so it doesn't depend on what exactly Better Combat puts in it. */
public class AttackAnimationAction implements MocapAction
{
	private final byte[] data;

	public AttackAnimationAction(Packets.AttackAnimation packet)
	{
		FriendlyByteBuf buffer = new FriendlyByteBuf(Unpooled.buffer());
		packet.write(buffer);
		data = new byte[buffer.readableBytes()];
		buffer.readBytes(data);
	}

	public AttackAnimationAction(Reader reader)
	{
		data = new byte[reader.readPackedInt()];
		for (int i = 0; i < data.length; i++) { data[i] = reader.readByte(); }
	}

	@Override public void write(Writer writer, MocapRecordingData recordingData)
	{
		writer.addPackedInt(data.length);
		for (byte b : data) { writer.addByte(b); }
	}

	@Override public Result execute(MocapActionContext ctx)
	{
		if (!(ctx.getEntity() instanceof ServerPlayer actor)) { return Result.IGNORED; }

		// ID of the player is replaced with ID of the actor by Better Combat
		Packets.AttackAnimation packet = Packets.AttackAnimation.read(new FriendlyByteBuf(Unpooled.wrappedBuffer(data)));
		ServerNetwork.handleAttackAnimation(packet, ctx.getLevel().getServer(), actor);
		return Result.OK;
	}
}
