package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public enum OROIHROHIRIOOOCCICOOOICHRCOCHI {
   PRIVATE(':', ','),
   REGISTRY('!', '?');

   private final char innerNodeCode;
   private final char leafNodeCode;

   private OROIHROHIRIOOOCCICOOOICHRCOCHI(char var3, char var4) {
      this.innerNodeCode = var3;
      this.leafNodeCode = var4;
   }

   char getLeafNodeCode() {
      return this.leafNodeCode;
   }

   char getInnerNodeCode() {
      return this.innerNodeCode;
   }

   static OROIHROHIRIOOOCCICOOOICHRCOCHI fromCode(char var0) {
      for (OROIHROHIRIOOOCCICOOOICHRCOCHI var4 : values()) {
         if (var4.getInnerNodeCode() == var0 || var4.getLeafNodeCode() == var0) {
            return var4;
         }
      }

      throw new IllegalArgumentException("No enum corresponding to given code: " + var0);
   }

   static OROIHROHIRIOOOCCICOOOICHRCOCHI fromIsPrivate(boolean var0) {
      return var0 ? PRIVATE : REGISTRY;
   }
}
