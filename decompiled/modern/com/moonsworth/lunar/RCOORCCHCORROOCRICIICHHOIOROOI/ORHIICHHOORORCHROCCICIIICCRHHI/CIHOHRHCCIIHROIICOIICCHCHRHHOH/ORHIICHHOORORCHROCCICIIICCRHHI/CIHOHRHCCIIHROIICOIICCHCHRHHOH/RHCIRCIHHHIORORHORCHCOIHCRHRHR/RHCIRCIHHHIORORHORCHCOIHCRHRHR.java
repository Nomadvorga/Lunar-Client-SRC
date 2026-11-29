package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.Collections;
import java.util.Enumeration;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.apache.commons.compress.archivers.zip.ZipArchiveEntry;
import org.apache.commons.compress.utils.SeekableInMemoryByteChannel;

public final class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends ZipFile {
   private final File HCCORHOHRCCCHRHHHRHOHRHCIHCOOO;
   private final byte[] RORCCOCRCCIRRHRRHOROROOIRCRHHO;
   private final org.apache.commons.compress.archivers.zip.ZipFile IOIRIRIIIOHIHHOROIORCCCIOHCHHR;
   private volatile boolean closed;

   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(File var1) {
      super(var1);
      this.HCCORHOHRCCCHRHHHRHOHRHCIHCOOO = var1;

      try {
         byte[] var2 = Files.readAllBytes(var1.toPath());
         org.apache.commons.compress.archivers.zip.ZipFile var7 = org.apache.commons.compress.archivers.zip.ZipFile.builder()
            .setSeekableByteChannel(new SeekableInMemoryByteChannel(var2))
            .get();
         int var4 = 0;
         Enumeration var5 = var7.getEntries();

         while (var5.hasMoreElements()) {
            var4++;
            var5.nextElement();
         }

         if (var4 != super.size()) {
            var7.close();
            throw new IOException("Central directory mismatch in " + var1 + ": " + var4 + " entries != " + super.size());
         } else {
            this.RORCCOCRCCIRRHRRHOROROOIRCRHHO = var2;
            this.IOIRIRIIIOHIHHOROIORCCCIOHCHHR = var7;
         }
      } catch (Throwable var6) {
         super.close();
         if (var6 instanceof IOException var3) {
            throw var3;
         } else {
            throw new IOException("Failed to parse " + var1, var6);
         }
      }
   }

   @Override
   public ZipEntry getEntry(String var1) {
      return this.ICCOCIIHRORIHCIIORIOCIIORIOHIC(var1);
   }

   private ZipArchiveEntry ICCOCIIHRORIHCIIORIOCIIORIOHIC(String var1) {
      ZipArchiveEntry var2 = this.IOIRIRIIIOHIHHOROIORCCCIOHCHHR.getEntry(var1);
      if (var2 == null && !var1.endsWith("/")) {
         var2 = this.IOIRIRIIIOHIHHOROIORCCCIOHCHHR.getEntry(var1 + "/");
      }

      return var2;
   }

   @Override
   public Enumeration<? extends ZipEntry> entries() {
      return this.IOIRIRIIIOHIHHOROIORCCCIOHCHHR.getEntries();
   }

   @Override
   public Stream<? extends ZipEntry> stream() {
      return Collections.list(this.IOIRIRIIIOHIHHOROIORCCCIOHCHHR.getEntries()).stream();
   }

   @Override
   public InputStream getInputStream(ZipEntry var1) {
      if (this.closed) {
         throw new IllegalStateException("Zip file already closed: " + this.HCCORHOHRCCCHRHHHRHOHRHCIHCOOO);
      } else {
         ZipArchiveEntry var2 = var1 instanceof ZipArchiveEntry var3 ? var3 : this.ICCOCIIHRORIHCIIORIOCIIORIOHIC(var1.getName());
         if (var2 == null) {
            throw new FileNotFoundException(var1.getName() + " in " + this.HCCORHOHRCCCHRHHHRHOHRHCIHCOOO);
         } else {
            long var8 = var2.getDataOffset();
            long var5 = var2.getCompressedSize();
            if (var8 >= 0L && var5 >= 0L && var8 + var5 <= (long)this.RORCCOCRCCIRRHRRHOROROOIRCRHHO.length) {
               switch (var2.getMethod()) {
                  case 0:
                     return new ByteArrayInputStream(this.RORCCOCRCCIRRHRRHOROROOIRCRHHO, (int)var8, (int)var5);
                  case 8:
                     InputStream var7 = OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        this.RORCCOCRCCIRRHRRHOROROOIRCRHHO, var8, var5, var2.getSize()
                     );
                     if (var7 != null) {
                        return var7;
                     }

                     return OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH(
                        new ByteArrayInputStream(this.RORCCOCRCCIRRHRRHOROROOIRCRHHO, (int)var8, (int)var5), 8192
                     );
               }
            }

            return this.IOIRIRIIIOHIHHOROIORCCCIOHCHHR.getInputStream(var2);
         }
      }
   }

   @Override
   public void close() {
      this.closed = true;

      try {
         this.IOIRIRIIIOHIHHOROIORCCCIOHCHHR.close();
      } finally {
         super.close();
      }
   }
}
