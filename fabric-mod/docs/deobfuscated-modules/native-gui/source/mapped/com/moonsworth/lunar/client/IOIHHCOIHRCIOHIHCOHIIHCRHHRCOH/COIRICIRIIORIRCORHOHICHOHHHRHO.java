package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BooleanSupplier;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;
import recovered.nativegui.options.Option;

public abstract class COIRICIRIIORIRCORHOHICHOHHHRHO<T> extends Option<T> {
   private Set<HHIICHROIRHHCIRCIIOCOOHICCRIOC> RICIOIIHICCIOCOCOICRRCRRRIHORR = new HashSet<>();
   private boolean HOHRRIHROCOROCHCIRIIRCCOICIRIR = true;
   private boolean IRROOIRRHRCOIHCRRCICOCCRRROHIH = false;
   private long CHHHCHOCIOOORCRRIHHIHIRCOOHHOR;
   private boolean IOHRIORHHRCOHCOROCRCOIIOOOORRC;
   private int OHRHCCIHCOOIOROOHIOOHRIIHHRIOI = 200;
   private com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC CORRHHIOCHHIIIHOHHCHHIHCOCHIHC;
   private final List<Runnable> OCHCHCHHRCIOCOIOOHOIRRIHHHRHII = new ArrayList<>();
   private final List<BooleanConsumer> HICOCCCOIRIRICORCOOCIOCOIOOCRO = new ArrayList<>();

