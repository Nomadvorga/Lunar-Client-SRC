package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OOCOCHORHCRCROHCICCHIIRCHCOIIR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.core.particles.ParticleTypes;
import org.joml.Vector3f;

public class OOIOHIROHHHOCIRHHIIIRROOOCHOCR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(OOCOCHORHCRCROHCICCHIIRCHCOIIR var1, Vector3f[] var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.RROOORCCHOCIOIOCHIICHRCOHORHOH()) {
         ParticleEngine var3 = ((Minecraft)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()).particleEngine;
         ThreadLocalRandom var4 = ThreadLocalRandom.current();
         int var5 = var2.length;

         for (int var6 = 0; var6 < 40; var6++) {
            double var7 = (double)var4.nextFloat() * 0.8 - 0.4;
            double var9 = (double)var4.nextFloat() * (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8 ? 2.2 : 2.0);
            double var11 = (double)var4.nextFloat() * 0.8 - 0.4;
            Particle var13 = var3.createParticle(
               OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8 ? ParticleTypes.ELECTRIC_SPARK$v1_17_0 : ParticleTypes.CRIT,
               (double)var1.bridge$getX() + 0.5,
               (double)var1.bridge$getY() + 0.5,
               (double)var1.bridge$getZ() + 0.5,
               var7,
               var9,
               var11
            );
            if (var13 != null) {
               Vector3f var14 = var2[var4.nextInt(var5)];
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
                  if (var13 instanceof SingleQuadParticle var15) {
                     var15.rCol$v1_21_9 = var14.x;
                     var15.gCol$v1_21_9 = var14.y;
                     var15.bCol$v1_21_9 = var14.z;
                  }
               } else {
                  var13.rCol$v1_16_1 = var14.x;
                  var13.gCol$v1_16_1 = var14.y;
                  var13.bCol$v1_16_1 = var14.z;
               }

               var13.gravity = 0.5F;
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
                  var13.friction$v1_17_0 = 0.8F;
                  var13.setLifetime((int)(2.4F / (var4.nextFloat() * 0.9F + 0.1F)));
               } else {
                  var13.setLifetime((int)(2.0F / (var4.nextFloat() * 0.9F + 0.1F)));
               }
            }
         }
      }
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Vector3f var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2,
      int var3,
      float var4
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO() != null) {
         float var5 = var1.x() + 0.5F + (float)var2.getOffsetX() * -0.45F;
         float var6 = var1.y() + 0.5F + (float)var2.getOffsetY() * -0.45F;
         float var7 = var1.z() + 0.5F + (float)var2.getOffsetZ() * -0.45F;
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var8 = var2.getAxis();
         ParticleEngine var9 = ((Minecraft)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()).particleEngine;
         ThreadLocalRandom var10 = ThreadLocalRandom.current();
         float var11 = (var4 - 1.0F) * 0.1F;
         float var12 = var4 * 0.5F;

         for (int var13 = 0; (float)var13 < 27.0F + var4 * 3.0F; var13++) {
            double var14 = ((double)var10.nextFloat() - 0.5)
               * (
                  var8
                        == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.X
                     ? 0.02
                     : 0.15 + (double)var11
               );
            double var16 = ((double)var10.nextFloat() - 0.5)
               * (
                  var8
                        == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.Y
                     ? 0.02
                     : 0.15 + (double)var11
               );
            double var18 = ((double)var10.nextFloat() - 0.5)
               * (
                  var8
                        == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.Z
                     ? 0.02
                     : 0.15 + (double)var11
               );
            Particle var20 = var9.createParticle(
               ParticleTypes.POOF,
               var8
                     == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.X
                  ? (double)var5 + (double)var10.nextFloat() * 0.15
                  : (double)var1.x() + 0.5 + (double)(var10.nextFloat() * var4) - (double)var12,
               var8
                     == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.Y
                  ? (double)var6 + (double)var10.nextFloat() * 0.15
                  : (double)var1.y() + 0.5 + (double)(var10.nextFloat() * var4) - (double)var12,
               var8
                     == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.Z
                  ? (double)var7 + (double)var10.nextFloat() * 0.15
                  : (double)var1.z() + 0.5 + (double)(var10.nextFloat() * var4) - (double)var12,
               var14,
               var16,
               var18
            );
            if (var20 != null) {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
                  if (var20 instanceof SingleQuadParticle var21) {
                     var21.rCol$v1_21_9 = com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.IOICRRHIHRRIRICCOROCRRRHIICIIO(var3);
                     var21.gCol$v1_21_9 = com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.CIICOCRCHIHICCCCOOIOOCRIRHCOIO(var3);
                     var21.bCol$v1_21_9 = com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.HOOCCCCCHCRIIRRIROORHRIRCCIHRI(var3);
                  }
               } else {
                  var20.rCol$v1_16_1 = com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.IOICRRHIHRRIRICCOROCRRRHIICIIO(var3);
                  var20.gCol$v1_16_1 = com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.CIICOCRCHIHICCCCOOIOOCRIRHCOIO(var3);
                  var20.bCol$v1_16_1 = com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.HOOCCCCCHCRIIRRIROORHRIRCCIHRI(var3);
               }

               var20.gravity = 0.0F;
               var20.setLifetime((int)(var10.nextFloat() * 14.0F + 7.0F + var4));
            }
         }
      }
   }
}
