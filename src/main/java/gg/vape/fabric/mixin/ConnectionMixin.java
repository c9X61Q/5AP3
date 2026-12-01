package gg.vape.fabric.mixin;

import gg.vape.event.impl.EventPacketReceive;
import gg.vape.event.impl.EventPacketSend;
import gg.vape.fabric.scenario.ScenarioCounters;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.Packet;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Connection.class)
public abstract class ConnectionMixin {
    @Unique
    private Packet<?> vapeinall$receivedPacket;
    @Unique
    private Packet<?> vapeinall$sentPacket;

    @Inject(method = "channelRead0", at = @At("HEAD"), cancellable = true)
    private void vapeinall$receivePacket(ChannelHandlerContext context, Packet<?> packet, CallbackInfo ci) {
        this.vapeinall$receivedPacket = null;
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        EventPacketReceive event = new EventPacketReceive(this, packet);
        event.fire();
        this.vapeinall$receivedPacket = (Packet<?>) event.getPacketInstance();
        ScenarioCounters.notePacketReceive();
        if (event.isCanceled()) {
            ci.cancel();
        }
    }

    @ModifyVariable(method = "channelRead0", at = @At(value = "INVOKE", target = "Lnet/minecraft/network/PacketListener;shouldHandleMessage(Lnet/minecraft/network/protocol/Packet;)Z"), argsOnly = true, index = 2)
    private Packet<?> vapeinall$replaceReceivedPacket(Packet<?> packet) {
        return this.vapeinall$receivedPacket == null ? packet : this.vapeinall$receivedPacket;
    }

    @Inject(method = "sendPacket", at = @At("HEAD"), cancellable = true)
    private void vapeinall$sendPacket(Packet<?> packet, ChannelFutureListener listener, boolean flush, CallbackInfo ci) {
        this.vapeinall$sentPacket = null;
        if (gg.vape.Vape.INSTANCE == null || gg.vape.Vape.INSTANCE.getMappings() == null) {
            return;
        }
        EventPacketSend event = new EventPacketSend(this, packet);
        event.fire();
        this.vapeinall$sentPacket = (Packet<?>) event.getPacketInstance();
        ScenarioCounters.notePacketSend();
        if (event.isCanceled()) {
            ci.cancel();
        }
    }

    @ModifyVariable(method = "sendPacket", at = @At(value = "FIELD", target = "Lnet/minecraft/network/Connection;sentPackets:I", opcode = Opcodes.GETFIELD), argsOnly = true, index = 1)
    private Packet<?> vapeinall$replaceSentPacket(Packet<?> packet) {
        return this.vapeinall$sentPacket == null ? packet : this.vapeinall$sentPacket;
    }
}
