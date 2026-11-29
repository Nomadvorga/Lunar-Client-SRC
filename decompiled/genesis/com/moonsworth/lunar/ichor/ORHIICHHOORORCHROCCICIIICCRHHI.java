package com.moonsworth.lunar.ichor;

import java.nio.file.Path;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javax.annotation.Nullable;

public record ORHIICHHOORORCHROCCICIIICCRHHI() {
   private final Path IHHHIHIIHHOCRRRIRROOIOHHIRRIHR;
   private final Path OCRIORHCOIIHRIRCIRCHRHOCOHHRRR;
   @Nullable
   private final Path IOORHOOIIRHRCCHICIIHHRIHOIHRHC;
   private final com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR HCIHRCHIRCORROCRIRIHHRCHIRHIOI;
   @Nullable
   private final List<com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI> CHRHCHRCRIHHICOHRCRHIHCRORIHCC;
   @Nullable
   private final List<String> IOIHIRHOOCROIIOHCCIROOHIHIRIRH;
   @Nullable
   private final List<String> RCOIHIOOHORHRCHIRHCIHCRHOOOHOI;
   private final Map<String, Object> OIHCIIOCOHRIHHOIOCIOHRHCCIOIIC;

   public ORHIICHHOORORCHROCCICIIICCRHHI(
      Path var1,
      Path var2,
      @Nullable Path var3,
      com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var4,
      @Nullable List<com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI> var5,
      @Nullable List<String> var6,
      @Nullable List<String> var7,
      Map<String, Object> var8
   ) {
      this.IHHHIHIIHHOCRRRIRROOIOHHIRRIHR = var1;
      this.OCRIORHCOIIHRIRCIRCHRHOCOHHRRR = var2;
      this.IOORHOOIIRHRCCHICIIHHRIHOIHRHC = var3;
      this.HCIHRCHIRCORROCRIRIHHRCHIRHIOI = var4;
      this.CHRHCHRCRIHHICOHRCRHIHCRORIHCC = var5;
      this.IOIHIRHOOCROIIOHCCIROOHIHIRIRH = var6;
      this.RCOIHIOOHORHRCHIRHCIHCRHOOOHOI = var7;
      this.OIHCIIOCOHRIHHOIOCIOHRHCCIOIIC = var8;
   }

   Optional<com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR> RORHIICOCCORRHOOCIHRHRCOCRHHOR(Collection<String> var1) {
      if (this.CHRHCHRCRIHHICOHRCRHIHCRORIHCC != null) {
         for (com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 : this.CHRHCHRCRIHHICOHRCRHIHCRORIHCC) {
            Optional var4 = var3.CIRIOCHRORICRCHOICCHCOICRCHIIR(var1);
            if (var4.isPresent()) {
               return var4;
            }
         }
      }

      return Optional.empty();
   }

   public Path classpathDir() {
      return this.IHHHIHIIHHOCRRRIRROOIOHHIRRIHR;
   }

   public Path IIHCROIRCIOCICOCICIOCIORHIIRCO() {
      return this.OCRIORHCOIIHRIRCIRCHRHOCOHHRRR;
   }

   @Nullable
   public Path overridesDir() {
      return this.IOORHOOIIRHRCCHICIIHHRIHOIHRHC;
   }

   public com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR IIIRIOIIOOCRRHOHHHIOCCRIRCOOCC() {
      return this.HCIHRCHIRCORROCRIRIHHRCHIRHIOI;
   }

   @Nullable
   public List<com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI> IICOICORRHHICIROORIHCRIOOIROIH() {
      return this.CHRHCHRCRIHHICOHRCRHIHCRORIHCC;
   }

   @Nullable
   public List<String> classesToDump() {
      return this.IOIHIRHOOCROIIOHCCIROOHIHIRIRH;
   }

   @Nullable
   public List<String> IHCHHOIRRCOIHHOROHOIIHOOHOCHRH() {
      return this.RCOIHIOOHORHRCHIRHCIHCRHOOOHOI;
   }

   public Map<String, Object> CRCCCHICRRCICHCCRHOHRCIIIHOCOH() {
      return this.OIHCIIOCOHRIHHOIOCIOHRHCCIOIIC;
   }
}
