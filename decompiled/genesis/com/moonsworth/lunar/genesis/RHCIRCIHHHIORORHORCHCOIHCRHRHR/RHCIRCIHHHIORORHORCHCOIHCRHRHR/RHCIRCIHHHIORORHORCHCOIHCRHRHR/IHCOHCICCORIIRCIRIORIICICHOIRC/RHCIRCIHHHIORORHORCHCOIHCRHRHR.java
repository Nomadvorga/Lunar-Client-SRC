package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IHCOHCICCORIIRCIRIORIICICHOIRC;

import com.google.errorprone.annotations.Immutable;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHIOICCRIHCRHRHIOOCOHIOCCCHCRH;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO;
import java.io.Serializable;
import org.checkerframework.checker.nullness.qual.Nullable;

@Immutable
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public final class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements Serializable {
   private static final int COCIOCRCCORRIROIHROCIHRIIRORIH = -1;
   private final String OIICRCHOOOIRIRRHOICOHHIORIIIIR;
   private final int IORHHOIHHICORCOIIICORIRHRRCRRC;
   private final boolean HRCCOHOOCHOIHIHORIHCHORIRIHCOH;
   private static final long IOROOCRIIORRHOOIICIHHIIIOIHHOH = 0L;

   private RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1, int var2, boolean var3) {
      this.OIICRCHOOOIRIRRHOICOHHIORIIIIR = var1;
      this.IORHHOIHHICORCOIIICORIRHRRCRRC = var2;
      this.HRCCOHOOCHOIHIHORIHCHORIRIHCOH = var3;
   }

   public String getHost() {
      return this.OIICRCHOOOIRIRRHOICOHHIORIIIIR;
   }

   public boolean hasPort() {
      return this.IORHHOIHHICORCOIIICORIRHRRCRRC >= 0;
   }

   public int getPort() {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(this.hasPort());
      return this.IORHHOIHHICORCOIIICORIRHRRCRRC;
   }

   public int getPortOrDefault(int var1) {
      return this.hasPort() ? this.IORHHOIHHICORCOIIICORIRHRRCRRC : var1;
   }

   public static RHCIRCIHHHIORORHORCHCOIHCRHRHR HIRHRIOROIICIHRHHHOOHOIOICCCOI(String var0, int var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(isValidPort(var1), "Port out of range: %s", var1);
      RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOCRIIHROICRROIOCROHRIIOHRIIO(var0);
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(!var2.hasPort(), "Host has a port: %s", var0);
      return new RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2.OIICRCHOOOIRIRRHOICOHHIORIIIIR, var1, var2.HRCCOHOOCHOIHIHORIHCHORIRIHCOH);
   }

   public static RHCIRCIHHHIORORHORCHCOIHCRHRHR ORRHOIROCRCCIOCOCIOOOORCHORICI(String var0) {
      RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = OHOCRIIHROICRROIOCROHRIIOHRIIO(var0);
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(!var1.hasPort(), "Host has a port: %s", var0);
      return var1;
   }

   public static RHCIRCIHHHIORORHORCHCOIHCRHRHR OHOCRIIHROICRROIOCROHRIIOHRIIO(String var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      String var2 = null;
      boolean var3 = false;
      String var1;
      if (var0.startsWith("[")) {
         String[] var4 = getHostAndPortFromBracketedHost(var0);
         var1 = var4[0];
         var2 = var4[1];
      } else {
         int var7 = var0.indexOf(58);
         if (var7 >= 0 && var0.indexOf(58, var7 + 1) == -1) {
            var1 = var0.substring(0, var7);
            var2 = var0.substring(var7 + 1);
         } else {
            var1 = var0;
            var3 = var7 >= 0;
         }
      }

      int var8 = -1;
      if (!CHIOICCRIHCRHRHIOOCOHIOCCCHCRH.isNullOrEmpty(var2)) {
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(!var2.startsWith("+"), "Unparseable port number: %s", var0);

         try {
            var8 = Integer.parseInt(var2);
         } catch (NumberFormatException var6) {
            throw new IllegalArgumentException("Unparseable port number: " + var0);
         }

         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(isValidPort(var8), "Port number out of range: %s", var0);
      }

      return new RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var8, var3);
   }

   private static String[] getHostAndPortFromBracketedHost(String var0) {
      int var1 = 0;
      int var2 = 0;
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var0.charAt(0) == '[', "Bracketed host-port string must start with a bracket: %s", var0);
      var1 = var0.indexOf(58);
      var2 = var0.lastIndexOf(93);
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var1 > -1 && var2 > var1, "Invalid bracketed host/port: %s", var0);
      String var3 = var0.substring(1, var2);
      if (var2 + 1 == var0.length()) {
         return new String[]{var3, ""};
      } else {
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var0.charAt(var2 + 1) == ':', "Only a colon may follow a close bracket: %s", var0);

         for (int var4 = var2 + 2; var4 < var0.length(); var4++) {
            COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(Character.isDigit(var0.charAt(var4)), "Port must be numeric: %s", var0);
         }

         return new String[]{var3, var0.substring(var2 + 2)};
      }
   }

   public RHCIRCIHHHIORORHORCHCOIHCRHRHR OIROOOHHIOOROOOHOIRRCHHICHHCHO(int var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(isValidPort(var1));
      return this.hasPort() ? this : new RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.OIICRCHOOOIRIRRHOICOHHIORIIIIR, var1, this.HRCCOHOOCHOIHIHORIHCHORIRIHCOH);
   }

   public RHCIRCIHHHIORORHORCHCOIHCRHRHR OOHRROORCRICOHRRRRHIRIHHCROROH() {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         !this.HRCCOHOOCHOIHIHORIHCHORIRIHCOH, "Possible bracketless IPv6 literal: %s", this.OIICRCHOOOIRIRRHOICOHHIORIIIIR
      );
      return this;
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof RHCIRCIHHHIORORHORCHCOIHCRHRHR)) {
         return false;
      } else {
         RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = (RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1;
         return CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(this.OIICRCHOOOIRIRRHOICOHHIORIIIIR, var2.OIICRCHOOOIRIRRHOICOHHIORIIIIR)
            && this.IORHHOIHHICORCOIIICORIRHRRCRRC == var2.IORHHOIHHICORCOIIICORIRHRRCRRC;
      }
   }

   @Override
   public int hashCode() {
      return CRHHIICHIHHRROHRRHCORCOHRCHCIO.hashCode(this.OIICRCHOOOIRIRRHOICOHHIORIIIIR, this.IORHHOIHHICORCOIIICORIRHRRCRRC);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder(this.OIICRCHOOOIRIRRHOICOHHIORIIIIR.length() + 8);
      if (this.OIICRCHOOOIRIRRHOICOHHIORIIIIR.indexOf(58) >= 0) {
         var1.append('[').append(this.OIICRCHOOOIRIRRHOICOHHIORIIIIR).append(']');
      } else {
         var1.append(this.OIICRCHOOOIRIRRHOICOHHIORIIIIR);
      }

      if (this.hasPort()) {
         var1.append(':').append(this.IORHHOIHHICORCOIIICORIRHRRCRRC);
      }

      return var1.toString();
   }

   private static boolean isValidPort(int var0) {
      return var0 >= 0 && var0 <= 65535;
   }
}
