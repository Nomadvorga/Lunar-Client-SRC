/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.bootstrap.Bootstrap
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.Channel
 *  io.netty.channel.ChannelFuture
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.channel.ChannelInitializer
 *  io.netty.channel.EventLoopGroup
 *  io.netty.channel.SimpleChannelInboundHandler
 *  io.netty.channel.nio.NioEventLoopGroup
 *  io.netty.channel.socket.DatagramPacket
 *  io.netty.channel.socket.nio.NioDatagramChannel
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;

import com.lunarclient.websocket.hostedworld.v1.AddressAndPort;
import io.netty.bootstrap.Bootstrap;
import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.DatagramPacket;
import io.netty.channel.socket.nio.NioDatagramChannel;
import java.net.InetSocketAddress;
import java.util.UUID;
import lombok.Generated;

public final class OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    private static final byte OCRRRIIIROROCCHRCCRIIIHHOIOHCC = 85;
    private static EventLoopGroup OCIHIRIHROCHHCCRCRIHICOOORIRHI = null;

    public OOOIOHCCCRHHIIRHHIORRIOIRORICO(UUID uUID, AddressAndPort addressAndPort, int n) {
        super();
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("SVC Bridge", (Object)("Connecting " + addressAndPort.getAddress() + ":" + addressAndPort.getPort() + " and localhost:" + n + " for player " + String.valueOf(uUID)), new Object[0]);
        InetSocketAddress inetSocketAddress = new InetSocketAddress(addressAndPort.getAddress(), addressAndPort.getPort());
        InetSocketAddress inetSocketAddress2 = new InetSocketAddress("localhost", n);
        final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(inetSocketAddress, inetSocketAddress2, uUID);
        if (OCIHIRIHROCHHCCRCRIHICOOORIRHI == null) {
            OCIHIRIHROCHHCCRCRIHICOOORIRHI = new NioEventLoopGroup(1);
        }
        Bootstrap bootstrap = new Bootstrap();
        ((Bootstrap)((Bootstrap)bootstrap.group(OCIHIRIHROCHHCCRCRIHICOOORIRHI)).channel(NioDatagramChannel.class)).handler((ChannelHandler)new ChannelInitializer<Channel>(){

            protected void initChannel(Channel channel) {
                channel.pipeline().addLast(new ChannelHandler[]{cIOOHHCHIIHOOIIRRIIHHRCOICOIOC});
            }
        });
        ChannelFuture channelFuture = bootstrap.bind(0);
        Channel channel = channelFuture.channel();
        channelFuture.addListener(future -> {
            ByteBuf byteBuf = channel.alloc().buffer(17);
            byteBuf.writeByte(85);
            byteBuf.writeLong(uUID.getMostSignificantBits());
            byteBuf.writeLong(uUID.getLeastSignificantBits());
            channel.writeAndFlush((Object)new DatagramPacket(byteBuf, inetSocketAddress));
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("SVC Bridge", (Object)"Sent initial handshake.", new Object[0]);
        });
    }

    static {
    }

    private static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends SimpleChannelInboundHandler<DatagramPacket> {
        private final InetSocketAddress HOHOIOHCIIIOICCRICCRCOCCIROCCH;
        private final InetSocketAddress CIHOOHHHCIHIOIRRIOICOHHCCHOOCH;
        private final UUID OOCIHRHORCIHIIRIOIIRHHOCOOOCHO;

        protected void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ChannelHandlerContext channelHandlerContext, DatagramPacket datagramPacket) {
            if (((InetSocketAddress)datagramPacket.sender()).equals(this.HOHOIOHCIIIOICCRICCRCOCCIROCCH)) {
                channelHandlerContext.channel().writeAndFlush((Object)new DatagramPacket(((ByteBuf)datagramPacket.content()).retain(), this.CIHOOHHHCIHIOIRRIOICOHHCCHOOCH));
            } else if (((InetSocketAddress)datagramPacket.sender()).equals(this.CIHOOHHHCIHIOIRRIOICOHHCCHOOCH)) {
                ByteBuf byteBuf = channelHandlerContext.alloc().buffer(17 + ((ByteBuf)datagramPacket.content()).readableBytes());
                byteBuf.writeByte(85);
                byteBuf.writeLong(this.OOCIHRHORCIHIIRIOIIRHHOCOOOCHO.getMostSignificantBits());
                byteBuf.writeLong(this.OOCIHRHORCIHIIRIOIIRHHOCOOOCHO.getLeastSignificantBits());
                byteBuf.writeBytes((ByteBuf)datagramPacket.content());
                channelHandlerContext.channel().writeAndFlush((Object)new DatagramPacket(byteBuf, this.HOHOIOHCIIIOICCRICCRCOCCIROCCH));
            }
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, UUID uUID) {
            super();
            this.HOHOIOHCIIIOICCRICCRCOCCIROCCH = inetSocketAddress;
            this.CIHOOHHHCIHIOIRRIOICOHHCCHOOCH = inetSocketAddress2;
            this.OOCIHRHORCIHIIRIOIIRHHOCOOOCHO = uUID;
        }

        protected /* synthetic */ void channelRead0(ChannelHandlerContext channelHandlerContext, Object object) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(channelHandlerContext, (DatagramPacket)object);
        }
    }
}

