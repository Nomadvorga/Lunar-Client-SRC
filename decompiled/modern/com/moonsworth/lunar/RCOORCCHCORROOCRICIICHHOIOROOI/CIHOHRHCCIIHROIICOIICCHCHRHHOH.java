package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.mojang.blaze3d.vertex.BufferBuilder;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRROROCORRCIRRHIIORHICIRIHICIH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import com.moonsworth.lunar.ichor.api.IchorAPI;
import java.util.ServiceLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.components.Button.OnPress;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.packs.PackSelectionScreen;
import net.minecraft.client.gui.screens.packs.TransferableSelectionList_v1_16_1;
import net.minecraft.client.gui.screens.packs.TransferableSelectionList_v1_21_9;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.dimension.DimensionType;
import org.jspecify.annotations.Nullable;

public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   private static CIHOHRHCCIIHROIICOIICCHCHRHHOH HRHORHIIIHOHOICHCRRIHIHCICIRRI;

   public static CIHOHRHCCIIHROIICOIICCHCHRHHOH HIHCRCOOCCCCHHHOIHRICHRRIHCRHI() {
      if (HRHORHIIIHOHOICHCRRIHIHCICIRRI == null) {
         CRRCORCHIOCRROCCCHRORCOORCCRCI var0 = (CRRCORCHIOCRROCCCHRORCOORCCRCI)IchorAPI.getPipeline(
               com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class
            )
            .orElseThrow();
         com.moonsworth.lunar.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var1 = com.moonsworth.lunar.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.IHROROCHCCRRHIHCRCROROHHIIHCIO(
            var0.ORCHHCRRIRCCHOCCIIOOCCCRCROIIO().CRCCCHICRRCICHCCRHOHRCIIIHOCOH()
         );
         ClassLoader var2 = CIHOHRHCCIIHROIICOIICCHCHRHHOH.class.getClassLoader();

         for (CIHOHRHCCIIHROIICOIICCHCHRHHOH var5 : ServiceLoader.load(CIHOHRHCCIIHROIICOIICCHCHRHHOH.class, var2)) {
            if (var5.getMinecraftVersion().equals(var1)) {
               HRHORHIIIHOHOICHCRRIHIHCICIRRI = var5;
               break;
            }
         }

         if (HRHORHIIIHOHOICHCRRIHIHCICIRRI == null) {
            throw new IllegalStateException("No MultiBridge found for Minecraft version " + var1);
         }
      }

      return HRHORHIIIHOHOICHCRRIHIHCICIRRI;
   }

   public abstract com.moonsworth.lunar.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI getMinecraftVersion();

   public abstract ClientPacketListener HHIRCHCCRIROHRICOOOCIIHOCIROHC();

   public void CCOCCIOOHHRRIICHOIIOHCOCHIRHHI() {
   }

   public abstract Component HOHCICRCRCCOIHRHIRCRROIORCCHII(String var1);

   public abstract Component OCRRCCIOIOHIIICHIHRCOOHRORHIOI(String var1);

   public abstract Component RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1, Object... var2);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   public Provider HICRHORRHRORRRCOHRCRIROHCIOHCI() {
      return null;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Nullable
   public Reference<DimensionType> RHCIRCIHHHIORORHORCHCOIHCRHRHR(ClientPacketListener var1) {
      return null;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   public Context ORIORIICIIHHRCHICIHCIHIIOCIRCI() {
      throw new UnsupportedOperationException("This needs to be implemented!");
   }

   public abstract void RHCIRCIHHHIORORHORCHCOIHCRHRHR(BufferBuilder var1);

   public Button RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1, int var2, int var3, int var4, Component var5, OnPress var6) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15
         ? Button.builder$v1_19_3(var5, var6).pos(var1, var2).size(var3, var4).build()
         : new Button(var1, var2, var3, var4, var5, var6) {
            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               min = 16
            )
            public boolean isFocused$v1_19_4() {
               return false;
            }

            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               min = 16
            )
            public void setFocused$v1_19_4(boolean var1) {
            }

            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
            public void renderContents$v1_21_11(GuiGraphics var1, int var2, int var3, float var4) {
            }

            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               min = 36
            )
            public void extractContents$v26_1(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
            }
         };
   }

   public Button RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1, int var2, int var3, int var4, Component var5, OnPress var6, CRROROCORRCIRRHIIORHICIRIHICIH var7) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15
         ? Button.builder$v1_19_3(var5, var6).pos(var1, var2).size(var3, var4).tooltip(Tooltip.create(var7.CHCCICIHRICIHROCIHRHIIRHROOIRI())).build()
         : new Button(var1, var2, var3, var4, var5, var6, var7) {
            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               min = 16
            )
            public boolean isFocused$v1_19_4() {
               return false;
            }

            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               min = 16
            )
            public void setFocused$v1_19_4(boolean var1) {
            }

            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
            public void renderContents$v1_21_11(GuiGraphics var1, int var2, int var3, float var4) {
            }

            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               min = 36
            )
            public void extractContents$v26_1(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
            }
         };
   }

   public Object RHCIRCIHHHIORORHORCHCOIHCRHRHR(Minecraft var1, Screen var2, int var3, int var4, Component var5) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         return new TransferableSelectionList_v1_21_9(var1, (PackSelectionScreen)var2, var3, var4, var5);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
         return new TransferableSelectionList_v1_16_1(var1, (PackSelectionScreen)var2, var3, var4, var5);
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 15
            ? new TransferableSelectionList_v1_16_1(var1, var2, var3, var4, var5)
            : new TransferableSelectionList_v1_16_1(var1, var3, var4, var5);
      }
   }
}
