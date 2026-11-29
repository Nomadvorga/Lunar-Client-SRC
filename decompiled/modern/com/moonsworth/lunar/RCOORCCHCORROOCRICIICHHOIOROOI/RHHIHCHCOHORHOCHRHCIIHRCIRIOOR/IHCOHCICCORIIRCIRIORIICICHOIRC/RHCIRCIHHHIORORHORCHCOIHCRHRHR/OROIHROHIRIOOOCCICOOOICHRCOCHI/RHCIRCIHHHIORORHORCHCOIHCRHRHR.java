package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.Resource_v1_16_1;
import net.minecraft.server.packs.resources.Resource_v1_19_pre;
import net.minecraft.server.packs.resources.ResourceManager.Selector;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 7
)
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements ResourceManager {
   public static final RHCIRCIHHHIORORHORCHCOIHCRHRHR ICHOCHCOIHCRRCOHIRIHHOROCHIOOO = new RHCIRCIHHHIORORHORCHCOIHCRHRHR();

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   public Resource_v1_16_1 getResource$v1_16_1(Identifier var1) {
      return (Resource_v1_16_1)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HOHCICRCRCCOIHRHIRCRROIORCCHII()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var1, RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.HCICOOROOIHHHHOCICIHRORRHCIRHC((RROHRHCCHOHRRRCIOHHIICIRHRICCC)var1)
         );
   }

   public Set<String> getNamespaces() {
      return Set.of();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 11
   )
   public boolean hasResource$v1_16_1(Identifier var1) {
      return false;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 11
   )
   public List<Resource_v1_16_1> getResources$v1_16_1(Identifier var1) {
      return List.of();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 6
   )
   public Collection<Identifier> listResources$v1_16_1(Identifier var1, Predicate<String> var2) {
      return List.of();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 11
   )
   public Collection<Identifier> listResources$v1_16_1(String var1, Predicate<String> var2) {
      return List.of();
   }

   public Stream<PackResources> listPacks() {
      return Stream.empty();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12
   )
   public List<Resource_v1_19_pre> getResourceStack$v1_19_pre(Identifier var1) {
      return List.of();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   public Map<Identifier, Resource_v1_19_pre> listResources$v1_19_pre(String var1, Predicate<Identifier> var2) {
      return Map.of();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   public Map<Identifier, List<Resource_v1_19_pre>> listResourceStacks$v1_19_pre(String var1, Predicate<Identifier> var2) {
      return Map.of();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   public Map<Identifier, Resource_v1_19_pre> listResources$v26_3(String var1, Selector var2) {
      return Map.of();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   public Map<Identifier, List<Resource_v1_19_pre>> listResourceStacks$v26_3(String var1, Selector var2) {
      return Map.of();
   }
}
