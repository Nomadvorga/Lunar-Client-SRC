package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import lombok.Generated;
import net.minecraft.client.renderer.StagedVertexBuffer.Draw;
import net.minecraft.client.renderer.StagedVertexBuffer.ExecuteInfo;
import net.minecraft.client.renderer.feature.FeatureFrameContext;
import net.minecraft.client.renderer.feature.RenderTypeFeatureRenderer.Group;
import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
public final class CIORRIHHOHCOOOHRIIRORCORIIOIRH {
   private static final List<Runnable> tasks = new ArrayList<>();
   private static final List<PreparedRenderType> OCROOHRCHOIHHROORHIHRCOIOIOCIO = new ArrayList<>();
   private static final List<ExecuteInfo> IICHIHOHHHIOOORRRICIOCCOIRRIIR = new ArrayList<>();

   public static void ROOOOIRORIROCOHRHROOCCICIORCCO(List<Runnable> var0) {
      tasks.addAll(var0);
   }

   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(Group var0, FeatureFrameContext var1, OitStage var2, RenderPass var3) {
      for (int var4 = 0; var4 < var0.draws.size(); var4++) {
         PreparedRenderType var5 = (PreparedRenderType)var0.drawRenderTypes.get(var4);
         ExecuteInfo var6 = var1.stagedVertexBuffer().getExecuteInfo((Draw)var0.draws.get(var4));
         if (var6 != null) {
            if (var5.oitPipelineSet$v26_3() != null) {
               var5.drawFromBufferOit$v26_3(var6, var2, var3);
            } else if (var2 == OitStage.DEPTH_BOUNDS) {
               OCROOHRCHOIHHROORHIHRCOIOIOCIO.add(var5);
               IICHIHOHHHIOOORRRICIOCCOIRRIIR.add(var6);
            }
         }
      }
   }

   public static void flush() {
      try {
         tasks.forEach(Runnable::run);
         if (!IICHIHOHHHIOOORRRICIOCCOIRRIIR.isEmpty()) {
            RenderTarget var0 = (RenderTarget)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getMainRenderTarget();
            RenderPass var1 = RenderSystem.getDevice$v26_3()
               .createCommandEncoder()
               .createRenderPass(
                  () -> "Lunar non-OIT features", var0.getColorTextureView$v26_3(), Optional.empty(), var0.getDepthTextureView$v26_3(), OptionalDouble.empty()
               );

            try {
               RenderSystem.bindDefaultUniforms$v26_3(var1);

               for (int var2 = 0; var2 < IICHIHOHHHIOOORRRICIOCCOIRRIIR.size(); var2++) {
                  OCROOHRCHOIHHROORHIHRCOIOIOCIO.get(var2).drawFromBuffer$v26_3(IICHIHOHHHIOOORRRICIOCCOIRRIIR.get(var2), var1);
               }
            } catch (Throwable var9) {
               if (var1 != null) {
                  try {
                     var1.close();
                  } catch (Throwable var8) {
                     var9.addSuppressed(var8);
                  }
               }

               throw var9;
            }

            if (var1 != null) {
               var1.close();
            }

            return;
         }
      } finally {
         tasks.clear();
         OCROOHRCHOIHHROORHIHRCOIOIOCIO.clear();
         IICHIHOHHHIOOORRRICIOCCOIRRIIR.clear();
      }
   }

   @Generated
   private CIORRIHHOHCOOOHRIIRORCORIIOIRH() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
