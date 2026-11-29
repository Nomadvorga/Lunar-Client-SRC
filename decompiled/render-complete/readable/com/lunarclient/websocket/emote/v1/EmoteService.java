/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.emote.v1;

import com.google.protobuf.BlockingRpcChannel;
import com.google.protobuf.BlockingService;
import com.google.protobuf.Descriptors;
import com.google.protobuf.Message;
import com.google.protobuf.RpcCallback;
import com.google.protobuf.RpcChannel;
import com.google.protobuf.RpcController;
import com.google.protobuf.RpcUtil;
import com.google.protobuf.Service;
import com.lunarclient.websocket.emote.v1.LoginRequest;
import com.lunarclient.websocket.emote.v1.LoginResponse;
import com.lunarclient.websocket.emote.v1.ServiceProto;
import com.lunarclient.websocket.emote.v1.StopEmoteRequest;
import com.lunarclient.websocket.emote.v1.StopEmoteResponse;
import com.lunarclient.websocket.emote.v1.UpdateEquippedEmotesRequest;
import com.lunarclient.websocket.emote.v1.UpdateEquippedEmotesResponse;
import com.lunarclient.websocket.emote.v1.UseEmoteRequest;
import com.lunarclient.websocket.emote.v1.UseEmoteResponse;

public abstract class EmoteService
implements Service {
    protected EmoteService() {
        super();
    }

    public static Service newReflectiveService(final Interface interface_) {
        return new EmoteService(){

            @Override
            public void login(RpcController rpcController, LoginRequest loginRequest, RpcCallback<LoginResponse> rpcCallback) {
                interface_.login(rpcController, loginRequest, rpcCallback);
            }

            @Override
            public void useEmote(RpcController rpcController, UseEmoteRequest useEmoteRequest, RpcCallback<UseEmoteResponse> rpcCallback) {
                interface_.useEmote(rpcController, useEmoteRequest, rpcCallback);
            }

            @Override
            public void stopEmote(RpcController rpcController, StopEmoteRequest stopEmoteRequest, RpcCallback<StopEmoteResponse> rpcCallback) {
                interface_.stopEmote(rpcController, stopEmoteRequest, rpcCallback);
            }

            @Override
            public void updateEquippedEmotes(RpcController rpcController, UpdateEquippedEmotesRequest updateEquippedEmotesRequest, RpcCallback<UpdateEquippedEmotesResponse> rpcCallback) {
                interface_.updateEquippedEmotes(rpcController, updateEquippedEmotesRequest, rpcCallback);
            }
        };
    }

    public static BlockingService newReflectiveBlockingService(final BlockingInterface blockingInterface) {
        return new BlockingService(){

            @Override
            public final Descriptors.ServiceDescriptor getDescriptorForType() {
                return EmoteService.getDescriptor();
            }

            @Override
            public final Message callBlockingMethod(Descriptors.MethodDescriptor methodDescriptor, RpcController rpcController, Message message) {
                if (methodDescriptor.getService() != EmoteService.getDescriptor()) {
                    throw new IllegalArgumentException("Service.callBlockingMethod() given method descriptor for wrong service type.");
                }
                switch (methodDescriptor.getIndex()) {
                    case 0: {
                        return blockingInterface.login(rpcController, (LoginRequest)message);
                    }
                    case 1: {
                        return blockingInterface.useEmote(rpcController, (UseEmoteRequest)message);
                    }
                    case 2: {
                        return blockingInterface.stopEmote(rpcController, (StopEmoteRequest)message);
                    }
                    case 3: {
                        return blockingInterface.updateEquippedEmotes(rpcController, (UpdateEquippedEmotesRequest)message);
                    }
                }
                throw new AssertionError((Object)"Can't get here.");
            }

            @Override
            public final Message getRequestPrototype(Descriptors.MethodDescriptor methodDescriptor) {
                if (methodDescriptor.getService() != EmoteService.getDescriptor()) {
                    throw new IllegalArgumentException("Service.getRequestPrototype() given method descriptor for wrong service type.");
                }
                switch (methodDescriptor.getIndex()) {
                    case 0: {
                        return LoginRequest.getDefaultInstance();
                    }
                    case 1: {
                        return UseEmoteRequest.getDefaultInstance();
                    }
                    case 2: {
                        return StopEmoteRequest.getDefaultInstance();
                    }
                    case 3: {
                        return UpdateEquippedEmotesRequest.getDefaultInstance();
                    }
                }
                throw new AssertionError((Object)"Can't get here.");
            }

            @Override
            public final Message getResponsePrototype(Descriptors.MethodDescriptor methodDescriptor) {
                if (methodDescriptor.getService() != EmoteService.getDescriptor()) {
                    throw new IllegalArgumentException("Service.getResponsePrototype() given method descriptor for wrong service type.");
                }
                switch (methodDescriptor.getIndex()) {
                    case 0: {
                        return LoginResponse.getDefaultInstance();
                    }
                    case 1: {
                        return UseEmoteResponse.getDefaultInstance();
                    }
                    case 2: {
                        return StopEmoteResponse.getDefaultInstance();
                    }
                    case 3: {
                        return UpdateEquippedEmotesResponse.getDefaultInstance();
                    }
                }
                throw new AssertionError((Object)"Can't get here.");
            }
        };
    }

    public abstract void login(RpcController var1, LoginRequest var2, RpcCallback<LoginResponse> var3);

    public abstract void useEmote(RpcController var1, UseEmoteRequest var2, RpcCallback<UseEmoteResponse> var3);

    public abstract void stopEmote(RpcController var1, StopEmoteRequest var2, RpcCallback<StopEmoteResponse> var3);

    public abstract void updateEquippedEmotes(RpcController var1, UpdateEquippedEmotesRequest var2, RpcCallback<UpdateEquippedEmotesResponse> var3);

    public static final Descriptors.ServiceDescriptor getDescriptor() {
        return ServiceProto.getDescriptor().getServices().get(0);
    }

    @Override
    public final Descriptors.ServiceDescriptor getDescriptorForType() {
        return EmoteService.getDescriptor();
    }

    @Override
    public final void callMethod(Descriptors.MethodDescriptor methodDescriptor, RpcController rpcController, Message message, RpcCallback<Message> rpcCallback) {
        if (methodDescriptor.getService() != EmoteService.getDescriptor()) {
            throw new IllegalArgumentException("Service.callMethod() given method descriptor for wrong service type.");
        }
        switch (methodDescriptor.getIndex()) {
            case 0: {
                this.login(rpcController, (LoginRequest)message, RpcUtil.specializeCallback(rpcCallback));
                return;
            }
            case 1: {
                this.useEmote(rpcController, (UseEmoteRequest)message, RpcUtil.specializeCallback(rpcCallback));
                return;
            }
            case 2: {
                this.stopEmote(rpcController, (StopEmoteRequest)message, RpcUtil.specializeCallback(rpcCallback));
                return;
            }
            case 3: {
                this.updateEquippedEmotes(rpcController, (UpdateEquippedEmotesRequest)message, RpcUtil.specializeCallback(rpcCallback));
                return;
            }
        }
        throw new AssertionError((Object)"Can't get here.");
    }

    @Override
    public final Message getRequestPrototype(Descriptors.MethodDescriptor methodDescriptor) {
        if (methodDescriptor.getService() != EmoteService.getDescriptor()) {
            throw new IllegalArgumentException("Service.getRequestPrototype() given method descriptor for wrong service type.");
        }
        switch (methodDescriptor.getIndex()) {
            case 0: {
                return LoginRequest.getDefaultInstance();
            }
            case 1: {
                return UseEmoteRequest.getDefaultInstance();
            }
            case 2: {
                return StopEmoteRequest.getDefaultInstance();
            }
            case 3: {
                return UpdateEquippedEmotesRequest.getDefaultInstance();
            }
        }
        throw new AssertionError((Object)"Can't get here.");
    }

    @Override
    public final Message getResponsePrototype(Descriptors.MethodDescriptor methodDescriptor) {
        if (methodDescriptor.getService() != EmoteService.getDescriptor()) {
            throw new IllegalArgumentException("Service.getResponsePrototype() given method descriptor for wrong service type.");
        }
        switch (methodDescriptor.getIndex()) {
            case 0: {
                return LoginResponse.getDefaultInstance();
            }
            case 1: {
                return UseEmoteResponse.getDefaultInstance();
            }
            case 2: {
                return StopEmoteResponse.getDefaultInstance();
            }
            case 3: {
                return UpdateEquippedEmotesResponse.getDefaultInstance();
            }
        }
        throw new AssertionError((Object)"Can't get here.");
    }

    public static Stub newStub(RpcChannel rpcChannel) {
        return new Stub(rpcChannel);
    }

    public static BlockingInterface newBlockingStub(BlockingRpcChannel blockingRpcChannel) {
        return new BlockingStub(blockingRpcChannel);
    }

    private static final class BlockingStub
    implements BlockingInterface {
        private final BlockingRpcChannel channel;

        private BlockingStub(BlockingRpcChannel blockingRpcChannel) {
            super();
            this.channel = blockingRpcChannel;
        }

        @Override
        public LoginResponse login(RpcController rpcController, LoginRequest loginRequest) {
            return (LoginResponse)this.channel.callBlockingMethod(EmoteService.getDescriptor().getMethods().get(0), rpcController, loginRequest, LoginResponse.getDefaultInstance());
        }

        @Override
        public UseEmoteResponse useEmote(RpcController rpcController, UseEmoteRequest useEmoteRequest) {
            return (UseEmoteResponse)this.channel.callBlockingMethod(EmoteService.getDescriptor().getMethods().get(1), rpcController, useEmoteRequest, UseEmoteResponse.getDefaultInstance());
        }

        @Override
        public StopEmoteResponse stopEmote(RpcController rpcController, StopEmoteRequest stopEmoteRequest) {
            return (StopEmoteResponse)this.channel.callBlockingMethod(EmoteService.getDescriptor().getMethods().get(2), rpcController, stopEmoteRequest, StopEmoteResponse.getDefaultInstance());
        }

        @Override
        public UpdateEquippedEmotesResponse updateEquippedEmotes(RpcController rpcController, UpdateEquippedEmotesRequest updateEquippedEmotesRequest) {
            return (UpdateEquippedEmotesResponse)this.channel.callBlockingMethod(EmoteService.getDescriptor().getMethods().get(3), rpcController, updateEquippedEmotesRequest, UpdateEquippedEmotesResponse.getDefaultInstance());
        }
    }

    public static interface BlockingInterface {
        public LoginResponse login(RpcController var1, LoginRequest var2);

        public UseEmoteResponse useEmote(RpcController var1, UseEmoteRequest var2);

        public StopEmoteResponse stopEmote(RpcController var1, StopEmoteRequest var2);

        public UpdateEquippedEmotesResponse updateEquippedEmotes(RpcController var1, UpdateEquippedEmotesRequest var2);
    }

    public static final class Stub
    extends EmoteService
    implements Interface {
        private final RpcChannel channel;

        private Stub(RpcChannel rpcChannel) {
            super();
            this.channel = rpcChannel;
        }

        public RpcChannel getChannel() {
            return this.channel;
        }

        @Override
        public void login(RpcController rpcController, LoginRequest loginRequest, RpcCallback<LoginResponse> rpcCallback) {
            this.channel.callMethod(Stub.getDescriptor().getMethods().get(0), rpcController, loginRequest, LoginResponse.getDefaultInstance(), RpcUtil.generalizeCallback(rpcCallback, LoginResponse.class, LoginResponse.getDefaultInstance()));
        }

        @Override
        public void useEmote(RpcController rpcController, UseEmoteRequest useEmoteRequest, RpcCallback<UseEmoteResponse> rpcCallback) {
            this.channel.callMethod(Stub.getDescriptor().getMethods().get(1), rpcController, useEmoteRequest, UseEmoteResponse.getDefaultInstance(), RpcUtil.generalizeCallback(rpcCallback, UseEmoteResponse.class, UseEmoteResponse.getDefaultInstance()));
        }

        @Override
        public void stopEmote(RpcController rpcController, StopEmoteRequest stopEmoteRequest, RpcCallback<StopEmoteResponse> rpcCallback) {
            this.channel.callMethod(Stub.getDescriptor().getMethods().get(2), rpcController, stopEmoteRequest, StopEmoteResponse.getDefaultInstance(), RpcUtil.generalizeCallback(rpcCallback, StopEmoteResponse.class, StopEmoteResponse.getDefaultInstance()));
        }

        @Override
        public void updateEquippedEmotes(RpcController rpcController, UpdateEquippedEmotesRequest updateEquippedEmotesRequest, RpcCallback<UpdateEquippedEmotesResponse> rpcCallback) {
            this.channel.callMethod(Stub.getDescriptor().getMethods().get(3), rpcController, updateEquippedEmotesRequest, UpdateEquippedEmotesResponse.getDefaultInstance(), RpcUtil.generalizeCallback(rpcCallback, UpdateEquippedEmotesResponse.class, UpdateEquippedEmotesResponse.getDefaultInstance()));
        }
    }

    public static interface Interface {
        public void login(RpcController var1, LoginRequest var2, RpcCallback<LoginResponse> var3);

        public void useEmote(RpcController var1, UseEmoteRequest var2, RpcCallback<UseEmoteResponse> var3);

        public void stopEmote(RpcController var1, StopEmoteRequest var2, RpcCallback<StopEmoteResponse> var3);

        public void updateEquippedEmotes(RpcController var1, UpdateEquippedEmotesRequest var2, RpcCallback<UpdateEquippedEmotesResponse> var3);
    }
}

