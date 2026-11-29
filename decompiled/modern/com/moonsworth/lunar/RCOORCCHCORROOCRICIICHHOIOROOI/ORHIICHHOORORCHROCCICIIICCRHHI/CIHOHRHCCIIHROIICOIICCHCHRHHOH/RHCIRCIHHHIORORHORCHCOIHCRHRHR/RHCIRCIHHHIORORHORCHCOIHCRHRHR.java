package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.lib.adventure.text.TextComponent;
import com.moonsworth.lunar.lib.adventure.text.renderer.ComponentRenderer;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentContents;
import net.minecraft.network.chat.MutableComponent_v1_16_1;
import net.minecraft.network.chat.MutableComponent_v1_19_pre;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.FormattedText.ContentConsumer;
import net.minecraft.network.chat.FormattedText.StyledContentConsumer;
import net.minecraft.network.chat.contents.PlainTextContents.LiteralContents;
import net.minecraft.util.FormattedCharSequence;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.jetbrains.annotations.NotNull;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements CIHOHRHCCIIHROIICOIICCHCHRHHOH, Component {
   @MonotonicNonNull
   private Component CRICHIIICHIICHHCHORIICHHHRIOOO;
   @Nullable
   private Locale IHCRCIHOICIRRRHCHHRRHHCHIHRORH;
   protected final com.moonsworth.lunar.lib.adventure.text.Component OHHRHIIOHROCCRROHHCCOCOCHIIOHC;
   @Nullable
   private final ComponentRenderer<Locale> IOOOOOCHRIHCOOICIRIOICHORCHIRO;
   @Nullable
   private Locale OORHHOCICIRCCHORICHICIOIRCOROR;
   @Nullable
   private RHCIRCIHHHIORORHORCHCOIHCRHRHR CRCCROIICOORORIRROOHIIOCCOCRHO;

   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(com.moonsworth.lunar.lib.adventure.text.Component var1, @Nullable ComponentRenderer<Locale> var2) {
      this.OHHRHIIOHROCCRROHHCCOCOCHIIOHC = var1;
      this.IOOOOOCHRIHCOOICIRIOICHORCHIRO = var2;
   }

   @Nullable
   public ComponentRenderer<Locale> HHHHCHOCIROHCRHOOHHIOHHHRORICR() {
      return this.IOOOOOCHRIHCOOICIRIOICHORCHIRO;
   }

   public com.moonsworth.lunar.lib.adventure.text.Component CIHIROOCORCHCOOIOOCHHCCOROIOCH() {
      return this.OHHRHIIOHROCCRROHHCCOCOCHIIOHC;
   }

   public synchronized RHCIRCIHHHIORORHORCHCOIHCRHRHR CRROROCORRCIRRHIIORHICIRIHICIH(Locale var1) {
      if (Objects.equals(var1, this.OORHHOCICIRCCHORICHICIOIRCOROR)) {
         return this.CRCCROIICOORORIRROOHIIOCCOCRHO;
      } else {
         this.OORHHOCICIRCCHORICHICIOIRCOROR = var1;
         return this.CRCCROIICOORORIRROOHIIOCCOCRHO = this.IOOOOOCHRIHCOOICIRIOICHORCHIRO == null
            ? this
            : new RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.IOOOOOCHRIHCOOICIRIOICHORCHIRO.render(this.OHHRHIIOHROCCRROHHCCOCOCHIIOHC, var1), null);
      }
   }

   protected Component CCORHOHHOHOCHCOCRORIRCIORCICIO() {
      Component var1 = this.CRICHIIICHIICHHCHORIICHHHRIOOO;
      if (var1 == null || this.IHCRCIHOICIRRRHCHHRRHHCHIHRORH != null) {
         var1 = this.CRICHIIICHIICHHCHORIICHHHRIOOO = (Component)CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(this.OHHRHIIOHROCCRROHHCCOCOCHIIOHC);
         this.IHCRCIHOICIRRRHCHHRRHHCHIHRORH = null;
      }

      return var1;
   }

   @Nullable
   public Component CHOOROCHIRORIHOOORCCHRRIHICRCI() {
      return this.CRICHIIICHIICHHCHORIICHHHRIOOO;
   }

   public Style getStyle() {
      return this.CCORHOHHOHOCHCOCRORIRCIORCICIO().getStyle();
   }

   public String getString() {
      return this.CRROROCORRCIRRHIIORHICIRIHICIH(Locale.getDefault()).CCORHOHHOHOCHCOCRORIRCIORCICIO().getString();
   }

   public String getString(int var1) {
      return this.CCORHOHHOHOCHCOCRORIRCIORCICIO().getString(var1);
   }

   public List<Component> getSiblings() {
      return this.CCORHOHHOHOCHCOCRORIRCIORCICIO().getSiblings();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 11
   )
   @NotNull
   public MutableComponent_v1_16_1 plainCopy$v1_16_1() {
      return this.CCORHOHHOHOCHCOCRORIRCIORCICIO().plainCopy$v1_16_1();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12
   )
   @NotNull
   public MutableComponent_v1_19_pre plainCopy$v1_19_pre() {
      return this.CCORHOHHOHOCHCOCRORIRCIORCICIO().plainCopy$v1_19_pre();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 11
   )
   @NotNull
   public MutableComponent_v1_16_1 copy$v1_16_1() {
      return this.CCORHOHHOHOCHCOCRORIRCIORCICIO().copy$v1_16_1();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12
   )
   @NotNull
   public MutableComponent_v1_19_pre copy$v1_19_pre() {
      return this.CCORHOHHOHOCHCOCRORIRCIORCICIO().copy$v1_19_pre();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7
   )
   @NotNull
   public FormattedCharSequence getVisualOrderText$v1_16_5() {
      return this.CCORHOHHOHOCHCOCRORIRCIORCICIO().getVisualOrderText$v1_16_5();
   }

   public <T> Optional<T> visit(StyledContentConsumer<T> var1, Style var2) {
      return this.CCORHOHHOHOCHCOCRORIRCIORCICIO().visit(var1, var2);
   }

   public <T> Optional<T> visit(ContentConsumer<T> var1) {
      return this.CCORHOHHOHOCHCOCRORIRCIORCICIO().visit(var1);
   }

   public com.moonsworth.lunar.lib.adventure.text.Component moonBridge$asAdventureComponent() {
      return this.OHHRHIIOHROCCRROHHCCOCOCHIIOHC;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12
   )
   public ComponentContents getContents$v1_19_pre() {
      if (this.OHHRHIIOHROCCRROHHCCOCOCHIIOHC instanceof TextComponent var1) {
         return (ComponentContents)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 20
            ? new LiteralContents(var1.content())
            : (ComponentContents)(new net.minecraft.network.chat.contents.LiteralContents(var1.content())));
      } else {
         return this.CCORHOHHOHOCHCOCRORIRCIORCICIO().getContents$v1_19_pre();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 11
   )
   public String getContents$v1_16_1() {
      return this.OHHRHIIOHROCCRROHHCCOCOCHIIOHC instanceof TextComponent var1 ? var1.content() : this.CCORHOHHOHOCHCOCRORIRCIORCICIO().getContents$v1_16_1();
   }
}
