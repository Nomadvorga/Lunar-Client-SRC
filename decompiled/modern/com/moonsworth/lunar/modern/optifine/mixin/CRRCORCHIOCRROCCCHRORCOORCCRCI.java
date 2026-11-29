package com.moonsworth.lunar.modern.optifine.mixin;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import net.minecraft.core.Registry_v1_16_5;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.optifine.Config;
import net.optifine.ConnectedProperties;
import net.optifine.util.BlockUtils;
import net.optifine.util.PropertiesOrdered;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin({ConnectedProperties.class})
public class CRRCORCHIOCRROCCCHRORCOORCCRCI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   public String basePath;
   @Shadow
   public String name;
   @Shadow
   public String[] matchTiles;
   @Shadow
   public String[] tiles;
   @Shadow
   public int method;

   public String[] bridge$getMatchTiles() {
      return this.matchTiles;
   }

   public String[] bridge$parseMatchBlocks() {
      if (this.basePath != null && this.name != null) {
         ArrayList var1 = new ArrayList();
         String var2 = this.basePath + "/" + this.name + ".properties";

         try {
            label104: {
               String[] var21;
               try (InputStream var3 = Config.getResourceStream(new ResourceLocation(var2))) {
                  PropertiesOrdered var4 = new PropertiesOrdered();
                  var4.load(var3);
                  String var5 = var4.getProperty("matchBlocks");
                  if (var5 != null) {
                     var21 = Config.tokenize(var5, " ");

                     for (String var10 : var21) {
                        if (var10 != null && !var10.isEmpty()) {
                           String[] var11 = Config.tokenize(var10, ":");
                           String var12 = "minecraft";
                           String var13;
                           if (var11.length > 1 && this.bridge$isFullBlockName(var11)) {
                              var12 = var11[0];
                              var13 = var11[1];
                           } else {
                              var13 = var11[0];
                           }

                           ResourceLocation var14 = this.bridge$getBlockName(BlockUtils.getBlock(new ResourceLocation(var12, var13)));
                           if (var14 != null) {
                              var1.add(var14.toString());
                           }
                        }
                     }
                     break label104;
                  }

                  var21 = null;
               }

               return var21;
            }
         } catch (IOException var17) {
         }

         if (var1.isEmpty()) {
            String var18 = this.name;
            if (var18.startsWith("block_")) {
               var18 = var18.substring("block_".length());
               ResourceLocation var20 = this.bridge$getBlockName(BlockUtils.getBlock(new ResourceLocation(var18)));
               if (var20 != null) {
                  var1.add(var20.toString());
               }
            }
         }

         return var1.isEmpty() ? null : var1.toArray(new String[0]);
      } else {
         return null;
      }
   }

   @Unique
   private boolean bridge$isFullBlockName(String[] var1) {
      String var2 = var1[1];
      return var2.isEmpty() ? false : !var2.contains("=");
   }

   @Unique
   private ResourceLocation bridge$getBlockName(Block var1) {
      if (var1 == null) {
         return null;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14 ? Registry_v1_16_5.BLOCK.getKey(var1) : BuiltInRegistries.BLOCK.getKey(var1);
      }
   }

   public String[] bridge$getTiles() {
      return this.tiles;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getMethod() {
      int var1 = this.method;
      if (var1 >= 0 && var1 < com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.VALUES.length) {
         return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.VALUES[var1];
      } else {
         com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
            "[ConnectedPropertiesBridge] Unknown CTM method " + var1, new Object[0]
         );
         return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.NONE;
      }
   }
}
