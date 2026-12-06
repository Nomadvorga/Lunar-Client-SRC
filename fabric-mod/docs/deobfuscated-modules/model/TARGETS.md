# Exact native targets

Target namespace is Yarn named **Minecraft 1.21.4+build.8**, source version ordinal **28**. Every selector below was inspected against cached named jars. Existence of a method/invocation is a static check; root's actual Mixin application and game run are still required. All classes belong to `net.minecraft` unless a full package is supplied below.

## Skins and skulls

`SkinNative.install` registers one `FeatureRenderer<PlayerEntityRenderState, PlayerEntityModel>` through Fabric's `LivingEntityFeatureRendererRegistrationCallback`. It uses the native entity translucent player-skin layer and real `VertexConsumer` output.

| Owned mixin | Target class | Exact selector / field |
| --- | --- | --- |
| `PlayerModelMixin` | `client.render.entity.model.PlayerEntityModel` | `setAngles(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;)V` |
| `PlayerArmMixin` | `client.render.entity.PlayerEntityRenderer` | `renderArm(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/util/Identifier;Lnet/minecraft/client/model/ModelPart;Z)V` |
| `SkullRendererMixin` | `client.render.block.entity.SkullBlockEntityRenderer` | `render(Lnet/minecraft/block/entity/SkullBlockEntity;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;II)V` |
| `SkullRendererMixin` | same | `getRenderLayer(Lnet/minecraft/block/SkullBlock$SkullType;Lnet/minecraft/component/type/ProfileComponent;Lnet/minecraft/util/Identifier;)Lnet/minecraft/client/render/RenderLayer;` |
| `SkullRendererMixin` | same | `renderSkull(Lnet/minecraft/util/math/Direction;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/client/render/block/entity/SkullBlockEntityModel;Lnet/minecraft/client/render/RenderLayer;)V` |
| `SkullModelAccessor` | `client.render.entity.model.SkullEntityModel` | `head:Lnet/minecraft/client/model/ModelPart;` (protected final) |
| `HeadFeatureMixin` | `client.render.entity.feature.HeadFeatureRenderer` | `render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/client/render/entity/state/LivingEntityRenderState;FF)V` |
| `EvidenceSkinMixin` | `client.network.AbstractClientPlayerEntity` | `getSkinTextures()Lnet/minecraft/client/util/SkinTextures;` (override is inactive outside an opt-in scene) |

Arm invocation: `Lnet/minecraft/client/model/ModelPart;render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumer;II)V` occurs once. Vanilla resets that arm and sets sleeve-child visibility first. Redirect restores child visibility in `finally`.

Skull invocation: `Lnet/minecraft/client/render/block/entity/SkullBlockEntityModel;render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumer;II)V`. `HeadModelRenderer.render(ProfileComponent, ModelTransformationMode, MatrixStack, VertexConsumerProvider, int, int, boolean)` calls the selected static `getRenderLayer`/`renderSkull` path, so native item skulls reach the same hook without another item draw. `LivingEntityRenderState.wearingSkullType` is the actual worn-skull field; there is no `skullType` field on that state.

## Item and animation context

| Owned mixin | Target class | Exact selector / field |
| --- | --- | --- |
| `ItemModelManagerMixin` | `client.item.ItemModelManager` | `update(Lnet/minecraft/client/render/item/ItemRenderState;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ModelTransformationMode;ZLnet/minecraft/world/World;Lnet/minecraft/entity/LivingEntity;I)V` |
| `ItemRenderStateMixin` | `client.render.item.ItemRenderState` | `render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;II)V` |
| `ItemLayerMixin` | `client.render.item.ItemRenderState$LayerRenderState` | `render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;II)V` |
| `ItemLayerMixin` | same | shadow `glint:Lnet/minecraft/client/render/item/ItemRenderState$Glint;` |
| `ModelCameraMixin` | `client.render.Camera` | `updateEyeHeight()V`; shadows `focusedEntity:Lnet/minecraft/entity/Entity;`, `cameraY:F`, `lastCameraY:F` |
| `PlayerPoseAccess` | `entity.player.PlayerEntity` | invoker `canChangeIntoPose(Lnet/minecraft/entity/EntityPose;)Z` (protected) |
| `ModelClientMixin` | `client.MinecraftClient` | `doAttack()Z`; shadow public `attackCooldown:I` |
| `ModelClientMixin` | same | `doItemUse()V` |
| `ModelClientMixin` | same | `handleBlockBreaking(Z)V` |
| `ModelGameRendererMixin` | `client.render.GameRenderer` | `tiltViewWhenHurt(Lnet/minecraft/client/util/math/MatrixStack;F)V` |
| `OverlayHudMixin` | `client.gui.hud.InGameHud` | `drawHeart(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/gui/hud/InGameHud$HeartType;IIZZZ)V` |

