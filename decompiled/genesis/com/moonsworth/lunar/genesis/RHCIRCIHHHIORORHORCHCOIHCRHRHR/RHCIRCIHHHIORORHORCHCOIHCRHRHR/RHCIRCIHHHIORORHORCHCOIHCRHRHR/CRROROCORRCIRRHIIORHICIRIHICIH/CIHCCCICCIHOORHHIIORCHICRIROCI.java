package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.google.errorprone.annotations.concurrent.GuardedBy;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
public final class CIHCCCICCIHOORHHIIORCHICRIROCI extends OutputStream {
   private final int CRIIORHOHIOIOCOHOROIIROCCHHIOH;
   private final boolean CRRIHHIHRRRIHCRRIRIIHRRIIORRIH;
   private final RHHIHCHCOHORHOCHRHCIIHRCIRIOOR HHIHIHIOOOIRCIHIHCIIRHORIRRCOC;
   @Nullable
   private final File ICRHIHHIHOCCRHIIOIICRRIHCHOICH;
   @GuardedBy("this")
   private OutputStream out;
   @GuardedBy("this")
   private CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR OIRCRIROICCHCRHOIICCIHIIOOHCCI;
   @GuardedBy("this")
   @Nullable
   private File file;

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   synchronized File getFile() {
      return this.file;
   }

   public CIHCCCICCIHOORHHIIORCHICRIROCI(int var1) {
      this(var1, false);
   }

   public CIHCCCICCIHOORHHIIORCHICRIROCI(int var1, boolean var2) {
      this(var1, var2, null);
   }

   private CIHCCCICCIHOORHHIIORCHICRIROCI(int var1, boolean var2, @Nullable File var3) {
      this.CRIIORHOHIOIOCOHOROIIROCCHHIOH = var1;
      this.CRRIHHIHRRRIHCRRIRIIHRRIIORRIH = var2;
      this.ICRHIHHIHOCCRHIIOIICRRIHCHOICH = var3;
      this.OIRCRIROICCHCRHOIICCIHIIOOHCCI = new CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
      this.out = this.OIRCRIROICCHCRHOIICCIHIIOOHCCI;
      if (var2) {
         this.HHIHIHIOOOIRCIHIHCIIRHORIRRCOC = new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR() {
            @Override
            public InputStream openStream() {
               return CIHCCCICCIHOORHHIIORCHICRIROCI.this.openInputStream();
            }

            @Override
            protected void finalize() {
               try {
                  CIHCCCICCIHOORHHIIORCHICRIROCI.this.reset();
               } catch (Throwable var2) {
                  var2.printStackTrace(System.err);
               }
            }
         };
      } else {
         this.HHIHIHIOOOIRCIHIHCIIRHORIRRCOC = new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR() {
            @Override
            public InputStream openStream() {
               return CIHCCCICCIHOORHHIIORCHICRIROCI.this.openInputStream();
            }
         };
      }
   }

   public RHHIHCHCOHORHOCHRHCIIHRCIRIOOR RCCIRHHCCRCHHCRCRCIRIOCHOICOCR() {
      return this.HHIHIHIOOOIRCIHIHCIIRHORIRRCOC;
   }

   private synchronized InputStream openInputStream() {
      return (InputStream)(this.file != null
         ? new FileInputStream(this.file)
         : new ByteArrayInputStream(this.OIRCRIROICCHCRHOIICCIHIIOOHCCI.getBuffer(), 0, this.OIRCRIROICCHCRHOIICCIHIIOOHCCI.getCount()));
   }

   public synchronized void reset() {
      try {
         this.close();
      } finally {
         if (this.OIRCRIROICCHCRHOIICCIHIIOOHCCI == null) {
            this.OIRCRIROICCHCRHOIICCIHIIOOHCCI = new CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
         } else {
            this.OIRCRIROICCHCRHOIICCIHIIOOHCCI.reset();
         }

         this.out = this.OIRCRIROICCHCRHOIICCIHIIOOHCCI;
         if (this.file != null) {
            File var3 = this.file;
            this.file = null;
            if (!var3.delete()) {
               throw new IOException("Could not delete: " + var3);
            }
         }
      }
   }

   @Override
   public synchronized void write(int var1) {
      this.update(1);
      this.out.write(var1);
   }

   @Override
   public synchronized void write(byte[] var1) {
      this.write(var1, 0, var1.length);
   }

   @Override
   public synchronized void write(byte[] var1, int var2, int var3) {
      this.update(var3);
      this.out.write(var1, var2, var3);
   }

   @Override
   public synchronized void close() {
      this.out.close();
   }

   @Override
   public synchronized void flush() {
      this.out.flush();
   }

   @GuardedBy("this")
   private void update(int var1) {
      if (this.file == null && this.OIRCRIROICCHCRHOIICCIHIIOOHCCI.getCount() + var1 > this.CRIIORHOHIOIOCOHOROIIROCCHHIOH) {
         File var2 = File.createTempFile("FileBackedOutputStream", null, this.ICRHIHHIHOCCRHIIOIICRRIHCHOICH);
         if (this.CRRIHHIHRRRIHCRRIRIIHRRIIORRIH) {
            var2.deleteOnExit();
         }

         FileOutputStream var3 = new FileOutputStream(var2);
         var3.write(this.OIRCRIROICCHCRHOIICCIHIIOOHCCI.getBuffer(), 0, this.OIRCRIROICCHCRHOIICCIHIIOOHCCI.getCount());
         var3.flush();
         this.out = var3;
         this.file = var2;
         this.OIRCRIROICCHCRHOIICCIHIIOOHCCI = null;
      }
   }

   private static class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends ByteArrayOutputStream {
      private RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      }

      byte[] getBuffer() {
         return this.buf;
      }

      int getCount() {
         return this.count;
      }
   }
}
