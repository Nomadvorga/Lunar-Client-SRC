package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.google.common.collect.Sets;
import com.mojang.blaze3d.font.GlyphProvider;
import com.mojang.blaze3d.font.UnbakedGlyph;
import com.mojang.blaze3d.font.GlyphProvider.Conditional;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.client.gui.font.FontOption;
import net.minecraft.client.gui.font.glyphs.SpecialGlyphs;
import net.minecraft.util.Mth;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 35
)
public final class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   private CIHOHRHCCIIHROIICOIICCHCHRHHOH() {
   }

   public static CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR RHCIRCIHHHIORORHORCHCOIHCRHRHR(List<Conditional> var0, Set<FontOption> var1) {
      IntOpenHashSet var2 = new IntOpenHashSet();
      ArrayList var3 = new ArrayList();

      for (Conditional var5 : var0) {
         if (var5.filter().apply(var1)) {
            var3.add(var5.provider());
            var2.addAll(var5.provider().getSupportedGlyphs());
         }
      }

      Int2ObjectOpenHashMap var6 = new Int2ObjectOpenHashMap();
      HashSet var7 = Sets.newHashSet();
      var2.forEach(var3x -> {
         for (GlyphProvider var5x : var3) {
            UnbakedGlyph var6x = var5x.getGlyph$v1_21_9(var3x);
            if (var6x != null) {
               var7.add(var5x);
               if (var6x.info() != SpecialGlyphs.MISSING) {
                  ((IntList)var6.computeIfAbsent(Mth.ceil(var6x.info().getAdvance(false)), var0xx -> new IntArrayList())).add(var3x);
               }
               break;
            }
         }
      });
      return new CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3.stream().filter(var7::contains).toList(), var6);
   }

   public static record RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      private final List<GlyphProvider> IIRRHOHOHHIOHRHCCHIIIOROHIROHC;
      private final Int2ObjectMap<IntList> IIIHHIIHHIHIIIOOCCICIRROCCCOIO;

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(List<GlyphProvider> var1, Int2ObjectMap<IntList> var2) {
         this.IIRRHOHOHHIOHRHCCHIIIOROHIROHC = var1;
         this.IIIHHIIHHIHIIIOOCCICIRROCCCOIO = var2;
      }

      public List<GlyphProvider> CRCOOROOOOCCOORROHICROOIORRRHI() {
         return this.IIRRHOHOHHIOHRHCCHIIIOROHIROHC;
      }

      public Int2ObjectMap<IntList> RHROCIOOHHOOROHCCCOHIHOHOROORI() {
         return this.IIIHHIIHHIHIIIOOCCICIRROCCCOIO;
      }
   }
}
