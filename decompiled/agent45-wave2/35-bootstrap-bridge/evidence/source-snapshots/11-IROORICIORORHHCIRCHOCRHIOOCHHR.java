package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableSet.Builder;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalLongRef;
import com.mojang.authlib.EnvironmentParser;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.authlib.minecraft.SocialInteractionsService;
import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.properties.PropertyMap;
import com.mojang.authlib.services.MinecraftServicesDiscoveryService;
import com.mojang.authlib.services.MinecraftServicesFriendsService;
import com.mojang.authlib.yggdrasil.ProfileResult;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import com.mojang.authlib.yggdrasil.YggdrasilEnvironment;
import com.mojang.authlib.yggdrasil.YggdrasilFriendsService;
import com.mojang.blaze3d.TracyFrameCapture;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.DisplayData;
import com.mojang.blaze3d.platform.FramerateLimitTracker;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.TextInputManager;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.platform.Window.FramebufferSize;
import com.mojang.blaze3d.systems.GpuSurface;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.realmsclient.client.RealmsClient;
import com.mojang.realmsclient.gui.RealmsDataFetcher;
import com.mojang.renderpearl.api.device.SurfaceException;
import com.mojang.renderpearl.api.device.GpuSurface.Configuration;
import com.mojang.renderpearl.api.device.GpuSurface.PresentMode;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.HRHRHOIHHCROROIOIRHOCRRIROCIRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.HCCOHCHROCCHIOOHCORCHCOORICRIO;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CIICOCHROOOORCCICIOIOHIOCCROHR;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CRHHIICHIHHRROHRRHCORCOHRCHCIO;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.client.util.CICIRIHIHICHRCICCCHORCIHCORROO;
import com.moonsworth.lunar.client.util.CORIOICICHCORORHHHORRIROHHHIOI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.io.File;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import net.minecraft.SharedConstants;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.InactivityFpsLimit;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.Options;
import net.minecraft.client.ResourceLoadStateTracker;
import net.minecraft.client.TextureFilteringMethod;
import net.minecraft.client.Timer;
import net.minecraft.client.User;
import net.minecraft.client.ResourceLoadStateTracker.ReloadState;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.components.DebugScreenOverlay;
import net.minecraft.client.gui.components.debug.DebugScreenEntries;
import net.minecraft.client.gui.components.debug.DebugScreenEntryList;
import net.minecraft.client.gui.components.debugchart.ProfilerPieChart;
import net.minecraft.client.gui.components.toasts.ToastManager;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.render.pip.OversizedItemRenderer_v1_21_6;
import net.minecraft.client.gui.render.pip.OversizedItemRenderer_v26_1;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.GenericMessageScreen;
import net.minecraft.client.gui.screens.Overlay;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.ProgressScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.advancements.AdvancementsScreen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.client.gui.screens.options.VideoSettingsScreen;
import net.minecraft.client.gui.screens.social.PlayerSocialManager;
import net.minecraft.client.gui.screens.social.RemoteFriendListUpdateHandler;
import net.minecraft.client.gui.screens.worldselection.WorldOpenFlows;
import net.minecraft.client.main.GameConfig;
import net.minecraft.client.main.GameConfig.FolderData;
import net.minecraft.client.main.GameConfig.GameData;
import net.minecraft.client.main.GameConfig.UserData;
import net.minecraft.client.multiplayer.AccountProfileKeyPairManager;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.ProfileKeyPairManager;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.chat.report.AbuseReportSender;
import net.minecraft.client.multiplayer.chat.report.ReportingContext;
import net.minecraft.client.multiplayer.resolver.ResolvedServerAddress;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.client.multiplayer.resolver.ServerNameResolver;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.CoreShaders;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.GlobalSettingsUniform;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.RenderBuffers;
import net.minecraft.client.renderer.ShaderManager_v1_21_2;
import net.minecraft.client.renderer.ShaderManager_v26_3;
import net.minecraft.client.renderer.ShaderProgram;
import net.minecraft.client.renderer.ShaderManager_v1_21_2.CompilationException;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.debug.DebugRenderer;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.language.LanguageManager;
import net.minecraft.client.resources.model.ModelManager_v1_16_1;
import net.minecraft.client.resources.model.ModelManager_v1_19_3;
import net.minecraft.client.resources.model.sprite.AtlasManager.AtlasEntry;
import net.minecraft.client.resources.server.DownloadedPackSource;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.client.telemetry.ClientTelemetryManager;
import net.minecraft.core.RegistryAccess_v1_16_5;
import net.minecraft.core.RegistryAccess_v1_18_2;
import net.minecraft.core.RegistryAccess_v1_16_1.RegistryHolder;
import net.minecraft.core.RegistryAccess_v1_18_2.Frozen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.Services;
import net.minecraft.server.packs.AbstractPackResources;
import net.minecraft.server.packs.FilePackResources;
import net.minecraft.server.packs.FixedPathPackResources;
import net.minecraft.server.packs.FolderPackResources;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.VanillaPackResources;
import net.minecraft.server.packs.FilePackResources.FileResourcesSupplier;
import net.minecraft.server.packs.PathPackResources.PathResourcesSupplier;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackRepository_v1_16_1;
import net.minecraft.server.packs.repository.PackRepository_v1_16_5;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.server.packs.repository.Pack.ResourcesSupplier;
import net.minecraft.server.packs.resources.ReloadableResourceManager_v1_16_1;
import net.minecraft.server.packs.resources.ReloadableResourceManager_v1_18_2;
import net.minecraft.util.Mth;
import net.minecraft.util.Unit;
import net.minecraft.util.Util;
import net.minecraft.util.profiling.ProfileResults;
import net.minecraft.util.thread.ReentrantBlockableEventLoop;
import net.minecraft.util.thread.TaskScheduler;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.WorldOptions;
import net.minecraft.world.level.levelgen.presets.WorldPresets;
import net.minecraft.world.level.storage.LevelStorageSource;
import net.minecraft.world.level.storage.LevelStorageSource.LevelStorageAccess;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.sdl.SDLMouse;
import org.lwjgl.sdl.SDLVideo;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Minecraft.class})
public abstract class IROORICIORORHHCIRCHOCRHIOOCHHR
   extends ReentrantBlockableEventLoop<Runnable>
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @Shadow
   public Screen screen$v1_16_1;
   @Shadow
   public LocalPlayer player;
   @Shadow
   public MultiPlayerGameMode gameMode;
   @Shadow
   public ClientLevel level;
   @Shadow
   @Final
   public Font font;
   @Shadow
   @Final
   public Timer timer$v1_16_1;
   @Shadow
   @Final
   public TextureManager textureManager;
   @Shadow
   @Mutable
   @Final
   public User user;
   @Shadow
   @Final
   public File gameDirectory;
   @Shadow
   @Final
   public Window window;
   @Shadow
   @Final
   public GameRenderer gameRenderer;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Final
   @Shadow
   public DownloadedPackSource clientPackSource$v1_16_1;
   @Shadow
   @Nullable
   public Entity crosshairPickEntity;
   @Final
   @Shadow
   public Options options;
   @Shadow
   public Gui gui;
   @Shadow
   public ItemRenderer itemRenderer$v1_16_1;
   @Mutable
   @Final
   @Shadow
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   public ClientTelemetryManager telemetryManager$v1_19_3;
   @Shadow
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 14
   )
   public ReportingContext reportingContext$v1_19_2;
   @Unique
   private final Set<Object> lunar$gpuProfilingOwners = new ReferenceOpenHashSet();
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Unique
   private long lunar$frameTimeNs;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12
   )
   private GameConfig config;
   @Shadow
   public Overlay overlay$v1_16_1;
   @Unique
   private RenderTarget lunar$overrideRenderTarget;
   @Unique
   private Map<String, String> lunar$builtInPackNames = new HashMap<>();
   @Unique
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH lunar$spectatedEntity = null;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Unique
   public com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR lunar$itemRendererWrapper;
   @Unique
   private boolean lunar$reloadingPackRepoManually;
   @Unique
   @Nullable
   private UUID lunar$prefetchedProfileId;
   @Unique
   @Nullable
   private CompletableFuture<?> lunar$prefetchedProfile;
   @Shadow
   @Nullable
   public HitResult hitResult;
   @Shadow
   public static int fps;
   @Final
   @Shadow
   public LevelRenderer levelRenderer;
   @Mutable
   @Final
   @Shadow
   public PackRepository_v1_16_1 resourcePackRepository$v1_16_1;
   @Mutable
   @Final
   @Shadow
   public PackRepository_v1_16_5 resourcePackRepository$v1_16_5;
   @Final
   @Shadow
   public SoundManager soundManager;
   @Shadow
   public boolean pause;
   @Final
   @Shadow
   public ModelManager_v1_16_1 modelManager$v1_16_1;
   @Final
   @Shadow
   public ModelManager_v1_19_3 modelManager$v1_19_3;
   @Final
   @Shadow
   public KeyboardHandler keyboardHandler;
   @Final
   @Shadow
   public ParticleEngine particleEngine;
   @Final
   @Shadow
   public RenderBuffers renderBuffers$v1_16_1;
   @Shadow
   public boolean connectedToRealms$v1_16_1;
   @Final
   @Shadow
   public DebugRenderer debugRenderer$v1_16_1;
   @Final
   @Shadow
   public PropertyMap profileProperties$v1_16_1;
   @Final
   @Shadow
   public MinecraftSessionService minecraftSessionService$v1_16_1;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12
   )
   @Final
   @Shadow
   public Proxy proxy;
   @Final
   @Shadow
   public YggdrasilAuthenticationService authenticationService$v1_19_pre;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12
   )
   @Mutable
   @Final
   @Shadow
   public UserApiService userApiService$v1_18_1;
   @Mutable
   @Final
   @Shadow
   public ProfileKeyPairManager profileKeyPairManager$v1_19_pre;
   @Mutable
   @Final
   @Shadow
   public ProfileKeyPairManager profileKeyPairManager$v1_19_3;
   @Final
   @Shadow
   public VanillaPackResources vanillaPackResources$v1_19_3;
   @Shadow
   public volatile boolean running;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19,
      max = 39
   )
   @Mutable
   @Final
   @Shadow
   public CompletableFuture<ProfileResult> profileFuture$v1_20_2;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Mutable
   @Shadow
   @Final
   public CompletableFuture<com.mojang.authlib.services.ProfileResult> profileFuture$v26_3;
   @Shadow
   public long frameTimeNs$v1_19_3;
   @Final
   @Shadow
   public ResourceLoadStateTracker reloadStateTracker$v1_17_0;
   @Final
   @Shadow
   public static CompletableFuture<Unit> RESOURCE_RELOAD_INITIAL_TASK;
   @Shadow
   public BlockEntityRenderDispatcher blockEntityRenderDispatcher$v1_17_0;
   @Final
   @Shadow
   public net.minecraft.client.DeltaTracker.Timer timer$v1_21_0;
   @Final
   @Shadow
   public MouseHandler mouseHandler;
   @Shadow
   public int missTime;
   @Final
   @Shadow
   public TracyFrameCapture tracyFrameCapture$v1_21_2;
   @Final
   @Shadow
   public net.minecraft.client.DeltaTracker.Timer deltaTracker$v1_21_2;
   @Final
   @Shadow
   public ShaderManager_v1_21_2 shaderManager$v1_21_2;
   @Final
   @Shadow
   public FramerateLimitTracker framerateLimitTracker$v1_21_2;
   @Final
   @Shadow
   public ReloadableResourceManager_v1_18_2 resourceManager$v1_18_2;
   @Final
   @Shadow
   public ReloadableResourceManager_v1_16_1 resourceManager$v1_16_1;
   @Final
   @Shadow
   public Services services$v1_21_9;
   @Final
   @Shadow
   public boolean offlineDeveloperMode$v1_21_9;
   @Final
   @Shadow
   public ToastManager toast$v1_16_1;
   @Final
   @Shadow
   public ToastManager toastManager$v1_21_2;
   @Final
   @Shadow
   public DebugScreenEntryList debugEntries$v1_21_9;
   @Shadow
   public LevelStorageSource levelSource;
   @Shadow
   public ProfileResults fpsPieResults$v1_16_1;
   @Shadow
   public String debugPath$v1_16_1;
   @Final
   @Shadow
   public GpuSurface windowSurface$v26_2;
   @Mutable
   @Final
   @Shadow
   public RenderTarget mainRenderTarget$v1_16_1;
   @Shadow
   @Final
   public RemoteFriendListUpdateHandler remoteFriendListUpdateHandler$v26_2;
   @Mutable
   @Shadow
   public boolean windowSurfaceNeedsReconfiguring$v26_2;
   @Shadow
   public boolean surfaceIsInvalid$v26_2;
   @Shadow
   @Final
   public com.mojang.renderpearl.api.device.GpuSurface windowSurface$v26_3;
   @Shadow
   @Final
   public TextInputManager textInputManager$v26_1;
   @Unique
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI lunar$lastServerData;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   public IROORICIORORHHCIRCHOCRHIOOCHHR(String var1) {
      super(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   public IROORICIORORHHCIRCHOCRHIOOCHHR(String var1, boolean var2) {
      super(var1, var2);
   }

   @Shadow
   @Nullable
   public abstract ClientPacketListener getConnection();

   @Shadow
   public abstract void setScreen$v1_16_1(@Nullable Screen var1);

   @Shadow
   public abstract boolean isEnforceUnicode();

   @Shadow
   public abstract ServerData getCurrentServer();

   @Shadow
   public abstract EntityRenderDispatcher getEntityRenderDispatcher();

   @Shadow
   public abstract void destroy$v1_16_1();

   @Shadow
   public abstract RenderTarget getMainRenderTarget$v1_16_1();

   @Shadow
   public abstract void clearLevel$v1_16_1();

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 39
   )
   @Inject(
      method = {"<init>(Lnet/minecraft/client/main/GameConfig;)V"},
      at = {@At("TAIL")}
   )
   private void lunar$setGameConfig(GameConfig var1, CallbackInfo var2) {
      this.config = var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 39
   )
   @Inject(
      method = {"<init>"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/RenderSystem;initRenderer$v26_1(Lcom/mojang/blaze3d/systems/GpuDevice_v26_1;)V"
      )}
   )
   private void lunar$initMessage$v26_1(CallbackInfo var1) {
      System.out.println("LUNARCLIENT_STATUS_INIT");
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"<init>"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/RenderSystem;initRenderer$v26_3(Lcom/mojang/renderpearl/api/device/GpuDevice;)V"
      )}
   )
   private void lunar$initMessage$v26_3(CallbackInfo var1) {
      System.out.println("LUNARCLIENT_STATUS_INIT");
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"<init>(Lnet/minecraft/client/main/GameConfig;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Minecraft;framebufferSizeChanged$v26_2()V"
      )}
   )
   public void impl$init$end(GameConfig var1, CallbackInfo var2) {
      this.config = var1;
      this.impl$init();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Inject(
      method = {"run"},
      at = {@At("HEAD")}
   )
   public void impl$run(CallbackInfo var1) {
      this.impl$init();
   }

   @Unique
   private void impl$init() {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this);
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI().CCOCCIOOHHRRIICHOIIOHCOCHIRHHI();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26 && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 29) {
         try {
            this.shaderManager$v1_21_2
               .preloadForStartup$v1_21_2(
                  this.vanillaPackResources$v1_19_3.asProvider$v1_19_pre(), new ShaderProgram[]{CoreShaders.POSITION_TEX, CoreShaders.POSITION_COLOR}
               );
         } catch (IOException | CompilationException var8) {
            throw new RuntimeException("Could not preload shaders for loading UI", var8);
         }
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
         this.mainRenderTarget$v1_16_1.bindWrite$v1_16_1(true);
      }

      new com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.OCHHHRRCORHOOIICIROCOCIORICCOH.ORHIICHHOORORCHROCCICIIICCRHHI(
         this, (HRHRHOIHHCROROIOIRHOCRRIROCIRH)this.textureManager, this.window.getScreenWidth(), this.window.getScreenHeight()
      );
      new com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
      com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         "LUNARCLIENT_STATUS_STARTED", new Object[0]
      );
      com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR().HORCHRCOROIIICCIOHHIOCOHHOHROC();
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROIOHIOOCRRCROHIRIOHIRRRRHCRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .CORRIRRHIRHIHHRCRRRRIHRIRHICOH();
      Set var2 = var1.HCCCIOHHHICHHRCOIRHHCCOHRCOOIR().HHHOIHCHRHRROCHIHRIOHICIIHICIO();
      var2.add(PauseScreen.class);
      var2.add(VideoSettingsScreen.class);
      var2.add(OptionsScreen.class);
      var2.add(OptionsSubScreen.class);
      var2.add(AdvancementsScreen.class);
      Set var3 = var1.HRIOHIOOIOCHHRRHCOIIRRCCIHIOCH().HHHOIHCHRHRROCHIHRIOHICIIHICIO();
      var3.add(AbstractContainerScreen.class);
      long var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? this.window.handle$v1_21_9() : this.window.getWindow$v1_16_1();
      boolean var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40
         ? ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH)this.window)
            .bridge$isWindowFullscreen$v26_3()
         : this.window.isFullscreen$v1_16_1();
      if (var6
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
            .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
            .ICORHRICOORROCCHOOROCIHIHIROOO()) {
         boolean var7;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            var7 = (SDLVideo.SDL_GetWindowFlags(var4) & 16L) == 0L;
         } else {
            var7 = GLFW.glfwGetWindowAttrib(var4, 131077) != 0;
         }

         if (var7) {
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH)this.window)
               .bridge$setMode();
         }
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         this.resizeGui$v26_1();
      } else {
         this.resizeDisplay$v1_16_1();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Inject(
      method = {"runTick"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/RenderSystem;clear(IZ)V",
         ordinal = 0
      )}
   )
   private void lunar$startFrametime(boolean var1, CallbackInfo var2, @Share("frametime") LocalLongRef var3) {
      var3.set(Util.getNanos());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Inject(
      method = {"runTick"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/pipeline/RenderTarget;blitToScreen(II)V",
         shift = Shift.AFTER,
         ordinal = 0
      )}
   )
   private void lunar$endFrametime(boolean var1, CallbackInfo var2, @Share("frametime") LocalLongRef var3) {
      this.lunar$frameTimeNs = Util.getNanos() - var3.get();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({7})
   @Inject(
      method = {"<init>"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Minecraft;resizeDisplay()V"
      )}
   )
   private void preloadShaders(GameConfig var1, CallbackInfo var2) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HOHCICRCRCCOIHRHIRCRROIORCCHII()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0 -> {
         });
   }

   @Inject(
      method = {"destroy$v1_16_1", "exitWorldAndClose$v26_2"},
      at = {@At("HEAD")}
   )
   private void lunar$shutdownMinecraftApplet(CallbackInfo var1) {
      com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR().close();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Inject(
      method = {"setScreen$v1_16_1(Lnet/minecraft/client/gui/screens/Screen;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$setScreen(Screen var1, CallbackInfo var2) {
      if (var1 instanceof RCIRIOHCCOHCHIHOHIORCIIRCCIIOH) {
         com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR();
         boolean var4 = var3 == null || !var3.OIORRHORRCHIRHOIHCIIOHOORIIHIO();
         if (var4) {
            if (var3 != null
               && !com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OHHRHCOIOCHCOOOROOCHOIICCHOOIH()
               )
             {
               var3.HORCHRCOROIIICCIOHHIOCOHHOHROC();
            }

            var2.cancel();
            return;
         }
      }

      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR var5 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR(
                  (CRORHCOICCROICICCIOHROHOCIROOR)var1
               )
         );
      if (var5 != null && var5.isCancelled()) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"createTitle"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onCreateTitle(CallbackInfoReturnable<String> var1) {
      var1.setReturnValue(com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHOCIROHCHHHOHCICRIHOOHHIRCHC());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Inject(
      method = {"setScreen$v1_16_1(Lnet/minecraft/client/gui/screens/Screen;)V"},
      at = {@At("TAIL")}
   )
   private void lunar$postDisplayGuiScreen(Screen var1, CallbackInfo var2) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIORRIHHOHCOOOHRIIRORCORIIOIRH.class, () -> new CIORRIHHOHCOOOHRIIRORCORIIOIRH((CRORHCOICCROICICCIOHROHOCIROOR)var1));
   }

   public CRORHCOICCROICICCIOHROHOCIROOR bridge$getCurrentScreen() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39
         ? (CRORHCOICCROICICCIOHROHOCIROOR)this.gui.screen$v26_2
         : (CRORHCOICCROICICCIOHROHOCIROOR)this.screen$v1_16_1;
   }

   public CRORHCOICCROICICCIOHROHOCIROOR bridge$getCurrentScreenOrRewind() {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CIRCRIROCCCOORROOHCCCOIOCOICII();
      return var1 != null
         ? ((com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1.CRRRCHCHCRRHIHCIHCIRRCCIRORCHO()
               .get())
            .IHHOCORRHORIROOOCOICRRROOHIOCC()
            .OCRRHHOCIHHOHIHRHHCIRCRORRRIIC()
         : this.bridge$getCurrentScreen();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI bridge$getPlayer() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI)this.player;
   }

   public void bridge$setPlayer(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var1
   ) {
      this.player = (LocalPlayer)var1;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH bridge$getFontRenderer() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH)this.font;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.CCCRIROROCORHRRIIOCIOHRCROIOHH bridge$getResourceManager() {
      Object var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 11 ? this.resourceManager$v1_18_2 : this.resourceManager$v1_16_1;
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1;
   }

   public HRHRHOIHHCROROIOIRHOCRRIROCIRH bridge$getTextureManager() {
      return (HRHRHOIHHCROROIOIRHOCRRIROCIRH)this.textureManager;
   }

   public HCCOHCHROCCHIOOHCORCHCOORICRIO bridge$getSession() {
      return (HCCOHCHROCCHIOOHCORCHCOORICRIO)this.user;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI bridge$getGameRenderer() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI)this.gameRenderer;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI bridge$getRenderItem() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         if (this.lunar$itemRendererWrapper == null) {
            this.lunar$itemRendererWrapper = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
         }

         return this.lunar$itemRendererWrapper;
      } else {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)this.itemRenderer$v1_16_1;
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR bridge$getMcDefaultResourcePack() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)this.vanillaPackResources$v1_19_3
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)this.clientPackSource$v1_16_1
            .getVanillaPack$v1_16_1();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI bridge$getCurrentServerData() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)this.getCurrentServer();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI bridge$getSoundHandler() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI)this.soundManager;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH bridge$getShaderManager() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH)this.getShaderManager$v26_3()
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH)this.getShaderManager$v1_21_2();
   }

   public void bridge$loadWorld(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH var1
   ) {
      if (var1 == null) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            this.disconnect$v1_20_5(new ProgressScreen(true), false);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
            this.disconnect$v1_20_2();
         } else {
            this.clearLevel$v1_16_1();
         }
      } else {
         throw new IllegalArgumentException("Not done :'(");
      }
   }

   public void bridge$setWorldDirect(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH var1
   ) {
      this.level = (ClientLevel)var1;
   }

   public File bridge$getMcDataDir() {
      return this.gameDirectory;
   }

   public void bridge$displayScreen(CRORHCOICCROICICCIOHROHOCIROOR var1) {
      if (com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR() != null) {
         com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR().RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var1);
      }

      if (!RenderSystem.isOnRenderThread()) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            this.schedule$v1_21_2(() -> this.gui.setScreen$v26_2((Screen)var1));
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
            this.schedule$v1_21_2(() -> this.setScreen$v1_16_1((Screen)var1));
         } else {
            RenderSystem.recordRenderCall$v1_16_1(() -> this.setScreen$v1_16_1((Screen)var1));
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         this.gui.setScreen$v26_2((Screen)var1);
      } else {
         this.setScreen$v1_16_1((Screen)var1);
      }
   }

   public void bridge$setCurrentScreenSilent(CRORHCOICCROICICCIOHROHOCIROOR var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         this.gui.screen$v26_2 = (Screen)var1;
      } else {
         this.screen$v1_16_1 = (Screen)var1;
      }
   }

   public void bridge$openChat(String var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 32) {
         this.setScreen$v1_16_1(new ChatScreen(var1));
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 38) {
         this.setScreen$v1_16_1(new ChatScreen(var1, false));
      } else {
         this.gui.setScreen$v26_2(new ChatScreen(var1, false));
      }
   }

   public int bridge$displayWidth() {
      return this.window.getWidth();
   }

   public void bridge$setDisplayWidth(int var1) {
      this.window.framebufferWidth = var1;
   }

   public int bridge$displayHeight() {
      return this.window.getHeight();
   }

   public void bridge$setDisplayHeight(int var1) {
      this.window.framebufferHeight = var1;
   }

   public int bridge$logicalWidth() {
      return this.window.getScreenWidth();
   }

   public int bridge$logicalHeight() {
      return this.window.getScreenHeight();
   }

   public boolean bridge$unicode() {
      return this.isEnforceUnicode();
   }

   public void bridge$shutdownMinecraftApplet() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         this.stop();
      } else {
         this.destroy$v1_16_1();
      }
   }

   public int bridge$getGuiScale() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30 ? this.window.getGuiScale$v1_21_6() : (int)this.window.getGuiScale$v1_16_1();
   }

   public void bridge$setGuiScale(int var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         this.window
            .setGuiScale$v1_21_6(
               (int)com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHROOHRCHRHHHHROHIIOIRHCRROCR(
                  (double)this.window.calculateScale(var1, this.isEnforceUnicode())
               )
            );
      } else {
         this.window
            .setGuiScale$v1_16_1(
               com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHROOHRCHRHHHHROHIIOIRHCRROCR(
                  (double)this.window.calculateScale(var1, this.isEnforceUnicode())
               )
            );
      }
   }

   public void bridge$setRawGuiScale(int var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         this.window
            .setGuiScale$v1_21_6(
               (int)com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHROOHRCHRHHHHROHIIOIRHCRROCR(
                  (double)var1
               )
            );
      } else {
         this.window
            .setGuiScale$v1_16_1(
               com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHROOHRCHRHHHHROHIIOIRHCRROCR(
                  (double)var1
               )
            );
      }
   }

   public void bridge$updateFramebufferSize() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         this.resizeGui$v26_1();
      } else {
         this.resizeDisplay$v1_16_1();
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getClientPacketListener() {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getConnection();
      if (var1 == null
         && (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? this.gui.screen$v26_2 : this.screen$v1_16_1) instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI var2
         )
       {
         var1 = var2.bridge$getClientPacketListener();
      }

      return var1;
   }

   public void bridge$refreshResources() {
      this.reloadResourcePacks();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getEntityRenderDispatcher() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getEntityRenderDispatcher();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getBlockEntityRenderDispatcher() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.blockEntityRenderDispatcher$v1_17_0;
   }

   public IOCOIHRIHHRHORIIHRHHRRHRRIIOOI bridge$getTimer() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         return (IOCOIHRIHHRHORIIHRHHRRHRRIIOOI)this.deltaTracker$v1_21_2;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24
            ? (IOCOIHRIHHRHORIIHRHHRRHRRIIOOI)this.timer$v1_21_0
            : (IOCOIHRIHHRHORIIHRHHRRHRRIIOOI)this.timer$v1_16_1;
      }
   }

   public long bridge$getWindowId() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? this.window.handle$v1_21_9() : this.window.getWindow$v1_16_1();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH bridge$getWindow() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH)this.window;
   }

   public Optional<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH> bridge$getPointedEntity() {
      return Optional.ofNullable(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this.crosshairPickEntity
      );
   }

   public long bridge$getSystemTime() {
      return Util.getMillis();
   }

   public long bridge$getRealSystemTime() {
      return Util.getNanos() / 1000000L;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getGameSettings() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.options;
   }

   @Inject(
      method = {"tick()V"},
      at = {@At("HEAD")}
   )
   private void lunar$preRunTick(CallbackInfo var1) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIICOCHROOOORCCICIOIOHIOCCROHR.class, CIICOCHROOOORCCICIOIOHIOCCROHR::new);
      if (CIICOCHROOOORCCICIOIOHIOCCROHR.COCRCOIIHRICCCCROIRICIHOCIOHRR != 0 && CIICOCHROOOORCCICIOIOHIOCCROHR.COCRCOIIHRICCCCROIRICIHOCIOHRR % 20 == 0) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.class, IIRRCOIICHHCIOHHOOIOHIHIHHCHCR::new);
      }

      CIICOCHROOOORCCICIOIOHIOCCROHR.COCRCOIIHRICCCCROIRICIHOCIOHRR++;
   }

   @Inject(
      method = {"tick()V"},
      at = {@At("RETURN")}
   )
   private void lunar$postRunTick(CallbackInfo var1) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(CRHHIICHIHHRROHRRHCORCOHRCHCIO.class, CRHHIICHIHHRROHRRHCORCOHRCHCIO::new);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @WrapOperation(
      method = {"handleKeybinds()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;drop$v1_16_1(Z)Z"
      )},
      require = 0,
      expect = 0
   )
   private boolean impl$onRunTickDropItem$v1_16_1(LocalPlayer var1, boolean var2, Operation<Boolean> var3) {
      return (Boolean)var3.call(
         new Object[]{
            var1,
            OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
               .IICRHOHRIRRCOHIHICCCRRIHHOIIHI()
               .RHIIIHROHRCRHOIOICIHHCCRHRHRHI()
               .isKeyDown()
         }
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"handleKeybinds()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;dropItem$v26_3(Lnet/minecraft/client/player/LocalPlayer;Z)V"
      )},
      require = 0,
      expect = 0
   )
   private void impl$onRunTickDropItem$v26_3(MultiPlayerGameMode var1, LocalPlayer var2, boolean var3, Operation<Void> var4) {
      var4.call(
         new Object[]{
            var1,
            var2,
            OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
               .IICRHOHRIRRCOHIHICCCRRIHHOIIHI()
               .RHIIIHROHRCRHOIOICIHHCCRHRHRHI()
               .isKeyDown()
         }
      );
   }

   @WrapOperation(
      method = {"handleKeybinds()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;checkEntityPostEffect(Lnet/minecraft/world/entity/Entity;)V"
      )}
   )
   public void impl$runTick$loadEntityShader(GameRenderer var1, Entity var2, Operation<Void> var3) {
      if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().HRIICCCOHHHROOHCCCHICHRCHOCROI().isEnabled()
         && !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().OROIIOHRRORIRRICCIHIHHCCRRRRHH().isEnabled()) {
         var3.call(new Object[]{var1, var2});
      }
   }

   @Shadow
   @Nullable
   public abstract Entity getCameraEntity();

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getPlayerController() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.gameMode;
   }

   @Shadow
   public abstract boolean isWindowActive();

   @Shadow
   public abstract void run();

   @Shadow
   public abstract PropertyMap getProfileProperties$v1_16_1();

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12
   )
   @Shadow
   public abstract UserApiService createUserApiService$v1_18_1(YggdrasilAuthenticationService var1, GameConfig var2);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12
   )
   @Shadow
   public static UserApiService createUserApiService$v26_2(YggdrasilAuthenticationService var0, GameConfig var1) {
      throw new AssertionError();
   }

   @Shadow
   @Nullable
   public abstract IntegratedServer getSingleplayerServer();

   @Shadow
   public abstract void clearClientLevel$v1_20_2(Screen var1);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   @Shadow
   public abstract GameProfile getGameProfile$v1_20_2();

   @Shadow
   public abstract double getGpuUtilization$v1_19_pre();

   @Shadow
   public abstract void setCameraEntity(Entity var1);

   @Shadow
   public abstract LanguageManager getLanguageManager();

   @Shadow
   public abstract void handleKeybinds();

   @Shadow
   public abstract CompletableFuture<Void> reloadResourcePacks();

   @Shadow
   public abstract void disconnect$v1_20_2();

   @Shadow
   public abstract void resizeDisplay$v1_16_1();

   @Shadow
   public abstract void resizeGui$v26_1();

   @Shadow
   public abstract Window getWindow();

   @Shadow
   public abstract void disconnect$v1_20_5(Screen var1, boolean var2);

   @Shadow
   public abstract void pickBlock$v1_16_1();

   @Shadow
   public abstract void pickBlockOrEntity$v26_1();

   @Shadow
   public abstract ShaderManager_v1_21_2 getShaderManager$v1_21_2();

   @Shadow
   public abstract Component grabPanoramixScreenshot$v1_17_0(File var1, int var2, int var3);

   @Shadow
   public abstract Component grabPanoramixScreenshot$v1_21_6(File var1);

   @Shadow
   public abstract void disconnectWithSavingScreen$v1_21_6();

   @Shadow
   public abstract WorldOpenFlows createWorldOpenFlows$v1_19_pre();

   @Shadow
   public abstract void forceSetScreen$v1_16_1(Screen var1);

   @Shadow
   public abstract void loadLevel$v1_16_1(String var1);

   @Shadow
   public abstract boolean showOnlyReducedInfo();

   @Shadow
   public abstract void createLevel$v1_16_1(String var1, LevelSettings var2, RegistryHolder var3, WorldOptions var4);

   @Shadow
   public abstract void createLevel$v1_16_5(String var1, LevelSettings var2, net.minecraft.core.RegistryAccess_v1_16_5.RegistryHolder var3, WorldOptions var4);

   @Shadow
   public abstract void createLevel$v1_18_2(String var1, LevelSettings var2, RegistryAccess_v1_18_2 var3, WorldOptions var4);

   @Shadow
   public abstract void stop();

   @Shadow
   protected abstract SocialInteractionsService createSocialInteractions$v1_16_5(YggdrasilAuthenticationService var1, GameConfig var2);

   @Shadow
   public static UserApiService createUserApiService$v26_3(MinecraftServicesDiscoveryService var0, GameConfig var1) {
      throw new UnsupportedOperationException("Implemented via mixin");
   }

   @Shadow
   public abstract ShaderManager_v26_3 getShaderManager$v26_3();

   public int bridge$getDebugFPS() {
      return fps;
   }

   public float bridge$getFrametime() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15 ? (float)this.frameTimeNs$v1_19_3 / 1.0E9F : (float)this.lunar$frameTimeNs / 1.0E9F;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI bridge$getMainRenderTarget() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI)com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ROORCCCCHOCIOCOHRCIRRHHOIICHOC(),
            this.lunar$overrideRenderTarget
         )
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI)this.getMainRenderTarget$v1_16_1();
   }

   public void bridge$setMainRenderTarget(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI var1
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RORCHCRHRCIRHCHROIRCOCCICRHOIR)this.gameRenderer)
            .bridge$setMainRenderTarget$v26_2((RenderTarget)var1);
      } else {
         this.mainRenderTarget$v1_16_1 = (RenderTarget)var1;
      }
   }

   public CIHCCCICCIHOORHHIIORCHICRIROCI bridge$getGuiIngame() {
      return (CIHCCCICCIHOORHHIIORCHICRIROCI)this.gui;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$getRenderViewEntity() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this.getCameraEntity();
   }

   public void bridge$setRenderViewEntity(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1
   ) {
      this.setCameraEntity((Entity)var1);
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RCOORCCHCORROOCRICIICHHOIOROOI bridge$getLevelRenderer() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RCOORCCHCORROOCRICIICHHOIOROOI)this.levelRenderer;
   }

   public boolean bridge$isFullScreen() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40
         ? ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH)this.window)
            .bridge$isWindowFullscreen$v26_3()
         : this.window.isFullscreen$v1_16_1();
   }

   public void bridge$toggleFullscreen() {
      Screen var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? this.gui.screen$v26_2 : this.screen$v1_16_1;
      if (var1 == null) {
         com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI(
            new CORIOICICHCORORHHHORRIROHHHIOI(OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO())
         );
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         this.window.setFullscreen$v26_3(!this.window.fullscreen);
      } else {
         this.window.toggleFullScreen$v1_16_1();
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getEffectRenderer() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.particleEngine;
   }

   public boolean bridge$hasInGameFocus() {
      return this.isWindowActive();
   }

   public void bridge$setInGameFocus(boolean var1) {
      if (var1) {
         if (this.isWindowActive() && !this.mouseHandler.mouseGrabbed) {
            if (!CICIRIHIHICHRCICCCHORCIHCORROO.isMacos()) {
               KeyMapping.setAll();
            }

            this.mouseHandler.mouseGrabbed = true;
            this.mouseHandler.xpos = (double)this.getWindow().getScreenWidth() / 2.0;
            this.mouseHandler.ypos = (double)this.getWindow().getScreenHeight() / 2.0;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
               InputConstants.grabMouse$v26_3(this.getWindow(), this.mouseHandler.xpos, this.mouseHandler.ypos);
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
               InputConstants.grabOrReleaseMouse$v1_21_9(this.getWindow(), 212995, this.mouseHandler.xpos, this.mouseHandler.ypos);
            } else {
               InputConstants.grabOrReleaseMouse$v1_16_1(this.getWindow().getWindow$v1_16_1(), 212995, this.mouseHandler.xpos, this.mouseHandler.ypos);
            }

            this.missTime = 10000;
            this.mouseHandler.ignoreFirstMove = true;
         }
      } else {
         this.mouseHandler.releaseMouse();
      }
   }

   public void bridge$submit(Runnable var1) {
      this.execute(var1);
   }

   public void bridge$schedule(Runnable var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         this.schedule$v1_21_2(((TaskScheduler)this).wrapRunnable(var1));
      } else {
         this.tell$v1_16_1(this.wrapRunnable$v1_16_1(var1));
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Inject(
      method = {"setScreen$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;removed()V"
      )}
   )
   private void impl$event$onGuiClosed(Screen var1, CallbackInfo var2) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH(
                  (CRORHCOICCROICICCIOHROHOCIROOR)this.screen$v1_16_1, (CRORHCOICCROICICCIOHROHOCIROOR)var1
               )
         );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$getItemRenderer() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         if (this.lunar$itemRendererWrapper == null) {
            this.lunar$itemRendererWrapper = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
         }

         return this.lunar$itemRendererWrapper;
      } else {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this.itemRenderer$v1_16_1;
      }
   }

   public boolean bridge$isGamePaused() {
      return this.pause;
   }

   public boolean bridge$isDisplayActive() {
      return this.isWindowActive();
   }

   public boolean bridge$isDisplayCreated() {
      return this.window != null;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CRORHCOICCROICICCIOHROHOCIROOR bridge$getObjectMouseOver() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CRORHCOICCROICICCIOHROHOCIROOR)this.hitResult;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR bridge$getTextureMap() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR)this.modelManager$v1_19_3
            .atlasManager$v26_1
            .atlasById
            .values()
            .toArray()[0];
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR)this.modelManager$v1_19_3
            .atlasManager$v1_21_9
            .atlasById
            .values()
            .toArray()[0];
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15
            ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR)this.modelManager$v1_19_3
               .atlases$v1_19_3
               .atlases
               .values()
               .toArray()[0]
            : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR)this.modelManager$v1_16_1
               .atlases
               .atlases
               .values()
               .toArray()[0];
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR bridge$getTextureMapById(
      RROHRHCCHOHRRRCIOHHIICIRHRICCC var1
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         AtlasEntry var4 = (AtlasEntry)this.modelManager$v1_19_3.atlasManager$v26_1.atlasById.get((Identifier)var1);
         return var4 == null
            ? null
            : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR)var4.atlas;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         net.minecraft.client.resources.model.AtlasManager.AtlasEntry var3 = (net.minecraft.client.resources.model.AtlasManager.AtlasEntry)this.modelManager$v1_19_3
            .atlasManager$v1_21_9
            .atlasById
            .get((Identifier)var1);
         return var3 == null
            ? null
            : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR)var3.atlas;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         net.minecraft.client.resources.model.AtlasSet.AtlasEntry var2 = (net.minecraft.client.resources.model.AtlasSet.AtlasEntry)this.modelManager$v1_19_3
            .atlases$v1_19_3
            .atlases
            .get((Identifier)var1);
         return var2 == null
            ? null
            : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR)var2.atlas;
      } else {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR)this.modelManager$v1_16_1
            .atlases
            .atlases
            .get((Identifier)var1);
      }
   }

   public void bridge$setDisplayTitle(String var1) {
      this.window.setTitle(var1);
   }

   public void bridge$setRepeatEventsEnabled(boolean var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14 && this.keyboardHandler != null) {
         this.keyboardHandler.setSendRepeatsToGui$v1_16_1(var1);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Inject(
      method = {"setCurrentServer$v1_16_1"},
      at = {@At("TAIL")}
   )
   public void impl$setServerData(ServerData var1, CallbackInfo var2) {
      this.lunar$lastServerData = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)this.getCurrentServer();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI bridge$lastServerData() {
      return this.lunar$lastServerData;
   }

   public void bridge$setCurrentServer(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI var1
   ) {
      this.lunar$lastServerData = var1;
   }

   @Inject(
      method = {"resizeDisplay$v1_16_1", "resizeGui$v26_1"},
      at = {@At("TAIL")}
   )
   private void impl$onResizeDisplay(CallbackInfo var1) {
      if (com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR() != null) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(
                     this.window.getGuiScaledWidth(), this.window.getGuiScaledHeight()
                  )
            );
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IHCOHCICCORIIRCIRIORIICICHOIRC bridge$getRenderBuffers() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IHCOHCICCORIIRCIRIORIICICHOIRC)this.gameRenderer
            .renderBuffers$v26_2()
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IHCOHCICCORIIRCIRIORIICICHOIRC)this.renderBuffers$v1_16_1;
   }

   public Set<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR> bridge$xrayBlocks() {
      Builder var1 = ImmutableSet.builder();
      var1.add(
         new Block[]{
            Blocks.COAL_ORE,
            Blocks.IRON_ORE,
            Blocks.GOLD_ORE,
            Blocks.REDSTONE_ORE,
            Blocks.LAPIS_ORE,
            Blocks.DIAMOND_ORE,
            Blocks.EMERALD_ORE,
            Blocks.NETHER_QUARTZ_ORE,
            Blocks.GLOWSTONE,
            Blocks.CRAFTING_TABLE,
            Blocks.TORCH,
            Blocks.LADDER,
            Blocks.TNT,
            Blocks.COAL_BLOCK,
            Blocks.IRON_BLOCK,
            Blocks.GOLD_BLOCK,
            Blocks.DIAMOND_BLOCK,
            Blocks.CHEST,
            Blocks.TRAPPED_CHEST,
            Blocks.EMERALD_BLOCK,
            Blocks.REDSTONE_BLOCK,
            Blocks.LAPIS_BLOCK,
            Blocks.FIRE,
            Blocks.MOSSY_COBBLESTONE,
            Blocks.SPAWNER,
            Blocks.ENCHANTING_TABLE,
            Blocks.BOOKSHELF,
            Blocks.COMMAND_BLOCK,
            Blocks.LAVA,
            Blocks.WATER,
            Blocks.FURNACE,
            Blocks.NETHER_GOLD_ORE,
            Blocks.ANCIENT_DEBRIS
         }
      );
      var1.add(Blocks.END_PORTAL_FRAME);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         var1.add(
            new Block[]{
               Blocks.DEEPSLATE_DIAMOND_ORE$v1_17_0,
               Blocks.DEEPSLATE_IRON_ORE$v1_17_0,
               Blocks.DEEPSLATE_COPPER_ORE$v1_17_0,
               Blocks.DEEPSLATE_GOLD_ORE$v1_17_0,
               Blocks.DEEPSLATE_REDSTONE_ORE$v1_17_0,
               Blocks.DEEPSLATE_LAPIS_ORE$v1_17_0,
               Blocks.DEEPSLATE_EMERALD_ORE$v1_17_0,
               Blocks.COPPER_ORE$v1_17_0
            }
         );
      }

      return (Set<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR>)var1.build();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR bridge$getSelectedResourcePack() {
      List var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 6 ? this.resourcePackRepository$v1_16_1.selected : this.resourcePackRepository$v1_16_5.selected;
      return var1.stream()
         .filter(
            var0 -> {
               if (var0.getId().equals("vanilla")) {
                  return false;
               } else {
                  return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15
                     ? !com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        var0
                     )
                     : !com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        var0
                     );
               }
            }
         )
         .map(
            var0 -> (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var0
         )
         .filter(var0 -> !var0.bridge$isFabricModpack())
         .findFirst()
         .orElseGet(this::bridge$getMcDefaultResourcePack);
   }

   public List<File> bridge$getClientResourcePacksFiles() {
      return this.bridge$getPacks(true, List.of(PackSource.DEFAULT, PackSource.BUILT_IN));
   }

   public List<File> bridge$getServerResourcePacksFiles() {
      return this.bridge$getPacks(true, List.of(PackSource.SERVER));
   }

   public List<File> bridge$getAllBuiltInPacksFiles() {
      return this.bridge$getPacks(false, List.of(PackSource.BUILT_IN));
   }

   @Nullable
   public String bridge$getBuiltInPackName(String var1) {
      return this.lunar$builtInPackNames.get(var1);
   }

   @Unique
   private List<File> bridge$getPacks(boolean var1, List<PackSource> var2) {
      ArrayList var3 = new ArrayList();
      Collection var4;
      if (var1) {
         var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 6
            ? this.resourcePackRepository$v1_16_1.getSelectedPacks()
            : this.resourcePackRepository$v1_16_5.getSelectedPacks();
      } else {
         var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 6
            ? this.resourcePackRepository$v1_16_1.getAvailablePacks()
            : this.resourcePackRepository$v1_16_5.getAvailablePacks();
      }

      for (Pack var6 : var4) {
         if (!var6.getId().equals("lunar") && var2.contains(var6.getPackSource())) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 18) {
               PackResources var7 = var6.open$v1_16_1();
               if (var7 instanceof FilePackResources) {
                  FilePackResources var8 = (FilePackResources)var7;
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14) {
                     AbstractPackResources var11 = (AbstractPackResources)var8;
                     var3.add(var11.file$v1_16_1);
                     if (var6.getPackSource() == PackSource.BUILT_IN) {
                        this.lunar$builtInPackNames.put(var11.file$v1_16_1.getName(), var6.getId());
                     }
                  } else {
                     var3.add(var8.file$v1_19_3);
                     if (var6.getPackSource() == PackSource.BUILT_IN) {
                        this.lunar$builtInPackNames.put(var8.file$v1_19_3.getName(), var6.getId());
                     }
                  }
               } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14 && var7 instanceof FolderPackResources var9) {
                  var3.add(var9.file$v1_16_1);
               } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15 && var7 instanceof PathPackResources var10) {
                  var3.add(var10.root.toFile());
               }

               var7.close$v1_16_1();
            } else {
               ResourcesSupplier var15 = var6.resources$v1_19_3;
               if (var15 instanceof FileResourcesSupplier) {
                  FileResourcesSupplier var12 = (FileResourcesSupplier)var15;
                  var3.add(var12.content);
                  if (var6.getPackSource() == PackSource.BUILT_IN) {
                     this.lunar$builtInPackNames.put(var12.content.getName(), var6.getId());
                  }
               } else if (var6.resources$v1_19_3 instanceof PathResourcesSupplier var13) {
                  var3.add(var13.content.toFile());
               } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40 && var6.resources$v1_19_3 instanceof FixedPathPackResources var14) {
                  var14.rootPaths.forEach(var1x -> var3.add(var1x.toFile()));
               }
            }
         }
      }

      return var3;
   }

   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR> bridge$getAllSelectedPacks() {
      List var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 6 ? this.resourcePackRepository$v1_16_1.selected : this.resourcePackRepository$v1_16_5.selected;
      return var1.stream()
         .map(
            var0 -> (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var0
         )
         .collect(Collectors.toUnmodifiableList());
   }

   public Optional<InetSocketAddress> bridge$resolveAddress(String var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8
         ? ServerNameResolver.DEFAULT.resolveAddress(ServerAddress.parseString(var1)).map(ResolvedServerAddress::asInetSocketAddress)
         : com.moonsworth.lunar.client.IIHCRRRORCCHCOCRHOIHICRHROHRHO.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORICHHHIHRCRIHORRIRIRROOHOIRRO
            .OROIHROHIRIOOOCCICOOOICHRCOCHI(
               com.moonsworth.lunar.client.IIHCRRRORCCHCOCRHOIHICRHROHRHO.ORHIICHHOORORCHROCCICIIICCRHHI.CCICOIHRCOCHOCCIHHIIRHHOIOCRCO(var1)
            )
            .map(com.moonsworth.lunar.client.IIHCRRRORCCHCOCRHOIHICRHROHRHO.OROIHROHIRIOOOCCICOOOICHRCOCHI::COCHOIORCOROHRIORIIHCHRCHIRHRR);
   }

   public void bridge$connect(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI var1,
      CRORHCOICCROICICCIOHROHOCIROOR var2
   ) {
      ServerData var3 = (ServerData)var1;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         String var4 = var3.ip;
         int var5 = 25565;
         int var6 = var3.ip.indexOf(58);
         if (var6 > 0) {
            var4 = var3.ip.substring(0, var6);
            var5 = Integer.parseInt(var3.ip.substring(var6 + 1));
         }

         ServerAddress var7 = new ServerAddress(var4, var5);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
            ConnectScreen.startConnecting$v1_20_5((Screen)var2, (Minecraft)this, var7, var3, false, null);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
            ConnectScreen.startConnecting$v1_20_0((Screen)var2, (Minecraft)this, var7, var3, false);
         } else {
            ConnectScreen.startConnecting$v1_17_0((Screen)var2, (Minecraft)this, var7, var3);
         }
      } else {
         this.setScreen$v1_16_1(new ConnectScreen((Screen)var2, (Minecraft)this, var3));
      }
   }

   public boolean bridge$isConnectedToRealms() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 19) {
         return this.connectedToRealms$v1_16_1;
      } else {
         ServerData var1 = this.getCurrentServer();
         return var1 != null && var1.isRealm$v1_20_2();
      }
   }

   public void bridge$updateDisplay() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HRRCIIICROHOCCIROHORHCIOCRIRHC()
            .clear();
         RenderSystem.getDevice$v26_3().createCommandEncoder().submit();
         if (this.windowSurface$v26_3.isAcquired()) {
            this.windowSurface$v26_3.present();
         }

         RenderSystem.getDynamicUniforms$v26_3().reset();
         this.levelRenderer.endFrame$v1_21_6();
         this.window.updateFullscreenIfChanged$v26_1();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HRRCIIICROHOCCIROHORHCIOCRIRHC()
            .clear();
         RenderSystem.getDevice$v26_1().createCommandEncoder().submit$v26_2();
         if (this.windowSurface$v26_2.isAcquired()) {
            this.windowSurface$v26_2.present();
         }

         RenderSystem.getDynamicUniforms$v1_21_6().reset();
         this.levelRenderer.endFrame$v1_21_6();
         this.window.updateFullscreenIfChanged$v26_1();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         RenderSystem.flipFrame$v26_1(this.tracyFrameCapture$v1_21_2);
         this.window.updateFullscreenIfChanged$v26_1();
         if (this.window.isResized$v26_1()) {
            OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
               .bridge$getGameRenderer()
               .bridge$resize(this.window.getWidth(), this.window.getHeight());
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         this.window.updateDisplay$v1_21_2(this.tracyFrameCapture$v1_21_2);
      } else {
         this.window.updateDisplay$v1_16_1();
      }
   }

   public void bridge$prepareWindowSurface() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         if (this.windowSurface$v26_3.isAcquired()) {
            return;
         }

         if (this.windowSurface$v26_3.currentConfiguration().isEmpty()) {
            FramebufferSize var1 = this.window.queryFramebufferSize$v26_3();
            PresentMode var2 = PresentMode.getSupportedVsyncMode(
               this.windowSurface$v26_3.supportedPresentModes(), (Boolean)this.options.enableVsync$v1_19_pre().get()
            );

            try {
               this.windowSurface$v26_3.configure(new Configuration(var1.width(), var1.height(), var2));
               this.windowSurfaceNeedsReconfiguring$v26_2 = false;
               this.surfaceIsInvalid$v26_2 = false;
            } catch (IllegalStateException | SurfaceException var9) {
               return;
            }
         }

         try {
            this.windowSurface$v26_3.acquireNextTexture();
         } catch (IllegalStateException | SurfaceException var8) {
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
         if (this.windowSurface$v26_2.isAcquired()) {
            return;
         }

         if (this.windowSurface$v26_2.currentConfiguration().isEmpty()) {
            int[] var10 = new int[]{0};
            int[] var11 = new int[]{0};
            GLFW.glfwGetFramebufferSize(this.window.handle$v1_21_9(), var10, var11);
            if (var10[0] == 0 || var11[0] == 0) {
               return;
            }

            boolean var3 = (Boolean)this.options.enableVsync$v1_19_pre().get();
            com.mojang.blaze3d.systems.GpuSurface.PresentMode var4 = com.mojang.blaze3d.systems.GpuSurface.PresentMode.getSupportedVsyncMode(
               this.windowSurface$v26_2.supportedPresentModes(), var3
            );

            try {
               this.windowSurface$v26_2.configure(new com.mojang.blaze3d.systems.GpuSurface.Configuration(var10[0], var11[0], var4));
               this.windowSurfaceNeedsReconfiguring$v26_2 = false;
               this.surfaceIsInvalid$v26_2 = false;
            } catch (IllegalStateException | com.mojang.blaze3d.systems.SurfaceException var7) {
               return;
            }
         }

         try {
            this.windowSurface$v26_2.acquireNextTexture();
         } catch (IllegalStateException | com.mojang.blaze3d.systems.SurfaceException var6) {
         }
      }
   }

   public void bridge$prepareSplashUniforms() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         GlobalSettingsUniform var1 = this.gameRenderer.globalSettingsUniform$v1_21_6;
         int var2 = this.window.getWidth();
         int var3 = this.window.getHeight();
         double var4 = (Double)this.options.glintStrength$v1_19_4().get();
         int var6 = (Integer)this.options.menuBackgroundBlurriness$v1_21_0().get();
         boolean var7 = this.options.textureFiltering$v1_21_11().get() == TextureFilteringMethod.RGSS;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            var1.update$v26_3(var2, var3, var4, 0L, 0.0F, var6, Vec3.ZERO, var7);
         } else {
            var1.update$v26_1(var2, var3, var4, 0L, DeltaTracker.ZERO, var6, Vec3.ZERO, var7);
         }
      }
   }

   public boolean bridge$isWindowFocused() {
      return Minecraft.getInstance().isWindowActive();
   }

   public boolean bridge$isFpsLimited() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
         return false;
      } else if (this.window.isIconified$v1_21_2()) {
         return true;
      } else {
         InactivityFpsLimit var1 = (InactivityFpsLimit)this.options.inactivityFpsLimit$v1_21_2().get();
         if (var1 == InactivityFpsLimit.AFK) {
            long var2 = Util.getMillis() - this.framerateLimitTracker$v1_21_2.latestInputTime;
            if (var2 > 600000L) {
               return this.framerateLimitTracker$v1_21_2.framerateLimit > 10;
            }

            if (var2 > 60000L) {
               return this.framerateLimitTracker$v1_21_2.framerateLimit > 30;
            }
         }

         return false;
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.CRROROCORRCIRRHIIORHICIRIHICIH bridge$getSkinManager() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.CRROROCORRCIRRHIIORHICIRIHICIH)((Minecraft)this)
         .getSkinManager();
   }

   public boolean bridge$renderChunkBorder() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33
         ? this.debugEntries$v1_21_9.isCurrentlyEnabled(DebugScreenEntries.CHUNK_BORDERS)
         : this.debugRenderer$v1_16_1.renderChunkborder$v1_16_1;
   }

   public void bridge$setRenderChunkBorder(boolean var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         if (this.debugEntries$v1_21_9.isCurrentlyEnabled(DebugScreenEntries.CHUNK_BORDERS) != var1) {
            this.debugEntries$v1_21_9.toggleStatus(DebugScreenEntries.CHUNK_BORDERS);
         }
      } else if (this.debugRenderer$v1_16_1 != null) {
         this.debugRenderer$v1_16_1.renderChunkborder$v1_16_1 = var1;
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH bridge$getWorld() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH)this.level;
   }

   public PropertyMap bridge$getProfileProperties() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         return this.getGameProfile$v1_20_2().properties();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
         try {
            return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI(
               this.getGameProfile$v1_20_2()
            );
         } catch (Exception var2) {
            com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
               "Accounts", "Failed to download profile properties: " + var2.getMessage(), new Object[0]
            );
            return PropertyMap.EMPTY;
         }
      } else {
         return this.getProfileProperties$v1_16_1();
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI bridge$getSessionService() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI)this.services$v1_21_9
            .sessionService$v26_3();
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33
            ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI)this.services$v1_21_9
               .sessionService$v1_19_pre()
            : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI)this.minecraftSessionService$v1_16_1;
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIICOCHROOOORCCICIOIOHIOCCROHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getIntegratedServer() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIICOCHROOOORCCICIOIOHIOCCROHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getSingleplayerServer();
   }

   public boolean bridge$isRunning() {
      return this.running;
   }

   public void bridge$setSession(HCCOHCHROCCHIOOHCORCHCOORICRIO var1) {
      Minecraft var2 = (Minecraft)this;
      User var3 = this.user;
      this.user = (User)var1;
      if (var1 != null) {
         com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            "Setting user: " + this.user.getName(), new Object[0]
         );
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            this.profileFuture$v26_3 = this.lunar$getProfile(this.user.getProfileId$v1_19_2());
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
            this.profileFuture$v1_20_2 = this.lunar$getProfile(this.user.getProfileId$v1_19_2());
         } else {
            this.profileProperties$v1_16_1.clear();
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null) {
            OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().RHCIRCIHHHIORORHORCHCOIHCRHRHR((HCCOHCHROCCHIOOHCORCHCOORICRIO)var3);
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
            GameConfig var4;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
               var4 = new GameConfig(
                  UserData.newInstance$v1_21_9(this.user, this.proxy),
                  this.config.display,
                  this.config.location,
                  this.config.game,
                  this.config.quickPlay$v1_20_0
               );
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
               var4 = new GameConfig(
                  UserData.newInstance$v1_16_1(this.user, this.config.user.userProperties$v1_16_1, this.bridge$getProfileProperties(), this.proxy),
                  this.config.display,
                  this.config.location,
                  this.config.game,
                  this.config.quickPlay$v1_20_0
               );
            } else {
               var4 = new GameConfig(
                  UserData.newInstance$v1_16_1(this.user, this.config.user.userProperties$v1_16_1, this.profileProperties$v1_16_1, this.proxy),
                  this.config.display,
                  this.config.location,
                  this.config.game,
                  this.config.server$v1_16_1
               );
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
               MinecraftServicesDiscoveryService var5 = this.offlineDeveloperMode$v1_21_9
                  ? MinecraftServicesDiscoveryService.createOffline(this.proxy)
                  : MinecraftServicesDiscoveryService.create(this.proxy);
               this.userApiService$v1_18_1 = createUserApiService$v26_3(var5, var4);
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
               YggdrasilAuthenticationService var10 = this.offlineDeveloperMode$v1_21_9
                  ? YggdrasilAuthenticationService.createOffline(this.proxy)
                  : new YggdrasilAuthenticationService(this.proxy);
               this.userApiService$v1_18_1 = createUserApiService$v26_2(var10, var4);
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
               YggdrasilAuthenticationService var11 = this.offlineDeveloperMode$v1_21_9
                  ? YggdrasilAuthenticationService.createOffline(this.proxy)
                  : new YggdrasilAuthenticationService(this.proxy);
               this.userApiService$v1_18_1 = this.createUserApiService$v1_18_1(var11, var4);
            } else {
               this.userApiService$v1_18_1 = this.createUserApiService$v1_18_1(this.authenticationService$v1_19_pre, var4);
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
               this.profileKeyPairManager$v1_19_3 = ProfileKeyPairManager.create(this.userApiService$v1_18_1, this.user, this.gameDirectory.toPath());
            } else {
               UUID var12;
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
                  var12 = this.user.getProfileId$v1_19_2();
               } else {
                  var12 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     this.user.getGameProfile$v1_16_1()
                  );
               }

               this.profileKeyPairManager$v1_19_pre = (ProfileKeyPairManager)(
                  new AccountProfileKeyPairManager(this.userApiService$v1_18_1, var12, this.gameDirectory.toPath())
               );
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 14) {
               RealmsClient var13 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29
                  ? RealmsClient.getOrCreate$v1_21_5(var2)
                  : RealmsClient.create$v1_19_2(var2);
               RealmsDataFetcher var6 = new RealmsDataFetcher(var13);
               ((IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)this).bridge$setRealmsDataFetcher$v1_19_2(var6);
            }
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
               this.remoteFriendListUpdateHandler$v26_2.close();
               MinecraftServicesDiscoveryService var7 = MinecraftServicesDiscoveryService.create(this.proxy, this.offlineDeveloperMode$v1_21_9);
               MinecraftServicesFriendsService var14 = new MinecraftServicesFriendsService(this.user.getAccessToken(), var2.proxy, var7);
               ((IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var2).bridge$setRemoteFriendListUpdateHandler$v26_2(new RemoteFriendListUpdateHandler(var14, var2));
               ((IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var2)
                  .bridge$setPlayerSocialManager$v1_16_5(
                     new PlayerSocialManager(var2, var2.userApiService$v1_18_1, var14, var2.remoteFriendListUpdateHandler$v26_2)
                  );
               if (var2.playerSocialManager$v1_16_5.isFriendListEnabled$v26_2()) {
                  var2.remoteFriendListUpdateHandler$v26_2.start();
               }
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
               this.remoteFriendListUpdateHandler$v26_2.close();
               YggdrasilFriendsService var8 = new YggdrasilFriendsService(
                  this.user.getAccessToken(), var2.proxy, EnvironmentParser.getEnvironmentFromProperties().orElse(YggdrasilEnvironment.PROD.getEnvironment())
               );
               ((IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var2).bridge$setRemoteFriendListUpdateHandler$v26_2(new RemoteFriendListUpdateHandler(var8, var2));
               ((IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var2)
                  .bridge$setPlayerSocialManager$v1_16_5(
                     new PlayerSocialManager(var2, var2.userApiService$v1_18_1, var8, var2.remoteFriendListUpdateHandler$v26_2)
                  );
               if (var2.playerSocialManager$v1_16_5.isFriendListEnabled$v26_2()) {
                  var2.remoteFriendListUpdateHandler$v26_2.start();
               }
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 10) {
               ((IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var2).bridge$setPlayerSocialManager$v1_16_5(new PlayerSocialManager(var2, var2.userApiService$v1_18_1));
            } else {
               GameConfig var9 = new GameConfig(
                  new UserData(this.user, null, null, null),
                  (DisplayData)null,
                  (FolderData)null,
                  (GameData)null,
                  (net.minecraft.client.main.GameConfig.ServerData)null
               );
               ((IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var2)
                  .bridge$setSocialInteractionsService$v1_16_5(this.createSocialInteractions$v1_16_5(new YggdrasilAuthenticationService(Proxy.NO_PROXY), var9));
               ((IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var2)
                  .bridge$setPlayerSocialManager$v1_16_5(new PlayerSocialManager(var2, var2.socialInteractionsService$v1_16_5));
            }
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 14 && this.reportingContext$v1_19_2 != null) {
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.reportingContext$v1_19_2)
               .bridge$setSender(AbuseReportSender.create(this.reportingContext$v1_19_2.environment, this.userApiService$v1_18_1));
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
            if (this.telemetryManager$v1_19_3 != null) {
               this.telemetryManager$v1_19_3.close$v1_19_3();
            }

            this.telemetryManager$v1_19_3 = new ClientTelemetryManager(var2, this.userApiService$v1_18_1, this.user);
         }
      }
   }

   @Nullable
   public CompletableFuture<?> bridge$prefetchProfile(UUID var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 19) {
         return null;
      } else {
         this.lunar$prefetchedProfileId = var1;
         this.lunar$prefetchedProfile = this.lunar$fetchProfile(var1);
         return this.lunar$prefetchedProfile;
      }
   }

   public void bridge$discardPrefetchedProfile() {
      this.lunar$prefetchedProfileId = null;
      this.lunar$prefetchedProfile = null;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   @Unique
   private <T> CompletableFuture<T> lunar$getProfile(UUID var1) {
      CompletableFuture var2 = var1.equals(this.lunar$prefetchedProfileId) ? this.lunar$prefetchedProfile : null;
      this.lunar$prefetchedProfileId = null;
      this.lunar$prefetchedProfile = null;
      return var2 != null ? var2 : this.lunar$fetchProfile(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   @Unique
   private CompletableFuture<?> lunar$fetchProfile(UUID var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40
         ? CompletableFuture.supplyAsync(() -> this.services$v1_21_9.sessionService$v26_3().fetchProfile(var1, true), Util.nonCriticalIoPool$v1_21_2().service)
         : CompletableFuture.supplyAsync(
            () -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33
                  ? this.services$v1_21_9.sessionService$v1_19_pre().fetchProfile(var1, true)
                  : this.minecraftSessionService$v1_16_1.fetchProfile(var1, true),
            OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26 ? Util.nonCriticalIoPool$v1_21_2().service : Util.ioPool$v1_18_1()
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 18
   )
   @Redirect(
      method = {"runTick"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Options;renderDebug$v1_16_1:Z"
      )}
   )
   private boolean lunar$enableProfiling$v1_19_pre(Options var1) {
      return var1.renderDebug$v1_16_1 || !this.lunar$gpuProfilingOwners.isEmpty();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19,
      max = 32
   )
   @Redirect(
      method = {"runTick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/DebugScreenOverlay;showDebugScreen$v1_20_2()Z"
      )}
   )
   private boolean lunar$enableProfiling$v1_20_2(DebugScreenOverlay var1) {
      return var1.showDebugScreen$v1_20_2() || !this.lunar$gpuProfilingOwners.isEmpty();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @Redirect(
      method = {"runTick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/debug/DebugScreenEntryList;isCurrentlyEnabled(Lnet/minecraft/resources/Identifier;)Z"
      )}
   )
   private boolean lunar$enableProfiling$v1_21_9(DebugScreenEntryList var1, Identifier var2) {
      return var1.isCurrentlyEnabled(var2) || !this.lunar$gpuProfilingOwners.isEmpty();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Redirect(
      method = {"renderFrame$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/debug/DebugScreenEntryList;isCurrentlyEnabled(Lnet/minecraft/resources/Identifier;)Z"
      )}
   )
   private boolean lunar$enableProfiling$v26_1(DebugScreenEntryList var1, Identifier var2) {
      return var1.isCurrentlyEnabled(var2) || !this.lunar$gpuProfilingOwners.isEmpty();
   }

   public float bridge$getGpuUtilization() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12 ? (float)this.getGpuUtilization$v1_19_pre() : -1.0F;
   }

   public void bridge$enableGpuProfiling(Object var1) {
      this.lunar$gpuProfilingOwners.add(var1);
   }

   public void bridge$disableGpuProfiling(Object var1) {
      this.lunar$gpuProfilingOwners.remove(var1);
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getLanguageManager() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getLanguageManager();
   }

   public boolean bridge$areResourcesLoaded() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8) {
         return RESOURCE_RELOAD_INITIAL_TASK.isDone();
      } else {
         ReloadState var1 = this.reloadStateTracker$v1_17_0.reloadState;
         return var1 != null && var1.finished || !this.bridge$hasOverlay();
      }
   }

   public boolean bridge$hasOverlay() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? this.gui.overlay$v26_2 != null : this.overlay$v1_16_1 != null;
   }

   public void bridge$processKeyboardAndMouse() {
      this.handleKeybinds();
   }

   public int bridge$getCreativeTab() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14
         ? CreativeModeInventoryScreen.selectedTab$v1_16_1
         : CreativeModeTabs.allTabs().indexOf(CreativeModeInventoryScreen.selectedTab$v1_19_3);
   }

   public void bridge$setCreativeTab(int var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14) {
         CreativeModeInventoryScreen.selectedTab$v1_16_1 = var1;
      } else {
         CreativeModeInventoryScreen.selectedTab$v1_19_3 = (CreativeModeTab)CreativeModeTabs.allTabs().get(var1);
      }
   }

   public void bridge$clearLevel() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         this.disconnectWithSavingScreen$v1_21_6();
      } else {
         Component var1 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
            .OCRRCCIOIOHIIICHIHRCOOHRORHIOI("menu.savingLevel");
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
            Minecraft.getInstance().disconnect$v1_20_2(new GenericMessageScreen(var1));
         } else {
            Minecraft.getInstance().clearLevel$v1_16_1(new GenericMessageScreen(var1));
         }
      }
   }

   public void bridge$processRewindTick() {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIICOCHROOOORCCICIOIOHIOCCROHR.class, CIICOCHROOOORCCICIOIOHIOCCROHR::new);
      if (CIICOCHROOOORCCICIOIOHIOCCROHR.COCRCOIIHRICCCCROIRICIHOCIOHRR != 0 && CIICOCHROOOORCCICIOIOHIOCCROHR.COCRCOIIHRICCCCROIRICIHOCIOHRR % 20 == 0) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.class, IIRRCOIICHHCIOHHOOIOHIHIHHCHCR::new);
      }

      CIICOCHROOOORCCICIOIOHIOCCROHR.COCRCOIIHRICCCCROIRICIHOCIOHRR++;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 20 && this.level != null && !this.pause) {
         this.level.tickRateManager$v1_20_3().tick();
      }

      boolean var1 = this.level == null || OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 20 && this.level.tickRateManager$v1_20_3().runsNormally();
      if (var1) {
         this.textureManager.tick();
      }

      if (this.level != null) {
         if (!this.pause) {
            this.gameRenderer.tick();
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 33) {
               this.levelRenderer.tick$v1_16_1();
            }

            this.level.tickEntities();
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
               this.level.tickBlockEntities();
            }
         }

         this.level.tick(() -> true);
         if (!this.pause && var1) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
               this.level.animateTick(this.player.getBlockX$v1_17_0(), this.player.getBlockY$v1_17_0(), this.player.getBlockZ$v1_17_0());
            } else {
               this.level.animateTick(Mth.floor(this.player.getX()), Mth.floor(this.player.getY()), Mth.floor(this.player.getZ()));
            }

            this.particleEngine.tick();
         }
      }
   }

   public void bridge$focusWindow() {
      if (this.window != null) {
         long var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? this.window.handle$v1_21_9() : this.window.getWindow$v1_16_1();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            SDLVideo.SDL_RaiseWindow(var1);
         } else {
            GLFW.glfwFocusWindow(var1);
         }
      }
   }

   public void bridge$resizeDisplay() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         this.resizeGui$v26_1();
      } else {
         this.bridge$setGuiScale(this.bridge$getGameSettings().bridge$getGuiScale());
      }
   }

   public void bridge$pickBlock() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         this.pickBlockOrEntity$v26_1();
      } else {
         this.pickBlock$v1_16_1();
      }
   }

   public void bridge$waitOnAllChunksRendering() {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR()
         .ifPresent(var1 -> var1.waitOnAllChunksRendering(this));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   @Inject(
      method = {"getMainRenderTarget$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderTargetOverride(CallbackInfoReturnable<RenderTarget> var1) {
      if (this.lunar$overrideRenderTarget != null) {
         var1.setReturnValue(this.lunar$overrideRenderTarget);
      }
   }

   @Inject(
      method = {"reloadResourcePacks"},
      at = {@At("RETURN")}
   )
   private void lunar$reloadResourcePacks(CallbackInfoReturnable<CompletableFuture<Void>> var1) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.class, () -> new HHCOIIRRIHCRORHHOIOOCHHHCHCCRH((CompletableFuture)var1.getReturnValue())
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 35
   )
   @Inject(
      method = {"reloadResourcePacks"},
      at = {@At("RETURN")}
   )
   private void lunar$fixPacksMemoryLeak$v1_21_6(CallbackInfoReturnable<CompletableFuture<Void>> var1) {
      Minecraft var2 = Minecraft.getInstance();
      GuiRenderer var3 = var2.gameRenderer.guiRenderer$v1_21_6;
      ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3)
         .bridge$invalidateItemAtlas();

      for (OversizedItemRenderer_v1_21_6 var5 : var3.oversizedItemRenderers$v1_21_6.values()) {
         var5.invalidateTexture();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"reloadResourcePacks"},
      at = {@At("RETURN")}
   )
   private void lunar$fixPacksMemoryLeak$v26_1(CallbackInfoReturnable<CompletableFuture<Void>> var1) {
      Minecraft var2 = Minecraft.getInstance();
      GuiRenderer var3 = var2.gameRenderer.guiRenderer$v1_21_6;
      ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3)
         .bridge$invalidateItemAtlas();

      for (OversizedItemRenderer_v26_1 var5 : var3.oversizedItemRenderers$v26_1.values()) {
         var5.invalidateTexture();
      }
   }

   public void bridge$overrideMainRenderTarget(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI var1,
      boolean var2,
      boolean var3
   ) {
      RenderTarget var4 = (RenderTarget)var1;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         if (var4
            == com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ROORCCCCHOCIOCOHRCIRRHHOIICHOC()
            )
          {
            var4 = null;
         }

         if (var4 != null && this.lunar$overrideRenderTarget == null) {
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ICCIRRCOCHIOOHHCIOOOOHCHOORHIO();
         } else if (var4 == null && this.lunar$overrideRenderTarget != null) {
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CRORHOHHHRIHRCHORIOIOCHRROHCHH();
         }
      }

      this.lunar$overrideRenderTarget = var4;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28 && (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25 || var2)) {
         if (this.lunar$overrideRenderTarget != null) {
            this.lunar$overrideRenderTarget.bindWrite$v1_16_1(true);
         } else {
            this.mainRenderTarget$v1_16_1.bindWrite$v1_16_1(var2);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   public void bridge$makePanorama(File var1, int var2, int var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         this.grabPanoramixScreenshot$v1_21_6(var1);
      } else {
         this.grabPanoramixScreenshot$v1_17_0(var1, var2, var3);
      }
   }

   public int bridge$getProtocolVersion() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7
         ? SharedConstants.getProtocolVersion$v1_16_5()
         : SharedConstants.CURRENT_VERSION$v1_16_1.getProtocolVersion();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$getSpectatedEntity() {
      return this.lunar$spectatedEntity;
   }

   public void bridge$setSpectatedEntity(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1) {
      this.lunar$spectatedEntity = var1;
   }

   public void bridge$joinWorld(
      String var1,
      String var2,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RCOORCCHCORROOCRICIICHHOIOROOI var3,
      Runnable var4
   ) {
      try {
         this.lunar$joinWorld(var2, var3, var4);
      } catch (Exception var6) {
         com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var6, "Failed to join world %s", new Object[]{var2}
         );
         var4.run();
      }
   }

   @Unique
   private void lunar$joinWorld(
      String var1, com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RCOORCCHCORROOCRICIICHHOIOROOI var2, Runnable var3
   ) {
      if (this.levelSource.levelExists(var1)) {
         try {
            LevelStorageAccess var4 = this.levelSource.createAccess(var1);
            if (var4 != null) {
               var4.close();
            }
         } catch (Exception var5) {
            com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var5, "Cannot open world save %s", new Object[]{var1}
            );
            var3.run();
            return;
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
            this.createWorldOpenFlows$v1_19_pre().openWorld$v1_20_5(var1, var3);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 20) {
            this.createWorldOpenFlows$v1_19_pre().checkForBackupAndLoad$v1_20_3(var1, var3);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
            this.createWorldOpenFlows$v1_19_pre().loadLevel$v1_19_pre(this.screen$v1_16_1, var1);
         } else {
            Component var6 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
               .OCRRCCIOIOHIIICHIHRCOOHRORHIOI("selectWorld.data_read");
            this.forceSetScreen$v1_16_1(new GenericMessageScreen(var6));
            this.loadLevel$v1_16_1(var1);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         this.createWorldOpenFlows$v1_19_pre()
            .createFreshLevel$v1_21_2(
               var1, (LevelSettings)var2, WorldOptions.defaultWithRandomSeed$v1_19_3(), WorldPresets::createNormalWorldDimensions$v1_21_2, null
            );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 20) {
         this.createWorldOpenFlows$v1_19_pre()
            .createFreshLevel$v1_20_3(
               var1, (LevelSettings)var2, WorldOptions.defaultWithRandomSeed$v1_19_3(), WorldPresets::createNormalWorldDimensions$v1_19_3, null
            );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         this.createWorldOpenFlows$v1_19_pre()
            .createFreshLevel$v1_19_3(
               var1, (LevelSettings)var2, WorldOptions.defaultWithRandomSeed$v1_19_3(), WorldPresets::createNormalWorldDimensions$v1_19_3
            );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
         Frozen var7 = RegistryAccess_v1_18_2.builtinCopy$v1_18_2().freeze();
         this.createWorldOpenFlows$v1_19_pre().createFreshLevel$v1_19_pre(var1, (LevelSettings)var2, var7, WorldPresets.demoSettings$v1_19_pre(var7));
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 11) {
         Frozen var8 = RegistryAccess_v1_18_2.builtinCopy$v1_18_2().freeze();
         this.createLevel$v1_18_2(var1, (LevelSettings)var2, var8, WorldOptions.demoSettings$v1_18_2(var8));
      } else {
         net.minecraft.core.RegistryAccess_v1_16_5.RegistryHolder var9 = RegistryAccess_v1_16_5.builtin();
         this.createLevel$v1_16_5(var1, (LevelSettings)var2, var9, WorldOptions.demoSettings$v1_16_5(var9));
      }
   }

   public boolean bridge$deleteWorld(String var1) {
      if (!this.levelSource.levelExists(var1)) {
         return true;
      } else {
         try {
            LevelStorageAccess var2 = this.levelSource.createAccess(var1);

            boolean var3;
            try {
               var2.deleteLevel();
               var3 = true;
            } catch (Throwable var6) {
               if (var2 != null) {
                  try {
                     var2.close();
                  } catch (Throwable var5) {
                     var6.addSuppressed(var5);
                  }
               }

               throw var6;
            }

            if (var2 != null) {
               var2.close();
            }

            return var3;
         } catch (Exception var7) {
            com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var7, "Failed to delete world save %s", new Object[]{var1}
            );
            return false;
         }
      }
   }

   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR> bridge$getPieChartResults() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         ProfilerPieChart var4 = this.gui.hud$v26_2.debugOverlay.profilerPieChart$v1_21_2;
         if (var4.profilerPieChartResults == null) {
            return List.of();
         } else {
            List var5 = var4.profilerPieChartResults.getTimes(var4.profilerTreePath);
            return var5.stream()
               .map(
                  var0 -> (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var0
               )
               .toList();
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         ProfilerPieChart var3 = this.gui.debugOverlay$v1_20_2.profilerPieChart$v1_21_2;
         if (var3.profilerPieChartResults == null) {
            return List.of();
         } else {
            List var2 = var3.profilerPieChartResults.getTimes(var3.profilerTreePath);
            return var2.stream()
               .map(
                  var0 -> (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var0
               )
               .toList();
         }
      } else if (this.fpsPieResults$v1_16_1 == null) {
         return List.of();
      } else {
         List var1 = this.fpsPieResults$v1_16_1.getTimes(this.debugPath$v1_16_1);
         return var1.stream()
            .map(
               var0 -> (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var0
            )
            .toList();
      }
   }

   public boolean bridge$isReducedDebugInfo() {
      return this.showOnlyReducedInfo();
   }

   public boolean bridge$isMouseButtonDown(int var1) {
      long var2;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 32) {
         var2 = Minecraft.getInstance().getWindow().getWindow$v1_16_1();
      } else {
         var2 = Minecraft.getInstance().getWindow().handle$v1_21_9();
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         return switch (var1) {
            case 0 -> (SDLMouse.SDL_GetMouseState(null, null) & SDLMouse.SDL_BUTTON_LMASK) != 0;
            case 1 -> (SDLMouse.SDL_GetMouseState(null, null) & SDLMouse.SDL_BUTTON_RMASK) != 0;
            case 2 -> (SDLMouse.SDL_GetMouseState(null, null) & SDLMouse.SDL_BUTTON_MMASK) != 0;
            default -> false;
         };
      } else {
         return switch (var1) {
            case 0 -> GLFW.glfwGetMouseButton(var2, 0) == 1;
            case 1 -> GLFW.glfwGetMouseButton(var2, 1) == 1;
            case 2 -> GLFW.glfwGetMouseButton(var2, 2) == 1;
            default -> false;
         };
      }
   }

   @Inject(
      method = {"reloadResourcePacks"},
      at = {@At("HEAD")}
   )
   private void lunar$trackResourceReload(CallbackInfoReturnable<CompletableFuture<Void>> var1) {
      this.lunar$reloadingPackRepoManually = true;
   }

   @Inject(
      method = {"reloadResourcePacks"},
      at = {@At("RETURN")}
   )
   private void lunar$untrackResourceReload(CallbackInfoReturnable<CompletableFuture<Void>> var1) {
      this.lunar$reloadingPackRepoManually = false;
   }

   public boolean bridge$isRepositoryReloadManual() {
      return this.lunar$reloadingPackRepoManually;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   public void bridge$onTextInputFocusChange(Object var1, boolean var2) {
      this.textInputManager$v26_1.onTextInputFocusChange$v26_3(var1, var2);
   }
}
