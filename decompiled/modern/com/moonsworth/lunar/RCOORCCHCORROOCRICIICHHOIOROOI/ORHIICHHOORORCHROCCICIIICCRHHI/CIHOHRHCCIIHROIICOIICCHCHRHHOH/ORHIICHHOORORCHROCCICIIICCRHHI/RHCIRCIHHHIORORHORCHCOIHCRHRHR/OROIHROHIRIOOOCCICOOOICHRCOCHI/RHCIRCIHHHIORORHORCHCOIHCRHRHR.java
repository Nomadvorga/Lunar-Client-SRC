package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import java.util.UUID;
import java.util.function.Consumer;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.resources.WaypointStyle;
import net.minecraft.client.resources.WaypointStyleManager;
import net.minecraft.client.waypoints.ClientWaypointManager;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.world.TickRateManager;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.waypoints.PartialTickSupplier;
import net.minecraft.world.waypoints.TrackedWaypoint;
import net.minecraft.world.waypoints.TrackedWaypoint.Camera;
import net.minecraft.world.waypoints.TrackedWaypoint.PitchDirection;
import net.minecraft.world.waypoints.TrackedWaypoint.Projector;
import net.minecraft.world.waypoints.Waypoint.Icon;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30
)
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   private static final Identifier CICHROHORRHROHRRCHRHRIIOICOCIC = (Identifier)RROHRHCCHOHRRRCIOHHIICIRHRICCC.CRRCORCHIOCRROCCCHRORCOORCCRCI(
      "minecraft", "hud/locator_bar_arrow_up"
   );
   private static final Identifier HRRRORCORHIOORICHROORIOCHOORCO = (Identifier)RROHRHCCHOHRRRCIOHHIICIRHRICCC.CRRCORCHIOCRROCCCHRORCOORCCRCI(
      "minecraft", "hud/locator_bar_arrow_down"
   );

   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICRCCRIICCIIOHIIOHOCRRIHCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var0,
      CIORRIHHOHCOOOHRIIRORCORIIOIRH var1,
      DeltaTracker var2,
      int var3,
      Entity var4,
      ClientWaypointManager var5,
      Consumer<TrackedWaypoint> var6,
      Operation<Void> var7
   ) {
      Minecraft var8 = Minecraft.getInstance();
      CIHOHRHCCIIHROIICOIICCHCHRHHOH var9 = new CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1);
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICRCCRIICCIIOHIIOHOCRRIHCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var10 = var0.OHIICCIRRHHIHIROIHHRROOCOIIIIC();
      float var11 = (float)Math.ceil((double)((float)(var8.getWindow().getGuiScaledWidth() - 9) / 2.0F)) + 4.5F;
      float var12 = (float)var3 + 2.5F;
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICRCCRIICCIIOHIIOHOCRRIHCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var13 = (var1x, var2x, var3x) -> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var1, var1x, var2x, var3x
         );
      Consumer var14 = var8x -> RHCIRCIHHHIORORHORCHCOIHCRHRHR(var10, var9, var11, var12, var13, var2, var4, var8x, var6);
      var10.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var9, var11, var12, CCCRIROROCORHRRIIOCIOHRCROIOHH(var8).yaw(), () -> var7.call(new Object[]{var5, var4, var14}));
   }

   private static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICRCCRIICCIIOHIIOHOCRRIHCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var0,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      float var2,
      float var3,
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICRCCRIICCIIOHIIOHOCRRIHCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4,
      DeltaTracker var5,
      Entity var6,
      TrackedWaypoint var7,
      Consumer<TrackedWaypoint> var8
   ) {
      UUID var9 = (UUID)var7.id().left().orElse(null);
      if (var9 == null || !var9.equals(var6.getUUID())) {
         Icon var10 = var7.icon();
         PitchDirection var11 = OROIHROHIRIOOOCCICOOOICHRCOCHI(var7, var6, var5);
         float var12 = (float)Math.sqrt(var7.distanceSquared(var6));
         var0.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var1,
            var2,
            var3,
            var9,
            RHCIRCIHHHIORORHORCHCOIHCRHRHR(var7, var6, var5),
            var11 == PitchDirection.UP,
            var11 == PitchDirection.DOWN,
            var12,
            RHCIRCIHHHIORORHORCHCOIHCRHRHR(var10, var12),
            RHCIRCIHHHIORORHORCHCOIHCRHRHR(var10, var7),
            var4,
            () -> var8.accept(var7)
         );
      }
   }

   private static int RHCIRCIHHHIORORHORCHCOIHCRHRHR(Icon var0, TrackedWaypoint var1) {
      return var0.color
         .orElseGet(
            () -> (Integer)var1.id()
                  .map(
                     var0xx -> ARGB.setBrightness$v1_21_6(ARGB.color(255, var0xx.hashCode()), 0.9F),
                     var0xx -> ARGB.setBrightness$v1_21_6(ARGB.color(255, var0xx.hashCode()), 0.9F)
                  )
         );
   }

   private static float RHCIRCIHHHIORORHORCHCOIHCRHRHR(Icon var0, float var1) {
      WaypointStyle var2 = RCOORCCHCORROOCRICIICHHOIOROOI(Minecraft.getInstance()).get(var0.style);
      return com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICRCCRIICCIIOHIIOHOCRRIHCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI(
         var2.nearDistance(), var2.farDistance(), var1
      );
   }

   private static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIORRIHHOHCOOOHRIIRORCORIIOIRH var0, boolean var1, float var2, float var3) {
      Identifier var4 = var1 ? CICHROHORRHROHRRCHRHRIIOICOCIC : HRRRORCORHIOORICHROORIOCHOORCO;
      int var5 = Math.round(var2 - 3.5F);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         ((GuiGraphicsExtractor)var0).blitSprite$v26_3(RenderPipelines.GUI_TEXTURED$v26_3, var4, var5, Math.round(var3), 7, 5);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         ((GuiGraphicsExtractor)var0).blitSprite$v26_1(RenderPipelines.GUI_TEXTURED$v1_21_5, var4, var5, Math.round(var3), 7, 5);
      } else {
         ((GuiGraphics)var0).blitSprite$v1_21_6(RenderPipelines.GUI_TEXTURED$v1_21_5, var4, var5, Math.round(var3), 7, 5);
      }
   }

   private static double RHCIRCIHHHIORORHORCHCOIHCRHRHR(TrackedWaypoint var0, Entity var1, DeltaTracker var2) {
      Level var3 = var1.level$v1_20_0();
      Camera var4 = CCCRIROROCORHRRIIOCIOHRCROIOHH(Minecraft.getInstance());
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33
         ? var0.yawAngleToCamera$v1_21_9(var3, var4, RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var3))
         : var0.yawAngleToCamera$v1_21_6(var3, var4);
   }

   private static PitchDirection OROIHROHIRIOOOCCICOOOICHRCOCHI(TrackedWaypoint var0, Entity var1, DeltaTracker var2) {
      Level var3 = var1.level$v1_20_0();
      Projector var4 = (Projector)Minecraft.getInstance().gameRenderer;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         PartialTickSupplier var5 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var3);
         return var0.pitchDirectionToCamera$v1_21_9(var3, var4, var5);
      } else {
         return var0.pitchDirectionToCamera$v1_21_6(var3, var4);
      }
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   private static PartialTickSupplier RHCIRCIHHHIORORHORCHCOIHCRHRHR(DeltaTracker var0, Level var1) {
      TickRateManager var2 = var1.tickRateManager$v1_20_3();
      return var2x -> var0.getGameTimeDeltaPartialTick(!var2.isEntityFrozen(var2x));
   }

   private static Camera CCCRIROROCORHRRIIOCIOHRCROIOHH(Minecraft var0) {
      net.minecraft.client.Camera var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39
         ? var0.gameRenderer.mainCamera$v26_2()
         : var0.gameRenderer.getMainCamera$v1_16_1();
      return (Camera)var1;
   }

   private static WaypointStyleManager RCOORCCHCORROOCRICIICHHOIOROOI(Minecraft var0) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? var0.gui.hud$v26_2.getWaypointStyles() : var0.getWaypointStyles$v1_21_6();
   }
}
