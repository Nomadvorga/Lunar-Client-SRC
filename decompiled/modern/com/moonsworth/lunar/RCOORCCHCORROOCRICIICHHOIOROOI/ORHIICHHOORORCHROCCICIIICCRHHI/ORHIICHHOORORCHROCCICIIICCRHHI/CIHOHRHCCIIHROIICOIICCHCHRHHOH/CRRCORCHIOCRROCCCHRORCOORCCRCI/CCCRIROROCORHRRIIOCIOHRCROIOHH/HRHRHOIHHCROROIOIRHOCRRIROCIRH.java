package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.moonsworth.lunar.client.util.CORIOICICHCORORHHHORRIROHHHIOI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.resources.Identifier;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix3x2fStack;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector2i;
import org.joml.Vector2ic;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 36
)
@Mixin({GuiGraphicsExtractor.class})
public abstract class HRHRHOIHHCROROIOIRHOCRRIROCIRH {
   @Shadow
   public Runnable deferredTooltip;

   @Shadow
   public abstract void nextStratum();

   @ModifyArg(
      method = {"<init>(Lnet/minecraft/client/Minecraft;Lnet/minecraft/client/renderer/state/gui/GuiRenderState;II)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;<init>(Lnet/minecraft/client/Minecraft;Lorg/joml/Matrix3x2fStack;Lnet/minecraft/client/renderer/state/gui/GuiRenderState;II)V"
      )},
      index = 1
   )
   private static Matrix3x2fStack lunar$modifyMatrixStack$v1_21_11(Matrix3x2fStack var0) {
      return new Matrix3x2fStack(32);
   }

   @ModifyVariable(
      method = {"itemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V"},
      at = {@At("HEAD")},
      ordinal = 0,
      argsOnly = true
   )
   private String lunar$renderItemOverlayGuiEvent(String var1, Font var2, ItemStack var3, int var4, int var5) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            () -> {
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var5x = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)this
               );
               return new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var5x,
                  var1,
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var3,
                  var4,
                  var5
               );
            }
         );
      return var6 == null ? var1 : var6.getText();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @WrapMethod(
      method = {"tooltip$v26_1"}
   )
   private void lunar$wrapTooltipRender$v26_1(
      Font var1,
      List<ClientTooltipComponent> var2,
      int var3,
      int var4,
      ClientTooltipPositioner var5,
      Identifier var6,
      Operation<Void> var7,
      @Share("context") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var8,
      @Share("guiContext") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var9
   ) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var10 = this.lunar$fireModifyComponents(
         var8, var9, var2, var3, var4
      );
      if (var10 == null || !var10.isCancelled()) {
         List var11 = var10 != null ? var10.HCOCIICIIRIRRIOIIHIRIIIHHICROH() : var2;
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var8.get())
            .push();
         var7.call(new Object[]{var1, var11, var3, var4, var5, var6});
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var8.get())
            .pop();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapMethod(
      method = {"tooltip$v26_3"}
   )
   private void lunar$wrapTooltipRender$v26_3(
      Font var1,
      List<ClientTooltipComponent> var2,
      int var3,
      int var4,
      ClientTooltipPositioner var5,
      Identifier var6,
      boolean var7,
      Operation<Void> var8,
      @Share("context") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var9,
      @Share("guiContext") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var10
   ) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var11 = this.lunar$fireModifyComponents(
         var9, var10, var2, var3, var4
      );
      if (var11 == null || !var11.isCancelled()) {
         List var12 = var11 != null ? var11.HCOCIICIIRIRRIOIIHIRIIIHHICROH() : var2;
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var9.get())
            .push();
         var8.call(new Object[]{var1, var12, var3, var4, var5, var6, var7});
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var9.get())
            .pop();
      }
   }

   @Unique
   private com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR lunar$fireModifyComponents(
      LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var1,
      LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var2,
      List<ClientTooltipComponent> var3,
      int var4,
      int var5
   ) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH var6 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)this;
      var1.set(
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6)
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6.bridge$getBufferSource())
            .OROIHROHIRIOOOCCICOOOICHRCOCHI(var6.bridge$getPoseStack())
            .CHOOORROCOIIRRHCOHHHIIIRCIORCI()
      );
      var2.set(
         new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            var6
         )
      );
      return (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var2.get(),
                  var3,
                  var4,
                  var5,
                  OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                     .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                     .CRHIHOIOIICRRIHHRIHROCIHOHORHH()
                     .ICIOICRIOORCCHOIIIHCROIOCRHHHI()
               )
         );
   }

   @Unique
   private Vector2ic lunar$modifyPosition(
      Vector2ic var1,
      @Local(argsOnly = true) Object var2,
      LocalRef<Vector2ic> var3,
      LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var4,
      LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var5
   ) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
            () -> {
               int var2x = 0;
               int var3x = 0;

               for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6x : (List)var2) {
                  var3x += var6x.bridge$getHeight(OHOIRHHIIHOICOHCOCICHIOHICCCOH.IORRRROOIRHRCIRCRRHRIIHCCROCIO());
                  int var7x = var6x.bridge$getWidth(OHOIRHHIIHOICOHCOCICHIOHICCCOH.IORRRROOIRHRCIRCRRHRIIHCCROCIO());
                  if (var7x > var2x) {
                     var2x = var7x;
                  }
               }

               return new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  var1.x(), var1.y(), var2x, var3x
               );
            }
         );
      if (var6 != null && var6.isModified()) {
         int var7 = var6.HOOHIICHRHHRCRRRHIOIIHHRIIROIC();
         int var8 = var6.OCCHIRCIICOHHOROHHCRRHOIHRRRCO();
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var5.get())
            .CRRCORCHIOCRROCCCHRORCOORCCRCI((float)var7, (float)var8);
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IIHOCCICCIHIIHHROHIOORHRRHHIIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var9 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .CRHIHOIOIICRRIHHRIHROCIHOHORHH();
         float var10 = (Float)var9.IOCHHHCRCOROIIORRCOHCOIIOROIHI().get();
         if (!var9.isEnabled()) {
            var10 = 1.0F;
         }

         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var5.get())
            .RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var10 * var6.getScale(), var10 * var6.getScale());
         var3.set(new Vector2i(0, 0));
      } else {
         var3.set(var1);
      }

      if (var6 != null) {
         var6.updateCache();
      }

      return (Vector2ic)var3.get();
   }

   @WrapOperation(
      method = {"tooltip$v26_1", "tooltip$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/inventory/tooltip/ClientTooltipPositioner;positionTooltip$v1_20_0(IIIIII)Lorg/joml/Vector2ic;"
      )}
   )
   private Vector2ic lunar$modifyPosition$v1_21_6(
      ClientTooltipPositioner var1,
      int var2,
      int var3,
      int var4,
      int var5,
      int var6,
      int var7,
      Operation<Vector2ic> var8,
      @Local(argsOnly = true) List<ClientTooltipComponent> var9,
      @Share("pos") LocalRef<Vector2ic> var10,
      @Share("context") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var11,
      @Share("guiContext") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var12
   ) {
      return this.lunar$scaleAndModifyPos(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Inject(
      method = {"tooltip$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/joml/Matrix3x2fStack;popMatrix()Lorg/joml/Matrix3x2fStack;"
      )}
   )
   private void lunar$renderObjComponents$v26_1(
      Font var1,
      List<ClientTooltipComponent> var2,
      int var3,
      int var4,
      ClientTooltipPositioner var5,
      Identifier var6,
      CallbackInfo var7,
      @Share("context") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var8,
      @Share("guiContext") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var9,
      @Share("pos") LocalRef<Vector2ic> var10
   ) {
      this.lunar$renderObjComponents(var1, var2, var8, var9, var10);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"tooltip$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/joml/Matrix3x2fStack;popMatrix()Lorg/joml/Matrix3x2fStack;"
      )}
   )
   private void lunar$renderObjComponents$v26_3(
      Font var1,
      List<ClientTooltipComponent> var2,
      int var3,
      int var4,
      ClientTooltipPositioner var5,
      Identifier var6,
      boolean var7,
      CallbackInfo var8,
      @Share("context") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var9,
      @Share("guiContext") LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var10,
      @Share("pos") LocalRef<Vector2ic> var11
   ) {
      this.lunar$renderObjComponents(var1, var2, var9, var10, var11);
   }

   @Unique
   private void lunar$renderObjComponents(
      Font var1,
      List<ClientTooltipComponent> var2,
      LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var3,
      LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var4,
      LocalRef<Vector2ic> var5
   ) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var6 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var3.get();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var4.get();
      Vector2ic var8 = (Vector2ic)var5.get();
      if (var6 != null && var7 != null && var8 != null) {
         int var9 = var8.x();
         int var10 = var8.y();

         for (int var11 = 0; var11 < var2.size(); var11++) {
            ClientTooltipComponent var12 = (ClientTooltipComponent)var2.get(var11);
            if (var12 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var13
               )
             {
               var6.push();
               var6.translate((double)var9, (double)var10, 0.0);
               var13.HORRHIOCHIROOHCHIHRIRCRIIHOIRH().render(var6, var7);
               var6.pop();
            }

            var10 += var12.getHeight$v1_21_2(var1) + (var11 == 0 ? 2 : 0);
         }
      }
   }

   @Unique
   private Vector2ic lunar$scaleAndModifyPos(
      ClientTooltipPositioner var1,
      int var2,
      int var3,
      int var4,
      int var5,
      int var6,
      int var7,
      Operation<Vector2ic> var8,
      List<ClientTooltipComponent> var9,
      LocalRef<Vector2ic> var10,
      LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var11,
      LocalRef<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI> var12
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IIHOCCICCIHIIHHROHIOORHRRHHIIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var13 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .CRHIHOIOIICRRIHHRIHROCIHOHORHH();
      int var14 = var6;
      int var15 = var7;
      float var16 = (Float)var13.IOCHHHCRCOROIIORRCOHCOIIOROIHI().get();
      if (var13.isEnabled()) {
         var14 = (int)((float)var6 * var16);
         var15 = (int)((float)var7 * var16);
      }

      Vector2ic var17 = (Vector2ic)var8.call(new Object[]{var1, var2, var3, var4, var5, var14, var15});
      return this.lunar$modifyPosition(var17, var9, var10, var11, var12);
   }

   @WrapOperation(
      method = {"itemBar"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/item/ItemStack;isBarVisible$v1_17_0()Z"
      )}
   )
   private boolean lunar$customItemBarShouldRender(
      ItemStack var1,
      Operation<Boolean> var2,
      @Share("event") LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR> var3
   ) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR var4 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.class,
            () -> {
               double var1x = 1.0 - (var1.isBarVisible$v1_17_0() ? (double)var1.getDamageValue() / (double)var1.getMaxDamage() : 0.0);
               return new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR)var1, var1x
               );
            }
         );
      if (var4 != null) {
         var3.set(var4);
         return var4.HCIOCOIRIICOIHRRIICHHOHOIHCRRH() < 1.0;
      } else {
         return (Boolean)var2.call(new Object[]{var1});
      }
   }

   @WrapOperation(
      method = {"itemBar"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/item/ItemStack;getBarWidth$v1_17_0()I"
      )}
   )
   private int lunar$customItemBarWidth(
      ItemStack var1,
      Operation<Integer> var2,
      @Share("event") LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR> var3
   ) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR var4 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR)var3.get();
      return var4 != null ? (int)(var4.HCIOCOIRIICOIHRRIICHHOHOIHCRRH() * 13.0) : (Integer)var2.call(new Object[]{var1});
   }

   @WrapOperation(
      method = {"itemBar"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/item/ItemStack;getBarColor$v1_17_0()I"
      )}
   )
   private int lunar$customItemBarColor(
      ItemStack var1,
      Operation<Integer> var2,
      @Share("event") LocalRef<com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR> var3
   ) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR var4 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR)var3.get();
      if (var4 != null) {
         double var5 = Math.max(0.0, var4.HCIOCOIRIICOIHRRIICHHOHOIHCRRH()) / 3.0;
         return Mth.hsvToRgb((float)var5, 1.0F, 1.0F);
      } else {
         return (Integer)var2.call(new Object[]{var1});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @WrapMethod(
      method = {"entity$v26_1"}
   )
   private void lunar$scaleInventoryEntity$v26_1(
      EntityRenderState var1, float var2, Vector3f var3, Quaternionf var4, Quaternionf var5, int var6, int var7, int var8, int var9, Operation<Void> var10
   ) {
      int[] var11 = new int[]{var6, var7, var8, var9};
      var2 *= lunar$scalePipBounds(var11);
      var10.call(new Object[]{var1, var2, var3, var4, var5, var11[0], var11[1], var11[2], var11[3]});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @WrapMethod(
      method = {"entity$v26_2"}
   )
   private void lunar$scaleInventoryEntity$v26_2(
      EntityRenderState var1, float var2, Vector3fc var3, Quaternionfc var4, Quaternionfc var5, int var6, int var7, int var8, int var9, Operation<Void> var10
   ) {
      int[] var11 = new int[]{var6, var7, var8, var9};
      var2 *= lunar$scalePipBounds(var11);
      var10.call(new Object[]{var1, var2, var3, var4, var5, var11[0], var11[1], var11[2], var11[3]});
   }

   @Unique
   private static float lunar$scalePipBounds(int[] var0) {
      float var1 = lunar$inventoryFactor();
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IORORCHRIOCCIHOIOORIOOCOOICICI()
         .OOHCHRCROIOCCCICIHCHORROHCCROR();
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var3 = var2.isEnabled()
         ? var2.HHCCHRHOCHOCOOHCRHCHICCRRCIICH()
         : null;
      if (var3 != null) {
         var3.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1);
         return var1 * var3.scale();
      } else {
         for (int var4 = 0; var4 < var0.length; var4++) {
            var0[var4] = (int)((float)var0[var4] * var1);
         }

         return var1;
      }
   }

   @Unique
   private static float lunar$inventoryFactor() {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR var0 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
         .bridge$getCurrentScreenOrRewind();
      return var0 == null ? 1.0F : var0.bridge$getInventoryScaleFactor();
   }

   @WrapOperation(
      method = {"extractDeferredElements"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;deferredTooltip:Ljava/lang/Runnable;",
         opcode = 180
      )}
   )
   private Runnable lunar$delayTooltipRender(GuiGraphicsExtractor var1, Operation<Runnable> var2) {
      Runnable var3 = this.deferredTooltip;
      if (var3 != null) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var4 = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHRICROCHOORIOOCCRRICHHIROOOO
            .CHIRCROICRHOICOCRHHRIROHHHCOOO();
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
            .bridge$getCurrentScreen();
         int var6 = var5 == null ? 0 : var5.bridge$getInventoryScale();
         float var7 = var5 == null ? 1.0F : var5.bridge$getInventoryScaleFactor();
         boolean var8 = var4.OOOICOICROROCIIHRIRCROOHHCOOOI() && var6 > 0 && var7 != 1.0F;
         float var9 = var8 ? var7 : 1.0F;
         var4.HRHRHOIHHCROROIOIRHOCRRIROCIRH(
            () -> {
               this.nextStratum();
               Minecraft var5x = Minecraft.getInstance();
               int var6x = 0;
               CORIOICICHCORORHHHORRIROHHHIOI var7x = null;
               if (var8) {
                  var6x = var5x.window.getGuiScale$v1_21_6();
                  var6x = (int)(
                     (double)var6x
                        / com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.IRIHCIRRIRIHIOICRHCCOICOCOCOHH()
                  );
                  var5x.window
                     .setGuiScale$v1_21_6(
                        (int)com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHROOHRCHRHHHHROHIIOIRHCRROCR(
                           (double)var6
                        )
                     );
                  var7x = com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.HOCRIRRHHHROHHRIORRCCIIOOHIRIO();
                  com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI(
                     new CORIOICICHCORORHHHORRIROHHHIOI(
                        var5x.window.getGuiScale$v1_21_6(),
                        var5x.window.framebufferWidth,
                        var5x.window.framebufferHeight,
                        (double)var5x.window.getGuiScaledWidth(),
                        (double)var5x.window.getGuiScaledHeight()
                     )
                  );
               }

               boolean var8x = var9 != 1.0F;
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var9x = var8x
                  ? ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)this)
                     .bridge$getPoseStack()
                  : null;
               if (var8x) {
                  var9x.bridge$pushPose();
                  var9x.bridge$scale(var9, var9, 1.0F);
               }

               var3.run();
               if (var8x) {
                  var9x.bridge$popPose();
               }

               if (var8) {
                  com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI(
                     var7x
                  );
                  var5x.window
                     .setGuiScale$v1_21_6(
                        (int)com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHROOHRCHRHHHHROHIIOIRHCRROCR(
                           (double)var6x
                        )
                     );
               }
            }
         );
         this.deferredTooltip = null;
      }

      return null;
   }

   @WrapOperation(
      method = {"text(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;IIIZ)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/chat/Component;getVisualOrderText$v1_16_5()Lnet/minecraft/util/FormattedCharSequence;"
      )}
   )
   private FormattedCharSequence lunar$cacheVisualOrder(Component var1, Operation<FormattedCharSequence> var2) {
      return OOCOCHORHCRCROHCICCHIIRCHCOIIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
   }

   @WrapOperation(
      method = {"text(Lnet/minecraft/client/gui/Font;Ljava/lang/String;IIIZ)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/locale/Language;getVisualOrder$v1_16_5(Lnet/minecraft/network/chat/FormattedText;)Lnet/minecraft/util/FormattedCharSequence;"
      )}
   )
   private FormattedCharSequence lunar$cacheVisualOrder2(
      Language var1, FormattedText var2, Operation<FormattedCharSequence> var3, @Local(argsOnly = true) String var4
   ) {
      return OOCOCHORHCRCROHCICCHIIRCHCOIIR.ORCRRHRROIIROIHRHRHHCHORHRIHOC(var4);
   }

   @WrapOperation(
      method = {"text(Lnet/minecraft/client/gui/Font;Ljava/lang/String;IIIZ)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/chat/FormattedText;of(Ljava/lang/String;)Lnet/minecraft/network/chat/FormattedText;"
      )}
   )
   private FormattedText lunar$cacheVisualOrder3(String var1, Operation<FormattedText> var2) {
      return null;
   }

   @ModifyVariable(
      method = {"innerBlit$v26_1(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lcom/mojang/blaze3d/textures/GpuTextureView;Lcom/mojang/blaze3d/textures/GpuSampler;IIIIFFFFI)V", "innerBlit$v26_3(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lcom/mojang/renderpearl/api/textures/GpuTextureView;Lcom/mojang/renderpearl/api/textures/GpuSampler;IIIIFFFFI)V"},
      at = {@At("HEAD")},
      ordinal = 4,
      argsOnly = true
   )
   private int lunar$tintGuiTexture(int var1) {
      return com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OCICCHRRRCCIIRIIORORCCCHIIRICI(
         var1
      );
   }

   @ModifyVariable(
      method = {"innerTiledBlit$v26_1", "innerTiledBlit$v26_3"},
      at = {@At("HEAD")},
      ordinal = 6,
      argsOnly = true
   )
   private int lunar$tintGuiTiledTexture(int var1) {
      return com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OCICCHRRRCCIIRIIORORCCCHIIRICI(
         var1
      );
   }

   @ModifyVariable(
      method = {"text(Lnet/minecraft/client/gui/Font;Lnet/minecraft/util/FormattedCharSequence;IIIZ)V"},
      at = {@At("HEAD")},
      ordinal = 2,
      argsOnly = true
   )
   private int lunar$overlayGuiTextColorHook(int var1) {
      return com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RIORCHIHHRIROCOOROHCHIIICCHCIH(
         var1
      );
   }
}
