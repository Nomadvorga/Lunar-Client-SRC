package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.pip.OversizedItemRenderer_v1_21_6;
import net.minecraft.client.gui.render.pip.OversizedItemRenderer_v26_1;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.fog.FogRenderer.FogMode;
import net.minecraft.client.renderer.state.GameRenderState;
import net.minecraft.client.renderer.state.WindowRenderState;
import net.minecraft.client.renderer.state.gui.BlitRenderState;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
import org.joml.Matrix3x2f;
import org.joml.Vector4f;
import org.jspecify.annotations.Nullable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30
)
public class CIORRIHHOHCOOOHRIIRORCORIIOIRH {
   private static final Vector4f HOCRCROHHCOHHCIOCHROCCHHRRCHOR = new Vector4f(0.0F);
   @Nullable
   private static final GuiRenderState ICHRRIIOHCORRCHROHHROIHCIIOOOH = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36 ? new GuiRenderState() : null;
   @Nullable
   private static final net.minecraft.client.gui.render.state.GuiRenderState CCHCIRIHCIOORIOHROCOOHHRCOCIRR = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 36
      ? new net.minecraft.client.gui.render.state.GuiRenderState()
      : null;
   @Nullable
   private static GuiRenderState CHOHOOCCHOCIIRIHHCOIRICHIRRIII;
   @Nullable
   private static net.minecraft.client.gui.render.state.GuiRenderState RORIRHOORORRRIHCHHOIOHOHHCRIOI;
   @Nullable
   private static GuiRenderer HICICHHIRRCHCOOIOOHCCCHORIRRRC;
   private static final boolean RHCCOOOOHRHRIIIHIOIROCOCRCHOOR = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHCRIRHIIROOROIORCORIIOIHOIRIH("vulkanmod");
   @Nullable
   private static Boolean IIIIIOIHIIROICICIHHCCOHCOCCCCO;
   @Nullable
   private static Consumer<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH> OOCCIHIOIICCOORIIIOOHRHHOOCHIR;
   private static boolean IOROOHCCRIRIICHRRIRHIHHRHROICH;
   private static boolean RCICOHROROCIHHCIIRCRCOOHOCHCIH;
   private static long OHHHICOOORCROIRCIOCRIOIOOOOOCH;
   private static int ROICOROOOHROHIIICCOOCOCRCICORC;
   private static int HRRORORHCIHHCRRCIOCCOIRHCHIHIH;
   private static int OHHICIHRIHICOIRHIROIICCHIRHCCR;

   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH var0,
      Consumer<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH> var1
   ) {
      IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.install();
      if (!com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHHIIIHIIOIRIOIRCRIOROIICIRHI()) {
         RCICOHROROCIHHCIIRCRCOOHOCHCIH = false;
         IIIIIOIHIIROICICIHHCCOHCOCCCCO = null;
         OOCCIHIOIICCOORIIIOOHRHHOOCHIR = null;
         IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.clear();
         var1.accept(var0);
      } else {
         Minecraft var2 = Minecraft.getInstance();
         int var3;
         int var4;
         int var5;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            WindowRenderState var6 = var2.gameRenderer.gameRenderState$v26_1.windowRenderState;
            var3 = Math.max(1, var6.width);
            var4 = Math.max(1, var6.height);
            var5 = Math.max(1, var6.guiScale);
         } else {
            Window var17 = var2.getWindow();
            var3 = Math.max(1, var17.getWidth());
            var4 = Math.max(1, var17.getHeight());
            var5 = Math.max(1, var17.getGuiScale$v1_21_6());
         }

         com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HRRCRCHIHRHCCOOOHCCOOROOHHRICR
            .IORHHOIRIROCHCOHORCOIIHIHCICCR(var3, var4);
         long var18 = System.currentTimeMillis();
         long var8 = var18 - OHHHICOOORCROIRCIOCRIOIOOOOOCH;
         boolean var10 = com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRRIHHCCIORIHRIOHHIORIIOOOHRHC()
            || !RCICOHROROCIHHCIIRCRCOOHOCHCIH
            || var8 < 0L
            || var8 > 50L
            || var3 != ROICOROOOHROHIIICCOOCOCRCICORC
            || var4 != HRRORORHCIHHCRRCIOCCOIRHCHIHIH
            || var5 != OHHICIHRIHICOIRHIROIICCHIRHCCR;
         if (var10) {
            OHHHICOOORCROIRCIOCRIOIOOOOOCH = var18;
            ROICOROOOHROHIIICCOOCOCRCICORC = var3;
            HRRORORHCIHHCRRCIOCCOIRHCHIHIH = var4;
            OHHICIHRIHICOIRHIROIICCHIRHCCR = var5;
            int var11 = (int)var2.mouseHandler.getScaledXPos$v1_21_5(var2.getWindow());
            int var12 = (int)var2.mouseHandler.getScaledYPos$v1_21_5(var2.getWindow());
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH var13 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var2, var11, var12
            );
            IHIRHIIICIOHOHOOCICRIRHCOHOICH();
            IIIIIOIHIIROICICIHHCCOHCOCCCCO = null;
            OOCCIHIOIICCOORIIIOOHRHHOOCHIR = null;
            IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.clear();
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ICCIRRCOCHIOOHHCIOOOOHCHOORHIO();
            com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OICRHIHICIOORIRRROHCRIOHOHIRCH(true);
            RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, true);

            try {
               var1.accept(var13);
            } finally {
               RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, false);
               com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OICRHIHICIOORIRRROHCRIOHOHIRCH(false);
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CRORHOHHHRIHRCHORIOIOCHRROHCHH();
            }

            IOROOHCCRIRIICHRRIRHIHHRHROICH = true;
         }

         RCICOHROROCIHHCIIRCRCOOHOCHCIH = true;
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var3, var4, var5);
         IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var0);
      }
   }

   private static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(Minecraft var0, boolean var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         GameRenderState var2 = var0.gameRenderer.gameRenderState$v26_1;
         if (var1) {
            CHOHOOCCHOCIIRIHHCOIRICHIRRIII = var2.guiRenderState;
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IHCOHCICCORIIRCIRIORIICICHOIRC.OROIHROHIRIOOOCCICOOOICHRCOCHI)var2)
               .bridge$setGuiRenderState(ICHRRIIOHCORRCHROHHROIHCIIOOOH);
         } else if (CHOHOOCCHOCIIRIHHCOIRICHIRRIII != null) {
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IHCOHCICCORIIRCIRIORIICICHOIRC.OROIHROHIRIOOOCCICOOOICHRCOCHI)var2)
               .bridge$setGuiRenderState(CHOHOOCCHOCIIRIHHCOIRICHIRRIII);
            CHOHOOCCHOCIIRIHHCOIRICHIRRIII = null;
         }
      } else {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RORCHCRHRCIRHCHROIRCOCCICRHOIR var3 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RORCHCRHRCIRHCHROIRCOCCICRHOIR)var0.gameRenderer;
         if (var1) {
            RORIRHOORORRRIHCHHOIOHOHHCRIOI = var0.gameRenderer.guiRenderState$v1_21_6;
            var3.bridge$setGuiRenderState$v1_21_6(CCHCIRIHCIOORIOHROCOOHHRCOCIRR);
         } else if (RORIRHOORORRRIHCHHOIOHOHHCRIOI != null) {
            var3.bridge$setGuiRenderState$v1_21_6(RORIRHOORORRRIHCHHOIOHOHHCRIOI);
            RORIRHOORORRRIHCHHOIOHOHHCRIOI = null;
         }
      }
   }

   private static com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Minecraft var0, int var1, int var2
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         ICHRRIIOHCORRCHROHHROIHCIIOOOH.reset();
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)GuiGraphicsExtractor.newInstance(
            var0, ICHRRIIOHCORRCHROHHROIHCIIOOOH, var1, var2
         );
      } else {
         CCHCIRIHCIOORIOHROCOOHHRCOCIRR.reset();
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35
            ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)GuiGraphics.newInstance$v1_21_11(
               var0, CCHCIRIHCIOORIOHROCOOHHRCOCIRR, var1, var2
            )
            : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)GuiGraphics.newInstance$v1_21_6(
               var0, CCHCIRIHCIOORIOHROCOOHHRCOCIRR
            );
      }
   }

   private static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH var0,
      int var1,
      int var2,
      int var3
   ) {
      RenderTarget var4 = (RenderTarget)com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HRRCRCHIHRHCCOOOHCCOOROOHHRICR
         .IOHRCHRCOORCIIOCCCORIHRIOCCCHH();
      int var5 = var0.bridge$guiWidth();
      int var6 = var0.bridge$guiHeight();
      float var7 = (float)(var5 * var3) / (float)var1;
      float var8 = (float)(var6 * var3) / (float)var2;
      float var9;
      float var10;
      if (RHCCOOOOHRHRIIIHIOIROCOCRCHOOR) {
         var9 = 0.0F;
         var10 = var8;
      } else {
         var9 = 1.0F;
         var10 = 1.0F - var8;
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         GuiGraphicsExtractor var11 = (GuiGraphicsExtractor)var0;
         var11.nextStratum();
         GpuTextureView var12 = var4.getColorTextureView$v26_3();
         if (var12 == null) {
            return;
         }

         var11.guiRenderState
            .addGuiElement(
               new BlitRenderState(
                  RenderPipelines.GUI_TEXTURED_PREMULTIPLIED_ALPHA$v26_3,
                  TextureSetup.singleTexture$v26_3(var12, RenderSystem.getSamplerCache$v1_21_11().getClampToEdge$v26_3(FilterMode.NEAREST)),
                  new Matrix3x2f(),
                  0,
                  0,
                  var5,
                  var6,
                  0.0F,
                  var7,
                  var9,
                  var10,
                  -1,
                  null
               )
            );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         GuiGraphicsExtractor var13 = (GuiGraphicsExtractor)var0;
         var13.nextStratum();
         com.mojang.blaze3d.textures.GpuTextureView var14 = var4.getColorTextureView$v1_21_6();
         if (var14 == null) {
            return;
         }

         var13.guiRenderState
            .addGuiElement(
               new BlitRenderState(
                  RenderPipelines.GUI_TEXTURED_PREMULTIPLIED_ALPHA$v1_21_6,
                  TextureSetup.singleTexture$v1_21_11(
                     var14, RenderSystem.getSamplerCache$v1_21_11().getClampToEdge$v1_21_11(com.mojang.blaze3d.textures.FilterMode.NEAREST)
                  ),
                  new Matrix3x2f(),
                  0,
                  0,
                  var5,
                  var6,
                  0.0F,
                  var7,
                  var9,
                  var10,
                  -1,
                  null
               )
            );
      } else {
         RHCIRCIHHHIORORHORCHCOIHCRHRHR((GuiGraphics)var0, var4, var5, var6, var7, var9, var10);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   private static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(GuiGraphics var0, RenderTarget var1, int var2, int var3, float var4, float var5, float var6) {
      com.mojang.blaze3d.textures.GpuTextureView var7 = var1.getColorTextureView$v1_21_6();
      if (var7 != null) {
         TextureSetup var8;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
            var8 = TextureSetup.singleTexture$v1_21_11(
               var7, RenderSystem.getSamplerCache$v1_21_11().getClampToEdge$v1_21_11(com.mojang.blaze3d.textures.FilterMode.NEAREST)
            );
         } else {
            var8 = TextureSetup.singleTexture$v1_21_6(var7);
         }

         var0.nextStratum$v1_21_6();
         var0.guiRenderState$v1_21_6
            .submitGuiElement(
               new net.minecraft.client.gui.render.state.BlitRenderState(
                  RenderPipelines.GUI_TEXTURED_PREMULTIPLIED_ALPHA$v1_21_6, var8, new Matrix3x2f(), 0, 0, var2, var3, 0.0F, var4, var5, var6, -1, null
               )
            );
      }
   }

   public static boolean ROHRCHCOROHCICRHIRCCCRRCCHHIRO(boolean var0) {
      if (!com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCHIICORRCIRRCHRIHIHIHRCIHRIIC()) {
         return false;
      } else {
         IIIIIOIHIIROICICIHHCCOHCOCCCCO = var0;
         return true;
      }
   }

   public static void CCHCIRIHRCIORCCICROORRCCRORRCC(Consumer<Boolean> var0) {
      if (IIIIIOIHIIROICICIHHCCOHCOCCCCO != null
         && com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHHIIIHIIOIRIOIRCRIOROIICIRHI()) {
         var0.accept(IIIIIOIHIIROICICIHHCCOHCOCCCCO);
      }
   }

   public static boolean HCIIOIIIRHRICOHCRICCRRHICHORRI(
      Consumer<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH> var0
   ) {
      if (!com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCHIICORRCIRRCHRIHIHIHRCIHRIIC()) {
         return false;
      } else {
         OOCCIHIOIICCOORIIIOOHRHHOOCHIR = var0;
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .ICROOIRHORICRRHOOROIHHCCHIROOH()
            .OHIICCIRRHHIHIROIHHRROOCOIIIIC()
            .ORIRCROIOHRORCHCCOIHHIICCCRCRO();
         return true;
      }
   }

   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH var0,
      Runnable var1
   ) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var2 = var0.bridge$getPoseStack();
      var2.bridge$pushPose();
      var2.bridge$translate(
         (double)com.moonsworth.lunar.client.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OHICCOIHHCRIRCIOOIIHICCROOCIRR(),
         (double)com.moonsworth.lunar.client.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORRIHCCICRIIOIRRHRCOIIHRRCHCOI(),
         0.0
      );
      var1.run();
      var2.bridge$popPose();
   }

   public static void ORHIICHHOORORCHROCCICIIICCRHHI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH var0
   ) {
      Consumer var1 = OOCCIHIOIICCOORIIIOOHRHHOOCHIR;
      if (var1 != null && com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHHIIIHIIOIRIOIRCRIOROIICIRHI()) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .ICROOIRHORICRRHOOROIHHCCHIROOH()
            .OHIICCIRRHHIHIROIHHRROOCOIIIIC()
            .IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(() -> var1.accept(var0));
      }
   }

   private static void IHIRHIIICIOHOHOOCICRIRHCOHOICH() {
      RenderTarget var0 = (RenderTarget)com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HRRCRCHIHRHCCOOOHCCOOROOHHRICR
         .IOHRCHRCOORCIIOCCCORIHRIOCCCHH();
      if (var0 != null) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            RenderSystem.getDevice$v26_3()
               .createCommandEncoder()
               .clearColorAndDepthTextures(var0.getColorTexture$v26_3(), HOCRCROHHCOHHCIOCHROCCHHRRCHOR, var0.getDepthTexture$v26_3(), 0.0);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            RenderSystem.getDevice$v26_1()
               .createCommandEncoder()
               .clearColorAndDepthTextures$v26_2(var0.getColorTexture$v1_21_5(), HOCRCROHHCOHHCIOCHROCCHHRRCHOR, var0.getDepthTexture$v1_21_5(), 0.0);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            RenderSystem.getDevice$v26_1()
               .createCommandEncoder()
               .clearColorAndDepthTextures$v26_1(var0.getColorTexture$v1_21_5(), 0, var0.getDepthTexture$v1_21_5(), 1.0);
         } else {
            RenderSystem.getDevice$v1_21_5()
               .createCommandEncoder()
               .clearColorAndDepthTextures(var0.getColorTexture$v1_21_5(), 0, var0.getDepthTexture$v1_21_5(), 1.0);
         }
      }
   }

   public static void CHCOHIROOCRCOORHRRROHCHCRIOOIO() {
      if (IOROOHCCRIRIICHRRIRHIHHRHROICH) {
         IOROOHCCRIRIICHRRIRHIHHRHROICH = false;
         RenderTarget var0 = (RenderTarget)com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HRRCRCHIHRHCCOOOHCCOOROOHHRICR
            .IOHRCHRCOORCIIOCCCORIHRIOCCCHH();
         if (var0 != null) {
            OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI)var0,
                  false
               );

            try {
               GuiRenderer var1 = CORIOCRHORHRCOIIOIHHIHHCOIHIIH();
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
                  var1.render$v26_2();
               } else {
                  var1.render$v1_21_6(Minecraft.getInstance().gameRenderer.fogRenderer$v1_21_6.getBuffer$v1_21_6(FogMode.NONE$v1_21_6));
               }

               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
                  var1.endFrame$v26_1();
               } else {
                  var1.incrementFrameNumber$v1_21_6();
               }
            } catch (Throwable var5) {
               com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.error("Failed to render the cached hud", var5);
               CHCOOCCRCROICRHHRCOORHHICIIHIH();
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
                  ICHRRIIOHCORRCHROHHROIHCIIOOOH.reset();
               } else {
                  CCHCIRIHCIOORIOHROCOOHHRCOCIRR.reset();
               }
            } finally {
               OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().RHCIRCIHHHIORORHORCHCOIHCRHRHR(null, false);
            }
         }
      }
   }

   private static void CHCOOCCRCROICRHHRCOORHHICIIHIH() {
      if (HICICHHIRRCHCOOIOOHCCCHORIRRRC != null) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 38) {
            List var0 = HICICHHIRRCHCOOIOOHCCCHORIRRRC.meshesToDraw$v1_21_6;

            for (AutoCloseable var2 : var0) {
               try {
                  var2.close();
               } catch (Exception var4) {
                  com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.error("Failed to close a cached hud mesh", var4);
               }
            }

            var0.clear();
         }

         HICICHHIRRCHCOOIOOHCCCHORIRRRC.draws.clear();
      }
   }

   public static void ORCIRHOHRIHIIHHOCHORHIICIRIRCO() {
      if (HICICHHIRRCHCOOIOOHCCCHORIRRRC != null) {
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)HICICHHIRRCHCOOIOOHCCCHORIRRRC)
            .bridge$invalidateItemAtlas();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            for (OversizedItemRenderer_v26_1 var1 : HICICHHIRRCHCOOIOOHCCCHORIRRRC.oversizedItemRenderers$v26_1.values()) {
               var1.invalidateTexture();
            }
         } else {
            for (OversizedItemRenderer_v1_21_6 var3 : HICICHHIRRCHCOOIOOHCCCHORIRRRC.oversizedItemRenderers$v1_21_6.values()) {
               var3.invalidateTexture();
            }
         }
      }
   }

   private static GuiRenderer CORIOCRHORHRCOIIOIHHIHHCOIHIIH() {
      if (HICICHHIRRCHCOOIOOHCCCHORIRRRC == null) {
         GuiRenderer var0 = Minecraft.getInstance().gameRenderer.guiRenderer$v1_21_6;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            HICICHHIRRCHCOOIOOHCCCHORIRRRC = GuiRenderer.newInstance$v26_2(
               ICHRRIIOHCORRCHROHHROIHCIIOOOH,
               Minecraft.getInstance().gameRenderer.featureRenderDispatcher$v1_21_9,
               new ArrayList(var0.pictureInPictureRenderers$v26_1.values())
            );
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            FeatureRenderDispatcher var1 = Minecraft.getInstance().gameRenderer.featureRenderDispatcher$v1_21_9;
            HICICHHIRRCHCOOIOOHCCCHORIRRRC = GuiRenderer.newInstance$v26_1(
               ICHRRIIOHCORRCHROHHROIHCIIOOOH,
               Minecraft.getInstance().renderBuffers$v1_16_1().bufferSource$v1_16_1(),
               var1.getSubmitNodeStorage$v1_21_9(),
               var1,
               new ArrayList(var0.pictureInPictureRenderers$v26_1.values())
            );
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            FeatureRenderDispatcher var2 = Minecraft.getInstance().gameRenderer.featureRenderDispatcher$v1_21_9;
            HICICHHIRRCHCOOIOOHCCCHORIRRRC = GuiRenderer.newInstance$v1_21_9(
               CCHCIRIHCIOORIOHROCOOHHRCOCIRR,
               Minecraft.getInstance().renderBuffers$v1_16_1().bufferSource$v1_16_1(),
               var2.getSubmitNodeStorage$v1_21_9(),
               var2,
               new ArrayList(var0.pictureInPictureRenderers$v1_21_6.values())
            );
         } else {
            HICICHHIRRCHCOOIOOHCCCHORIRRRC = GuiRenderer.newInstance$v1_21_6(
               CCHCIRIHCIOORIOHROCOOHHRCOCIRR,
               Minecraft.getInstance().renderBuffers$v1_16_1().bufferSource$v1_16_1(),
               new ArrayList(var0.pictureInPictureRenderers$v1_21_6.values())
            );
         }

         RHCIRCIHHHIORORHORCHCOIHCRHRHR(HICICHHIRRCHCOOIOOHCCCHORIRRRC);
      }

      return HICICHHIRRCHCOOIOOHCCCHORIRRRC;
   }

   private static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(GuiRenderer var0) {
      try {
         for (Method var4 : var0.getClass().getMethods()) {
            if (var4.getName().equals("fabric_onReady")) {
               if (var4.getParameterCount() == 0) {
                  var4.invoke(var0);
               } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 39) {
                  var4.invoke(var0, Minecraft.getInstance().gameRenderer.submitNodeStorage$v1_21_9);
               }
            }
         }
      } catch (ReflectiveOperationException var5) {
         com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.error(
            "Failed to ready Fabric picture-in-picture renderers for the cached hud", var5
         );
      }
   }
}
