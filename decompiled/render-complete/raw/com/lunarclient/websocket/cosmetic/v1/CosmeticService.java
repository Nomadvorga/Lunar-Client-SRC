/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v1;

import com.google.protobuf.BlockingRpcChannel;
import com.google.protobuf.BlockingService;
import com.google.protobuf.Descriptors;
import com.google.protobuf.Message;
import com.google.protobuf.RpcCallback;
import com.google.protobuf.RpcChannel;
import com.google.protobuf.RpcController;
import com.google.protobuf.RpcUtil;
import com.google.protobuf.Service;
import com.lunarclient.websocket.cosmetic.v1.LoadTabLogosRequest;
import com.lunarclient.websocket.cosmetic.v1.LoadTabLogosResponse;
import com.lunarclient.websocket.cosmetic.v1.LoginRequest;
import com.lunarclient.websocket.cosmetic.v1.LoginResponse;
import com.lunarclient.websocket.cosmetic.v1.ServiceProto;
import com.lunarclient.websocket.cosmetic.v1.SetCosmeticOwnershipVisibilityRequest;
import com.lunarclient.websocket.cosmetic.v1.SetCosmeticOwnershipVisibilityResponse;
import com.lunarclient.websocket.cosmetic.v1.UpdateCosmeticSettingsRequest;
import com.lunarclient.websocket.cosmetic.v1.UpdateCosmeticSettingsResponse;

