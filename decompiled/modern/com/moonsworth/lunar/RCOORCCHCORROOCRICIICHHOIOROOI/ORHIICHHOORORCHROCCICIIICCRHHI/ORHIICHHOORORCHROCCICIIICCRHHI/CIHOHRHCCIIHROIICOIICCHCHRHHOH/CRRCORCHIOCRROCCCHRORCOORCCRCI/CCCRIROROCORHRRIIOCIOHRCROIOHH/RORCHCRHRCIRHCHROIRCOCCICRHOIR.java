package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.client.util.HCCOOCCICRRRICHIIIRRCOROCORIHR;
import com.moonsworth.lunar.lib.adventure.text.Component;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.DisplayRenderer_v1_20_0.TextDisplayRenderer;
import net.minecraft.world.entity.Display.TextDisplay;
import net.minecraft.world.entity.Display.TextDisplay.CachedInfo;
import net.minecraft.world.entity.Display.TextDisplay.CachedLine;
import net.minecraft.world.entity.Display.TextDisplay.TextRenderState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 17,
   max = 25
)
@Mixin({TextDisplayRenderer.class})
public abstract class RORCHCRHRCIRHCHROIRCOCCICRHOIR {
   @Shadow
   @Final
   public Font font;
   @Unique
   private Object[] lunar$values = null;
   @Unique
   private final List<Component> lunar$lineBuffer = new ArrayList<>();

   @Inject(
      method = {"renderInner(Lnet/minecraft/world/entity/Display$TextDisplay;Lnet/minecraft/world/entity/Display$TextDisplay$TextRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/Objects;requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;"
      )},
      cancellable = true
   )
   private void lunar$onRender(
      TextDisplay var1, TextRenderState var2, PoseStack var3, MultiBufferSource var4, int var5, float var6, CallbackInfo var7, @Local LocalRef<CachedInfo> var8
   ) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH var9 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1;
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var10 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1,
                  HCCOOCCICRRRICHIIIRRCOROCORIHR.CCHOOORCCOCHOHRRHORCCROCOIOICI(() -> this.lunar$splitLines(var9.bridge$getText(), var9.bridge$getLineWidth()))
               )
         );
      if (var10 != null) {
         if (var10.isCancelled()) {
            var7.cancel();
         } else {
            this.lunar$values = var10.RHIICHHORHOIHCRHHHIHOHIHROHCOC();
            if (var10.isModified()) {
               var8.set(this.lunar$buildCachedInfo(var10));
            }
         }
      }
   }

   @Unique
   private List<Component> lunar$splitLines(net.minecraft.network.chat.Component var1, int var2) {
      List var3 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH)this.font)
         .bridge$wrapLines(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1,
            var2
         );
      this.lunar$lineBuffer.clear();

      for (int var4 = 0; var4 < var3.size(); var4++) {
         this.lunar$lineBuffer
            .add(
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3.get(
                     var4
                  )
               )
            );
      }

      return this.lunar$lineBuffer;
   }

   @Unique
   private CachedInfo lunar$buildCachedInfo(
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      int var2 = var1.IOICROCCIOOHOCOORHRICIIIIHOIHH();
      ArrayList var3 = new ArrayList(var2);
      int var4 = 0;

      for (int var5 = 0; var5 < var2; var5++) {
         Component var6 = var1.HRRHIRHIICRICHHIORIORIORRRIHRC(var5);
         if (var6 != null) {
            net.minecraft.network.chat.Component var7 = (net.minecraft.network.chat.Component)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(
               var6
            );
            int var8 = this.font.width(var7);
            var4 = Math.max(var4, var8);
            var3.add(new CachedLine(var7.getVisualOrderText$v1_16_5(), var8));
         }
      }

      return new CachedInfo(var3, var4);
   }

   @Inject(
      method = {"renderInner(Lnet/minecraft/world/entity/Display$TextDisplay;Lnet/minecraft/world/entity/Display$TextDisplay$TextRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IF)V"},
      at = {@At("TAIL")}
   )
   private void lunar$onRenderPost(TextDisplay var1, TextRenderState var2, PoseStack var3, MultiBufferSource var4, int var5, float var6, CallbackInfo var7) {
      Object[] var8 = this.lunar$values;
      this.lunar$values = null;
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var9 = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.IROORICIORORHHCIRCHOCRHIOOCHHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1
            ),
            var8,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var3,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var4,
            var5
         ),
         var9
      );
      var9.CCCOOHCRRRRRCRIRIHROHHRIIHRCCC();
   }
}
