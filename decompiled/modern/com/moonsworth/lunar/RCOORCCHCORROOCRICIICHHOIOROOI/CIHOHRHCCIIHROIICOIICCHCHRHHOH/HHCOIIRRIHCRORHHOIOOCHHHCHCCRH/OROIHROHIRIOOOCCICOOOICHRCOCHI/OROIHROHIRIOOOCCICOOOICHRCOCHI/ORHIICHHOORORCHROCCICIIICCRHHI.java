package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.io.InputStream;
import net.minecraft.client.resources.metadata.animation.AnimationMetadataSection;
import net.minecraft.client.resources.metadata.language.LanguageMetadataSection;
import net.minecraft.client.resources.metadata.texture.TextureMetadataSection;
import net.minecraft.server.packs.metadata.MetadataSectionSerializer;
import net.minecraft.server.packs.metadata.MetadataSectionType_v1_21_4;
import net.minecraft.server.packs.resources.ResourceMetadata;
import net.minecraft.server.packs.resources.Resource_v1_19_pre;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 12
)
@Mixin({Resource_v1_19_pre.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Shadow
   public abstract InputStream open();

   @Shadow
   public abstract String sourcePackId();

   @Shadow
   public abstract ResourceMetadata metadata();

   public InputStream bridge$getInputStream() {
      return this.open();
   }

   public String bridge$getResourcePackName() {
      return this.sourcePackId();
   }

   public boolean bridge$hasMetadata() {
      return this.metadata() != ResourceMetadata.EMPTY;
   }

   public <T extends com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH> T bridge$getMetadata(
      String var1
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
         MetadataSectionType_v1_21_4 var5 = switch (var1) {
            case "texture" -> (MetadataSectionType_v1_21_4)TextureMetadataSection.TYPE$v1_21_4;
            case "animation" -> (MetadataSectionType_v1_21_4)AnimationMetadataSection.TYPE$v1_21_4;
            case "language" -> (MetadataSectionType_v1_21_4)LanguageMetadataSection.TYPE$v1_21_4;
            case "lunar" -> new MetadataSectionType_v1_21_4("lunar", IROORICIORORHHCIRCHOCRHIOOCHHR.OIROCHIOCOIIOHRHCCRORIHOCIOHIC);
            default -> throw new NullPointerException();
         };
         return (T)this.metadata().getSection$v1_21_4(var5).orElse(null);
      } else {
         Object var2 = switch (var1) {
            case "texture" -> (MetadataSectionSerializer)TextureMetadataSection.SERIALIZER$v1_16_1;
            case "animation" -> (MetadataSectionSerializer)AnimationMetadataSection.SERIALIZER$v1_16_1;
            case "language" -> (MetadataSectionSerializer)(
            OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 15 ? LanguageMetadataSection.SERIALIZER$v1_16_1 : LanguageMetadataSection.TYPE$v1_19_4
         );
            case "lunar" -> IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.IORIHCOIRCCROHRHHOIRHORHHIRIHC;
            default -> throw new NullPointerException();
         };
         return (T)this.metadata().getSection$v1_19_pre((MetadataSectionSerializer)var2).orElse(null);
      }
   }
}