public abstract class CosmeticService
implements Service {
    protected CosmeticService() {
        super();
    }

    public static Service newReflectiveService(final Interface interface_) {
        return new CosmeticService(){

            @Override
            public void login(RpcController rpcController, LoginRequest loginRequest, RpcCallback<LoginResponse> rpcCallback) {
                interface_.login(rpcController, loginRequest, rpcCallback);
            }

            @Override
            public void updateCosmeticSettings(RpcController rpcController, UpdateCosmeticSettingsRequest updateCosmeticSettingsRequest, RpcCallback<UpdateCosmeticSettingsResponse> rpcCallback) {
                interface_.updateCosmeticSettings(rpcController, updateCosmeticSettingsRequest, rpcCallback);
            }

            @Override
            public void loadTabLogos(RpcController rpcController, LoadTabLogosRequest loadTabLogosRequest, RpcCallback<LoadTabLogosResponse> rpcCallback) {
                interface_.loadTabLogos(rpcController, loadTabLogosRequest, rpcCallback);
            }

            @Override
            public void setCosmeticOwnershipVisibility(RpcController rpcController, SetCosmeticOwnershipVisibilityRequest setCosmeticOwnershipVisibilityRequest, RpcCallback<SetCosmeticOwnershipVisibilityResponse> rpcCallback) {
                interface_.setCosmeticOwnershipVisibility(rpcController, setCosmeticOwnershipVisibilityRequest, rpcCallback);
            }
        };
    }

    public static BlockingService newReflectiveBlockingService(final BlockingInterface blockingInterface) {
        return new BlockingService(){

            @Override
            public final Descriptors.ServiceDescriptor getDescriptorForType() {
                return CosmeticService.getDescriptor();
            }

            @Override
            public final Message callBlockingMethod(Descriptors.MethodDescriptor methodDescriptor, RpcController rpcController, Message message) {
                if (methodDescriptor.getService() != CosmeticService.getDescriptor()) {
                    throw new IllegalArgumentException("Service.callBlockingMethod() given method descriptor for wrong service type.");
                }
                switch (methodDescriptor.getIndex()) {
                    case 0: {
                        return blockingInterface.login(rpcController, (LoginRequest)message);
                    }
                    case 1: {
                        return blockingInterface.updateCosmeticSettings(rpcController, (UpdateCosmeticSettingsRequest)message);
                    }
                    case 2: {
                        return blockingInterface.loadTabLogos(rpcController, (LoadTabLogosRequest)message);
                    }
                    case 3: {
                        return blockingInterface.setCosmeticOwnershipVisibility(rpcController, (SetCosmeticOwnershipVisibilityRequest)message);
                    }
                }
                throw new AssertionError((Object)"Can't get here.");
            }

            @Override
            public final Message getRequestPrototype(Descriptors.MethodDescriptor methodDescriptor) {
                if (methodDescriptor.getService() != CosmeticService.getDescriptor()) {
                    throw new IllegalArgumentException("Service.getRequestPrototype() given method descriptor for wrong service type.");
                }
                switch (methodDescriptor.getIndex()) {
                    case 0: {
                        return LoginRequest.getDefaultInstance();
                    }
                    case 1: {
                        return UpdateCosmeticSettingsRequest.getDefaultInstance();
                    }
                    case 2: {
                        return LoadTabLogosRequest.getDefaultInstance();
                    }
                    case 3: {
                        return SetCosmeticOwnershipVisibilityRequest.getDefaultInstance();
                    }
                }
                throw new AssertionError((Object)"Can't get here.");
            }

            @Override
            public final Message getResponsePrototype(Descriptors.MethodDescriptor methodDescriptor) {
                if (methodDescriptor.getService() != CosmeticService.getDescriptor()) {
                    throw new IllegalArgumentException("Service.getResponsePrototype() given method descriptor for wrong service type.");
                }
                switch (methodDescriptor.getIndex()) {
                    case 0: {
                        return LoginResponse.getDefaultInstance();
                    }
                    case 1: {
                        return UpdateCosmeticSettingsResponse.getDefaultInstance();
                    }
                    case 2: {
                        return LoadTabLogosResponse.getDefaultInstance();
                    }
                    case 3: {
                        return SetCosmeticOwnershipVisibilityResponse.getDefaultInstance();
                    }
                }
                throw new AssertionError((Object)"Can't get here.");
            }
        };
    }

    public abstract void login(RpcController var1, LoginRequest var2, RpcCallback<LoginResponse> var3);

    public abstract void updateCosmeticSettings(RpcController var1, UpdateCosmeticSettingsRequest var2, RpcCallback<UpdateCosmeticSettingsResponse> var3);

    public abstract void loadTabLogos(RpcController var1, LoadTabLogosRequest var2, RpcCallback<LoadTabLogosResponse> var3);

    public abstract void setCosmeticOwnershipVisibility(RpcController var1, SetCosmeticOwnershipVisibilityRequest var2, RpcCallback<SetCosmeticOwnershipVisibilityResponse> var3);

    public static final Descriptors.ServiceDescriptor getDescriptor() {
        return ServiceProto.getDescriptor().getServices().get(0);
    }

    @Override
    public final Descriptors.ServiceDescriptor getDescriptorForType() {
        return CosmeticService.getDescriptor();
    }

    @Override
    public final void callMethod(Descriptors.MethodDescriptor methodDescriptor, RpcController rpcController, Message message, RpcCallback<Message> rpcCallback) {
        if (methodDescriptor.getService() != CosmeticService.getDescriptor()) {
            throw new IllegalArgumentException("Service.callMethod() given method descriptor for wrong service type.");
        }
        switch (methodDescriptor.getIndex()) {
            case 0: {
                this.login(rpcController, (LoginRequest)message, RpcUtil.specializeCallback(rpcCallback));
                return;
            }
            case 1: {
                this.updateCosmeticSettings(rpcController, (UpdateCosmeticSettingsRequest)message, RpcUtil.specializeCallback(rpcCallback));
                return;
            }
            case 2: {
                this.loadTabLogos(rpcController, (LoadTabLogosRequest)message, RpcUtil.specializeCallback(rpcCallback));
                return;
            }
            case 3: {
                this.setCosmeticOwnershipVisibility(rpcController, (SetCosmeticOwnershipVisibilityRequest)message, RpcUtil.specializeCallback(rpcCallback));
                return;
            }
        }
        throw new AssertionError((Object)"Can't get here.");
    }

    @Override
    public final Message getRequestPrototype(Descriptors.MethodDescriptor methodDescriptor) {
        if (methodDescriptor.getService() != CosmeticService.getDescriptor()) {
            throw new IllegalArgumentException("Service.getRequestPrototype() given method descriptor for wrong service type.");
        }
        switch (methodDescriptor.getIndex()) {
            case 0: {
                return LoginRequest.getDefaultInstance();
            }
            case 1: {
                return UpdateCosmeticSettingsRequest.getDefaultInstance();
            }
            case 2: {
                return LoadTabLogosRequest.getDefaultInstance();
            }
            case 3: {
                return SetCosmeticOwnershipVisibilityRequest.getDefaultInstance();
            }
        }
        throw new AssertionError((Object)"Can't get here.");
    }

    @Override
    public final Message getResponsePrototype(Descriptors.MethodDescriptor methodDescriptor) {
        if (methodDescriptor.getService() != CosmeticService.getDescriptor()) {
            throw new IllegalArgumentException("Service.getResponsePrototype() given method descriptor for wrong service type.");
        }
        switch (methodDescriptor.getIndex()) {
            case 0: {
                return LoginResponse.getDefaultInstance();
            }
            case 1: {
                return UpdateCosmeticSettingsResponse.getDefaultInstance();
            }
            case 2: {
                return LoadTabLogosResponse.getDefaultInstance();
            }
            case 3: {
                return SetCosmeticOwnershipVisibilityResponse.getDefaultInstance();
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
            return (LoginResponse)this.channel.callBlockingMethod(CosmeticService.getDescriptor().getMethods().get(0), rpcController, loginRequest, LoginResponse.getDefaultInstance());
        }

        @Override
        public UpdateCosmeticSettingsResponse updateCosmeticSettings(RpcController rpcController, UpdateCosmeticSettingsRequest updateCosmeticSettingsRequest) {
            return (UpdateCosmeticSettingsResponse)this.channel.callBlockingMethod(CosmeticService.getDescriptor().getMethods().get(1), rpcController, updateCosmeticSettingsRequest, UpdateCosmeticSettingsResponse.getDefaultInstance());
        }

        @Override
        public LoadTabLogosResponse loadTabLogos(RpcController rpcController, LoadTabLogosRequest loadTabLogosRequest) {
            return (LoadTabLogosResponse)this.channel.callBlockingMethod(CosmeticService.getDescriptor().getMethods().get(2), rpcController, loadTabLogosRequest, LoadTabLogosResponse.getDefaultInstance());
        }

        @Override
        public SetCosmeticOwnershipVisibilityResponse setCosmeticOwnershipVisibility(RpcController rpcController, SetCosmeticOwnershipVisibilityRequest setCosmeticOwnershipVisibilityRequest) {
            return (SetCosmeticOwnershipVisibilityResponse)this.channel.callBlockingMethod(CosmeticService.getDescriptor().getMethods().get(3), rpcController, setCosmeticOwnershipVisibilityRequest, SetCosmeticOwnershipVisibilityResponse.getDefaultInstance());
        }
    }

    public static interface BlockingInterface {
        public LoginResponse login(RpcController var1, LoginRequest var2);

        public UpdateCosmeticSettingsResponse updateCosmeticSettings(RpcController var1, UpdateCosmeticSettingsRequest var2);

        public LoadTabLogosResponse loadTabLogos(RpcController var1, LoadTabLogosRequest var2);

        public SetCosmeticOwnershipVisibilityResponse setCosmeticOwnershipVisibility(RpcController var1, SetCosmeticOwnershipVisibilityRequest var2);
    }

    public static final class Stub
    extends CosmeticService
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
        public void updateCosmeticSettings(RpcController rpcController, UpdateCosmeticSettingsRequest updateCosmeticSettingsRequest, RpcCallback<UpdateCosmeticSettingsResponse> rpcCallback) {
            this.channel.callMethod(Stub.getDescriptor().getMethods().get(1), rpcController, updateCosmeticSettingsRequest, UpdateCosmeticSettingsResponse.getDefaultInstance(), RpcUtil.generalizeCallback(rpcCallback, UpdateCosmeticSettingsResponse.class, UpdateCosmeticSettingsResponse.getDefaultInstance()));
        }

        @Override
        public void loadTabLogos(RpcController rpcController, LoadTabLogosRequest loadTabLogosRequest, RpcCallback<LoadTabLogosResponse> rpcCallback) {
            this.channel.callMethod(Stub.getDescriptor().getMethods().get(2), rpcController, loadTabLogosRequest, LoadTabLogosResponse.getDefaultInstance(), RpcUtil.generalizeCallback(rpcCallback, LoadTabLogosResponse.class, LoadTabLogosResponse.getDefaultInstance()));
        }

        @Override
        public void setCosmeticOwnershipVisibility(RpcController rpcController, SetCosmeticOwnershipVisibilityRequest setCosmeticOwnershipVisibilityRequest, RpcCallback<SetCosmeticOwnershipVisibilityResponse> rpcCallback) {
            this.channel.callMethod(Stub.getDescriptor().getMethods().get(3), rpcController, setCosmeticOwnershipVisibilityRequest, SetCosmeticOwnershipVisibilityResponse.getDefaultInstance(), RpcUtil.generalizeCallback(rpcCallback, SetCosmeticOwnershipVisibilityResponse.class, SetCosmeticOwnershipVisibilityResponse.getDefaultInstance()));
        }
    }

    public static interface Interface {
        public void login(RpcController var1, LoginRequest var2, RpcCallback<LoginResponse> var3);

        public void updateCosmeticSettings(RpcController var1, UpdateCosmeticSettingsRequest var2, RpcCallback<UpdateCosmeticSettingsResponse> var3);

        public void loadTabLogos(RpcController var1, LoadTabLogosRequest var2, RpcCallback<LoadTabLogosResponse> var3);

        public void setCosmeticOwnershipVisibility(RpcController var1, SetCosmeticOwnershipVisibilityRequest var2, RpcCallback<SetCosmeticOwnershipVisibilityResponse> var3);
    }
}

