package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.RenderSystem;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Arrays;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30,
   max = 38
)
public final class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   private final String OIOIORIOCRRHRORCHROIICRCCRCICO;
   private final int CCROIHRRCOOCICRICROIHCRICHOIIO;
   private final int HHHRIHCHCRHHHCOHHCORROHRHOCCRR;
   private GpuBuffer[] buffers;
   private long[] IIOCOHCOHIIOIIOCOIHHIIOOHIHHHR;
   private int currentIndex;
   private long IOIOIIICIOCCOOCRIHRIOHIICHHROH;
   private long CHCCCHHOOOOHCRRIORRHCOIOIROOIC = -1L;

   public OROIHROHIRIOOOCCICOOOICHRCOCHI(GpuBuffer[] var1, String var2, int var3, int var4) {
      this.buffers = var1;
      this.OIOIORIOCRRHRORCHROIICRCCRCICO = var2;
      this.CCROIHRRCOOCICRICROIHCRICHOIIO = var3;
      this.HHHRIHCHCRHHHCOHHCORROHRHOCCRR = var4;
      this.IIOCOHCOHIIOIIOCOIHHIIOOHIHHHR = new long[var1.length];
      Arrays.fill(this.IIOCOHCOHIIOIIOCOIHHIIOOHIHHHR, -1L);
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(long var1, long var3, int var5) {
      this.IIOCOHCOHIIOIIOCOIHHIIOOHIHHHR[this.currentIndex] = var1;
      this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var3, var5);

      for (int var6 = 0; var6 < this.buffers.length; var6++) {
         if (this.IIOCOHCOHIIOIIOCOIHHIIOOHIHHHR[var6] <= var3) {
            this.currentIndex = var6;
            return;
         }
      }

      int var9 = this.buffers.length;
      GpuBuffer[] var7 = Arrays.copyOf(this.buffers, var9 + 1);
      long[] var8 = Arrays.copyOf(this.IIOCOHCOHIIOIIOCOIHHIIOOHIHHHR, var9 + 1);
      var8[var9] = -1L;
      var7[var9] = this.HCIIRHOOCRCHRHICORIHHOIHOIHHCC();
      this.buffers = var7;
      this.IIOCOHCOHIIOIIOCOIHHIIOOHIHHHR = var8;
      this.currentIndex = var9;
      this.IOIOIIICIOCCOOCRIHRIOHIICHHROH = var1;
   }

   private GpuBuffer HCIIRHOOCRCHRHICORIHHOIHOIHHCC() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         return RenderSystem.getDevice$v26_1()
            .createBuffer(() -> this.OIOIORIOCRRHRORCHROIICRCCRCICO, this.CCROIHRRCOOCICRICROIHCRICHOIIO, (long)this.HHHRIHCHCRHHHCOHHCORROHRHOCCRR);
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 35
            ? RenderSystem.getDevice$v1_21_5()
               .createBuffer$v1_21_11(() -> this.OIOIORIOCRRHRORCHROIICRCCRCICO, this.CCROIHRRCOOCICRICROIHCRICHOIIO, (long)this.HHHRIHCHCRHHHCOHHCORROHRHOCCRR)
            : RenderSystem.getDevice$v1_21_5()
               .createBuffer$v1_21_6(() -> this.OIOIORIOCRRHRORCHROIICRCCRCICO, this.CCROIHRRCOOCICRICROIHCRICHOIIO, this.HHHRIHCHCRHHHCOHHCORROHRHOCCRR);
      }
   }

   private void OROIHROHIRIOOOCCICOOOICHRCOCHI(long var1, long var3, int var5) {
      int var6 = this.buffers.length - 1;
      if (this.buffers.length > var5
         && var6 != this.currentIndex
         && var1 != this.CHCCCHHOOOOHCRRIORRHCOIOIROOIC
         && var1 - this.IOIOIIICIOCCOOCRIHRIOHIICHHROH > (long)this.buffers.length
         && this.IIOCOHCOHIIOIIOCOIHHIIOOHIHHHR[var6] <= var3
         && var1 - this.IIOCOHCOHIIOIIOCOIHHIIOOHIHHHR[var6] > (long)this.buffers.length) {
         GpuBuffer[] var7 = Arrays.copyOf(this.buffers, var6);
         long[] var8 = Arrays.copyOf(this.IIOCOHCOHIIOIIOCOIHHIIOOHIHHHR, var6);
         this.buffers[var6].close();
         this.buffers = var7;
         this.IIOCOHCOHIIOIIOCOIHHIIOOHIHHHR = var8;
         this.CHCCCHHOOOOHCRRIORRHCOIOIROOIC = var1;
      }
   }

   public GpuBuffer[] RCOCRROHRHHCHHIOHIIHIORRCOHRRO() {
      return this.buffers;
   }

   public int ORHCOOHHRRROIHORCCORRIHCHIICHR() {
      return this.currentIndex;
   }
}