Layer transform invocation: `Lnet/minecraft/client/render/model/json/Transformation;apply(ZLnet/minecraft/client/util/math/MatrixStack;)V`. Portable before/after phases surround that exact invocation. Item state wrapper restores nested metadata in `finally`; layer wrapper restores temporary glint state in `finally`.

Use/dig invocation targets: `Lnet/minecraft/client/network/ClientPlayerInteractionManager;isBreakingBlock()Z` in `doItemUse`, and `Lnet/minecraft/client/network/ClientPlayerEntity;isUsingItem()Z` in `handleBlockBreaking`. The native input method still performs its ordinary release-item logic; it is not rewritten.

Hurt tilt invocation: `Lnet/minecraft/entity/LivingEntity;getDamageTiltYaw()F`. Heart modifier uses boolean ordinal **1**, verified local slot 6 `blinking`; slot 5 is `hardcore`, slot 7 is `half`. Camera replacement saves old `cameraY` as `lastCameraY` when portable eye-height admission succeeds.

## Overlay rendering and reload

| Owned mixin | Target class | Exact selector / field |
| --- | --- | --- |
| `SpriteContentsMixin` | `client.texture.SpriteContents` | `<init>(Lnet/minecraft/util/Identifier;Lnet/minecraft/client/texture/SpriteDimensions;Lnet/minecraft/client/texture/NativeImage;Lnet/minecraft/resource/metadata/ResourceMetadata;)V` |
| `ModelClientMixin` | `client.MinecraftClient` | `reloadResources(ZLnet/minecraft/client/MinecraftClient$LoadingContext;)Ljava/util/concurrent/CompletableFuture;` |
| `ModelGameRendererMixin` | `client.render.GameRenderer` | `renderWorld(Lnet/minecraft/client/render/RenderTickCounter;)V` |
| `ModelGameRendererMixin` | same | `bobView(Lnet/minecraft/client/util/math/MatrixStack;F)V` |
| `OverlayBlockMixin` | `client.render.block.BlockRenderManager` | `renderBlock(Lnet/minecraft/block/BlockState;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/world/BlockRenderView;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumer;ZLnet/minecraft/util/math/random/Random;)V` |
| `OverlayArmorMixin` | `client.render.entity.feature.ArmorFeatureRenderer` | `render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/client/render/entity/state/BipedEntityRenderState;FF)V` |
| `OverlayArmorMixin` | same | `renderArmor(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;Lnet/minecraft/item/ItemStack;Lnet/minecraft/entity/EquipmentSlot;ILnet/minecraft/client/render/entity/model/BipedEntityModel;)V` |
| `OverlayArmorGlintMixin` | `client.render.item.ItemRenderer` | `getArmorGlintConsumer(Lnet/minecraft/client/render/VertexConsumerProvider;Lnet/minecraft/client/render/RenderLayer;Z)Lnet/minecraft/client/render/VertexConsumer;` |
| `OverlayArrowMixin` | `client.render.entity.feature.StuckArrowsFeatureRenderer` | `getObjectCount(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;)I` |
| `OverlayEntityMixin` | `client.render.entity.EntityRenderDispatcher` | `render(Lnet/minecraft/entity/Entity;DDDFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V` |
| `OverlayEntityMixin` | same | `renderShadow(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;Lnet/minecraft/client/render/entity/state/EntityRenderState;FFLnet/minecraft/world/WorldView;F)V` |
| `ProjectileGroundAccess` | `entity.projectile.PersistentProjectileEntity` | invoker `isInGround()Z` (protected) |
| `OverlayPortalMixin` | `client.render.block.entity.EndPortalBlockEntityRenderer` | `render(Lnet/minecraft/block/entity/EndPortalBlockEntity;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;II)V` |
| `OverlayLivingMixin` | `client.render.entity.LivingEntityRenderer` | `setupTransforms(Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;FF)V` |
| `OverlayLivingMixin` | same | `getOverlay(Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;F)I` |
| `OverlayScreenFireMixin` | `client.gui.hud.InGameOverlayRenderer` | `renderFireOverlay(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;)V` |
| `OverlayXpMixin` | `client.render.entity.ExperienceOrbEntityRenderer` | `vertex(Lnet/minecraft/client/render/VertexConsumer;Lnet/minecraft/client/util/math/MatrixStack$Entry;FFIIIFFI)V` |
| `HorseStateMixin` | `client.render.entity.state.EntityRenderState` | adds rider observation only |
| `HorseRendererMixin` | `client.render.entity.EntityRenderer` | `updateRenderState(Lnet/minecraft/entity/Entity;Lnet/minecraft/client/render/entity/state/EntityRenderState;F)V` |
| `HorseModelMixin` | `client.render.entity.model.AbstractHorseEntityModel` | `setAngles(Lnet/minecraft/client/render/entity/state/LivingHorseEntityRenderState;)V`; shadow protected final `head:Lnet/minecraft/client/model/ModelPart;` |
| `OverlayFishingMixin` | `client.render.entity.FishingBobberEntityRenderer` | `render(Lnet/minecraft/client/render/entity/state/FishingBobberEntityState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V` |
| `OverlayFishingMixin` | same | `renderFishingLine(FFFLnet/minecraft/client/render/VertexConsumer;Lnet/minecraft/client/util/math/MatrixStack$Entry;FF)V` |
| `OverlayHudMixin` | `client.gui.hud.InGameHud` | `renderOverlay(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/util/Identifier;F)V` |
| `OverlayHudMixin` | same | `renderSpyglassOverlay(Lnet/minecraft/client/gui/DrawContext;F)V` |

