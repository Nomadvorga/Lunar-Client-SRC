package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.function.BooleanSupplier;
import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.TestOnly;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC implements OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> {
   private final List<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> RCOHRCOIRIOIRICCCOCIHHIOCRCCHI;
   private final List<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> HIIHROOHIOIHHOIIHOIOORRIICHOOI = new ArrayList<>();
   @Nullable
   private BooleanSupplier IIHROOCCCCHCIHCCCOOCIHICIRROHI = null;
   private boolean HOCHRCRORHCCROCCIIIRCRHIIRIOOR;
   private boolean IHCIIOCHHRCHROOCCIHRCOCHRIRRCO;

   public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>[] var1) {
      this.RCOHRCOIRIOIRICCCOCIHHIOCRCCHI = new LinkedList<>(List.of(var1));
   }

   public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRIHCRIRROOHHOHCCHOCIICHHIRRHR(HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>... var1) {
      this.HIIHROOHIOIHHOIIHOIOORRIICHOOI.addAll(Arrays.asList(var1));
      return this;
   }

   public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(@NotNull BooleanSupplier var1) {
      if (this.IIHROOCCCCHCIHCCCOOCIHICIRROHI == null) {
         this.IIHROOCCCCHCIHCCCOOCIHICIRROHI = var1;
      } else {
         BooleanSupplier var2 = this.IIHROOCCCCHCIHCCCOOCIHICIRROHI;
         this.IIHROOCCCCHCIHCCCOOCIHICIRROHI = () -> var2.getAsBoolean() || var1.getAsBoolean();
      }

      return this;
   }

   public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ROHRORIOICHORHHHCRCIIRRHCCCOIR(@NotNull BooleanSupplier var1) {
      if (var1.getAsBoolean()) {
         this.HOCHRCRORHCCROCCIIIRCRHIIRIOOR = true;
      }

      return this;
   }

   public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HOOIOCIHRHIHCRRORICHHOIIRHOCRR(boolean var1) {
      this.IHCIIOCHHRCHROOCCIHRCOCHRIRRCO = var1;
      return this;
   }

   @TestOnly
   @Override
   public void CIOOHROCRROCCORRIOOORORRCIRIOH(boolean var1) {
      this.HOCHRCRORHCCROCCIIIRCRHIIRIOOR |= var1;
   }

   public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(int... var1) {
      for (int var5 : var1) {
         if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION == var5) {
            return this;
         }
      }

      this.HOCHRCRORHCCROCCIIIRCRHIIRIOOR = true;
      return this;
   }

   public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(int... var1) {
      for (int var5 : var1) {
         if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION == var5) {
            this.HOCHRCRORHCCROCCIIIRCRHIIRIOOR = true;
            break;
         }
      }

      return this;
   }

   public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CORCRIRHROCICICHRHCIRCIHRHCIIO(String... var1) {
      for (String var5 : var1) {
         if (!OCCCRIOCCCOCOHHROCOICRIIHCICIC.hasModule(var5)) {
            this.HOCHRCRORHCCROCCIIIRCRHIIRIOOR = true;
            break;
         }
      }

      return this;
   }

   public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ORROHCOIIRHIHRRRICICIHOOCIOIRO(String... var1) {
      for (String var5 : var1) {
         if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.hasModule(var5)) {
            this.HOCHRCRORHCCROCCIIIRCRHIIRIOOR = true;
            break;
         }
      }

      return this;
   }

   @Override
   public boolean OCCCCHHHHCOCIHOROCRCCHRRROHOCR() {
      return this.IHCIIOCHHRCHROOCCIHRCOCHRIRRCO;
   }

   public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCCCHHOIROHHRCCHROIRHCOCCCOICO(int var1) {
      ArrayList var2 = new ArrayList(this.RCOHRCOIRIOIRICCCOCIHHIOCRCCHI.size() - var1);

      for (int var3 = var1; var3 < this.RCOHRCOIRIOIRICCCOCIHHIOCRCCHI.size(); var3++) {
         var2.add(this.RCOHRCOIRIOIRICCCOCIHHIOCRCCHI.remove(var1));
      }

      CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var4 = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var2);
      var4.HIIHROOHIOIHHOIIHOIOORRIICHOOI.addAll(this.HIIHROOHIOIHHOIIHOIOORRIICHOOI);
      var4.IIHROOCCCCHCIHCCCOOCIHICIRROHI = this.IIHROOCCCCHCIHCCCOOCIHICIRROHI;
      var4.HOCHRCRORHCCROCCIIIRCRHIIRIOOR = this.HOCHRCRORHCCROCCIIIRCRHIIRIOOR;
      return var4;
   }

   @Generated
   @Override
   public List<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> ICHCCIHRRRICCCRIHCHIIRICHCIOOI() {
      return this.RCOHRCOIRIOIRICCCOCIHHIOCRCCHI;
   }

   @Generated
   @Override
   public List<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> RHCORROHCCICOHHCICRIOIRIICHOHI() {
      return this.HIIHROOHIOIHHOIIHOIOORRIICHOOI;
   }

   @Nullable
   @Generated
   @Override
   public BooleanSupplier IIOHOIRHRHOOCCICHOCOOCRICIOICR() {
      return this.IIHROOCCCCHCIHCCCOOCIHICIRROHI;
   }

   @Generated
   @Override
   public boolean HHCHHOROHHCOHHCHIROIRRHROICIOO() {
      return this.HOCHRCRORHCCROCCIIIRCRHIIRIOOR;
   }

   @Generated
   public boolean HICOHICHCICICCIICOHICRRRIRHORO() {
      return this.IHCIIOCHHRCHROOCCIHRCOCHRIRRCO;
   }

   @Generated
   public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(List<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> var1) {
      this.RCOHRCOIRIOIRICCCOCIHHIOCRCCHI = var1;
   }
}