   public COIRICIRIIORIRCORHOHICHOHHHRHO(
      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1,
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var2,
      Codec<T> var3,
      T var4
   ) {
      super(
         var2, var3, com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.KEYBIND, (T)var4
      );
      this.CORRHHIOCHHIIIHOHHCHHIHCOCHIHC = var1;
      com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         this
      );
   }

   public COIRICIRIIORIRCORHOHICHOHHHRHO(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      Codec<T> var2,
      T var3,
      BooleanSupplier var4
   ) {
      super(
         var1,
         var2,
         com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.KEYBIND,
         (T)var3,
         var4
      );
      com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         this
      );
   }

   public COIRICIRIIORIRCORHOHICHOHHHRHO<T> COCICIOHOOIIHHHIRCHORHIIHOHRIR(Runnable var1) {
      this.OCHCHCHHRCIOCOIOOHOIRRIHHHRHII.add(var1);
      return this;
   }

   public COIRICIRIIORIRCORHOHICHOHHHRHO<T> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(BooleanConsumer var1) {
      this.HICOCCCOIRIRICORCOOCIOCOIOOCRO.add(var1);
      return this;
   }

   public COIRICIRIIORIRCORHOHICHOHHHRHO<T> RCOHCIHCCCHCRORRCRIIIRHRRHORIR(boolean var1) {
      this.HOHRRIHROCOROCHCIRIIRCCOICIRIR = var1;
      return this;
   }

   public COIRICIRIIORIRCORHOHICHOHHHRHO<T> HOICCCCOIRIRROHOIIRIICOICROOIO(boolean var1) {
      this.IRROOIRRHRCOIHCRRCICOCCRRROHIH = var1;
      return this;
   }

   @Override
   public JsonElement provide() {
      JsonObject var1 = (JsonObject)super.provide();
      var1.add("clashesWith", this.COOOCCROIRCCOIHIOHRCCIIRIRCIRC());
      return var1;
   }

   @Nullable
   @Override
   public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
      return this.provide();
   }

   private JsonArray COOOCCROIRCCOIHIOHRCCIIRIRCIRC() {
      JsonArray var1 = new JsonArray();

      for (HHIICHROIRHHCIRCIIOCOOHICCRIOC var3 : this.RICIOIIHICCIOCOCOICRRCRRRIHORR) {
         JsonObject var4 = new JsonObject();
         String var5 = var3.id();
         var4.addProperty("id", OCCCRIOCCCOCOHHROCOICRIIHCICIC.HRIHRHHORCCCIRRHHRCCIHOHOCCOII().getOrDefault(var5, var5));
         var4.addProperty("source", var3.CHOOCRCHRRHOIIIRIORHOCRROOHORO().name());
         var1.add(var4);
      }

      return var1;
   }

   public abstract boolean isKeyDown();

   public abstract boolean IOHRRHRIRCOIOORHIRHIICICIOROIR();

   public abstract OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RHOIOCIROICIOCIROOOOIHRROOHRCO();

   public boolean isUnique() {
      return this.RICIOIIHICCIOCOCOICRRCRRRIHORR.size() <= 1;
   }

   public Set<HHIICHROIRHHCIRCIIOCOOHICCRIOC> HOIHHOOIHCIIIRCHRROCRCHCROIOIR() {
      return this.isUnique() ? Collections.emptySet() : this.RICIOIIHICCIOCOCOICRRCRRRIHORR;
   }

   public void IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(Set<HHIICHROIRHHCIRCIIOCOOHICCRIOC> var1) {
      Set var2 = this.RICIOIIHICCIOCOCOICRRCRRRIHORR;
      this.RICIOIIHICCIOCOCOICRRCRRRIHORR = var1;
      if (com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COIRICIRIIORIRCORHOHICHOHHHRHO.HRIOIRCCIRIORHRRIOOOOOHOCRHHCC
         != null) {
         for (HHIICHROIRHHCIRCIIOCOOHICCRIOC var4 : var2) {
            if (var4.IOIHOCIICHRHCHCCICRRIHRRHROCHH() instanceof COIRICIRIIORIRCORHOHICHOHHHRHO var5) {
               var5.RCOIOHHCOCRRHHCOICOICIRRRHIOOI();
            }
         }

         for (HHIICHROIRHHCIRCIIOCOOHICCRIOC var8 : var1) {
            if (var8.IOIHOCIICHRHCHCCICRRIHRRHROCHH() instanceof COIRICIRIIORIRCORHOHICHOHHHRHO var9) {
               var9.RCOIOHHCOCRRHHCOICOICIRRRHIOOI();
            }
         }

         this.RCOIOHHCOCRRHHCOICOICIRRRHIOOI();
      }
   }

   protected void RCOIOHHCOCRRHHCOICOICIRRRHIOOI() {
      if (this.isUnique()) {
         if (this.CIRCOICOORRHOCICCCRHROORCIRRHH != null) {
            this.CIRCOICOORRHOCICCCRHROORCIRRHH.remove(com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.DUPLICATE_KEY);
         }
      } else {
         this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.DUPLICATE_KEY);
      }

      this.ROOCCOCIHOOIHIIICCIOORRHCHHHIC();
   }

   @Generated
   public boolean HHCRHRHIIHOICOIIHOOHRHRICCRCHI() {
      return this.HOHRRIHROCOROCHCIRIIRCCOICIRIR;
   }

   @Generated
   public boolean IOIIHIRROOHCIHIOOHOIHCRCCRHRIO() {
      return this.IRROOIRRHRCOIHCRRCICOCCRRROHIH;
   }

   @Generated
   public long HIOHCHOIOIHRCIICRIOHROCCOHORIH() {
      return this.CHHHCHOCIOOORCRRIHHIHIRCOOHHOR;
   }

   @Generated
   public void IOHORHROICOIIHOCIHCRCCIOHHIHRH(long var1) {
      this.CHHHCHOCIOOORCRRIHHIHIRCOOHHOR = var1;
   }

   @Generated
   public boolean isDown() {
      return this.IOHRIORHHRCOHCOROCRCOIIOOOORRC;
   }

   @Generated
   public void HHHICCOCCOHIICCHRIHIOOOHHHROHH(boolean var1) {
      this.IOHRIORHHRCOHCOROCRCOIIOOOORRC = var1;
   }

   @Generated
   public int OIICIIRHCICIHORRCRIOCIORRORCIH() {
      return this.OHRHCCIHCOOIOROOHIOOHRIIHHRIOI;
   }

   @Generated
   public void CIOHIHIOIICHROORHHCHOOCOCCCCRH(int var1) {
      this.OHRHCCIHCOOIOROOHIOOHRIIHHRIOI = var1;
   }

   @Generated
   public com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC ROHORRCRIRHCOHCRICHICRRIRHIROH() {
      return this.CORRHHIOCHHIIIHOHHCHHIHCOCHIHC;
   }

   @Generated
   public void RCRCIRCCHIIHOCCRRICHICCCRHRHIH(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1) {
      this.CORRHHIOCHHIIIHOHHCHHIHCOCHIHC = var1;
   }

   @Generated
   public List<Runnable> IORORCHOHIIRCHIHIIOICICIIOCROO() {
      return this.OCHCHCHHRCIOCOIOOHOIRRIHHHRHII;
   }

   @Generated
   public List<BooleanConsumer> RICHRRRCCCOCHOIORHICRORROCHOOI() {
      return this.HICOCCCOIRIRICORCOOCIOCOIOOCRO;
   }
}
