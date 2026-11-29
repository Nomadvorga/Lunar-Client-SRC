package com.moonsworth.lunar.modern.optifine.mixin;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.optifine.shaders.MultiTexID;
import net.optifine.shaders.ShadersTex;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({AbstractTexture.class})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.IHCOHCICCORIIRCIRIORIICICHOIRC {
   @Shadow
   public MultiTexID multiTex;

   public void bridge$setMultiTextureBase(int var1) {
      int var2 = var1 == -1 ? 0 : var1;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 1) {
         if (this.multiTex != null && this.multiTex.base != var2) {
            if (this.multiTex.base == 0) {
               MultiTexID var4 = (MultiTexID)ShadersTex.multiTexMap.get(var1);
               if (var4 == this.multiTex) {
                  var4.base = var1;
               }
            } else {
               this.multiTex = null;
            }
         }
      } else {
         if (this.multiTex != null && this.multiTex.base != var1) {
            if (this.multiTex.base == 0) {
               MultiTexID var3 = (MultiTexID)ShadersTex.multiTexMap.get(var1);
               if (var3 == this.multiTex) {
                  var3.base = var1;
               }
            } else {
               this.multiTex = null;
            }
         }
      }
   }
}
