package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.moonsworth.lunar.client.util.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import java.lang.ref.Cleaner;
import org.lwjgl.system.MemoryUtil.MemoryAllocator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 24
)
@Mixin({ByteBufferBuilder.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Unique
   private static final Cleaner lunar$LEAK_CLEANER = Cleaner.create();
   @Unique
   private com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI lunar$leakState;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      devOnly = true
   )
   @Inject(
      method = {"<init>"},
      at = {@At("RETURN")}
   )
   private void lunar$registerLeakDetector(CallbackInfo var1) {
      this.lunar$leakState = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         new Throwable("ByteBufferBuilder allocated here")
      );
      lunar$LEAK_CLEANER.register(this, this.lunar$leakState);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      devOnly = true
   )
   @Inject(
      method = {"close"},
      at = {@At("HEAD")}
   )
   private void lunar$markClosed(CallbackInfo var1) {
      if (this.lunar$leakState != null) {
         this.lunar$leakState.closed = true;
      }
   }

   @WrapOperation(
      method = {"<clinit>"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/system/MemoryUtil;getAllocator(Z)Lorg/lwjgl/system/MemoryUtil$MemoryAllocator;"
      )}
   )
   private static MemoryAllocator lunar$customAllocator(boolean var0, Operation<MemoryAllocator> var1) {
      MemoryAllocator var2 = (MemoryAllocator)var1.call(new Object[]{var0});
      return (MemoryAllocator)(com.moonsworth.lunar.client.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CHRCHROHHHIIRHRROCCHIRCRROHRRC
            && !OOIOHIROHHHOCIRHHIIIRROOOCHOCR.HHOOICCORRCCOORRHIRIOOCIHIIHCR().RIROCCOCHOROCICIHIIRHRCIHIIROC()
         ? var2
         : new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var2
         ));
   }

   private static final class OROIHROHIRIOOOCCICOOOICHRCOCHI implements Runnable {
      private final Throwable CCICORIHRIIOCIRCIIRHIHOOHOHHCH;
      private volatile boolean closed;

      OROIHROHIRIOOOCCICOOOICHRCOCHI(Throwable var1) {
         this.CCICORIHRIIOCIRCIIRHIHOOHOHHCH = var1;
      }

      @Override
      public void run() {
         if (!this.closed) {
            com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.warn(
               "ByteBufferBuilder was garbage-collected without close() being called — native memory leaked.", this.CCICORIHRIIOCIRCIIRHIHOOHOHHCH
            );
         }
      }
   }

   private static class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements MemoryAllocator {
      private final MemoryAllocator IRHCCRRCOCOIRCIRCIHOIRIROOIOHH;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(MemoryAllocator var1) {
         this.IRHCCRRCOCOIRCIRCIHOIRIROOIOHH = var1;
      }

      public long getMalloc() {
         return this.IRHCCRRCOCOIRCIRCIHOIRIROOIOHH.getMalloc();
      }

      public long getCalloc() {
         return this.IRHCCRRCOCOIRCIRCIHOIRIROOIOHH.getCalloc();
      }

      public long getRealloc() {
         return this.IRHCCRRCOCOIRCIRCIHOIRIROOIOHH.getRealloc();
      }

      public long getFree() {
         return this.IRHCCRRCOCOIRCIRCIHOIRIROOIOHH.getFree();
      }

      public long getAlignedAlloc() {
         return this.IRHCCRRCOCOIRCIRCIHOIRIROOIOHH.getAlignedAlloc();
      }

      public long getAlignedFree() {
         return this.IRHCCRRCOCOIRCIRCIHOIRIROOIOHH.getAlignedFree();
      }

      public long malloc(long var1) {
         long var3 = this.IRHCCRRCOCOIRCIRCIHOIRIROOIOHH.malloc(var1);
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR.HHOOICCORRCCOORRHIRIOOCIHIIHCR().RCOORCCHCORROOCRICIICHHOIOROOI(var3, var1);
         return var3;
      }

      public long calloc(long var1, long var3) {
         long var5 = this.IRHCCRRCOCOIRCIRCIHOIRIROOIOHH.calloc(var1, var3);
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR.HHOOICCORRCCOORRHIRIOOCIHIIHCR().RCOORCCHCORROOCRICIICHHOIOROOI(var5, var1 * var3);
         return var5;
      }

      public long realloc(long var1, long var3) {
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR.HHOOICCORRCCOORRHIRIOOCIHIIHCR().RIHOIOIHIIHHORRORRIICOCHRCIIII(var1);
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR.HHOOICCORRCCOORRHIRIOOCIHIIHCR().RCOORCCHCORROOCRICIICHHOIOROOI(var1, var3);
         return this.IRHCCRRCOCOIRCIRCIHOIRIROOIOHH.realloc(var1, var3);
      }

      public void free(long var1) {
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR.HHOOICCORRCCOORRHIRIOOCIHIIHCR().RIHOIOIHIIHHORRORRIICOCHRCIIII(var1);
         this.IRHCCRRCOCOIRCIRCIHOIRIROOIOHH.free(var1);
      }

      public long aligned_alloc(long var1, long var3) {
         long var5 = this.IRHCCRRCOCOIRCIRCIHOIRIROOIOHH.aligned_alloc(var1, var3);
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR.HHOOICCORRCCOORRHIRIOOCIHIIHCR().RCOORCCHCORROOCRICIICHHOIOROOI(var5, var3);
         return var5;
      }

      public void aligned_free(long var1) {
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR.HHOOICCORRCCOORRHIRIOOCIHIIHCR().RIHOIOIHIIHHORRORRIICOCHRCIIII(var1);
         this.IRHCCRRCOCOIRCIRCIHOIRIROOIOHH.aligned_free(var1);
      }
   }
}
