package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.BufferedOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
public abstract class RCOORCCHCORROOCRICIICHHOIOROOI {
   protected RCOORCCHCORROOCRICIICHHOIOROOI() {
   }

   public CRROROCORRCIRRHIIORHICIRIHICIH RCOORCCHCORROOCRICIICHHOIOROOI(Charset var1) {
      return new RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
   }

   public abstract OutputStream openStream();

   public OutputStream openBufferedStream() {
      OutputStream var1 = this.openStream();
      return var1 instanceof BufferedOutputStream ? (BufferedOutputStream)var1 : new BufferedOutputStream(var1);
   }

   public void write(byte[] var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      IROORICIORORHHCIRCHOCRHIOOCHHR var2 = IROORICIORORHHCIRCHOCRHIOOCHHR.IHCCOHOCRCCOOOCCRCCRCCOICCROOR();

      try {
         OutputStream var3 = var2.register(this.openStream());
         var3.write(var1);
         var3.flush();
      } catch (Throwable var7) {
         throw var2.rethrow(var7);
      } finally {
         var2.close();
      }
   }

   @CanIgnoreReturnValue
   public long writeFrom(InputStream var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      IROORICIORORHHCIRCHOCRHIOOCHHR var2 = IROORICIORORHHCIRCHOCRHIOOCHHR.IHCCOHOCRCCOOOCCRCCRCCOICCROOR();

      long var6;
      try {
         OutputStream var3 = var2.register(this.openStream());
         long var4 = CRRCORCHIOCRROCCCHRORCOORCCRCI.copy(var1, var3);
         var3.flush();
         var6 = var4;
      } catch (Throwable var11) {
         throw var2.rethrow(var11);
      } finally {
         var2.close();
      }

      return var6;
   }

   private final class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends CRROROCORRCIRRHIIORHICIRIHICIH {
      private final Charset RCICRICIRCRRICCHRHRHCIHHHOROII;

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR(Charset var2) {
         this.RCICRICIRCRRICCHRHRHCIHHHOROII = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var2
         );
      }

      @Override
      public Writer openStream() {
         return new OutputStreamWriter(RCOORCCHCORROOCRICIICHHOIOROOI.this.openStream(), this.RCICRICIRCRRICCHRHRHCIHHHOROII);
      }

      @Override
      public String toString() {
         return RCOORCCHCORROOCRICIICHHOIOROOI.this.toString() + ".asCharSink(" + this.RCICRICIRCRRICCHRHRHCIHHHOROII + ")";
      }
   }
}
