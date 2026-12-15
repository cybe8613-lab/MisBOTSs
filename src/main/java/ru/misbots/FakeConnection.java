package ru.misbots;

import io.netty.channel.ChannelFutureListener;
import io.netty.channel.embedded.EmbeddedChannel;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketFlow;

/** Соединение-пустышка для бота: пакеты никуда не уходят. */
public class FakeConnection extends Connection {
    public final EmbeddedChannel embedded;

    public FakeConnection() {
        super(PacketFlow.SERVERBOUND);
        this.embedded = new EmbeddedChannel(this);
    }

    public void send(Packet<?> packet) {}
    public void send(Packet<?> packet, ChannelFutureListener listener) {}
    public void send(Packet<?> packet, ChannelFutureListener listener, boolean flush) {}
    public boolean isConnected() { return true; }
    public void setReadOnly() {}
    public void handleDisconnection() {}
}
