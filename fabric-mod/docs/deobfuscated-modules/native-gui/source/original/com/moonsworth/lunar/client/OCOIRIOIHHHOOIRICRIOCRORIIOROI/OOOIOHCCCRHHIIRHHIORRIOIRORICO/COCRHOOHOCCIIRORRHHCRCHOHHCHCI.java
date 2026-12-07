package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.google.common.collect.ImmutableList;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lunarclient.adventure.pattern.ComponentPattern;
import com.lunarclient.adventure.transform.ComponentTransform;
import com.lunarclient.adventure.transform.ComponentTransformer;
import com.lunarclient.adventure.transform.transformation.TransformationAction;
import com.lunarclient.adventure.transform.transformation.TransformationFunctor;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import io.netty.util.internal.ConcurrentSet;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.Generated;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent.Builder;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import org.jetbrains.annotations.Nullable;

public class COCRHOOHOCCIIRORRHHCRCHOHHCHCI
   extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>
   implements com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC,
   OOOIOHCCCRHHIIRHHIORRIOIRORICO,
   com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO {
   private static final String HIHIRCOROICIHIOHRHRCIOIRRROIRR = "waypoint-patterns.json";
   private static final String ORCHIRCOIHRCCRCRRCCORRHOCROOHR = "/lc_waypoint_chat";
   private final List<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> decoders = ImmutableList.of(
      new com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         "Badlion Client", "logo/badlion-logo-32x32.png"
      ),
      new com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         "JourneyMap"
      ),
      new com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         "VoxelMap"
      ),
      new com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         "Xaero's Minimap"
      ),
      new com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         "Skytils", "logo/skytils-logo-32x32.png"
      ),
      new com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         "Coleweight"
      )
   );
   private int HHIOHHRIICIHCHRCOIOIOOORRRCICI = 0;
   private static final ComponentTransform ICHHHHCOCOIIOCICCIHRORCCHRIIOO = ComponentTransform.builder()
      .textTransformation(
         new TransformationFunctor(
            TransformationAction.MODIFY,
            (var0, var1) -> var0 != null
               ? (Builder)((Builder)var1.hoverEvent(
                     HoverEvent.showText(
                        Component.text(
                           OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
                              .OIHIOICCCIHOCIHIHHIIOIHICIICCI()
                              .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("features.WAYPOINTS.info", "clickToCreate", new Object[0])
                        )
                     )
                  ))
                  .clickEvent(ClickEvent.runCommand("/lc_waypoint_chat [" + var0.group(1) + ", " + var0.group(2) + ", " + var0.group(3) + "]"))
               : var1
         )
      )
      .build();
   private final CRRRHIIOROHIIOHRHHHRHOHIHCROHC CORCICOCCORICROIHHCRCIOHHIOCIO = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC();
   private final List<ComponentTransformer> IRHHOHRICRHRIOIIICHCHCIORRCHHC = new ArrayList<>();
   private final List<Pattern> OCCCRRHCIOIRIRHIOIIRCRCRRCIOHC = new ArrayList<>();
   private final BiMap<String, Integer> HOCOHHRCCIOROICHROOROCIRHIRCCH = HashBiMap.create(4);
   private final AtomicInteger IRIHICOHROOIORHCIHRCCRIHHHOIIC = new AtomicInteger(1);
   private final Set<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> OIHIRIHCHCRIHRCRRCHIHIIHHCRHOC = new ConcurrentSet();
   private String ICHRHIRCOIRHHCIOIRHORCIHICCOOH;

   protected Set<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> ROIOOIHCHOICRHIOIICRIIHCOCCORR() {
      return new ConcurrentSet();
   }

   public String CHHCIHCHCHIIHOCICIICHHCRCOOOOI() {
      return "waypoints.json";
   }

   public void init() {
      super.init();
      this.IOHICCCIICRHRCRRRHROIHCOCIOICI();
      this.handle(
         com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class,
         var0 -> {
            if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO() != null
               && var0.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
                  OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
                     .RCORCIHOIIRIHOIROIOCCCCHHOCHHC()
                     .RICOOOICICRCRRIRCRRORORRCOOCOR()
                     .ORIOCHICOCCICHCORHIHRRCOHIOCOI()
               )) {
               com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COOHHOHROOCRICIRHRICICHOROCCRO()
                  .OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
                     com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CCCRRCIHIOOIOCRROCRRRHHORRHHRO
                  );
            }
         }
      );
      this.handle(COCIOCRRHIIRIROIHICIROOIIHCHIR.class, var1 -> {
         this.ICHRHIRCOIRHHCIOIRHORCIHICCOOH = var1.HOHRHIOOOCROHRIICCCCHOHRCRCOHO();
         this.RRHCOHIROCOIIRHRCIHIICHROCCHCR();
      });
      this.handle(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.class, var1 -> this.RRHCOHIROCOIIRHRCIHIICHROCCHCR());
      this.handle(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class, var1 -> this.RRHCOHIROCOIIRHRCIHIICHROCCHCR());
      this.handle(
         com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class,
         var1 -> this.RRHCOHIROCOIIRHRCIHIICHROCCHCR()
      );
      this.handle(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class, this::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
      this.handle(
         com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class,
         this::OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
      );
      this.handle(
         com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class,
         var1 -> {
            com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var2 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
               .HCHOCOCCCICHICOCHCCCORIOOHCIRI()
               .IHCOIOROHCIIIIHHCCIOHRIIRIHRHR();
            if (var2.isEnabled() && var2.OOOIRRHRIRHOIOHRHHHOHOIRRCRCII().CRROCOHOCHOCHHCOCRCRHCOROOIIIR()) {
               Component var3 = var1.HICRCRHCRIICORHHIRICCRCOOCOOOH();

               for (ComponentTransformer var5 : this.IRHHOHRICRHRIOIIICHCHCIORRCHHC) {
                  var3 = var5.transform(var3);
               }

               var1.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var3);
            }
         }
      );
      this.OHRHHRHHOHCHCIIRHHIIRCRHCCICHR();
   }

   private void RRHCOHIROCOIIRHRCIHIICHROCCHCR() {
      this.HOCOHHRCCIOROICHROOROCIRHIRCCH.clear();
      this.HOCOHHRCCIOROICHROOROCIRHIRCCH.putIfAbsent("minecraft:overworld", 0);
      this.HOCOHHRCCIOROICHROOROCIRHIRCCH.putIfAbsent("minecraft:the_nether", -1);
      this.HOCOHHRCCIOROICHROOROCIRHIRCCH.putIfAbsent("minecraft:the_end", 1);
      if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO() != null) {
         int var1 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO().bridge$getDimensionId();
         if (var1 < -1 || var1 > 1) {
            this.HOCOHHRCCIOROICHROOROCIRHIRCCH.putIfAbsent(OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO().bridge$getDimensionKey(), var1);
         }
      }

      this.CORCICOCCORICROIHHCRCIOHHIOCIO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("server", IIOIIHOOOCIOCOHOIOIHHIHROCHIHI());
      this.CORCICOCCORICROIHHCRCIOHHIOCIO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("loadedWorld", this.ICHRHIRCOIRHHCIOIRHORCIHICCOOH);
      JsonObject var4 = new JsonObject();

      for (Entry var3 : this.HOCOHHRCCIOROICHROOROCIRHIRCCH.entrySet()) {
         var4.addProperty((String)var3.getKey(), (Number)var3.getValue());
      }

      this.CORCICOCCORICROIHHCRCIOHHIOCIO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("knownDimensions", var4);
   }

   private void OHRHHRHHOHCHCIIRHHIIRCRHCCICHR() {
      JsonObject var1 = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("waypoint-patterns.json", JsonObject.class);
      if (var1 != null) {
         for (Entry var3 : var1.entrySet()) {
            Pattern var4 = Pattern.compile(((JsonElement)var3.getValue()).getAsString(), 2);
            this.OCCCRRHCIOIRIRHIOIIRCRCRRCIOHC.add(var4);
            this.IRHHOHRICRHRIOIIICHCHCIORRCHHC
               .add(
                  ComponentTransformer.of(
                     ComponentPattern.builder().componentPredicate(var0 -> var0.clickEvent() == null).pattern(var4).build(), ICHHHHCOCOIIOCICCIHRORCCHRIIOO
                  )
               );
         }
      }
   }

   public void close() {
      this.HHRCIRORROORRCRIICRRHCROCOHOOH();
   }

   public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1,
      boolean var2
   ) {
      for (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var4 : this.IROOOHHROICCHORCICOCRCORHIRROH()) {
         if (var1.getName().equals(var4.getName()) && var1.getServer().equals(var4.getServer()) && var1.ORIIIROHHCIROHHRIRRHOIROOCOICO(var4.getWorld())) {
            return false;
         }
      }

      this.IROOOHHROICCHORCICOCRCORHIRROH().add(var1);
      if (var1.OOOIRHOOHIHHRIRCOIHRIIIOHHRIIC() != null && !var1.OOOIRHOOHIHHRIRCOIHRIIIOHHRIIC().isEmpty()) {
         this.HOCOHHRCCIOROICHROOROCIRHIRCCH.putIfAbsent(var1.OOOIRHOOHIHHRIRCOIHRIIIOHHRIIC(), var1.getDimension());
      }

      if (var1.CHHCIHOCCIRIIOICROOCRHHCRHRHHR()) {
         if (var2) {
            this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1);
         }
      } else {
         this.HHRCIRORROORRCRIICRRHCROCOHOOH();
      }

      this.OOCORORCRICIHCCHIHCIRIIROCRCHR();
      return true;
   }

   public boolean CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1
   ) {
      return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, true);
   }

   public void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(
      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1
   ) {
   }

   public void HRIIORRRCCIIHRRIOHOHHIHROCIOHI(
      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1
   ) {
   }

   public boolean removeIf(
      Predicate<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> var1
   ) {
      if (this.IROOOHHROICCHORCICOCRCORHIRROH().removeIf(var1)) {
         this.OOCORORCRICIHCCHIHCIRIIROCRCHR();
         return true;
      } else {
         return false;
      }
   }

   public boolean OOOIOHCCCRHHIIRHHIORRIOIRORICO(
      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1
   ) {
      if (var1.RCHCIOCHRIOIORIOCOICIRHHOOIRIR()) {
         return false;
      }

      if (var1.CHHCIHOCCIRIIOICROOCRHHCRHRHHR()) {
         this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(var1);
      }

      return this.removeIf(var1x -> var1x.equals(var1));
   }

   public Optional<COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> OROCOCHCRCRHHIORIIRCICHHOIIOCH(String var1) {
      for (Pattern var3 : this.OCCCRRHCIOIRIRHIOIIRCRCRRCIOHC) {
         Matcher var4 = var3.matcher(var1);
         if (var4.matches()) {
            return Optional.of(new COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var4.group(1), var4.group(2), var4.group(3)));
         }
      }

      return Optional.empty();
   }

   private void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
      com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1
   ) {
      if (var1.RIOOOCICOOICIOCHCRHIICOOIRHHHI("/lc_waypoint_chat")) {
         var1.OICCCICCCOIHCOHHHHCHRCROCCOCIC();
      }
   }

   private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO var1) {
      if (var1.RIOOOCICOOICIOCHCRHIICOOIRHHHI("/lc_waypoint_chat")) {
         var1.cancel();

         try {
            double var2;
            double var4;
            double var6;
            if (var1.get(0).contains("[")) {
               var2 = Double.parseDouble(var1.get(0).substring(1, var1.get(0).length() - 1));
               var4 = Double.parseDouble(var1.get(1).substring(0, var1.get(1).length() - 1));
               var6 = Double.parseDouble(var1.get(2).substring(0, var1.get(2).length() - 1));
            } else {
               var2 = Double.parseDouble(var1.get(1));
               var4 = Double.parseDouble(var1.get(3));
               var6 = Double.parseDouble(var1.get(5));
            }

            com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COOHHOHROOCRICIRHRICICHOROCCRO()
               .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
                  com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIICOHOROCRHHHCHIRCICCIHICCO,
                  com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RORCHRIROHHHICHIIOCRIIRRRCCIIR()
                     .RRHICHRIRRRCORIIIOICHIOIROCCRO(var2)
                     .OHICCRROROHOORIOHHOIHIHHIRCOHC(var4)
                     .OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(var6)
                     .CORCHHRRIIIRIRICIICCCOHHICOOHH()
               );
         } catch (Exception var8) {
         }
      }
   }

   public void load(JsonObject var1) {
      this.IROOOHHROICCHORCICOCRCORHIRROH().clear();
      this.OIHIRIHCHCRIHRCRRCHIHIIHHCRHOC.clear();
      boolean var2 = com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
            this, var1
         )
         && this.RIHHCOORHOIOORCHCHICRCHRCIOCIO();
      if (var1.has("sortIndex")) {
         this.HIHCRHHRRCCOOCIRHHOROHRROOIHCO(var1.get("sortIndex").getAsInt());
      }

      if (var1.has("totalDeaths")) {
         this.IRIHICOHROOIORHCIHRCCRIHHHOIIC.set(var1.get("totalDeaths").getAsInt());
      }

      if (var1.has("groups")) {
         this.RRIIHIRHRCOROIRHHIRRIROHCOCRRH(var1.getAsJsonObject("groups"));
      }

      if (var1.has("waypoints")) {
         for (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var4 : this.CROHIIIHCIROOIIIRHORHOIIHOICHO(
            var1
         )) {
            this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var4);
         }

         if (var2) {
            this.RCCCHHOIROHHRCCHROIRHCOCCCOICO(true);
         }

         this.OOCORORCRICIHCCHIHCIRIIROCRCHR();
      }
   }

   public List<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> CROHIIIHCIROOIIIRHORHOIIHOICHO(
      JsonObject var1
   ) {
      ArrayList var2 = new ArrayList();

      try {
         for (Entry var4 : var1.get("waypoints").getAsJsonObject().entrySet()) {
            String var5 = (String)var4.getKey();
            JsonObject var6 = ((JsonElement)var4.getValue()).getAsJsonObject();

            for (Entry var8 : var6.entrySet()) {
               String var9 = (String)var8.getKey();
               JsonObject var10 = ((JsonElement)var8.getValue()).getAsJsonObject();

               for (Entry var12 : var10.entrySet()) {
                  JsonObject var13 = ((JsonElement)var12.getValue()).getAsJsonObject();
                  JsonObject var14 = var13.getAsJsonObject("location");
                  JsonElement var15 = var13.get("addedAtMs");
                  JsonElement var16 = var13.get("isSkyBlockWaypoint");
                  JsonElement var17 = var13.get("isDeathWaypoint");
                  JsonElement var18 = var13.get("skyBlockLocation");
                  JsonElement var19 = var13.get("sortIndex");
                  JsonElement var20 = var13.get("groupIndex");
                  JsonElement var21 = var13.get("groupId");
                  com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var22 = new com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();
                  var22.load(var13.get("renderConfig").getAsJsonObject());
                  com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var23 = com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCICOORORIORHIOHRRHCCOOOICIOCR()
                     .RROCCHHCCCHHOOHOIIHHHRRICIROHO(var15 == null ? 0L : var15.getAsLong())
                     .RHOCRHCCCHRHRCCHIRRROOHHIICHHO((String)var12.getKey())
                     .HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(
                        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(
                           var14.get("x").getAsDouble(), var14.get("y").getAsDouble(), var14.get("z").getAsDouble()
                        )
                     )
                     .OHIHHCRIHHOROCHIIICHCRIRROORII(var9)
                     .HCHOROIRRCCORHROCICIRIIROCHCHR(var13.get("dimension").getAsInt())
                     .CCRHRCHCHRROCRRCRIICHCHRRHRRRH(var16 != null && var16.getAsBoolean())
                     .HIROCRRRRIOROOOCOHRIHICHCIRRIC(var17 != null && var17.getAsBoolean())
                     .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(
                        var18 != null
                           ? com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.getByMapValue(
                              var13.get("skyBlockLocation").getAsString()
                           )
                           : com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.NONE
                     )
                     .CROCIIIIHCOHCRHOOCIHCOCRIOHOIR(var19 == null ? -1 : var19.getAsInt())
                     .HRRIOCCRRHOHIRHCIHIRHHHRIORRCR(var13.get("visible").getAsBoolean())
                     .OOCICCRCRHCIHCCOHCOCHOIIHRICOH(var5)
                     .IICRCIROHRRHRCCHOOOCCRHCRRRCRH(false)
                     .OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var22)
                     .CIOOORRIHCCCOHOROICOCHHRRCHHOO();
                  if (var21 != null) {
                     this.IICICHCOORCHOCOHHHRIICIRCOOROC(UUID.fromString(var21.getAsString())).ifPresent(var23::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
                  }

                  if (var20 != null) {
                     var23.ICRRCCIHHHOCCCHCHHOICHRRHRIROR(var20.getAsInt());
                  }

                  if (var13.has("dimensionKey")) {
                     var23.CHOCHCRIRRCCRHCIHOHRHORORCCICC(var13.get("dimensionKey").getAsString());
                  }

                  var2.add(var23);
               }
            }
         }
      } catch (Exception var24) {
         com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
            "Error while loading waypoints: " + var24, new Object[0]
         );
         var24.printStackTrace();
      }

      return var2;
   }

   public void RRIIHIRHRCOROIRHHIRRIROHCOCRRH(JsonObject var1) {
      try {
         for (Entry var3 : var1.entrySet()) {
            String var4 = (String)var3.getKey();
            JsonObject var5 = ((JsonElement)var3.getValue()).getAsJsonObject();
            com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var6 = com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(
               var4, var5
            );
            this.OIHIRIHCHCRIHRCRRCHIHIIHHCRHOC.add(var6);
         }
      } catch (Exception var7) {
         com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
            "Error while loading waypoint groups: " + var7, new Object[0]
         );
         var7.printStackTrace();
      }
   }

   public void HCHOIHIRCROIOHHRHIOIOIOORRRIRC(JsonObject var1) {
      JsonObject var2 = new JsonObject();

      for (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var4 : this.OIHIRIHCHCRIHRCRRCHIHIIHHCRHOC) {
         JsonObject var5 = new JsonObject();
         var4.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var5);
         var2.add(var4.getId().toString(), var5);
      }

      var1.add("groups", var2);
   }

   public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject var1) {
      var1.addProperty(
         "version",
         com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.IOHHRRIHOHRIRIHCRRRIOOIIORIRIH
      );
      var1.addProperty("totalDeaths", this.IRIHICOHROOIORHCIHRCCRIHHHOIIC.get());
      var1.addProperty("sortIndex", this.HHIOHHRIICIHCHRCOIOIOOORRRCICI);
      this.HCHOIHIRCROIOHHRHIOIOIOORRRIRC(var1);
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, this.IROOOHHROICCHORCICOCRCORHIRROH());
   }

   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      JsonObject var1,
      Collection<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> var2
   ) {
      JsonObject var3 = new JsonObject();

      for (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var5 : var2) {
         this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var3, var5);
      }

      var1.add("waypoints", var3);
   }

   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      JsonObject var1,
      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2
   ) {
      try {
         if (var2.CHHCIHOCCIRIIOICROOCRHHCRHRHHR()) {
            return;
         }

         JsonObject var3;
         if (!var1.has(var2.getServer())) {
            var3 = new JsonObject();
            var1.add(var2.getServer(), var3);
         } else {
            var3 = var1.get(var2.getServer()).getAsJsonObject();
         }

         JsonObject var4;
         if (!var3.has(var2.getWorld())) {
            var4 = new JsonObject();
            var3.add(var2.getWorld(), var4);
         } else {
            var4 = var3.get(var2.getWorld()).getAsJsonObject();
         }

         JsonObject var5 = new JsonObject();
         JsonObject var6 = new JsonObject();
         var6.addProperty("x", var2.RROROHIROIIHRCICHHRHICOOROCCCH().bridge$xCoord());
         var6.addProperty("y", var2.RROROHIROIIHRCICHHRHICOOROCCCH().bridge$yCoord());
         var6.addProperty("z", var2.RROROHIROIIHRCICHHRHICOOROCCCH().bridge$zCoord());
         var5.add("location", var6);
         var5.addProperty("icon", var2.HROICCRIHOICROORCIOHIHIRHROHII().getIcon().name());
         var5.addProperty("addedAtMs", var2.HIOCCCRIOOOHCIRCRHIOCCHROOOCIR());
         var5.addProperty("isDeathWaypoint", var2.HCIHCCIHHIOCRCIIIIIICCIOCOHRRC());
         var5.addProperty("visible", var2.isVisible());
         var5.addProperty("dimension", var2.getDimension());
         var5.addProperty("isSkyBlockWaypoint", var2.ORROCOCIOHORHOIRICORHIIOHHIHHO());
         var5.addProperty("skyBlockLocation", var2.RHICIIOCROHROHIROIOOCIIHIHROCI().getMapValue());
         var5.addProperty("sortIndex", var2.RRHOHCIOIHHCIIRRORRHCOHCOROOOI());
         if (var2.IRCIIRHRIHCICCIOHCCOCCRIIHHRHO() != -1) {
            var5.addProperty("groupIndex", var2.IRCIIRHRIHCICCIOHCCOCCRIIHHRHO());
         }

         if (var2.OOOIRHOOHIHHRIRCOIHRIIIOHHRIIC() != null && !var2.OOOIRHOOHIHHRIRCOIHRIIIOHHRIIC().isEmpty()) {
            var5.addProperty("dimensionKey", var2.OOOIRHOOHIHHRIRCOIHRIIIOHHRIIC());
         }

         JsonObject var7 = new JsonObject();
         com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var8 = var2.HROICCRIHOICROORCIOHIHIRHROHII();
         var8.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var7);
         var5.add("renderConfig", var7);
         if (var2.CHCICCRROICIRICOIIIOHCICCCIHIH() != null) {
            var5.addProperty("groupId", var2.CHCICCRROICIRICOIIIOHCICCCIHIH().getId().toString());
         }

         var4.add(var2.getName(), var5);
      } catch (Exception var9) {
      }
   }

   public static String IIOIIHOOOCIOCOHOIOIHHIHROCHIHI() {
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO var0 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII();
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1 = var0.bridge$getCurrentServerData();
      String var2 = "";
      if (var0.bridge$getWorld() != null && var1 == null) {
         var2 = var2 + "sp:" + OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOIIOOIRRROHOCHOOROIHRHHCOHOIO().ICHRHIRCOIRHHCIOIRHORCIHICCOOH;
      } else if (var0.bridge$isConnectedToRealms()) {
         var2 = var2 + "realms";
         if (var1 != null) {
            var2 = var2 + ": " + var1.bridge$getServerName();
         }
      } else if (var0.bridge$getWorld() != null
         && OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CCHHHORRRRROIIIOHOOHHROHROCOCO().HIOORHIIHCOIOIRHHCICCCOCOOIIRO()) {
         var2 = var2 + "hostedworld:" + var0.bridge$getWorld().bridge$getWorldId();
      } else if (var1 != null) {
         var2 = var2 + "mp:" + var1.bridge$serverIP();
      }

      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var3 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
         .HCHOCOCCCICHICOCHCCCORIOOHCIRI()
         .IHCOIOROHCIIIIHHCCIOHRIIRIHRHR();
      return (String)var3.OCOIIIHHCHIIIIOCHICOCORHRCRRIH().CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("server", var2);
   }

   public void OOCORORCRICIHCCHIHCIRIIROCRCHR() {
      this.CORCICOCCORICROIHHCRCIOHHIOCIO
         .CRIHCRIRROOHHOHCCHOCIICHHIRRHR("waypoints", this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(this.IROOOHHROICCHORCICOCRCORHIRROH()));
      JsonArray var1 = new JsonArray();

      for (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var3 : this.OIHIRIHCHCRIHRCRRCHIHIIHHCRHOC) {
         var1.add(var3.IRHOORHHHHOHCCCHORHCICHIIHHCII());
      }

      this.CORCICOCCORICROIHHCRCIOHHIOCIO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("groups", var1);
   }

   public JsonObject OOOIOHCCCRHHIIRHHIORRIOIRORICO(
      Collection<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> var1
   ) {
      JsonObject var2 = new JsonObject();

      for (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var4 : var1) {
         try {
            JsonObject var5;
            if (!var2.has(var4.getServer())) {
               var5 = new JsonObject();
               var2.add(var4.getServer(), var5);
            } else {
               var5 = var2.get(var4.getServer()).getAsJsonObject();
            }

            JsonObject var6;
            if (!var5.has(var4.getWorld())) {
               var6 = new JsonObject();
               var5.add(var4.getWorld(), var6);
            } else {
               var6 = var5.get(var4.getWorld()).getAsJsonObject();
            }

            var6.add(var4.getName(), var4.IRHOORHHHHOHCCCHORHCICHIIHHCII());
         } catch (Exception var7) {
         }
      }

      return var2;
   }

   @Nullable
   private <T> T CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String var1, Class<T> var2) {
      Path var3 = COIRICIRIIORIRCORHOHICHOHHHRHO.OCCOCIOCCCCROROCRHCORRICHHCORR.resolve(var1);
      if (!var3.toFile().exists()) {
         return null;
      }

      try {
         String var4 = Files.readString(var3);
         return (T)COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.fromJson(var4, var2);
      } catch (Exception var5) {
         com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5, "Loading " + var1);
         return null;
      }
   }

   public void HIHCRHHRRCCOOCIRHHOROHRROOIHCO(int var1) {
      this.HHIOHHRIICIHCHRCOIOIOOORRRCICI = var1;
      this.CORCICOCCORICROIHHCRCIOHHIOCIO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("activeSortIndex", var1);
   }

   public Optional<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> CRIHCRIRROOHHOHCCHOCIICHHIRRHR(
      String var1, String var2, String var3
   ) {
      return this.IROOOHHROICCHORCICOCRCORHIRROH()
         .stream()
         .filter(var3x -> var3x.getName().equals(var3) && var3x.getServer().equals(var1) && var3x.getWorld().equals(var2))
         .findFirst();
   }

   public boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var1
   ) {
      if (this.OIHIRIHCHCRIHRCRRCHIHIIHHCRHOC.stream().anyMatch(var1x -> var1x.getId().equals(var1.getId()))) {
         return false;
      }

      this.OIHIRIHCHCRIHRCRRCHIHIIHHCRHOC.add(var1);
      this.OOCORORCRICIHCCHIHCIRIIROCRCHR();
      this.HHRCIRORROORRCRIICRRHCROCOHOOH();
      return true;
   }

   public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UUID var1, boolean var2) {
      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var3 = this.OIHIRIHCHCRIHRCRRCHIHIIHHCRHOC
         .stream()
         .filter(var1x -> var1x.getId().equals(var1))
         .findFirst()
         .orElse(null);
      if (var3 == null) {
         return false;
      }

      if (var2) {
         this.IROOOHHROICCHORCICOCRCORHIRROH()
            .removeIf(var1x -> var1x.CHCICCRROICIRICOIIIOHCICCCIHIH() != null && var1.equals(var1x.CHCICCRROICIRICOIIIOHCICCCIHIH().getId()));
      } else {
         this.IROOOHHROICCHORCICOCRCORHIRROH()
            .stream()
            .filter(var1x -> var1x.CHCICCRROICIRICOIIIOHCICCCIHIH() != null && var1.equals(var1x.CHCICCRROICIRICOIIIOHCICCCIHIH().getId()))
            .forEach(
               var0 -> var0.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
                  (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)null
               )
            );
      }

      this.OIHIRIHCHCRIHRCRRCHIHIIHHCRHOC.remove(var3);
      this.OOCORORCRICIHCCHIHCIRIIROCRCHR();
      return true;
   }

   public Optional<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> IICICHCOORCHOCOHHHRIICIRCOOROC(
      UUID var1
   ) {
      return this.OIHIRIHCHCRIHRCRRCHIHIIHHCRHOC.stream().filter(var1x -> var1x.getId().equals(var1)).findFirst();
   }

   @Generated
   public List<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> OCRCCIHIICRRCOOIHIIIRIOCROIHOC() {
      return this.decoders;
   }

   @Generated
   public CRRRHIIOROHIIOHRHHHRHOHIHCROHC OIHORHCRHIIHROHCIHIIIICCRIOORI() {
      return this.CORCICOCCORICROIHHCRCIOHHIOCIO;
   }

   @Generated
   public BiMap<String, Integer> OIIOIHIRHHOCCIIRRICICIOICIOIOO() {
      return this.HOCOHHRCCIOROICHROOROCIRHIRCCH;
   }

   @Generated
   public AtomicInteger HIIHCIHHCROHROHHIHOIIIIIHCIIRR() {
      return this.IRIHICOHROOIORHCIHRCCRIHHHOIIC;
   }

   @Generated
   public Set<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> IHCRHOICROOCORCRIIIRCHIOIHOHOR() {
      return this.OIHIRIHCHCRIHRCRRCHIHIIHHCRHOC;
   }

   public record CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
      private final String OORROOCOIHHRIROORIIIRICCHRCRRC;
      private final String RIIHOCHHCIRRCRCORHOCCCCOHRCOOO;
      private final String HRHIIOIICICCOHIICOORROHHRRRCCH;

      public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String var1, String var2, String var3) {
         this.OORROOCOIHHRIROORIIIRICCHRCRRC = var1;
         this.RIIHOCHHCIRRCRCORHOCCCCOHRCOOO = var2;
         this.HRHIIOIICICCOHIICOORROHHRRRCCH = var3;
      }

      public String HHOICCOHHRIHHOHROIOHOHOOICIIRC() {
         return this.OORROOCOIHHRIROORIIIRICCHRCRRC;
      }

      public String RIRRICRCOOCIRCHIHOOOOOCICHOCIR() {
         return this.RIIHOCHHCIRRCRCORHOCCCCOHRCOOO;
      }

      public String IIHIOCIHCHHHRORHHCRCCIHCRICORO() {
         return this.HRHIIOIICICCOHIICOORROHHRRRCCH;
      }
   }
}
