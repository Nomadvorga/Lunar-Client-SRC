package com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.Date;

public record CIHOHRHCCIIHROIICOIICCHCHRHHOH() {
   private final String OCHCRIIOIRCCRORRORRHHCIRHIRROC;
   private static final SimpleDateFormat HOHOCRRICCHRRRICRHHIOOCCRCHRCC = new SimpleDateFormat("HH:mm:ss");

   public CIHOHRHCCIIHROIICOIICCHCHRHHOH(String var1) {
      this.OCHCRIIOIRCCRORRORRHHCIRHIRROC = var1;
   }

   public static CIHOHRHCCIIHROIICOIICCHCHRHHOH CIICICIIOHROIIOHROIHHHIORHICOI(String var0) {
      return new CIHOHRHCCIIHROIICOIICCHCHRHHOH(var0);
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, Throwable var2) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.WARN, "Catching {}: {}", var2.getClass().getName(), var2.getMessage(), var2
      );
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, String var2, Object... var3) {
      PrintStream var4 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
      if (var4 != null) {
         String var5 = String.format(var2, var3);
         var4.printf("[%s] [%s/%s] %s%n", HOHOCRRICCHRRRICRHHIOOCCRCHRCC.format(new Date()), this.OCHCRIIOIRCCRORRORRHHCIRHIRROC, var1, var5);
      }
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, String var2, Throwable var3) {
      PrintStream var4 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
      if (var4 != null) {
         var4.printf("[%s] [%s/%s] %s%n", HOHOCRRICCHRRRICRHHIOOCCRCHRCC.format(new Date()), this.OCHCRIIOIRCCRORRORRHHCIRHIRROC, var1, var2);
         var3.printStackTrace(var4);
      }
   }

   public void info(String var1, Object... var2) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.INFO, var1, var2);
   }

   public <T extends Throwable> T throwing(T var1) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.WARN, "Throwing {}: {}", var1.getClass().getName(), var1.getMessage(), var1
      );
      return (T)var1;
   }

   private PrintStream RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      return var1 != CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.TRACE
            && var1 != CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.DEBUG
         ? System.out
         : null;
   }

   public String id() {
      return this.OCHCRIIOIRCCRORRORRHHCIRHIRROC;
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
