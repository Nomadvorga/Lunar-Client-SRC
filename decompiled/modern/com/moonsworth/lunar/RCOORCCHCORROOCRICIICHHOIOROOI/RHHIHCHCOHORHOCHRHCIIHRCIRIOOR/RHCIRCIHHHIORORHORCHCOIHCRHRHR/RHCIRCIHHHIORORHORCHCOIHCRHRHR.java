package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.moonsworth.lunar.client.CRHHIICHIHHRROHRRHCORCOHRCHCIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OCHHHRRCORHOOIICIROCOCIORICCOH;
import com.moonsworth.lunar.client.util.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.AudioFormat.Encoding;
import lombok.Generated;
import net.minecraft.client.sounds.AudioStream;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.BufferUtils;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements Closeable, AudioStream {
   private static final int OCCIHCIHIRRHHHCRIHOOCOCHRCIIHC = 16384;
   private static final LoadingCache<URL, CRRCORCHIOCRROCCCHRORCOORCCRCI> OCRRHCICORIIRIIIICCROOOIOORHCI = CacheBuilder.newBuilder()
      .expireAfterAccess(60L, TimeUnit.SECONDS)
      .removalListener(var0 -> {
         try {
            CRRCORCHIOCRROCCCHRORCOORCCRCI var1 = (CRRCORCHIOCRROCCCHRORCOORCCRCI)var0.getValue();
            if (var1 != null) {
               var1.close();
            }
         } catch (IOException var2) {
         }
      })
      .build(new CacheLoader<URL, CRRCORCHIOCRROCCCHRORCOORCCRCI>() {
         @NotNull
         public CRRCORCHIOCRROCCCHRORCOORCCRCI RCOORCCHCORROOCRICIICHHOIOROOI(@NotNull URL var1) {
            return new CRRCORCHIOCRROCCCHRORCOORCCRCI(new BufferedInputStream(var1.openStream(), 16384));
         }
      });
   private final AudioInputStream HOROORRCHCHCIHICHHCRHCCOIRHHRC;
   private final AudioFormat COIOHOHHOOIRCRCIOHHHROHICOHCHC;
   private boolean endOfStream;

   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(URL var1, boolean var2) {
      CRRCORCHIOCRROCCCHRORCOORCCRCI var3 = (CRRCORCHIOCRROCCCHRORCOORCCRCI)OCRRHCICORIIRIIIICCROOOIOORHCI.get(var1);
      if (var3.getPosition() == 0) {
         var3.mark(16384);
         var3.readNBytes(16384);
      }

      var3.reset();
      AudioInputStream var4 = AudioSystem.getAudioInputStream(var3);
      AudioFormat var5 = var4.getFormat();
      int var6 = CCCRIROROCORHRRIIOCIOHRCROIOHH.clamp(var5.getChannels(), 1, 2);
      int var7 = var5.getSampleSizeInBits();
      AudioFormat var8 = new AudioFormat(Encoding.PCM_SIGNED, var5.getSampleRate(), var7 != -1 ? var7 : 16, var6, var6 * 2, var5.getSampleRate(), false);
      var4 = AudioSystem.getAudioInputStream(var8, var4);
      if (var6 == 2 && var2) {
         byte var10 = 1;
         var8 = new AudioFormat(
            var8.getEncoding(), var8.getSampleRate(), var8.getSampleSizeInBits(), var10, var10 * 2, var8.getSampleRate(), var8.isBigEndian()
         );
         var4 = AudioSystem.getAudioInputStream(var8, var4);
      }

      this.HOROORRCHCHCIHICHHCRHCCOIRHHRC = var4;
      this.COIOHOHHOOIRCRCIOHHHROHICOHCHC = var8;
      this.endOfStream = false;
   }

   public ByteBuffer read(int var1) {
      ByteBuffer var2 = BufferUtils.createByteBuffer(var1);

      try {
         byte[] var3 = new byte[var1];
         int var4 = 0;

         while (var4 < var1 && !this.endOfStream) {
            int var5 = this.HOROORRCHCHCIHICHHCRHCCOIRHHRC.read(var3, var4, var1 - var4);
            if (var5 == -1) {
               this.endOfStream = true;
               break;
            }

            var4 += var5;
         }

         var2.put(var3, 0, var4);
         var2.flip();
         return var2;
      } catch (Exception var6) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROCIRCRRRHCIOIOOORHHRRIOHRICCI()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               OCHHHRRCORHOOIICIROCOCIORICCOH.ERROR,
               com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(
                  "failedToPlaySound", new Object[0]
               )
            );
         throw var6;
      }
   }

   public AudioFormat getFormat() {
      return this.COIOHOHHOOIRCRCIOHHHROHICOHCHC;
   }

   @Override
   public void close() {
   }

   @Generated
   public AudioFormat getAudioFormat() {
      return this.COIOHOHHOOIRCRCIOHHHROHICOHCHC;
   }
}
