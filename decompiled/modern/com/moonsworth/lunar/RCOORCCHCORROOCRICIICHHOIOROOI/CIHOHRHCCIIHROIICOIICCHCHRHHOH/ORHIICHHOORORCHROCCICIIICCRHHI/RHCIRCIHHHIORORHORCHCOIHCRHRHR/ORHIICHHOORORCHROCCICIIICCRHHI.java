package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.blaze3d.audio.Channel;
import com.mojang.blaze3d.audio.Library.ChannelPool;
import com.mojang.blaze3d.audio.Library.Pool;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.net.URL;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.Executor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.AbstractSoundInstance;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance.Attenuation;
import net.minecraft.client.sounds.SoundEngine;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.client.sounds.WeighedSoundEvents;
import net.minecraft.client.sounds.ChannelAccess.ChannelHandle;
import net.minecraft.client.sounds.SoundEngine.PlayResult;
import net.minecraft.core.Registry_v1_16_1;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource_v1_19_pre;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Util;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({SoundManager.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI {
   @Final
   @Shadow
   public SoundEngine soundEngine;
   @Final
   @Shadow
   public Map<Identifier, WeighedSoundEvents> registry;
   @Final
   @Shadow
   public Map<Identifier, Resource_v1_19_pre> soundCache$v1_19_3;
   @Unique
   private boolean lunar$ignoreVolumeSettings;
   private ChannelHandle currentLunarSong = null;

   @Shadow
   public abstract void play$v1_16_1(SoundInstance var1);

   @Shadow
   public abstract PlayResult play$v1_21_6(SoundInstance var1);

   @Shadow
   public abstract void reload$v1_18_1();

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 29
   )
   @Inject(
      method = {"play$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$playSound$v1_16_1(SoundInstance var1, CallbackInfo var2) {
      CIORRIHHOHCOOOHRIIRORCORIIOIRH var3 = this.lunar$playSoundEvent(var1);
      if (var3 != null && var3.isCancelled()) {
         var2.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @Inject(
      method = {"play$v1_21_6"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$playSound$v1_21_6(SoundInstance var1, CallbackInfoReturnable<PlayResult> var2) {
      CIORRIHHOHCOOOHRIIRORCORIIOIRH var3 = this.lunar$playSoundEvent(var1);
      if (var3 != null && var3.isCancelled()) {
         var2.setReturnValue(PlayResult.NOT_STARTED);
      }
   }

   @Inject(
      method = {"playDelayed"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$playDelayedSound(SoundInstance var1, int var2, CallbackInfo var3) {
      CIORRIHHOHCOOOHRIIRORCORIIOIRH var4 = this.lunar$playSoundEvent(var1);
      if (var4 != null && var4.isCancelled()) {
         var3.cancel();
      }
   }

   @Unique
   @Nullable
   private CIORRIHHOHCOOOHRIIRORCORIIOIRH lunar$playSoundEvent(SoundInstance var1) {
      return var1 == null
         ? null
         : (CIORRIHHOHCOOOHRIIRORCORIIOIRH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIORRIHHOHCOOOHRIIRORCORIIOIRH.class, () -> {
               String var4 = "";
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
                  var1.getOrResolve$v26_3((SoundManager)this);
               } else {
                  var1.resolve$v1_16_1((SoundManager)this);
               }

               float var2;
               float var3;
               try {
                  var4 = var1.getSource().getName();
                  var2 = var1.getVolume();
                  var3 = var1.getPitch();
               } catch (NullPointerException var7) {
                  if (var1 instanceof AbstractSoundInstance var6) {
                     var2 = var6.volume;
                     var3 = var6.pitch;
                  } else {
                     var2 = 1.0F;
                     var3 = 1.0F;
                  }
               }

               RROHRHCCHOHRRRCIOHHIICIRHRICCC var5;
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
                  var5 = (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var1.getIdentifier$v1_21_11();
               } else {
                  var5 = (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var1.getLocation$v1_16_1();
               }

               return new CIORRIHHOHCOOOHRIIRORCORIIOIRH(var5, var4, true, var2, var3, (float)var1.getX(), (float)var1.getY(), (float)var1.getZ());
            });
   }

   public void bridge$playSound(RROHRHCCHOHRRRCIOHHIICIRHRICCC var1, boolean var2, float var3) {
      Identifier var4 = (Identifier)var1;
      if (var1.bridge$getDomain().equals("lunar")) {
         this.lunar$populateCache(var4);
         float var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? var3 * this.soundEngine.options.getSoundSourceVolume(SoundSource.MASTER) : var3;
         CompletableFuture var6 = this.soundEngine.channelAccess.createHandle(Pool.STREAMING);
         ChannelHandle var7 = (ChannelHandle)var6.join();
         this.soundEngine.soundBuffers.getStream(var4, false).thenAccept(var3x -> var7.execute(var3xx -> {
               var3xx.attachBufferStream(var3x);
               var3xx.disableAttenuation();
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 19) {
                  var3xx.setSelfPosition(this.soundEngine.listener.position$v1_16_1);
               } else {
                  var3xx.setSelfPosition(this.soundEngine.listener.transform$v1_20_3.position);
               }

               var3xx.setVolume(var5);
               var3xx.play();
            }));
      } else {
         this.lunar$ignoreVolumeSettings = var2;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
            this.lunar$play(
               SimpleSoundInstance.forUI(Objects.requireNonNull((SoundEvent)BuiltInRegistries.SOUND_EVENT.getValue$v1_21_2((Identifier)var1)), 1.0F, var3)
            );
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
            this.lunar$play(
               SimpleSoundInstance.forUI(Objects.requireNonNull((SoundEvent)BuiltInRegistries.SOUND_EVENT.get$v1_19_3((Identifier)var1)), 1.0F, var3)
            );
         } else {
            this.lunar$play(SimpleSoundInstance.forUI(Objects.requireNonNull((SoundEvent)Registry_v1_16_1.SOUND_EVENT.get((Identifier)var1)), 1.0F, var3));
         }

         this.lunar$ignoreVolumeSettings = false;
      }
   }

   public void bridge$play(
      RROHRHCCHOHRRRCIOHHIICIRHRICCC var1,
      CIHOHRHCCIIHROIICOIICCHCHRHHOH var2,
      float var3,
      float var4,
      boolean var5,
      int var6,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7,
      double var8,
      double var10,
      double var12
   ) {
      if (var1.bridge$getDomain().equals("lunar")) {
         this.lunar$populateCache((Identifier)var1);
         CompletableFuture var16 = this.soundEngine.channelAccess.createHandle(Pool.STREAMING);
         ChannelHandle var15 = (ChannelHandle)var16.join();
         this.soundEngine
            .soundBuffers
            .getStream((Identifier)var1, false)
            .thenAccept(
               var9 -> var15.execute(
                     var9x -> {
                        var9x.attachBufferStream(var9);
                        if (var7
                           == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.LINEAR
                           )
                         {
                           var9x.linearAttenuation(16.0F);
                        } else {
                           var9x.disableAttenuation();
                        }

                        if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 19) {
                           var9x.setSelfPosition(this.soundEngine.listener.position$v1_16_1);
                        } else {
                           var9x.setSelfPosition(this.soundEngine.listener.transform$v1_20_3.position);
                        }

                        if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
                           SoundSource var10x = SoundSource.values()[var2.ordinal()];
                           var9x.setVolume(((RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.soundEngine).bridge$calculateVolume$v1_19_pre(var3, var10x));
                        } else {
                           var9x.setVolume(var3);
                        }

                        var9x.setLooping(var5);
                        var9x.setPitch(var4);
                        if (var6 != 0) {
                           com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                              "Delay is unsupported with lunar sounds! - " + var1, new Object[0]
                           );
                        }

                        var9x.play();
                     }
                  )
            );
      } else {
         SimpleSoundInstance var14;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 11) {
            var14 = new SimpleSoundInstance(
               (Identifier)var1, SoundSource.values()[var2.ordinal()], var3, var4, var5, var6, Attenuation.values()[var7.ordinal()], var8, var10, var12, false
            );
         } else {
            var14 = new SimpleSoundInstance(
               (Identifier)var1,
               SoundSource.values()[var2.ordinal()],
               var3,
               var4,
               RandomSource.create$v1_19_pre(),
               var5,
               var6,
               Attenuation.values()[var7.ordinal()],
               var8,
               var10,
               var12,
               false
            );
         }

         this.lunar$play(var14);
      }
   }

   @Unique
   private void lunar$play(SoundInstance var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         this.play$v1_21_6(var1);
      } else {
         this.play$v1_16_1(var1);
      }
   }

   public void bridge$playLunarMusic(RROHRHCCHOHRRRCIOHHIICIRHRICCC var1) {
      Identifier var2 = (Identifier)var1;
      if (var1.bridge$getDomain().equals("lunar")) {
         this.lunar$populateCache(var2);
         CompletableFuture var3 = this.soundEngine.channelAccess.createHandle(Pool.STREAMING);
         this.currentLunarSong = (ChannelHandle)var3.join();
         this.soundEngine.soundBuffers.getStream(var2, false).thenAccept(var1x -> this.currentLunarSong.execute(var1xx -> {
               var1xx.attachBufferStream(var1x);
               var1xx.play();
            }));
      }
   }

   public void bridge$stopPlayingLunarMusic() {
      if (this.currentLunarSong != null) {
         this.currentLunarSong.execute(Channel::stop);
      }
   }

   public void bridge$setLunarMusicVolume(float var1) {
      if (this.currentLunarSong != null) {
         float var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33
            ? var1 * 0.1F * this.soundEngine.options.getSoundSourceVolume(SoundSource.MASTER)
            : var1 * 0.1F;
         this.currentLunarSong.execute(var1x -> var1x.setVolume(var2));
      }
   }

   public Set<RROHRHCCHOHRRRCIOHHIICIRHRICCC> bridge$getAllRegisteredSounds() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15 ? BuiltInRegistries.SOUND_EVENT.keySet() : Registry_v1_16_1.SOUND_EVENT.keySet();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getSoundEngine() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.soundEngine;
   }

   public void bridge$reload() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 10) {
         this.reload$v1_18_1();
      } else {
         this.soundEngine.reload();
      }
   }

   @Unique
   private void lunar$populateCache(Identifier var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15 && !this.soundCache$v1_19_3.containsKey(var1)) {
         this.soundCache$v1_19_3.put(var1, (Resource_v1_19_pre)Minecraft.getInstance().resourceManager$v1_18_2.getResource$v1_19_pre(var1).get());
      }
   }

   public Object bridge$playMp3FromURL(String var1, float var2, boolean var3, boolean var4) {
      Pool var5 = var4 ? Pool.STREAMING : Pool.STATIC;
      CompletableFuture var6 = this.soundEngine.channelAccess.createHandle(var5);
      ChannelHandle var7 = (ChannelHandle)var6.join();
      Object var8;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         var8 = Util.nonCriticalIoPool$v1_21_2().service;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 20) {
         var8 = Util.nonCriticalIoPool$v1_20_3();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 10) {
         var8 = Util.backgroundExecutor$v1_18_1();
      } else {
         var8 = Util.backgroundExecutor$v1_16_1();
      }

      float var9 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? var2 * this.soundEngine.options.getSoundSourceVolume(SoundSource.MASTER) : var2;
      var7.execute(var2x -> {
         var2x.linearAttenuation(16.0F);
         var2x.setRelative(!var3);
         var2x.setSelfPosition(Vec3.ZERO);
         var2x.setVolume(var9);
      });
      CompletableFuture.<com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR>supplyAsync(
            () -> {
               try {
                  return new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     new URL(var1), true
                  );
               } catch (Exception var2x) {
                  var2x.printStackTrace();
                  throw new CompletionException(var2x);
               }
            },
            (Executor)var8
         )
         .thenAccept(var1x -> var7.execute(var1xx -> {
               var1xx.attachBufferStream(var1x);
               var1xx.play();
            }));
      return var7;
   }

   public boolean bridge$isSoundPlaying(Object var1) {
      Channel var2 = ((ChannelHandle)var1).channel;
      return var2 != null && !var2.stopped();
   }

   public void bridge$destroySound(Object var1) {
      ((ChannelHandle)var1).execute(Channel::destroy);
   }

   public void bridge$setVolume(Object var1, float var2) {
      float var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? var2 * this.soundEngine.options.getSoundSourceVolume(SoundSource.MASTER) : var2;
      ((ChannelHandle)var1).execute(var1x -> var1x.setVolume(var3));
   }

   public void bridge$setSoundLocation(Object var1, double var2, double var4, double var6) {
      ((ChannelHandle)var1).execute(var6x -> var6x.setSelfPosition(new Vec3(var2, var4, var6)));
   }

   public boolean bridge$shouldIgnoreVolumeSettings() {
      return this.lunar$ignoreVolumeSettings;
   }

   public int bridge$getPlayingSoundCount() {
      ChannelPool var1 = this.soundEngine.library.staticChannels;
      return var1.getUsedCount();
   }

   public String bridge$getDebugString() {
      ChannelPool var1 = this.soundEngine.library.staticChannels;
      return var1.getUsedCount() + "/" + var1.getMaxCount();
   }
}
