package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.mojang.blaze3d.pipeline.BindGroupLayout;
import com.mojang.blaze3d.pipeline.RenderPipeline.UniformDescription;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.ShaderType;
import com.mojang.renderpearl.api.pipeline.UniformType;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Builder;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CRORHCOICCROICICCIOHROHOCIROOR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import lombok.Generated;
import net.minecraft.client.renderer.ShaderDefines;
import net.minecraft.resources.Identifier;

public class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR
   extends com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   protected com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI HCRRCCOROOCHCCHHOIHRHCOCHRIRCH() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         return this.HIHRICIIRIIRRHOICOIIHOIIIHRICH();
      } else {
         Object var1;
         if (this.HOICHCHRHHOCROHCOICORHICIHCRHO == null) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
               var1 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI)ShaderDefines.EMPTY;
            } else {
               var1 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ROCROROOIRIHIOHOIICROHIOHHCCRR;
            }
         } else {
            var1 = this.HOICHCHRHHOCROHCOICORHICIHCRHO.bridge$build();
         }

         return new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            this.HICOCCCCIOHHIOHHHRIRHCCOHRIOHH,
            this.HOCICHIRIHHHHCCCRIOCRCIHHOHIRI,
            this.COICHOIRCCRHCCOIICIIHCOICRIROI,
            this.RHRCRCCOOICRCCRORRHOORHRCOORHR,
            this.RHCHIRHOCOHHIOOCRIHIHHHOHCIHOH,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI)var1,
            this.CIIIHCHIRRHORHHHICICCOICRHCOOI,
            this.CRCHCCCCHIIORHRHCCROHHHOOIIIII,
            this.HOOHCHOCIRCHOCHRHCCHIROORRIIRI,
            this.IIRCOCICHHRHCOIHRHRHOCHOOCIHIH,
            this.IOHOCCRHCRORIIIIHOOHCHOCHCROOC == null || this.IOHOCCRHCRORIIIIHOOHCHOCHCROOC,
            this.OCRRCOCOIIOIORHROOCCRHOOIRIHOI == null || this.OCRRCOCOIIOIORHROOCCRHOOIRIHOI,
            this.RRCRCCCOHORHHIIOHCIRCHORIIHOCI == null || this.RRCRCCCOHORHHIIOHCIRCHORIIHOCI,
            this.IOOHOOORRHRHCCICICOCCCHCIRRCRR == null || this.IOOHOOORRHRHCCICICOCCCHCIRRCRR,
            this.RRIOIORIOIOOHCOIOOOCRHOHOCRORO,
            this.HCCHIIHOOCOHROHICHHCCHOHHRHROI,
            this.IICOHIRCOIRHIORICRRRHRRHHOHIHH,
            this.RIHIORRRCOICIIHCICHHCROHRORRHC
         );
      }
   }

   protected com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR HHHHRROHROIRRCHIHOROCIIHRIIOOR() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION
            >= 26
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)ShaderDefines.builder()
         : com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCIIRRHCCIRHOIHROIRCIOCHROIIRC());
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR IRORHRIOICRIHHIHOOORIHCOICOIOI() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         ColorTargetState var4 = null;
         Optional var5 = Optional.empty();
         if (this.HOOHCHOCIRCHOCHRHCCHIROORRIIRI != null) {
            var5 = Optional.of(
               new DepthStencilState(
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                     this.HOOHCHOCIRCHOCHRHCCHIROORRIIRI
                  ),
                  this.IOOHOOORRHRHCCICICOCCCHCIRRCRR != null ? this.IOOHOOORRHRHCCICICOCCCHCIRRCRR : true,
                  this.IICOHIRCOIRHIORICRRRHRRHHOHIHH,
                  this.RIHIORRRCOICIIHCICHHCROHRORRHC
               )
            );
         }

         if (this.RRIOIORIOIOOHCOIOOOCRHOHOCRORO != null || this.OCRRCOCOIIOIORHROOCCRHOOIRIHOI != null || this.RRCRCCCOHORHHIIOHCIRCHORIIHOCI != null) {
            byte var7 = 0;
            if (this.OCRRCOCOIIOIORHROOCCRHOOIRIHOI == null || this.OCRRCOCOIIOIORHROOCCRHOOIRIHOI) {
               var7 |= 7;
            }

            if (this.RRCRCCCOHORHHIIOHCIRCHORIIHOCI == null || this.RRCRCCCOHORHHIIOHCIRCHORIIHOCI) {
               var7 |= 8;
            }

            var4 = new ColorTargetState(
               Optional.ofNullable(this.RRIOIORIOIOOHCOIOOOCRHOHOCRORO)
                  .map(
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR::CCCRIROROCORHRRIIOCIOHRCROIOHH
                  ),
               GpuFormat.RGBA8_UNORM,
               var7
            );
         }

         ColorTargetState[] var8 = new ColorTargetState[8];
         if (var4 != null) {
            var8[0] = var4;
         }

         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)(
            new Snippet(
               Map.of(ShaderType.VERTEX, (Identifier)this.COICHOIRCCRHCCOIICIIHCOICRIROI, ShaderType.FRAGMENT, (Identifier)this.HOCICHIRIHHHHCCCRIOCRCIHHOHIRI),
               this.HOICHCHRHHOCROHCOICORHICIHCRHO == null ? Optional.empty() : Optional.of((ShaderDefines)this.HOICHCHRHHOCROHCOICORHICIHCRHO.bridge$build()),
               this.CRRCORCHIOCRROCCCHRORCOORCCRCI(this.CIIIHCHIRRHORHHHICICCOICRHCOOI, this.CRCHCCCCHIIORHRHCCROHHHOOIIIII),
               var8,
               var4 == null ? 0 : 1,
               var5,
               this.IIRCOCICHHRHCOIHRHRHOCHOOCIHIH == null
                  ? Optional.empty()
                  : Optional.of(
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI(
                        this.IIRCOCICHHRHCOIHRHRHOCHOOCIHIH
                     )
                  ),
               Optional.ofNullable(this.IOHOCCRHCRORIIIIHOOHCHOCHCROOC),
               this.RHRCRCCOOICRCCRORRHOORHRCOORHR == null ? new VertexFormat[0] : new VertexFormat[]{(VertexFormat)this.RHRCRCCOOICRCCRORRHOORHRCOORHR},
               this.RHCHIRHOCOHHIOOCRIHIHHHOHCIHOH == null
                  ? Optional.empty()
                  : Optional.ofNullable(
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI(
                        this.RHCHIRHOCOHHIOOCRIHIHHHOHCIHOH
                     )
                  ),
               0
            )
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         com.mojang.blaze3d.pipeline.ColorTargetState var1 = null;
         Optional var2 = Optional.empty();
         if (this.HOOHCHOCIRCHOCHRHCCHIROORRIIRI != null) {
            var2 = Optional.of(
               new com.mojang.blaze3d.pipeline.DepthStencilState(
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI(
                     this.HOOHCHOCIRCHOCHRHCCHIROORRIIRI
                  ),
                  this.IOOHOOORRHRHCCICICOCCCHCIRRCRR != null ? this.IOOHOOORRHRHCCICICOCCCHCIRRCRR : true,
                  this.IICOHIRCOIRHIORICRRRHRRHHOHIHH,
                  this.RIHIORRRCOICIIHCICHHCROHRORRHC
               )
            );
         }

         if (this.RRIOIORIOIOOHCOIOOOCRHOHOCRORO != null || this.OCRRCOCOIIOIORHROOCCRHOOIRIHOI != null || this.RRCRCCCOHORHHIIOHCIRCHORIIHOCI != null) {
            byte var3 = 0;
            if (this.OCRRCOCOIIOIORHROOCCRHOOIRIHOI == null || this.OCRRCOCOIIOIORHROOCCRHOOIRIHOI) {
               var3 |= 7;
            }

            if (this.RRCRCCCOHORHHIIOHCIRCHORIIHOCI == null || this.RRCRCCCOHORHHIIOHCIRCHORIIHOCI) {
               var3 |= 8;
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
               var1 = new com.mojang.blaze3d.pipeline.ColorTargetState(
                  Optional.ofNullable(this.RRIOIORIOIOOHCOIOOOCRHOHOCRORO)
                     .map(
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR::CIHOHRHCCIIHROIICOIICCHCHRHHOH
                     ),
                  com.mojang.blaze3d.GpuFormat.RGBA8_UNORM,
                  var3
               );
            } else {
               var1 = new com.mojang.blaze3d.pipeline.ColorTargetState(
                  Optional.ofNullable(this.RRIOIORIOIOOHCOIOOOCRHOHOCRORO)
                     .map(
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR::CIHOHRHCCIIHROIICOIICCHCHRHHOH
                     ),
                  var3
               );
            }
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            com.mojang.blaze3d.pipeline.ColorTargetState[] var6 = new com.mojang.blaze3d.pipeline.ColorTargetState[8];
            if (var1 != null) {
               var6[0] = var1;
            }

            return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)(
               new com.mojang.blaze3d.pipeline.RenderPipeline.Snippet(
                  Optional.ofNullable((Identifier)this.COICHOIRCCRHCCOIICIIHCOICRIROI),
                  Optional.ofNullable((Identifier)this.HOCICHIRIHHHHCCCRIOCRCIHHOHIRI),
                  this.HOICHCHRHHOCROHCOICORHICIHCRHO == null
                     ? Optional.empty()
                     : Optional.of((ShaderDefines)this.HOICHCHRHHOCROHCOICORHICIHCRHO.bridge$build()),
                  this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(this.CIIIHCHIRRHORHHHICICCOICRHCOOI, this.CRCHCCCCHIIORHRHCCROHHHOOIIIII),
                  var6,
                  var1 == null ? 0 : 1,
                  var2,
                  this.IIRCOCICHHRHCOIHRHRHOCHOOCIHIH == null
                     ? Optional.empty()
                     : Optional.of(
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                           this.IIRCOCICHHRHCOIHRHRHOCHOOCIHIH
                        )
                     ),
                  Optional.ofNullable(this.IOHOCCRHCRORIIIIHOOHCHOCHCROOC),
                  this.RHRCRCCOOICRCCRORRHOORHRCOORHR == null
                     ? new com.mojang.blaze3d.vertex.VertexFormat[0]
                     : new com.mojang.blaze3d.vertex.VertexFormat[]{(com.mojang.blaze3d.vertex.VertexFormat)this.RHRCRCCOOICRCCRORRHOORHRCOORHR},
                  this.RHCHIRHOCOHHIOOCRIHIHHHOHCIHOH == null
                     ? Optional.empty()
                     : Optional.ofNullable(
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                           this.RHCHIRHOCOHHIOOCRIHIHHHOHCIHOH
                        )
                     )
               )
            );
         } else {
            return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)(
               new com.mojang.blaze3d.pipeline.RenderPipeline.Snippet(
                  Optional.ofNullable((Identifier)this.COICHOIRCCRHCCOIICIIHCOICRIROI),
                  Optional.ofNullable((Identifier)this.HOCICHIRIHHHHCCCRIOCRCIHHOHIRI),
                  this.HOICHCHRHHOCROHCOICORHICIHCRHO == null
                     ? Optional.empty()
                     : Optional.of((ShaderDefines)this.HOICHCHRHHOCROHCOICORHICIHCRHO.bridge$build()),
                  Optional.ofNullable(this.CIIIHCHIRRHORHHHICICCOICRHCOOI),
                  Optional.ofNullable(this.HIHORHCOOHICHOIOORCRCIRRRRHIOI(this.CRCHCCCCHIIORHRHCCROHHHOOIIIII)),
                  Optional.ofNullable(var1),
                  var2,
                  this.IIRCOCICHHRHCOIHRHRHOCHOOCIHIH == null
                     ? Optional.empty()
                     : Optional.of(
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                           this.IIRCOCICHHRHCOIHRHRHOCHOOCIHIH
                        )
                     ),
                  Optional.ofNullable(this.IOHOCCRHCRORIIIIHOOHCHOCHCROOC),
                  Optional.ofNullable((com.mojang.blaze3d.vertex.VertexFormat)this.RHRCRCCOOICRCCRORRHOORHRCOORHR),
                  this.RHCHIRHOCOHHIOOCRIHIHHHOHCIHOH == null
                     ? Optional.empty()
                     : Optional.ofNullable(
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                           this.RHCHIRHOCOHHIOOCRIHIHHHOHCIHOH
                        )
                     )
               )
            );
         }
      } else {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION
               >= 29
            ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)(
               new com.mojang.blaze3d.pipeline.RenderPipeline.Snippet(
                  Optional.ofNullable((Identifier)this.COICHOIRCCRHCCOIICIIHCOICRIROI),
                  Optional.ofNullable((Identifier)this.HOCICHIRIHHHHCCCRIOCRCIHHOHIRI),
                  this.HOICHCHRHHOCROHCOICORHICIHCRHO == null
                     ? Optional.empty()
                     : Optional.of((ShaderDefines)this.HOICHCHRHHOCROHCOICORHICIHCRHO.bridge$build()),
                  Optional.ofNullable(this.CIIIHCHIRRHORHHHICICCOICRHCOOI),
                  Optional.ofNullable(this.HIHORHCOOHICHOIOORCRCIRRRRHIOI(this.CRCHCCCCHIIORHRHCCROHHHOOIIIII)),
                  this.RRIOIORIOIOOHCOIOOOCRHOHOCRORO == null
                     ? Optional.empty()
                     : Optional.of(
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                           this.RRIOIORIOIOOHCOIOOOCRHOHOCRORO
                        )
                     ),
                  this.HOOHCHOCIRCHOCHRHCCHIROORRIIRI == null
                     ? Optional.empty()
                     : Optional.of(
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                           this.HOOHCHOCIRCHOCHRHCCHIROORRIIRI
                        )
                     ),
                  this.IIRCOCICHHRHCOIHRHRHOCHOOCIHIH == null
                     ? Optional.empty()
                     : Optional.of(
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                           this.IIRCOCICHHRHCOIHRHRHOCHOOCIHIH
                        )
                     ),
                  Optional.ofNullable(this.IOHOCCRHCRORIIIIHOOHCHOCHCROOC),
                  Optional.ofNullable(this.OCRRCOCOIIOIORHROOCCRHOOIRIHOI),
                  Optional.ofNullable(this.RRCRCCCOHORHHIIOHCIRCHORIIHOCI),
                  Optional.ofNullable(this.IOOHOOORRHRHCCICICOCCCHCIRRCRR),
                  Optional.empty(),
                  this.RHRCRCCOOICRCCRORRHOORHRCOORHR == null
                     ? Optional.empty()
                     : Optional.of((com.mojang.blaze3d.vertex.VertexFormat)this.RHRCRCCOOICRCCRORRHOORHRCOORHR),
                  this.RHCHIRHOCOHHIOOCRIHIHHHOHCIHOH == null
                     ? Optional.empty()
                     : Optional.ofNullable(
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                           this.RHCHIRHOCOHHIOOCRIHIHHHOHCIHOH
                        )
                     )
               )
            )
            : new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               this.HOCICHIRIHHHHCCCRIOCRCIHHOHIRI,
               this.COICHOIRCCRHCCOIICIIHCOICRIROI,
               this.RHRCRCCOOICRCCRORRHOORHRCOORHR,
               this.RHCHIRHOCOHHIOOCRIHIHHHOHCIHOH,
               this.HOICHCHRHHOCROHCOICORHICIHCRHO == null ? null : this.HOICHCHRHHOCROHCOICORHICIHCRHO.bridge$build(),
               this.CIIIHCHIRRHORHHHICICCOICRHCOOI,
               this.CRCHCCCCHIIORHRHCCROHHHOOIIIII,
               this.HOOHCHOCIRCHOCHRHCCHIROORRIIRI,
               this.IIRCOCICHHRHCOIHRHRHOCHOOCIHIH,
               this.IOHOCCRHCRORIIIIHOOHCHOCHCROOC,
               this.OCRRCOCOIIOIORHROOCCRHOOIRIHOI,
               this.RRCRCCCOHORHHIIOHCIRCHORIIHOCI,
               this.IOOHOOORRHRHCCICICOCCCHCIRRCRR,
               this.RRIOIORIOIOOHCOIOOOCRHOHOCRORO
            ));
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 38
   )
   private List<UniformDescription> HIHORHCOOHICHOIOORCRCIRRRRHIOI(
      List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI> var1
   ) {
      if (var1 == null) {
         return null;
      } else {
         ArrayList var2 = new ArrayList(var1.size());

         for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var4 : var1) {
            var2.add(
               UniformDescription.newInstance(
                  var4.name(),
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     var4.IHHOOICCOIRCHRIORCIOCHRIIOOOOR()
                  )
               )
            );
         }

         return var2;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   private Optional<List<BindGroupLayout>> RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(
      List<String> var1,
      List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI> var2
   ) {
      if (var1 == null && var2 == null) {
         return Optional.empty();
      } else {
         ArrayList var3 = new ArrayList((var1 == null ? 0 : var1.size()) + (var2 == null ? 0 : var2.size()));
         if (var1 != null) {
            for (String var5 : var1) {
               var3.add(BindGroupLayout.builder().withSampler(var5).build());
            }
         }

         if (var2 != null) {
            for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var7 : var2) {
               var3.add(
                  BindGroupLayout.builder()
                     .withUniform(
                        var7.name(),
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                           var7.IHHOOICCOIRCHRIORCIOCHRIIOOOOR()
                        )
                     )
                     .build()
               );
            }
         }

         return Optional.of(var3);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   private Optional<List<com.mojang.renderpearl.api.pipeline.BindGroupLayout>> CRRCORCHIOCRROCCCHRORCOORCCRCI(
      List<String> var1,
      List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI> var2
   ) {
      if (var1 == null && var2 == null) {
         return Optional.empty();
      } else {
         ArrayList var3 = new ArrayList((var1 == null ? 0 : var1.size()) + (var2 == null ? 0 : var2.size()));
         if (var1 != null) {
            for (String var5 : var1) {
               var3.add(com.mojang.renderpearl.api.pipeline.BindGroupLayout.builder().withUniform(var5, UniformType.COMBINED_IMAGE_SAMPLER).build());
            }
         }

         if (var2 != null) {
            for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var7 : var2) {
               var3.add(
                  com.mojang.renderpearl.api.pipeline.BindGroupLayout.builder()
                     .withUniform(
                        var7.name(),
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                           var7.IHHOOICCOIRCHRIORCIOCHRIIOOOOR()
                        )
                     )
                     .build()
               );
            }
         }

         return Optional.of(var3);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29
   )
   protected com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI HIHRICIIRIIRRHOICOIIHOIIIHRICH() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         Builder var10 = RenderPipeline.builder(new Snippet[0])
            .withLocation((Identifier)this.HICOCCCCIOHHIOHHHRIRHCCOHRIOHH)
            .withFragmentShader((Identifier)this.HOCICHIRIHHHHCCCRIOCRCIHHOHIRI)
            .withVertexShader((Identifier)this.COICHOIRCCRHCCOIICIIHCOICRIROI);
         var10 = var10.withVertexBinding(0, (VertexFormat)this.RHRCRCCOOICRCCRORRHOORHRCOORHR)
            .withPrimitiveTopology(
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI(
                  this.RHCHIRHOCOHHIOOCRIHIHHHOHCIHOH
               )
            );
         if (this.HOICHCHRHHOCROHCOICORHICIHCRHO != null) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var14 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI)((net.minecraft.client.renderer.ShaderDefines.Builder)this.HOICHCHRHHOCROHCOICORHICIHCRHO)
               .build();

            for (String var32 : var14.bridge$flags()) {
               var10.withShaderDefine(var32);
            }

            for (Entry var33 : var14.bridge$values().entrySet()) {
               try {
                  int var36 = Integer.parseInt((String)var33.getValue());
                  var10.withShaderDefine((String)var33.getKey(), var36);
               } catch (NumberFormatException var7) {
                  float var38 = Float.parseFloat((String)var33.getValue());
                  var10.withShaderDefine((String)var33.getKey(), var38);
               }
            }
         }

         if (this.CIIIHCHIRRHORHHHICICCOICRHCOOI != null) {
            for (String var25 : this.CIIIHCHIRRHORHHHICICCOICRHCOOI) {
               var10.withBindGroupLayout(
                  com.mojang.renderpearl.api.pipeline.BindGroupLayout.builder().withUniform(var25, UniformType.COMBINED_IMAGE_SAMPLER).build()
               );
            }
         }

         ArrayList var16 = null;
         if (this.CRCHCCCCHIIORHRHCCROHHHOOIIIII != null) {
            Iterator var26 = this.CRCHCCCCHIIORHRHCCROHHHOOIIIII.iterator();

            while (var26.hasNext()) {
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var34 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var26.next();
               if (var34.IHHOOICCOIRCHRIORCIOCHRIIOOOOR()
                     != com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.UNIFORM_BUFFER
                  && var34.IHHOOICCOIRCHRIORCIOCHRIIOOOOR()
                     != com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.TEXEL_BUFFER
                  )
                {
                  if (var16 == null) {
                     var16 = new ArrayList();
                  }

                  var16.add(var34);
                  var26.remove();
               }
            }

            if (var16 != null) {
               this.CRCHCCCCHIIORHRHCCROHHHOOIIIII
                  .add(
                     new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI(
                        "LunarUniforms",
                        com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.UNIFORM_BUFFER
                     )
                  );
            }

            for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var37 : this.CRCHCCCCHIIORHRHCCROHHHOOIIIII) {
               var10.withBindGroupLayout(
                  com.mojang.renderpearl.api.pipeline.BindGroupLayout.builder()
                     .withUniform(
                        var37.name(),
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                           var37.IHHOOICCOIRCHRIORCIOCHRIIOOOOR()
                        )
                     )
                     .build()
               );
            }
         }

         if (this.IIRCOCICHHRHCOIHRHRHOCHOOCIHIH != null) {
            var10.withPolygonMode(
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI(
                  this.IIRCOCICHHRHCOIHRHRHOCHOOCIHIH
               )
            );
         }

         if (this.IOHOCCRHCRORIIIIHOOHCHOCHCROOC != null) {
            var10.withCull(this.IOHOCCRHCRORIIIIHOOHCHOCHCROOC);
         }

         if (this.HOOHCHOCIRCHOCHRHCCHIROORRIIRI != null
            && (
               this.IOOHOOORRHRHCCICICOCCCHCIRRCRR == null
                  || this.IOOHOOORRHRHCCICICOCCCHCIRRCRR
                  || this.HOOHCHOCIRCHOCHRHCCHIROORRIIRI
                     != com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.NO_DEPTH_TEST
            )) {
            var10.withDepthStencilState(
               new DepthStencilState(
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                     this.HOOHCHOCIRCHOCHRHCCHIROORRIIRI
                  ),
                  this.IOOHOOORRHRHCCICICOCCCHCIRRCRR != null ? this.IOOHOOORRHRHCCICICOCCCHCIRRCRR : true,
                  this.IICOHIRCOIRHIORICRRRHRRHHOHIHH,
                  this.RIHIORRRCOICIIHCICHHCROHRORRHC
               )
            );
         }

         if (this.RRIOIORIOIOOHCOIOOOCRHOHOCRORO != null || this.OCRRCOCOIIOIORHROOCCRHOOIRIHOI != null || this.RRCRCCCOHORHHIIOHCIRCHORIIHOCI != null) {
            byte var27 = 0;
            if (this.OCRRCOCOIIOIORHROOCCRHOOIRIHOI == null || this.OCRRCOCOIIOIORHROOCCRHOOIRIHOI) {
               var27 |= 7;
            }

            if (this.RRCRCCCOHORHHIIOHCIRCHORIIHOCI == null || this.RRCRCCCOHORHHIIOHCIRCHORIIHOCI) {
               var27 |= 8;
            }

            var10.withColorTargetState(
               new ColorTargetState(
                  Optional.ofNullable(this.RRIOIORIOIOOHCOIOOOCRHOHOCRORO)
                     .map(
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR::CCCRIROROCORHRRIIOCIOHRCROIOHH
                     ),
                  GpuFormat.RGBA8_UNORM,
                  var27
               )
            );
         }

         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var28 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)CRORHCOICCROICICCIOHROHOCIROOR.bridge$register$v26_3(
            var10.build()
         );
         if (var16 != null) {
            var28.bridge$setLunarUniforms(var16);
         }

         return var28;
      } else {
         com.mojang.blaze3d.pipeline.RenderPipeline.Builder var1 = com.mojang.blaze3d.pipeline.RenderPipeline.builder$v1_21_5(
               new com.mojang.blaze3d.pipeline.RenderPipeline.Snippet[0]
            )
            .withLocation((Identifier)this.HICOCCCCIOHHIOHHHRIRHCCOHRIOHH)
            .withFragmentShader((Identifier)this.HOCICHIRIHHHHCCCRIOCRCIHHOHIRI)
            .withVertexShader((Identifier)this.COICHOIRCCRHCCOIICIIHCOICRIROI);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            var1 = var1.withVertexBinding$v26_2(0, (com.mojang.blaze3d.vertex.VertexFormat)this.RHRCRCCOOICRCCRORRHOORHRCOORHR)
               .withPrimitiveTopology$v26_2(
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     this.RHCHIRHOCOHHIOOCRIHIHHHOHCIHOH
                  )
               );
         } else {
            var1 = var1.withVertexFormat$v1_21_5(
               (com.mojang.blaze3d.vertex.VertexFormat)this.RHRCRCCOOICRCCRORRHOORHRCOORHR,
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  this.RHCHIRHOCOHHIOOCRIHIHHHOHCIHOH
               )
            );
         }

         if (this.HOICHCHRHHOCROHCOICORHICIHCRHO != null) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var2 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI)((net.minecraft.client.renderer.ShaderDefines.Builder)this.HOICHCHRHHOCROHCOICORHICIHCRHO)
               .build();

            for (String var4 : var2.bridge$flags()) {
               var1.withShaderDefine(var4);
            }

            for (Entry var29 : var2.bridge$values().entrySet()) {
               try {
                  int var5 = Integer.parseInt((String)var29.getValue());
                  var1.withShaderDefine((String)var29.getKey(), var5);
               } catch (NumberFormatException var8) {
                  float var6 = Float.parseFloat((String)var29.getValue());
                  var1.withShaderDefine((String)var29.getKey(), var6);
               }
            }
         }

         if (this.CIIIHCHIRRHORHHHICICCOICRHCOOI != null) {
            for (String var18 : this.CIIIHCHIRRHORHHHICICCOICRHCOOI) {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
                  var1.withBindGroupLayout$v26_2(BindGroupLayout.builder().withSampler(var18).build());
               } else {
                  var1.withSampler$v1_21_5(var18);
               }
            }
         }

         ArrayList var13 = null;
         if (this.CRCHCCCCHIIORHRHCCROHHHOOIIIII != null) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
               Iterator var19 = this.CRCHCCCCHIIORHRHCCROHHHOOIIIII.iterator();

               while (var19.hasNext()) {
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var30 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var19.next();
                  if (var30.IHHOOICCOIRCHRIORCIOCHRIIOOOOR()
                        != com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.UNIFORM_BUFFER
                     && var30.IHHOOICCOIRCHRIORCIOCHRIIOOOOR()
                        != com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.TEXEL_BUFFER
                     )
                   {
                     if (var13 == null) {
                        var13 = new ArrayList();
                     }

                     var13.add(var30);
                     var19.remove();
                  }
               }

               if (var13 != null) {
                  this.CRCHCCCCHIIORHRHCCROHHHOOIIIII
                     .add(
                        new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI(
                           "LunarUniforms",
                           com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.UNIFORM_BUFFER
                        )
                     );
               }
            }

            for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var31 : this.CRCHCCCCHIIORHRHCCROHHHOOIIIII) {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
                  var1.withBindGroupLayout$v26_2(
                     BindGroupLayout.builder()
                        .withUniform(
                           var31.name(),
                           com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                              var31.IHHOOICCOIRCHRIORCIOCHRIIOOOOR()
                           )
                        )
                        .build()
                  );
               } else {
                  var1.withUniform$v1_21_5(
                     var31.name(),
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        var31.IHHOOICCOIRCHRIORCIOCHRIIOOOOR()
                     )
                  );
               }
            }
         }

         if (this.IIRCOCICHHRHCOIHRHRHOCHOOCIHIH != null) {
            var1.withPolygonMode(
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  this.IIRCOCICHHRHCOIHRHRHOCHOOCIHIH
               )
            );
         }

         if (this.IOHOCCRHCRORIIIIHOOHCHOCHCROOC != null) {
            var1.withCull(this.IOHOCCRHCRORIIIIHOOHCHOCHCROOC);
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35) {
            if (this.HOOHCHOCIRCHOCHRHCCHIROORRIIRI != null) {
               var1.withDepthTestFunction$v1_21_5(
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     this.HOOHCHOCIRCHOCHRHCCHIROORRIIRI
                  )
               );
            }

            if (this.OCRRCOCOIIOIORHROOCCRHOOIRIHOI != null) {
               if (this.RRCRCCCOHORHHIIOHCIRCHORIIHOCI != null) {
                  var1.withColorWrite$v1_21_5(this.OCRRCOCOIIOIORHROOCCRHOOIRIHOI, this.RRCRCCCOHORHHIIOHCIRCHORIIHOCI);
               } else {
                  var1.writeColor$v1_21_5 = Optional.of(this.OCRRCOCOIIOIORHROOCCRHOOIRIHOI);
               }
            } else if (this.RRCRCCCOHORHHIIOHCIRCHORIIHOCI != null) {
               var1.writeAlpha$v1_21_5 = Optional.of(this.RRCRCCCOHORHHIIOHCIRCHORIIHOCI);
            }

            if (this.IOOHOOORRHRHCCICICOCCCHCIRRCRR != null) {
               var1.withDepthWrite$v1_21_5(this.IOOHOOORRHRHCCICICOCCCHCIRRCRR);
            }

            if (this.RRIOIORIOIOOHCOIOOOCRHOHOCRORO != null) {
               var1.withBlend$v1_21_5(
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                     this.RRIOIORIOIOOHCOIOOOCRHOHOCRORO
                  )
               );
            }

            var1.withDepthBias$v1_21_5(this.IICOHIRCOIRHIORICRRRHRRHHOHIHH, this.RIHIORRRCOICIIHCICHHCROHRORRHC);
         } else {
            if (this.HOOHCHOCIRCHOCHRHCCHIROORRIIRI != null
               && (
                  this.IOOHOOORRHRHCCICICOCCCHCIRRCRR == null
                     || this.IOOHOOORRHRHCCICICOCCCHCIRRCRR
                     || this.HOOHCHOCIRCHOCHRHCCHIROORRIIRI
                        != com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.NO_DEPTH_TEST
               )) {
               var1.withDepthStencilState$v26_1(
                  new com.mojang.blaze3d.pipeline.DepthStencilState(
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI(
                        this.HOOHCHOCIRCHOCHRHCCHIROORRIIRI
                     ),
                     this.IOOHOOORRHRHCCICICOCCCHCIRRCRR != null ? this.IOOHOOORRHRHCCICICOCCCHCIRRCRR : true,
                     this.IICOHIRCOIRHIORICRRRHRRHHOHIHH,
                     this.RIHIORRRCOICIIHCICHHCROHRORRHC
                  )
               );
            }

            if (this.RRIOIORIOIOOHCOIOOOCRHOHOCRORO != null || this.OCRRCOCOIIOIORHROOCCRHOOIRIHOI != null || this.RRCRCCCOHORHHIIOHCIRCHORIIHOCI != null) {
               byte var21 = 0;
               if (this.OCRRCOCOIIOIORHROOCCRHOOIRIHOI == null || this.OCRRCOCOIIOIORHROOCCRHOOIRIHOI) {
                  var21 |= 7;
               }

               if (this.RRCRCCCOHORHHIIOHCIRCHORIIHOCI == null || this.RRCRCCCOHORHHIIOHCIRCHORIIHOCI) {
                  var21 |= 8;
               }

               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
                  var1.withColorTargetState$v26_1(
                     new com.mojang.blaze3d.pipeline.ColorTargetState(
                        Optional.ofNullable(this.RRIOIORIOIOOHCOIOOOCRHOHOCRORO)
                           .map(
                              com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR::CIHOHRHCCIIHROIICOIICCHCHRHHOH
                           ),
                        com.mojang.blaze3d.GpuFormat.RGBA8_UNORM,
                        var21
                     )
                  );
               } else {
                  var1.withColorTargetState$v26_1(
                     new com.mojang.blaze3d.pipeline.ColorTargetState(
                        Optional.ofNullable(this.RRIOIORIOIOOHCOIOOOCRHOHOCRORO)
                           .map(
                              com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR::CIHOHRHCCIIHROIICOIICCHCHRHHOH
                           ),
                        var21
                     )
                  );
               }
            }
         }

         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var22 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)CRORHCOICCROICICCIOHROHOCIROOR.bridge$register$v1_21_5(
            var1.build()
         );
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30 && var13 != null) {
            var22.bridge$setLunarUniforms(var13);
         }

         return var22;
      }
   }
}
