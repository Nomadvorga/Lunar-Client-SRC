/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.bootstrap.Bootstrap
 *  io.netty.buffer.ByteBuf
 *  io.netty.buffer.Unpooled
 *  io.netty.channel.Channel
 *  io.netty.channel.ChannelFuture
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.ChannelHandler$Sharable
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.channel.ChannelInboundHandlerAdapter
 *  io.netty.channel.ChannelInitializer
 *  io.netty.channel.ChannelOption
 *  io.netty.channel.EventLoopGroup
 *  io.netty.channel.nio.NioEventLoopGroup
 *  io.netty.channel.socket.nio.NioSocketChannel
 */
package com.moonsworth.lunar.client.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;

import io.netty.bootstrap.Bootstrap;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioSocketChannel;
import java.nio.charset.StandardCharsets;

public final class HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    private final Channel RIHCCHCHIICCIIRCCCRHRHCHOHHHIR;
    private final Channel CORIRCRRIIRICIICOHHRRHCRHRICOH;

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(String string, String string2, int n, int n2) {
        super();
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Socket Bridge", (Object)("Connecting " + string2 + ":" + n + " and localhost:" + n2), new Object[0]);
        final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
        Bootstrap bootstrap = new Bootstrap();
        ((Bootstrap)((Bootstrap)((Bootstrap)((Bootstrap)bootstrap.group((EventLoopGroup)new NioEventLoopGroup(1))).channel(NioSocketChannel.class)).option(ChannelOption.TCP_NODELAY, (Object)true)).option(ChannelOption.SO_KEEPALIVE, (Object)true)).handler((ChannelHandler)new ChannelInitializer<Channel>(){

            protected void initChannel(Channel channel) {
                channel.pipeline().addLast(new ChannelHandler[]{cIOOHHCHIIHOOIIRRIIHHRCOICOIOC});
            }
        });
        ChannelFuture channelFuture = bootstrap.connect(string2, n);
        ChannelFuture channelFuture2 = bootstrap.connect("localhost", n2);
        this.RIHCCHCHIICCIIRCCCRHRHCHOHHHIR = channelFuture.channel();
        this.CORIRCRRIIRICIICOHHRRHCRHRICOH = channelFuture2.channel();
        channelFuture.addListener(future -> {
            ByteBuf byteBuf = Unpooled.buffer();
            byteBuf.writeInt(string.length());
            byteBuf.writeBytes(string.getBytes(StandardCharsets.UTF_8));
            this.RIHCCHCHIICCIIRCCCRHRHCHOHHHIR.writeAndFlush((Object)byteBuf);
        });
    }

    @ChannelHandler.Sharable
    private final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends ChannelInboundHandlerAdapter {
        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        public void channelRead(ChannelHandlerContext channelHandlerContext, Object object) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(channelHandlerContext).writeAndFlush(object);
        }

        public void channelInactive(ChannelHandlerContext channelHandlerContext) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(channelHandlerContext).close();
        }

        public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable throwable) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(channelHandlerContext).close();
        }

        private Channel CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ChannelHandlerContext channelHandlerContext) {
            return channelHandlerContext.channel() == HRIIORRRCCIIHRRIOHOHHIHROCIOHI.this.RIHCCHCHIICCIIRCCCRHRHCHOHHHIR ? HRIIORRRCCIIHRRIOHOHHIHROCIOHI.this.CORIRCRRIIRICIICOHHRRHCRHRICOH : HRIIORRRCCIIHRRIOHOHHIHROCIOHI.this.RIHCCHCHIICCIIRCCCRHRHCHOHHHIR;
        }
    }
}

