package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.google.common.base.CaseFormat;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.lunarclient.apollo.module.modsetting.ModSettingModule;
import com.lunarclient.dfu.serialization.Codec;
import com.lunarclient.dfu.serialization.JsonOps;
import com.lunarclient.dfu.serialization.DataResult.Error;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.RRRHHRIRCHOHIRORRCRCHIROOHCHRO;
import java.io.IOException;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Predicate;
import lombok.Generated;
import org.jetbrains.annotations.MustBeInvokedByOverriders;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.VisibleForTesting;

public abstract class HHIICHROIRHHCIRCIIOCOOHICCRIOC<T>
   implements com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI,
   com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO,
   com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC,
   com.moonsworth.lunar.client.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>, T>,
   com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC,
   CRIHCRIRROOHHOHCCHOCIICHHIRRHR,
   Cloneable {
   private static final Map<Runnable, Consumer<?>> IICIORRCCCOOHIRRRCHIOIICOCORHO = new WeakHashMap<>();
   @RRRHHRIRCHOHIRORRCRCHIROOHCHRO
   private final String HCCCHHCOIOIOHORCICOORRORHRCIHI;
   private String CIICIRHOHHOIRHOHIHRRIIRIIOHIRH;
   @NotNull
   private final Codec<T> RIHRIOOHHOHHIRIOCHHCRCORRHHORO;
   private com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC HHIIOOCRCROOOHOOORRHCIICCOHOIC;
   private List<Consumer<T>> CORRHCRCRORCCOIORIROCIIOOCRCIR = new com.moonsworth.lunar.client.util.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
      0
   );
   private T defaultValue;
   private T value;
   @NotNull
   private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<?> OCIOORORHRHHRCCRIOCCHIHRRICICI;
   @Nullable
   private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<T> HCIHIIIOIIIROCCIHOCHCHCOCICRIR = null;
   private boolean OHHOOCHRCCHIIHHICIIHICIOICRCRH;
   private boolean HROCHHHOIIRHCHIIRHCRCCORRORCCH;
   protected Set<com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> CIRCOICOORRHOCICCCRHROORCIRRHH;
   private com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCORCIOOOCRICOCCHRICIRIRIOOICC;
   private HHIICHROIRHHCIRCIIOCOOHICCRIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CCCRCORRIIRCCCHCORIOOCHCOCCIOR;

   protected HHIICHROIRHHCIRCIIOCOOHICCRIOC(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      @NotNull Codec<T> var2,
      com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var3,
      T var4
   ) {
      this.HCCCHHCOIOIOHORCICOORRORHRCIHI = var1;
      this.RIHRIOOHHOHHIRIOCHHCRCORRHHORO = var2;
      this.HHIIOOCRCROOOHOOORRHCIICCOHOIC = var3;
      this.value = this.defaultValue = (T)var4;
      this.OCIOORORHRHHRCCRIOCCHIHRRICICI = new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         null, List.of(), null
      );
   }

   public HHIICHROIRHHCIRCIIOCOOHICCRIOC(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      @NotNull Codec<T> var2,
      com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var3,
      T var4,
      BooleanSupplier var5
   ) {
      this.HCCCHHCOIOIOHORCICOORRORHRCIHI = var1;
      this.RIHRIOOHHOHHIRIOCHHCRCORRHHORO = var2;
      this.HHIIOOCRCROOOHOOORRHCIICCOHOIC = var3;
      this.value = this.defaultValue = (T)var4;
      this.OCIOORORHRHHRCCRIOCCHIHRRICICI = new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         null, List.of(), var5
      );
   }

   @MustBeInvokedByOverriders
   protected void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.util.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> var1
   ) {
   }

   public T IHORCIOIOOHIHRRIIHHCRIOOHOHROO() {
      return this.value;
   }

   public void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(BooleanSupplier var1) {
      this.OCIOORORHRHHRCCRIOCCHIHRRICICI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(var1);
   }

   public <S extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<T>> S COCRHOOHOCCIIRORRHHCRCHOHHCHCI(Consumer<T> var1) {
      this.CORRHCRCRORCCOIORIROCIIOOCRCIR.add(var1);

      try {
         var1.accept(this.value);
      } catch (Exception var3) {
         var3.printStackTrace();
      }

      return (S)this;
   }

   public <S extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<T>> S HRIOHIIRHHRHHCRORHHIIIICCRRICC(Consumer<T> var1) {
      this.CORRHCRCRORCCOIORIROCIIOOCRCIR.add(var1);
      return (S)this;
   }

   public <S extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<T>> S OIHIOOCCCHCCROOIHIRCOIIRRRHRCC(Runnable var1) {
      this.CORRHCRCRORCCOIORIROCIIOOCRCIR.add(var1x -> var1.run());
      return (S)this;
   }

   public void CORCRIRHROCICICHRHCIRCIHRHCIIO(Runnable var1) {
      Consumer var2 = var1x -> var1.run();
      IICIORRCCCOOHIRRRCHIOIICOCORHO.put(var1, var2);
      this.CORRHCRCRORCCOIORIROCIIOOCRCIR.add(var2);
   }

   public void ORROHCOIIRHIHRRRICICIHOOCIOIRO(Runnable var1) {
      this.CORRHCRCRORCCOIORIROCIIOOCRCIR.remove(IICIORRCCCOOHIRRRCHIOIICOCORHO.remove(var1));
   }

   public void HHOROIOROHOCRHCRCCCHORRCIORIRI(Consumer var1) {
      this.CORRHCRCRORCCOIORIROCIIOOCRCIR.add(var1);

      for (HHIICHROIRHHCIRCIIOCOOHICCRIOC var3 : this.getChildren()) {
         var3.HHOROIOROHOCRHCRCCCHORRCIORIRI(var1);
      }
   }

   public String HOOHCOIOHIORRRICRIIRHRHOCCCIOI() {
      if (this.CIICIRHOHHOIRHOHIHRRIIRIIOHIRH == null) {
         this.CIICIRHOHHOIRHOHIHRRIIRIIOHIRH = CaseFormat.LOWER_CAMEL.to(CaseFormat.LOWER_HYPHEN, this.getId());
      }

      return this.CIICIRHOHHOIRHOHIHRRIIRIIOHIRH;
   }

   public abstract void RROROORHOCIHOHRICIOICCHICCRORH(String var1);

   public void RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(T var1) {
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((T)var1, false);
   }

   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(T var1, boolean var2) {
      boolean var3 = !Objects.equals(this.value, var1);
      if (var2 || var3) {
         this.value = (T)var1;
         if (this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR == null || this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR.IHOORRIHIRHRHOIOOOICHRCOIHIIRH().isEmpty()) {
            this.ROOCCOCIHOOIHIIICCIOORRHCHHHIC();
            if (var3) {
               this.RRIRRIHICRHRRHORRCIRIRRCRHHROR((T)var1);
            }
         }

         if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO() != null
            && !OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
               .HCHOCOCCCICHICOCHCCCORIOOHCIRI()
               .ICHORIOHHRRRHHHICOIRHCIOHHIIHH()
               .HIHOORCRIIHRIRIOCOCCOCIHIICCIC()) {
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCORCIHOIIRIHOIROIOCCCCHHOCHHC().HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(this);
         }
      }
   }

   private void RRIRRIHICRHRRHORRCIRIRRCRHHROR(T var1) {
      if (com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC() != null) {
         try {
            com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2 = com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
               .CCIOHICRRROIHRRIIRCIHCRCHCOIRI();
            if (var2 != null) {
               var2.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(ModSettingModule.class)
                  .ifPresent(
                     var2x -> ((com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)var2x)
                        .HOICCRHOIRIRIIHCOOHCIHIOHHHOHR()
                        .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this, var1)
                  );
            }
         } catch (Throwable var3) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
               "Apollo", "Apollo broadcast failed", new Object[]{var3}
            );
         }
      }
   }

   protected void ROOCCOCIHOOIHIIICCIOORRHCHHHIC() {
      this.CORRHCRCRORCCOIORIROCIIOOCRCIR.forEach(var1 -> var1.accept(this.value));
   }

   public void CRHICOOOCRHRIIHHOHHCRHICHIHROC(T var1) {
      if (!Objects.equals(this.value, var1)) {
         this.value = (T)var1;
         if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO() != null) {
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCORCIHOIIRIHOIROIOCCCCHHOCHHC().HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(this);
         }
      }
   }

   public void COIRICIRIIORIRCORHOHICHOHHHRHO(Object var1) {
      if (var1 instanceof HHIICHROIRHHCIRCIIOCOOHICCRIOC var2) {
         var1 = var2.get();
      }

      if (var1.getClass().isInstance(this.value)) {
         this.value = (T)var1;
      }
   }

   public void RHRIIIOICIOOICOHOIHHIIRORHORIR(HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> var1) {
      Object var2 = var1.get();
      if (var2 == null) {
         throw new IllegalArgumentException("Can't set value to null!");
      }

      if (this.value == null) {
         throw new IllegalArgumentException("Can't copy into a null option!");
      }

      Class var3 = this.value.getClass();
      Class var4 = var2.getClass();
      if (!Objects.equals(var3, var4)) {
         String var5 = String.format(
            "Can't set '%s %s' option value, expected %s, got %s from '%s %s'",
            this.getId(),
            this.getClass().getName(),
            var3,
            var4,
            var1.getId(),
            var1.getClass().getName()
         );
         throw new IllegalArgumentException(var5);
      }

      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((T)var2, false);
   }

   @Nullable
   public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IRHHORRHICRCCCHRCRHRCRIROIRCHH() {
      return this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR == null ? null : this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR.IRHHORRHICRCCCHRCRHRCRIROIRCHH();
   }

   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Predicate<@Nullable String> var1, T var2) {
      if (this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR == null) {
         this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR = new com.moonsworth.lunar.client.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO();
      }

      this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2);
   }

   public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> var1, @Nullable String var2) {
      if (this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR != null && this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR.test(var2)) {
         this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
            var1,
            com.moonsworth.lunar.client.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CLIENT_CRITERIA,
            (T)this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR.IOCRIHHICHOCRCRCCHORCICCCCHICI()
         );
      }
   }

   public void COIRICIRIIORIRCORHOHICHOHHHRHO(HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> var1) {
      if (this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR != null
         && this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR.IRHHORRHICRCCCHRCRHRCRIROIRCHH()
            == com.moonsworth.lunar.client.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CLIENT_CRITERIA) {
         this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
            var1,
            com.moonsworth.lunar.client.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CLIENT_CRITERIA,
            null
         );
      }
   }

   public Optional<T> IHOORRIHIRHRHOIOOOICHRCOIHIIRH() {
      return this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR == null ? Optional.empty() : this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR.IHOORRIHIRHRHOIOOOICHRCOIHIIRH();
   }

   public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> var1,
      com.moonsworth.lunar.client.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2,
      @Nullable T var3
   ) {
      if (this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR == null) {
         if (var3 == null) {
            return false;
         }

         this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR = new com.moonsworth.lunar.client.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO();
      }

      Object var4 = this.get();
      if (var3 == null) {
         if (this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR.RRHHRIICRHOCIRRHCCCRIHRICHOIOR()) {
            this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR = null;
         }
      } else {
         this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var2, var3);
      }

      Object var5 = this.get();
      this.RRIRRIHICRHRRHORRCIRIRRCRHHROR((T)var5);
      if (var4 != var5) {
         this.CORRHCRCRORCCOIORIROCIIOOCRCIR.forEach(var1x -> var1x.accept((T)var5));
         return true;
      } else {
         return false;
      }
   }

   @com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      HOCIRIHOICOCRRIRHCRCCHCOHCRHHH = com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.DYNAMICLISTENER_ISENABLED
   )
   public T get() {
      com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this);
      return (T)(this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR == null
         ? this.value
         : this.HCIHIIIOIIIROCCIHOCHCHCOCICRIR.IHOORRIHIRHRHOIOOOICHRCOIHIIRH().orElse(this.value));
   }

   public boolean isHidden() {
      return this.OCIOORORHRHHRCCRIOCCHIHRRICICI.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(this);
   }

   @VisibleForTesting
   public boolean RIRCHOHHRCORHIRHHCORCRHHHIHROR(boolean var1) {
      return this.OCIOORORHRHHRCCRIOCCHIHRRICICI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this, var1);
   }

   @Override
   public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject var1) {
      com.moonsworth.lunar.client.util.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2 = com.moonsworth.lunar.client.util.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         LinkedList::new, (Class)null
      );
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var2);
      List var3 = var2.build();
      JsonObject var4 = var3 == null ? var1 : new JsonObject();
      if (!Objects.equals(this.value, this.getDefaultValue())) {
         this.RIHRIOOHHOHHIRIOCHHCRCORRHHORO
            .encodeStart(JsonOps.INSTANCE, this.value)
            .ifError(var1x -> this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1x, false))
            .ifSuccess(var3x -> {
               if (var3 == null) {
                  if (var3x instanceof JsonObject var4x) {
                     if (!var4x.isEmpty()) {
                        var4.add(this.HCCCHHCOIOIOHORCICOORRORHRCIHI, var4x);
                     }
                  } else if (var3x instanceof JsonArray var5) {
                     if (!var5.isEmpty()) {
                        var4.add(this.HCCCHHCOIOIOHORCICOORRORHRCIHI, var5);
                     }
                  } else if (!var3x.isJsonNull()) {
                     var4.add(this.HCCCHHCOIOIOHORCICOORRORHRCIHI, var3x);
                  }
               } else {
                  var4.add("value", var3x);
               }
            });
      } else if (var3 == null) {
         var4.remove(this.HCCCHHCOIOIOHORCICOORRORHRCIHI);
      }

      if (var3 != null) {
         for (HHIICHROIRHHCIRCIIOCOOHICCRIOC var6 : var3) {
            var6.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var4);
         }

         if (!var4.isEmpty()) {
            var1.add(this.HCCCHHCOIOIOHORCICOORRORHRCIHI, var4);
         }
      }
   }

   @Override
   public void load(JsonObject var1) {
      if (var1.has(this.HCCCHHCOIOIOHORCICOORRORHRCIHI) && !var1.get(this.HCCCHHCOIOIOHORCICOORRORHRCIHI).isJsonNull()) {
         com.moonsworth.lunar.client.util.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2 = com.moonsworth.lunar.client.util.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
            LinkedList::new, (Class)null
         );
         this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var2);
         List var3 = var2.build();
         JsonElement var4 = var1.get(this.HCCCHHCOIOIOHORCICOORRORHRCIHI);
         if (var3 != null && var4.isJsonObject()) {
            JsonObject var5 = var4.getAsJsonObject();
            String var6 = "value";
            if (var5.has(var6) && !var5.get(var6).isJsonNull()) {
               this.RIHRIOOHHOHHIRIOCHHCRCORRHHORO
                  .parse(JsonOps.INSTANCE, var5.get(var6))
                  .ifError(var1x -> this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1x, true))
                  .ifSuccess(this::RCOOHCHOIROIOIOHIOHIHIOOIRHOOR);
            }

            for (HHIICHROIRHHCIRCIIOCOOHICCRIOC var8 : var3) {
               var8.load(var5);
            }
         } else {
            this.RIHRIOOHHOHHIRIOCHHCRCORRHHORO
               .parse(JsonOps.INSTANCE, var4)
               .ifError(var1x -> this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1x, true))
               .ifSuccess(this::RCOOHCHOIROIOIOHIOHIHIOOIRHOOR);
         }
      } else {
         this.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(this.getDefaultValue());
      }
   }

   private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Error<?> var1, boolean var2) {
      if (com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SENTRY_OPTION_PARSING
         .isEnabled()) {
         com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
            new IOException((var2 ? "Error loading option " : "Error saving option ") + this + ": " + var1), var2 ? "Option Load" : "Option Save"
         );
      } else {
         com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
            (var2 ? "Error loading option " : "Error saving option ") + this + ": " + var1, new Object[0]
         );
      }
   }

   public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject var1, boolean var2) {
      try {
         this.load(var1);
      } finally {
         if (var2) {
            this.ROOCCOCIHOOIHIIICCIOORRHCHHHIC();
         }
      }
   }

   public void reset() {
      this.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(this.getDefaultValue());
   }

   public boolean isDefault() {
      return Objects.equals(this.value, this.getDefaultValue());
   }

   public abstract com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1
   );

   public String getLanguagePath() {
      return "settings";
   }

   public String getName() {
      return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.HCCCHHCOIOIOHORCICOORRORHRCIHI, new Object[0]);
   }

   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRCICCIHHCRCROOIHHCIIHRHOIHOOI var1) {
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, null);
   }

   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRCICCIHHCRCROOIHHCIIHRHOIHOOI var1, String var2) {
      com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         var1, var2, this.provide()
      );
   }

   public JsonElement provide() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("id", this.HCCCHHCOIOIOHORCICOORRORHRCIHI);
      var1.addProperty("name", this.getName());
      var1.addProperty("type", this.HHIIOOCRCROOOHOOORRHCIICCOHOIC.getId());
      var1.add("value", this.RCOROIRCCIOOIOHIOICHOHIHCRIRRO(this.value));
      var1.add("default", this.RCOROIRCCIOOIOHIOICHOHIHCRIRRO(this.defaultValue));
      var1.addProperty("isDefault", this.isDefault());
      var1.addProperty("isHidden", this.RIRCHOHHRCORHIRHHCORCRHHHIHROR(false));
      if (this.RCORCIOOOCRICOCCHRICIRIRIOOICC != null) {
         var1.addProperty("icon", this.RCORCIOOOCRICOCCHRICIRIRIOOICC.ordinal());
      }

      String var2 = this.HCCCHHCOIOIOHORCICOORRORHRCIHI + "Description";
      String var3 = this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var2, new Object[0]);
      if (!var3.equals(var2)) {
         var1.addProperty("description", var3);
      }

      JsonArray var4 = new JsonArray(this.getChildren().size());

      for (HHIICHROIRHHCIRCIIOCOOHICCRIOC var6 : this.getChildren()) {
         var4.add(var6.provide());
      }

      var1.add("children", var4);
      if (this.CIRCOICOORRHOCICCCRHROORCIRRHH != null && !this.CIRCOICOORRHOCICCCRHROORCIRRHH.isEmpty()) {
         JsonArray var8 = new JsonArray(this.CIRCOICOORRHOCICCCRHROORCIRRHH.size());

         for (com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var7 : this.CIRCOICOORRHOCICCCRHROORCIRRHH) {
            var8.add(var7.id);
         }

         var1.add("badges", var8);
      } else {
         var1.add("badges", new JsonArray());
      }

      if (this.CCCRCORRIIRCCCHCORIOOCHCOCCIOR != null) {
         JsonObject var9 = new JsonObject();
         if (this.CCCRCORRIIRCCCHCORIOOCHCOCCIOR.icon() != null) {
            var9.addProperty("icon", this.CCCRCORRIIRCCCHCORIOOCHCOCCIOR.icon().ordinal());
         }

         var9.addProperty("text", this.CCCRCORRIIRCCCHCORIOOCHCOCCIOR.text());
         var1.add("actionButton", var9);
      }

      return var1;
   }

   protected JsonPrimitive RCOROIRCCIOOIOHIOICHOHIHCRIRRO(T var1) {
      if (var1 == null) {
         return new JsonPrimitive("null");
      } else {
         Class var2 = var1.getClass();
         if (var2 == String.class) {
            return new JsonPrimitive((String)var1);
         } else if (var2 == Boolean.class) {
            return new JsonPrimitive((Boolean)var1);
         } else if (var2 == Integer.class) {
            return new JsonPrimitive((Integer)var1);
         } else if (var2 == Float.class) {
            return new JsonPrimitive((Float)var1);
         } else {
            return var2 == Double.class ? new JsonPrimitive((Double)var1) : new JsonPrimitive(var1.toString());
         }
      }
   }

   @Nullable
   public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
      return this.provide();
   }

   public HHIICHROIRHHCIRCIIOCOOHICCRIOC<T> IOOROROCOIIIHHHIIRCORRHRORORRO() {
      try {
         HHIICHROIRHHCIRCIIOCOOHICCRIOC var1 = (HHIICHROIRHHCIRCIIOCOOHICCRIOC)super.clone();
         var1.CORRHCRCRORCCOIORIROCIIOOCRCIR = new com.moonsworth.lunar.client.util.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO();
         return var1;
      } catch (CloneNotSupportedException var2) {
         throw new AssertionError();
      }
   }

   @NotNull
   public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<?> ROHHOORCORICROIRIRIORRRRCIHRRR() {
      return this.OCIOORORHRHHRCCRIOCCHIHRRICICI;
   }

   public List<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> getChildren() {
      return (List<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>>)this.OCIOORORHRHHRCCRIOCCHIHRRICICI.getChildren();
   }

   protected boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1) {
      if (this.CIRCOICOORRHOCICCCRHROORCIRRHH == null) {
         this.CIRCOICOORRHOCICCCRHROORCIRRHH = new HashSet<>();
      }

      return this.CIRCOICOORRHOCICCCRHROORCIRRHH.add(var1);
   }

   public <S extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<T>> S OCOCRRORIHIROOHORHOCOIIOOOHIHI() {
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ADVANCED);
      return (S)this;
   }

   public <S extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<T>> S CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var1
   ) {
      this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1);
      return (S)this;
   }

   public <S extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<T>> S OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
      com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1
   ) {
      if (this.HHIIOOCRCROOOHOOORRHCIICCOHOIC
            != com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CATEGORY
         && var1.getType() != com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.STROKE) {
         throw new IllegalArgumentException("Option icons must be of type 'stroke'");
      }

      this.RCORCIOOOCRICOCCHRICIRIRIOOICC = var1;
      return (S)this;
   }

   public <S extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<T>> S OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
      com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var1
   ) {
      this.HHIIOOCRCROOOHOOORRHCIICCOHOIC = var1;
      return (S)this;
   }

   public <S extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<T>> S HIORHHOIOHCCIOCRRCCRRIHOOHICCR() {
      this.HROCHHHOIIRHCHIIRHCRCCORRORCCH = true;
      return (S)this;
   }

   public <S extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<T>> S CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1, String var2, Runnable var3
   ) {
      this.CCCRCORRIIRCCCHCORIOOCHCOCCIOR = new HHIICHROIRHHCIRCIIOCOOHICCRIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2, var3);
      return (S)this;
   }

   public HHIICHROIRHHCIRCIIOCOOHICCRIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RORCRHOOIRHCCICRRHIHRHOOOOOCIO() {
      return this.CCCRCORRIIRCCCHCORIOOCHCOCCIOR;
   }

   @Override
   public String toString() {
      String var1 = this.getClass().getTypeName();
      return var1.substring(var1.lastIndexOf(".") + 1) + "[" + this.HCCCHHCOIOIOHORCICOORRORHRCIHI + "]";
   }

   @Generated
   public String getId() {
      return this.HCCCHHCOIOIOHORCICOORRORHRCIHI;
   }

   @Generated
   public com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC OHCICROCHOCICHCHCHIOCHCHHHRCRR() {
      return this.HHIIOOCRCROOOHOOORRHCIICCOHOIC;
   }

   @Generated
   public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
      com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var1
   ) {
      this.HHIIOOCRCROOOHOOORRHCIICCOHOIC = var1;
   }

   @Generated
   public List<Consumer<T>> IOIOROOCOHOOHCOHCIHHRIIHHHCHHH() {
      return this.CORRHCRCRORCCOIORIROCIIOOCRCIR;
   }

   @Generated
   public T getDefaultValue() {
      return this.defaultValue;
   }

   @Generated
   public void RRIIHIRHRCOROIRHHIRRIROHCOCRRH(T var1) {
      this.defaultValue = (T)var1;
   }

   @Generated
   protected T getValue() {
      return this.value;
   }

   @Generated
   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@NotNull CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<?> var1) {
      if (var1 == null) {
         throw new NullPointerException("node is marked non-null but is null");
      }

      this.OCIOORORHRHHRCCRIOCCHIHRRICICI = var1;
   }

   @Generated
   public boolean HCHHIHHHCORCORRRCCHROCCIIRIRCH() {
      return this.OHHOOCHRCCHIIHHICIIHICIOICRCRH;
   }

   @Generated
   public void ICRHICRHRIOHRORRIHIIHOIIROIOHC(boolean var1) {
      this.OHHOOCHRCCHIIHHICIIHICIOICRCRH = var1;
   }

   @Generated
   public boolean OOCCOOOHIOORRRIICRHCIHCRHOCOHC() {
      return this.HROCHHHOIIRHCHIIRHCRCCORRORCCH;
   }

   public record CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
      private final com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCIHHHCRHHCOOIORRIHORCHRCRIIIH;
      private final String OOOCCHHCRROIHRIHOOHCIRIHOIICIH;
      private final Runnable OOOCCHIHIOOIHHHCIRROORCCIHCCII;

      public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1, String var2, Runnable var3
      ) {
         this.RCIHHHCRHHCOOIORRIHORCHRCRIIIH = var1;
         this.OOOCCHHCRROIHRIHOOHCIRIHOIICIH = var2;
         this.OOOCCHIHIOOIHHHCIRROORCCIHCCII = var3;
      }

      public com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC icon() {
         return this.RCIHHHCRHHCOOIORRIHORCHRCRIIIH;
      }

      public String text() {
         return this.OOOCCHHCRROIHRIHOOHCIRIHOIICIH;
      }

      public Runnable RIRORHHORICRCRHRIHOICRHCHHHCRC() {
         return this.OOOCCHIHIOOIHHHCIRROORCCIHCCII;
      }
   }
}
