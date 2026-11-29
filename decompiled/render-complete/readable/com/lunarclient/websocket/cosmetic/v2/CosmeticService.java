/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.websocket.cosmetic.v2;

import com.google.protobuf.BlockingRpcChannel;
import com.google.protobuf.BlockingService;
import com.google.protobuf.Descriptors;
import com.google.protobuf.Message;
import com.google.protobuf.RpcCallback;
import com.google.protobuf.RpcChannel;
import com.google.protobuf.RpcController;
import com.google.protobuf.RpcUtil;
import com.google.protobuf.Service;
import com.lunarclient.websocket.cosmetic.v2.CreateOutfitRequest;
import com.lunarclient.websocket.cosmetic.v2.CreateOutfitResponse;
import com.lunarclient.websocket.cosmetic.v2.DeleteOutfitRequest;
import com.lunarclient.websocket.cosmetic.v2.DeleteOutfitResponse;
import com.lunarclient.websocket.cosmetic.v2.FavoriteCosmeticRequest;
import com.lunarclient.websocket.cosmetic.v2.FavoriteCosmeticResponse;
import com.lunarclient.websocket.cosmetic.v2.LoadTabLogosRequest;
import com.lunarclient.websocket.cosmetic.v2.LoadTabLogosResponse;
import com.lunarclient.websocket.cosmetic.v2.LoginRequest;
import com.lunarclient.websocket.cosmetic.v2.LoginResponse;
import com.lunarclient.websocket.cosmetic.v2.SelectOutfitRequest;
import com.lunarclient.websocket.cosmetic.v2.SelectOutfitResponse;
import com.lunarclient.websocket.cosmetic.v2.ServiceProto;
import com.lunarclient.websocket.cosmetic.v2.SetCosmeticOwnershipVisibilityRequest;
import com.lunarclient.websocket.cosmetic.v2.SetCosmeticOwnershipVisibilityResponse;
import com.lunarclient.websocket.cosmetic.v2.UnfavoriteCosmeticRequest;
import com.lunarclient.websocket.cosmetic.v2.UnfavoriteCosmeticResponse;
import com.lunarclient.websocket.cosmetic.v2.UpdateLunarPlusColorRequest;
import com.lunarclient.websocket.cosmetic.v2.UpdateLunarPlusColorResponse;
import com.lunarclient.websocket.cosmetic.v2.UpdateOutfitRequest;
import com.lunarclient.websocket.cosmetic.v2.UpdateOutfitResponse;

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
            public void createOutfit(RpcController rpcController, CreateOutfitRequest createOutfitRequest, RpcCallback<CreateOutfitResponse> rpcCallback) {
                interface_.createOutfit(rpcController, createOutfitRequest, rpcCallback);
            }

            @Override
            public void updateOutfit(RpcController rpcController, UpdateOutfitRequest updateOutfitRequest, RpcCallback<UpdateOutfitResponse> rpcCallback) {
                interface_.updateOutfit(rpcController, updateOutfitRequest, rpcCallback);
            }

            @Override
            public void deleteOutfit(RpcController rpcController, DeleteOutfitRequest deleteOutfitRequest, RpcCallback<DeleteOutfitResponse> rpcCallback) {
                interface_.deleteOutfit(rpcController, deleteOutfitRequest, rpcCallback);
            }

            @Override
            public void selectOutfit(RpcController rpcController, SelectOutfitRequest selectOutfitRequest, RpcCallback<SelectOutfitResponse> rpcCallback) {
                interface_.selectOutfit(rpcController, selectOutfitRequest, rpcCallback);
            }

            @Override
            public void favoriteCosmetic(RpcController rpcController, FavoriteCosmeticRequest favoriteCosmeticRequest, RpcCallback<FavoriteCosmeticResponse> rpcCallback) {
                interface_.favoriteCosmetic(rpcController, favoriteCosmeticRequest, rpcCallback);
            }

            @Override
            public void unfavoriteCosmetic(RpcController rpcController, UnfavoriteCosmeticRequest unfavoriteCosmeticRequest, RpcCallback<UnfavoriteCosmeticResponse> rpcCallback) {
                interface_.unfavoriteCosmetic(rpcController, unfavoriteCosmeticRequest, rpcCallback);
            }

            @Override
            public void loadTabLogos(RpcController rpcController, LoadTabLogosRequest loadTabLogosRequest, RpcCallback<LoadTabLogosResponse> rpcCallback) {
                interface_.loadTabLogos(rpcController, loadTabLogosRequest, rpcCallback);
            }

            @Override
            public void setCosmeticOwnershipVisibility(RpcController rpcController, SetCosmeticOwnershipVisibilityRequest setCosmeticOwnershipVisibilityRequest, RpcCallback<SetCosmeticOwnershipVisibilityResponse> rpcCallback) {
                interface_.setCosmeticOwnershipVisibility(rpcController, setCosmeticOwnershipVisibilityRequest, rpcCallback);
            }

            @Override
            public void updateLunarPlusColor(RpcController rpcController, UpdateLunarPlusColorRequest updateLunarPlusColorRequest, RpcCallback<UpdateLunarPlusColorResponse> rpcCallback) {
                interface_.updateLunarPlusColor(rpcController, updateLunarPlusColorRequest, rpcCallback);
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
                        return blockingInterface.createOutfit(rpcController, (CreateOutfitRequest)message);
                    }
                    case 2: {
                        return blockingInterface.updateOutfit(rpcController, (UpdateOutfitRequest)message);
                    }
                    case 3: {
                        return blockingInterface.deleteOutfit(rpcController, (DeleteOutfitRequest)message);
                    }
                    case 4: {
                        return blockingInterface.selectOutfit(rpcController, (SelectOutfitRequest)message);
                    }
                    case 5: {
                        return blockingInterface.favoriteCosmetic(rpcController, (FavoriteCosmeticRequest)message);
                    }
                    case 6: {
                        return blockingInterface.unfavoriteCosmetic(rpcController, (UnfavoriteCosmeticRequest)message);
                    }
                    case 7: {
                        return blockingInterface.loadTabLogos(rpcController, (LoadTabLogosRequest)message);
                    }
                    case 8: {
                        return blockingInterface.setCosmeticOwnershipVisibility(rpcController, (SetCosmeticOwnershipVisibilityRequest)message);
                    }
                    case 9: {
                        return blockingInterface.updateLunarPlusColor(rpcController, (UpdateLunarPlusColorRequest)message);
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
                        return CreateOutfitRequest.getDefaultInstance();
                    }
                    case 2: {
                        return UpdateOutfitRequest.getDefaultInstance();
                    }
                    case 3: {
                        return DeleteOutfitRequest.getDefaultInstance();
                    }
                    case 4: {
                        return SelectOutfitRequest.getDefaultInstance();
                    }
                    case 5: {
                        return FavoriteCosmeticRequest.getDefaultInstance();
                    }
                    case 6: {
                        return UnfavoriteCosmeticRequest.getDefaultInstance();
                    }
                    case 7: {
                        return LoadTabLogosRequest.getDefaultInstance();
                    }
                    case 8: {
                        return SetCosmeticOwnershipVisibilityRequest.getDefaultInstance();
                    }
                    case 9: {
                        return UpdateLunarPlusColorRequest.getDefaultInstance();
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
                        return CreateOutfitResponse.getDefaultInstance();
                    }
                    case 2: {
                        return UpdateOutfitResponse.getDefaultInstance();
                    }
                    case 3: {
                        return DeleteOutfitResponse.getDefaultInstance();
                    }
                    case 4: {
                        return SelectOutfitResponse.getDefaultInstance();
                    }
                    case 5: {
                        return FavoriteCosmeticResponse.getDefaultInstance();
                    }
                    case 6: {
                        return UnfavoriteCosmeticResponse.getDefaultInstance();
                    }
                    case 7: {
                        return LoadTabLogosResponse.getDefaultInstance();
                    }
                    case 8: {
                        return SetCosmeticOwnershipVisibilityResponse.getDefaultInstance();
                    }
                    case 9: {
                        return UpdateLunarPlusColorResponse.getDefaultInstance();
                    }
                }
                throw new AssertionError((Object)"Can't get here.");
            }
        };
    }

    public abstract void login(RpcController var1, LoginRequest var2, RpcCallback<LoginResponse> var3);

    public abstract void createOutfit(RpcController var1, CreateOutfitRequest var2, RpcCallback<CreateOutfitResponse> var3);

    public abstract void updateOutfit(RpcController var1, UpdateOutfitRequest var2, RpcCallback<UpdateOutfitResponse> var3);

    public abstract void deleteOutfit(RpcController var1, DeleteOutfitRequest var2, RpcCallback<DeleteOutfitResponse> var3);

    public abstract void selectOutfit(RpcController var1, SelectOutfitRequest var2, RpcCallback<SelectOutfitResponse> var3);

    public abstract void favoriteCosmetic(RpcController var1, FavoriteCosmeticRequest var2, RpcCallback<FavoriteCosmeticResponse> var3);

    public abstract void unfavoriteCosmetic(RpcController var1, UnfavoriteCosmeticRequest var2, RpcCallback<UnfavoriteCosmeticResponse> var3);

    public abstract void loadTabLogos(RpcController var1, LoadTabLogosRequest var2, RpcCallback<LoadTabLogosResponse> var3);

    public abstract void setCosmeticOwnershipVisibility(RpcController var1, SetCosmeticOwnershipVisibilityRequest var2, RpcCallback<SetCosmeticOwnershipVisibilityResponse> var3);

    public abstract void updateLunarPlusColor(RpcController var1, UpdateLunarPlusColorRequest var2, RpcCallback<UpdateLunarPlusColorResponse> var3);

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
                this.createOutfit(rpcController, (CreateOutfitRequest)message, RpcUtil.specializeCallback(rpcCallback));
                return;
            }
            case 2: {
                this.updateOutfit(rpcController, (UpdateOutfitRequest)message, RpcUtil.specializeCallback(rpcCallback));
                return;
            }
            case 3: {
                this.deleteOutfit(rpcController, (DeleteOutfitRequest)message, RpcUtil.specializeCallback(rpcCallback));
                return;
            }
            case 4: {
                this.selectOutfit(rpcController, (SelectOutfitRequest)message, RpcUtil.specializeCallback(rpcCallback));
                return;
            }
            case 5: {
                this.favoriteCosmetic(rpcController, (FavoriteCosmeticRequest)message, RpcUtil.specializeCallback(rpcCallback));
                return;
            }
            case 6: {
                this.unfavoriteCosmetic(rpcController, (UnfavoriteCosmeticRequest)message, RpcUtil.specializeCallback(rpcCallback));
                return;
            }
            case 7: {
                this.loadTabLogos(rpcController, (LoadTabLogosRequest)message, RpcUtil.specializeCallback(rpcCallback));
                return;
            }
            case 8: {
                this.setCosmeticOwnershipVisibility(rpcController, (SetCosmeticOwnershipVisibilityRequest)message, RpcUtil.specializeCallback(rpcCallback));
                return;
            }
            case 9: {
                this.updateLunarPlusColor(rpcController, (UpdateLunarPlusColorRequest)message, RpcUtil.specializeCallback(rpcCallback));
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
                return CreateOutfitRequest.getDefaultInstance();
            }
            case 2: {
                return UpdateOutfitRequest.getDefaultInstance();
            }
            case 3: {
                return DeleteOutfitRequest.getDefaultInstance();
            }
            case 4: {
                return SelectOutfitRequest.getDefaultInstance();
            }
            case 5: {
                return FavoriteCosmeticRequest.getDefaultInstance();
            }
            case 6: {
                return UnfavoriteCosmeticRequest.getDefaultInstance();
            }
            case 7: {
                return LoadTabLogosRequest.getDefaultInstance();
            }
            case 8: {
                return SetCosmeticOwnershipVisibilityRequest.getDefaultInstance();
            }
            case 9: {
                return UpdateLunarPlusColorRequest.getDefaultInstance();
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
                return CreateOutfitResponse.getDefaultInstance();
            }
            case 2: {
                return UpdateOutfitResponse.getDefaultInstance();
            }
            case 3: {
                return DeleteOutfitResponse.getDefaultInstance();
            }
            case 4: {
                return SelectOutfitResponse.getDefaultInstance();
            }
            case 5: {
                return FavoriteCosmeticResponse.getDefaultInstance();
            }
            case 6: {
                return UnfavoriteCosmeticResponse.getDefaultInstance();
            }
            case 7: {
                return LoadTabLogosResponse.getDefaultInstance();
            }
            case 8: {
                return SetCosmeticOwnershipVisibilityResponse.getDefaultInstance();
            }
            case 9: {
                return UpdateLunarPlusColorResponse.getDefaultInstance();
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
        final private BlockingRpcChannel channel;

        private BlockingStub(BlockingRpcChannel blockingRpcChannel) {
            super();
            this.channel = blockingRpcChannel;
        }

        @Override
        public LoginResponse login(RpcController rpcController, LoginRequest loginRequest) {
            return (LoginResponse)this.channel.callBlockingMethod(CosmeticService.getDescriptor().getMethods().get(0), rpcController, loginRequest, LoginResponse.getDefaultInstance());
        }

        @Override
        public CreateOutfitResponse createOutfit(RpcController rpcController, CreateOutfitRequest createOutfitRequest) {
            return (CreateOutfitResponse)this.channel.callBlockingMethod(CosmeticService.getDescriptor().getMethods().get(1), rpcController, createOutfitRequest, CreateOutfitResponse.getDefaultInstance());
        }

        @Override
        public UpdateOutfitResponse updateOutfit(RpcController rpcController, UpdateOutfitRequest updateOutfitRequest) {
            return (UpdateOutfitResponse)this.channel.callBlockingMethod(CosmeticService.getDescriptor().getMethods().get(2), rpcController, updateOutfitRequest, UpdateOutfitResponse.getDefaultInstance());
        }

        @Override
        public DeleteOutfitResponse deleteOutfit(RpcController rpcController, DeleteOutfitRequest deleteOutfitRequest) {
            return (DeleteOutfitResponse)this.channel.callBlockingMethod(CosmeticService.getDescriptor().getMethods().get(3), rpcController, deleteOutfitRequest, DeleteOutfitResponse.getDefaultInstance());
        }

        @Override
        public SelectOutfitResponse selectOutfit(RpcController rpcController, SelectOutfitRequest selectOutfitRequest) {
            return (SelectOutfitResponse)this.channel.callBlockingMethod(CosmeticService.getDescriptor().getMethods().get(4), rpcController, selectOutfitRequest, SelectOutfitResponse.getDefaultInstance());
        }

        @Override
        public FavoriteCosmeticResponse favoriteCosmetic(RpcController rpcController, FavoriteCosmeticRequest favoriteCosmeticRequest) {
            return (FavoriteCosmeticResponse)this.channel.callBlockingMethod(CosmeticService.getDescriptor().getMethods().get(5), rpcController, favoriteCosmeticRequest, FavoriteCosmeticResponse.getDefaultInstance());
        }

        @Override
        public UnfavoriteCosmeticResponse unfavoriteCosmetic(RpcController rpcController, UnfavoriteCosmeticRequest unfavoriteCosmeticRequest) {
            return (UnfavoriteCosmeticResponse)this.channel.callBlockingMethod(CosmeticService.getDescriptor().getMethods().get(6), rpcController, unfavoriteCosmeticRequest, UnfavoriteCosmeticResponse.getDefaultInstance());
        }

        @Override
        public LoadTabLogosResponse loadTabLogos(RpcController rpcController, LoadTabLogosRequest loadTabLogosRequest) {
            return (LoadTabLogosResponse)this.channel.callBlockingMethod(CosmeticService.getDescriptor().getMethods().get(7), rpcController, loadTabLogosRequest, LoadTabLogosResponse.getDefaultInstance());
        }

        @Override
        public SetCosmeticOwnershipVisibilityResponse setCosmeticOwnershipVisibility(RpcController rpcController, SetCosmeticOwnershipVisibilityRequest setCosmeticOwnershipVisibilityRequest) {
            return (SetCosmeticOwnershipVisibilityResponse)this.channel.callBlockingMethod(CosmeticService.getDescriptor().getMethods().get(8), rpcController, setCosmeticOwnershipVisibilityRequest, SetCosmeticOwnershipVisibilityResponse.getDefaultInstance());
        }

        @Override
        public UpdateLunarPlusColorResponse updateLunarPlusColor(RpcController rpcController, UpdateLunarPlusColorRequest updateLunarPlusColorRequest) {
            return (UpdateLunarPlusColorResponse)this.channel.callBlockingMethod(CosmeticService.getDescriptor().getMethods().get(9), rpcController, updateLunarPlusColorRequest, UpdateLunarPlusColorResponse.getDefaultInstance());
        }
    }

    public static interface BlockingInterface {
        public LoginResponse login(RpcController var1, LoginRequest var2);

        public CreateOutfitResponse createOutfit(RpcController var1, CreateOutfitRequest var2);

        public UpdateOutfitResponse updateOutfit(RpcController var1, UpdateOutfitRequest var2);

        public DeleteOutfitResponse deleteOutfit(RpcController var1, DeleteOutfitRequest var2);

        public SelectOutfitResponse selectOutfit(RpcController var1, SelectOutfitRequest var2);

        public FavoriteCosmeticResponse favoriteCosmetic(RpcController var1, FavoriteCosmeticRequest var2);

        public UnfavoriteCosmeticResponse unfavoriteCosmetic(RpcController var1, UnfavoriteCosmeticRequest var2);

        public LoadTabLogosResponse loadTabLogos(RpcController var1, LoadTabLogosRequest var2);

        public SetCosmeticOwnershipVisibilityResponse setCosmeticOwnershipVisibility(RpcController var1, SetCosmeticOwnershipVisibilityRequest var2);

        public UpdateLunarPlusColorResponse updateLunarPlusColor(RpcController var1, UpdateLunarPlusColorRequest var2);
    }

    public static final class Stub
    extends CosmeticService
    implements Interface {
        final private RpcChannel channel;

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
        public void createOutfit(RpcController rpcController, CreateOutfitRequest createOutfitRequest, RpcCallback<CreateOutfitResponse> rpcCallback) {
            this.channel.callMethod(Stub.getDescriptor().getMethods().get(1), rpcController, createOutfitRequest, CreateOutfitResponse.getDefaultInstance(), RpcUtil.generalizeCallback(rpcCallback, CreateOutfitResponse.class, CreateOutfitResponse.getDefaultInstance()));
        }

        @Override
        public void updateOutfit(RpcController rpcController, UpdateOutfitRequest updateOutfitRequest, RpcCallback<UpdateOutfitResponse> rpcCallback) {
            this.channel.callMethod(Stub.getDescriptor().getMethods().get(2), rpcController, updateOutfitRequest, UpdateOutfitResponse.getDefaultInstance(), RpcUtil.generalizeCallback(rpcCallback, UpdateOutfitResponse.class, UpdateOutfitResponse.getDefaultInstance()));
        }

        @Override
        public void deleteOutfit(RpcController rpcController, DeleteOutfitRequest deleteOutfitRequest, RpcCallback<DeleteOutfitResponse> rpcCallback) {
            this.channel.callMethod(Stub.getDescriptor().getMethods().get(3), rpcController, deleteOutfitRequest, DeleteOutfitResponse.getDefaultInstance(), RpcUtil.generalizeCallback(rpcCallback, DeleteOutfitResponse.class, DeleteOutfitResponse.getDefaultInstance()));
        }

        @Override
        public void selectOutfit(RpcController rpcController, SelectOutfitRequest selectOutfitRequest, RpcCallback<SelectOutfitResponse> rpcCallback) {
            this.channel.callMethod(Stub.getDescriptor().getMethods().get(4), rpcController, selectOutfitRequest, SelectOutfitResponse.getDefaultInstance(), RpcUtil.generalizeCallback(rpcCallback, SelectOutfitResponse.class, SelectOutfitResponse.getDefaultInstance()));
        }

        @Override
        public void favoriteCosmetic(RpcController rpcController, FavoriteCosmeticRequest favoriteCosmeticRequest, RpcCallback<FavoriteCosmeticResponse> rpcCallback) {
            this.channel.callMethod(Stub.getDescriptor().getMethods().get(5), rpcController, favoriteCosmeticRequest, FavoriteCosmeticResponse.getDefaultInstance(), RpcUtil.generalizeCallback(rpcCallback, FavoriteCosmeticResponse.class, FavoriteCosmeticResponse.getDefaultInstance()));
        }

        @Override
        public void unfavoriteCosmetic(RpcController rpcController, UnfavoriteCosmeticRequest unfavoriteCosmeticRequest, RpcCallback<UnfavoriteCosmeticResponse> rpcCallback) {
            this.channel.callMethod(Stub.getDescriptor().getMethods().get(6), rpcController, unfavoriteCosmeticRequest, UnfavoriteCosmeticResponse.getDefaultInstance(), RpcUtil.generalizeCallback(rpcCallback, UnfavoriteCosmeticResponse.class, UnfavoriteCosmeticResponse.getDefaultInstance()));
        }

        @Override
        public void loadTabLogos(RpcController rpcController, LoadTabLogosRequest loadTabLogosRequest, RpcCallback<LoadTabLogosResponse> rpcCallback) {
            this.channel.callMethod(Stub.getDescriptor().getMethods().get(7), rpcController, loadTabLogosRequest, LoadTabLogosResponse.getDefaultInstance(), RpcUtil.generalizeCallback(rpcCallback, LoadTabLogosResponse.class, LoadTabLogosResponse.getDefaultInstance()));
        }

        @Override
        public void setCosmeticOwnershipVisibility(RpcController rpcController, SetCosmeticOwnershipVisibilityRequest setCosmeticOwnershipVisibilityRequest, RpcCallback<SetCosmeticOwnershipVisibilityResponse> rpcCallback) {
            this.channel.callMethod(Stub.getDescriptor().getMethods().get(8), rpcController, setCosmeticOwnershipVisibilityRequest, SetCosmeticOwnershipVisibilityResponse.getDefaultInstance(), RpcUtil.generalizeCallback(rpcCallback, SetCosmeticOwnershipVisibilityResponse.class, SetCosmeticOwnershipVisibilityResponse.getDefaultInstance()));
        }

        @Override
        public void updateLunarPlusColor(RpcController rpcController, UpdateLunarPlusColorRequest updateLunarPlusColorRequest, RpcCallback<UpdateLunarPlusColorResponse> rpcCallback) {
            this.channel.callMethod(Stub.getDescriptor().getMethods().get(9), rpcController, updateLunarPlusColorRequest, UpdateLunarPlusColorResponse.getDefaultInstance(), RpcUtil.generalizeCallback(rpcCallback, UpdateLunarPlusColorResponse.class, UpdateLunarPlusColorResponse.getDefaultInstance()));
        }
    }

    public static interface Interface {
        public void login(RpcController var1, LoginRequest var2, RpcCallback<LoginResponse> var3);

        public void createOutfit(RpcController var1, CreateOutfitRequest var2, RpcCallback<CreateOutfitResponse> var3);

        public void updateOutfit(RpcController var1, UpdateOutfitRequest var2, RpcCallback<UpdateOutfitResponse> var3);

        public void deleteOutfit(RpcController var1, DeleteOutfitRequest var2, RpcCallback<DeleteOutfitResponse> var3);

        public void selectOutfit(RpcController var1, SelectOutfitRequest var2, RpcCallback<SelectOutfitResponse> var3);

        public void favoriteCosmetic(RpcController var1, FavoriteCosmeticRequest var2, RpcCallback<FavoriteCosmeticResponse> var3);

        public void unfavoriteCosmetic(RpcController var1, UnfavoriteCosmeticRequest var2, RpcCallback<UnfavoriteCosmeticResponse> var3);

        public void loadTabLogos(RpcController var1, LoadTabLogosRequest var2, RpcCallback<LoadTabLogosResponse> var3);

        public void setCosmeticOwnershipVisibility(RpcController var1, SetCosmeticOwnershipVisibilityRequest var2, RpcCallback<SetCosmeticOwnershipVisibilityResponse> var3);

        public void updateLunarPlusColor(RpcController var1, UpdateLunarPlusColorRequest var2, RpcCallback<UpdateLunarPlusColorResponse> var3);
    }
}

