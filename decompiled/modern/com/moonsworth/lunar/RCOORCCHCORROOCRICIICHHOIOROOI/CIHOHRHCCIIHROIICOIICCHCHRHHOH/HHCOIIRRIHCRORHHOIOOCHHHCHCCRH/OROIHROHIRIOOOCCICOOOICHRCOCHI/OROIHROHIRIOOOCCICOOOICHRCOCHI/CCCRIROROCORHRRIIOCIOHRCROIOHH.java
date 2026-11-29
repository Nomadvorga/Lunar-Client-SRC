package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import java.io.InputStream;
import javax.annotation.Nullable;
import net.minecraft.client.resources.metadata.animation.AnimationMetadataSection;
import net.minecraft.client.resources.metadata.language.LanguageMetadataSection;
import net.minecraft.client.resources.metadata.texture.TextureMetadataSection;
import net.minecraft.server.packs.metadata.MetadataSectionSerializer;
import net.minecraft.server.packs.resources.SimpleResource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 11
)
@Mixin({SimpleResource.class})
public abstract class CCCRIROROCORHRRIIOCIOHRCROIOHH
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Shadow
   public abstract InputStream getInputStream();

   @Shadow
   public abstract String getSourceName();

   @Shadow
   public abstract boolean hasMetadata();

   @Shadow
   @Nullable
   public abstract <T> T getMetadata(MetadataSectionSerializer<T> var1);

   public InputStream bridge$getInputStream() {
      return this.getInputStream();
   }

   public String bridge$getResourcePackName() {
      return this.getSourceName();
   }

   public boolean bridge$hasMetadata() {
      return this.hasMetadata();
   }

   public <T extends com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH> T bridge$getMetadata(
      String var1
   ) {
      Object var2 = switch (var1) {
         case "texture" -> (MetadataSectionSerializer)TextureMetadataSection.SERIALIZER$v1_16_1;
         case "animation" -> (MetadataSectionSerializer)AnimationMetadataSection.SERIALIZER$v1_16_1;
         case "language" -> (MetadataSectionSerializer)LanguageMetadataSection.SERIALIZER$v1_16_1;
         case "lunar" -> IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.IORIHCOIRCCROHRHHOIRHORHHIRIHC;
         default -> throw new NullPointerException();
      };
      return this.getMetadata((MetadataSectionSerializer<T>)var2);
   }
}