XP color invocation: `Lnet/minecraft/client/render/VertexConsumer;color(IIII)Lnet/minecraft/client/render/VertexConsumer;`.

Fishing invocations: `Lnet/minecraft/client/render/RenderLayer;getLineStrip()Lnet/minecraft/client/render/RenderLayer;` and `Lnet/minecraft/client/render/VertexConsumer;color(I)Lnet/minecraft/client/render/VertexConsumer;`. Custom width is captured in the buffered layer's `RenderPhase.LineWidth`, so native draw-time state receives it. No transient enqueue-time GL line-width mutation is used.

Spyglass invocations: `Lnet/minecraft/client/gui/DrawContext;drawTexture(Ljava/util/function/Function;Lnet/minecraft/util/Identifier;IIFFIIII)V` redirects to its native ARGB overload. `Lnet/minecraft/client/gui/DrawContext;fill(Lnet/minecraft/client/render/RenderLayer;IIIIII)V` modifies argument **6**, the color, for all four margins. General overlay alpha is the only float argument in `renderOverlay`.

## Shields, container state and tooltip

| Owned mixin | Target class | Exact selector / field |
| --- | --- | --- |
| `LivingUseAccessor` | `entity.LivingEntity` | setters `activeItemStack:Lnet/minecraft/item/ItemStack;`, `itemUseTimeLeft:I` |
| `ModelNetworkMixin` | `client.network.ClientPlayNetworkHandler` | `onEntityStatus(Lnet/minecraft/network/packet/s2c/play/EntityStatusS2CPacket;)V` |
| `ModelNetworkMixin` | same | `onPlaySound(Lnet/minecraft/network/packet/s2c/play/PlaySoundS2CPacket;)V` |
| `ModelNetworkMixin` | same | `onPlaySoundFromEntity(Lnet/minecraft/network/packet/s2c/play/PlaySoundFromEntityS2CPacket;)V` |
| `ModelNetworkMixin` | same | `onInventory(Lnet/minecraft/network/packet/s2c/play/InventoryS2CPacket;)V` |
| `ModelNetworkMixin` | same | `onScreenHandlerSlotUpdate(Lnet/minecraft/network/packet/s2c/play/ScreenHandlerSlotUpdateS2CPacket;)V` |
| `ContainerComponentAccess` | `component.type.ContainerComponent` | `stacks:Lnet/minecraft/util/collection/DefaultedList;` |
| `ShulkerHandledScreenMixin` | `client.gui.screen.ingame.HandledScreen` | `drawMouseoverTooltip(Lnet/minecraft/client/gui/DrawContext;II)V`; shadows `focusedSlot:Lnet/minecraft/screen/slot/Slot;`, final `handler:Lnet/minecraft/screen/ScreenHandler;` |
| `ShulkerDrawContextMixin` | `client.gui.DrawContext` | `drawItemTooltip(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/item/ItemStack;II)V` |

Packet hooks run after vanilla's thread-admission and state processing. Shield tint is in the shared item-state wrapper above; it only wraps native held shields whose entity is a player. Both shulker tooltip injections have priority 1200 and cancel only after successful portable painting. Component `stream()` was inspected: it maps stack copies; the private-list accessor is required to preserve the source's reference snapshot semantics.
