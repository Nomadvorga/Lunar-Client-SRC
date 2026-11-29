package com.moonsworth.lunar.ichor.util;

import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.stream.Collectors;
import lombok.Generated;
import org.jetbrains.annotations.NotNull;

public class IRHHIIIRICCRCHHCHHIRHIIOOOIRRI {
   public static IRHHIIIRICCRCHHCHHIRHIIOOOIRRI HHCOIIRRIHCRORHHOIOOCHHHCHCCRH = RHICRRCOIRIRRHHOICOHHOHOHHOOCO("Ichor");
   private final String OCICCHOHOIOHRCIRCROCRROIRHHCCC;
   private Path OOICOCRIOCOCHOCIROOHRHHICCOROC = null;
   private static final SimpleDateFormat RIIOCHCOIRIHRHRHOORRIIRORRCHIR = new SimpleDateFormat("HH:mm:ss");

   public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(String var1) {
      this.OCICCHOHOIOHRCIRCROCRROIRHHCCC = var1;
   }

   public static IRHHIIIRICCRCHHCHHIRHIIOOOIRRI HHROIIORHHIIOIOIRCRRROCRHCHICH(Class<?> var0) {
      return new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(var0.getSimpleName());
   }

   public static IRHHIIIRICCRCHHCHHIRHIIOOOIRRI RHICRRCOIRIRRHHOICOHHOHOHHOOCO(String var0) {
      return new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(var0);
   }

   public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI CICRCCRIICCIIOHIIOHOCRRIHCOCHI(@NotNull Path var1) {
      this.OOICOCRIOCOCHOCIROOHRHHICCOROC = var1;

      try {
         Files.createDirectories(var1.getParent());
      } catch (IOException var3) {
         var3.printStackTrace();
      }

      return this;
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, Throwable var2) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, "Catching %s: %s", var2.getClass().getName(), var2.getMessage(), var2);
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, String var2, Object... var3) {
      PrintStream var4 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
      if (var4 != null) {
         try {
            String var5 = String.format(var2, var3);
            var4.printf(
               "[%s] [%s/%s/%s] %s%n",
               RIIOCHCOIRIHRHRHOORRIIRORRCHIR.format(new Date()),
               this.OCICCHOHOIOHRCIRCROCRROIRHHCCC,
               Thread.currentThread().getName(),
               var1,
               var5
            );
            this.OCCOOCCIHHIHOIRRCCIHIORCOOOIHR(var5);
         } catch (Exception var7) {
            String var6 = var2 + "[" + Arrays.stream(var3).map(Object::toString).collect(Collectors.joining(",")) + "]";
            var4.printf(
               "[%s] [%s/%s/%s] %s%n",
               RIIOCHCOIRIHRHRHOORRIIRORRCHIR.format(new Date()),
               this.OCICCHOHOIOHRCIRCROCRROIRHHCCC,
               Thread.currentThread().getName(),
               var1,
               var6
            );
            this.OCCOOCCIHHIHOIRRCCIHIORCOOOIHR(var6);
            this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.WARN, var7);
            throw var7;
         }
      }
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, String var2, Throwable var3) {
      PrintStream var4 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
      if (var4 != null) {
         var4.printf(
            "[%s] [%s/%s/%s] %s%n",
            RIIOCHCOIRIHRHRHOORRIIRORRCHIR.format(new Date()),
            this.OCICCHOHOIOHRCIRCROCRROIRHHCCC,
            Thread.currentThread().getName(),
            var1,
            var2
         );
         var3.printStackTrace(var4);
         this.OCCOOCCIHHIHOIRRCCIHIORCOOOIHR(
            var2 + "\n" + var3.getMessage() + "\n" + String.join("\n", Arrays.stream(var3.getStackTrace()).map(StackTraceElement::toString).toList()) + "\n"
         );
      }
   }

   private void OCCOOCCIHHIHOIRRCCIHIORCOOOIHR(String var1) {
      if (this.OOICOCRIOCOCHOCIROOHRHHICCOROC != null) {
         try {
            Files.write(this.OOICOCRIOCOCHOCIROOHRHHICCOROC, (var1 + "\n").getBytes(), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
         } catch (IOException var3) {
            throw new RuntimeException(var3);
         }
      }
   }

   public void info(String var1, Object... var2) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.INFO, var1, var2);
   }

   public void warn(String var1, Object... var2) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.WARN, var1, var2);
   }

   public void warn(String var1, Throwable var2) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.WARN, var1, var2);
   }

   public void fatal(String var1, Object... var2) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.FATAL, var1, var2);
   }

   public <T extends Throwable> T throwing(T var1) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.WARN, "Throwing {}: {}", var1.getClass().getName(), var1.getMessage(), var1
      );
      return (T)var1;
   }

   private PrintStream RHCIRCIHHHIORORHORCHCOIHCRHRHR(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      return var1 != IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.TRACE
            && var1 != IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.DEBUG
         ? System.out
         : null;
   }

   @Generated
   public Path CRRHCHCIRICIHRCICOHCCCOHOROHCC() {
      return this.OOICOCRIOCOCHOCIROOHRHHICCOROC;
   }

   public static enum RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      FATAL,
      ERROR,
      WARN,
      INFO,
      DEBUG,
      TRACE;
   }
}
