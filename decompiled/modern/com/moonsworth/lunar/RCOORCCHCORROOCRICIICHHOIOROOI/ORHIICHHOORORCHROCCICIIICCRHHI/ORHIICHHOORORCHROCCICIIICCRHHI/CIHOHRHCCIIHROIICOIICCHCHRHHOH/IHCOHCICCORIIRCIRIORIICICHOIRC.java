package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.platform.Window;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORIRROORIIOOHHOHRIHCCRRHIORIOI;
import com.moonsworth.lunar.client.util.CICIRIHIHICHRCICCCHORCIHCORROO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({MouseHandler.class})
public abstract class IHCOHCICCORIIRCIRIORIICICHOIRC {
   @Final
   @Shadow
   public Minecraft minecraft;
   @Shadow
   public int activeButton$v1_16_1;
   @Shadow
   public double accumulatedScroll$v1_16_1;
   @Shadow
   public double accumulatedScrollY$v1_20_2;
   @Shadow
   public double xpos;
   @Shadow
   public double ypos;
   @Shadow
   public double accumulatedDX;
   @Shadow
   public double accumulatedDY;
   @Shadow
   public MouseButtonInfo activeButton$v1_21_9;
   @Shadow
   public boolean mouseGrabbed;
   @Unique
   public int lunar$inventoryGuiScale = -1;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"onButton$v1_21_9"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onPress$v1_21_9(long var1, MouseButtonInfo var3, int var4, CallbackInfo var5) {
      int var6 = var3.button();
      int var7 = var3.modifiers();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         var6 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHICOHORCOHOOOHRIIHIOIHHHCOHRO(
            var6
         );
         var7 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OIIRCIOIHIIHCOHHRRRHHRRRRIROCC(
            var7
         );
      }

      this.lunar$onPress(var1, var6, var4, var7, var5);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"onPress$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onPress$v1_16_1(long var1, int var3, int var4, int var5, CallbackInfo var6) {
      this.lunar$onPress(var1, var3, var4, var5, var6);
   }

   @Unique
   private void lunar$onPress(long var1, int var3, int var4, int var5, CallbackInfo var6) {
      long var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33
         ? this.minecraft.getWindow().handle$v1_21_9()
         : this.minecraft.getWindow().getWindow$v1_16_1();
      if (var1 == var7) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI var9 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI(
                     var3,
                     var5,
                     var4 == 1
                        ? com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.DOWN
                        : com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.UP
                  )
            );
         if (var9 != null && var9.isCancelled()) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
               this.minecraft.getFramerateLimitTracker$v1_21_2().onInputReceived();
            }

            var6.cancel();
         } else {
            if (com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
               != null) {
               com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
                  .RORHIICOCCORRHOOCIHRHRCOCRHHOR(var3, var4, var5);
               if (com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOIIOCIIIOCOIIOOICRCOIIICOCCOC()
                     != null
                  && com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOIIOCIIIOCOIIOOICRCOIIICOCCOC()
                     .OORIOCHCCCRRHCROCCHHCORRROOCIC()) {
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
                     this.minecraft.getFramerateLimitTracker$v1_21_2().onInputReceived();
                  }

                  var6.cancel();
               }
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 18
   )
   @Inject(
      method = {"onScroll"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/MouseHandler;accumulatedScroll$v1_16_1:D",
         opcode = 181,
         shift = Shift.BEFORE,
         ordinal = 2
      )},
      cancellable = true
   )
   @Dynamic
   private void lunar$postEventScrollSwapItem$v1_16_1(long var1, double var3, double var5, CallbackInfo var7) {
      this.lunar$postEventScrollSwapItem(0.0, var7);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19,
      max = 25
   )
   @Inject(
      method = {"onScroll"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/MouseHandler;accumulatedScrollY$v1_20_2:D",
         opcode = 181,
         shift = Shift.BEFORE,
         ordinal = 2
      )},
      cancellable = true
   )
   @Dynamic
   private void lunar$postEventScrollSwapItem$v1_20_2(long var1, double var3, double var5, CallbackInfo var7) {
      this.lunar$postEventScrollSwapItem(var3, var7);
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   private void lunar$postEventScrollSwapItem(double var1, CallbackInfo var3) {
      double var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19 ? this.accumulatedScrollY$v1_20_2 : this.accumulatedScroll$v1_16_1;
      if (CICIRIHIHICHRCICCCHORCIHCORROO.isMacos() && var4 == 0.0 && var1 != 0.0) {
         var4 = var1;
      }

      double var6 = var4;
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI var8 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI(
                  var6
               )
         );
      if (var8 != null && var8.isCancelled()
         || (Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
               .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
               .IORHRIIRCIIOIHCHHOOHOOIRRICROI()
               .get()
            && Minecraft.instance.screen$v1_16_1 == null) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
            this.accumulatedScrollY$v1_20_2 = 0.0;
         } else {
            this.accumulatedScroll$v1_16_1 = 0.0;
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
            this.minecraft.getFramerateLimitTracker$v1_21_2().onInputReceived();
         }

         var3.cancel();
      }
   }

   @Inject(
      method = {"onScroll"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onScroll(long var1, double var3, double var5, CallbackInfo var7) {
      long var8 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33
         ? this.minecraft.getWindow().handle$v1_21_9()
         : this.minecraft.getWindow().getWindow$v1_16_1();
      if (var1 == var8) {
         if (com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
            != null) {
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.class,
                  () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                        var5
                     )
               );
            com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
               .OCHHHRRCORHOOIICIROCOCIORICCOH(var3, var5);
            if (com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOIIOCIIIOCOIIOOICRCOIIICOCCOC()
                  != null
               && com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOIIOCIIIOCOIIOOICRCOIIICOCCOC()
                  .OORIOCHCCCRRHCROCCHHCORRROOCIC()) {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
                  this.minecraft.getFramerateLimitTracker$v1_21_2().onInputReceived();
               }

               var7.cancel();
            }
         }
      }
   }

   @WrapOperation(
      method = {"turnPlayer$v1_16_1", "turnPlayer$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/OptionInstance;get()Ljava/lang/Object;",
         ordinal = 0
      )},
      require = 0
   )
   @Dynamic
   private Object lunar$handleZoomSensitivity$method(OptionInstance<Double> var1, Operation<Object> var2) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIRIRCIOOHOHICRRRICRHOORIRICRR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .ORRCICRHOIHICRHOOCRIIRRHIHHCRO();
      return var3.isEnabled() && var3.isActive()
         ? (Double)var2.call(new Object[]{var1}) * (double)var3.CHHORHOCOIHOHOOORCCOOOCIHCCRRH()
         : var2.call(new Object[]{var1});
   }

   @ModifyExpressionValue(
      method = {"turnPlayer$v1_16_1", "turnPlayer$v1_20_5"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Options;sensitivity:D",
         ordinal = 0
      )},
      require = 0
   )
   @Dynamic
   private double lunar$handleZoomSensitivity$field(double var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIRIRCIOOHOHICRRRICRHOORIRICRR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .ORRCICRHOIHICRHOOCRIIRRHIHHCRO();
      return var3.isEnabled() && var3.isActive() ? var1 * (double)var3.CHHORHOCOIHOHOOORCCOOOCIHCCRRH() : var1;
   }

   @WrapOperation(
      method = {"turnPlayer$v1_16_1", "turnPlayer$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;turn(DD)V"
      )}
   )
   private void lunar$setAngles(LocalPlayer var1, double var2, double var4, Operation<Void> var6) {
      ORIRROORIIOOHHOHRIHCCRRHIORIOI var7 = (ORIRROORIIOOHHOHRIHCCRRHIORIOI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(ORIRROORIIOOHHOHRIHCCRRHIORIOI.class, () -> new ORIRROORIIOOHHOHRIHCCRRHIORIOI((float)var2, (float)var4));
      if (var7 != null) {
         if (!var7.isCancelled()) {
            var6.call(new Object[]{var1, (double)var7.RCCHRCIRCROCCHICHIIRCHOICHIROC(), (double)var7.CIORIIICRCHICRCOHCIICOROHHOIOR()});
         }
      } else {
         var6.call(new Object[]{var1, var2, var4});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 8
   )
   @Inject(
      method = {"lambda$onPress$0$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;mouseClicked(DDI)Z"
      )},
      cancellable = true
   )
   private void lunar$mouseClickedEvent$v1_16_1(boolean[] var1, double var2, double var4, int var6, CallbackInfo var7) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH var8 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH(
                  (CRORHCOICCROICICCIOHROHOCIROOR)this.minecraft.screen$v1_16_1,
                  new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(var2, var4),
                  var6,
                  com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CLICK
               )
         );
      if (var8 != null && var8.isCancelled()) {
         var7.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 23
   )
   @Inject(
      method = {"onDrop$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onDrop$v1_16_1(long var1, List<Path> var3, CallbackInfo var4) {
      this.lunar$onDrop(var1, var3, var4);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 39
   )
   @Inject(
      method = {"onDrop$v1_21_0"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onDrop$v1_21_0(long var1, List<Path> var3, int var4, CallbackInfo var5) {
      this.lunar$onDrop(var1, var3, var5);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"onDrop$v26_3"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onDrop$v26_3(long var1, List<String> var3, CallbackInfo var4) {
      ArrayList var5 = new ArrayList(var3.size());

      for (String var7 : var3) {
         try {
            var5.add(Paths.get(var7));
         } catch (InvalidPathException var9) {
         }
      }

      this.lunar$onDrop(var1, var5, var4);
   }

   @Unique
   private void lunar$onDrop(long var1, List<Path> var3, CallbackInfo var4) {
      long var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33
         ? this.minecraft.getWindow().handle$v1_21_9()
         : this.minecraft.getWindow().getWindow$v1_16_1();
      if (var1 == var5
         && com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
            != null) {
         com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
            .ORIHRCRHRRIOHOCICRICOCCRIROCCI(var3);
         if (com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOIIOCIIIOCOIIOOICRCOIIICOCCOC()
               != null
            && com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOIIOCIIIOCOIIOOICRCOIIICOCCOC()
               .OORIOCHCCCRRHCROCCHHCORRROOCIC()) {
            var4.cancel();
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 25
   )
   @Inject(
      method = {"lambda$onPress$0$v1_17_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;mouseClicked(DDI)Z"
      )},
      cancellable = true
   )
   private static void lunar$mouseClickedEvent$v1_17_0(boolean[] var0, Screen var1, double var2, double var4, int var6, CallbackInfo var7) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH var8 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH(
                  (CRORHCOICCROICICCIOHROHOCIROOR)var1,
                  new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(var2, var4),
                  var6,
                  com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CLICK
               )
         );
      if (var8 != null && var8.isCancelled()) {
         var7.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 32
   )
   @Inject(
      method = {"onPress$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;mouseClicked(DDI)Z"
      )},
      cancellable = true
   )
   private void lunar$mouseClickedEvent$v1_21_2(long var1, int var3, int var4, int var5, CallbackInfo var6) {
      Window var7 = this.minecraft.getWindow();
      double var8 = this.xpos * (double)var7.getGuiScaledWidth() / (double)var7.getScreenWidth();
      double var10 = this.ypos * (double)var7.getGuiScaledHeight() / (double)var7.getScreenHeight();
      Screen var12 = this.minecraft.screen$v1_16_1;
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH var13 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH(
                  (CRORHCOICCROICICCIOHROHOCIROOR)var12,
                  new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(var8, var10),
                  var3,
                  com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CLICK
               )
         );
      if (var13 != null && var13.isCancelled()) {
         var6.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"onButton$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;mouseClicked(Lnet/minecraft/client/input/MouseButtonEvent;Z)Z"
      )},
      cancellable = true
   )
   private void lunar$mouseClickedEvent$v1_21_9(long var1, MouseButtonInfo var3, int var4, CallbackInfo var5) {
      Window var6 = this.minecraft.getWindow();
      double var7 = this.xpos * (double)var6.getGuiScaledWidth() / (double)var6.getScreenWidth();
      double var9 = this.ypos * (double)var6.getGuiScaledHeight() / (double)var6.getScreenHeight();
      Screen var11 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? this.minecraft.gui.screen$v26_2 : this.minecraft.screen$v1_16_1;
      int var12 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40
         ? com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHICOHORCOHOOOHRIIHIOIHHHCOHRO(
            var3.button()
         )
         : var3.button();
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH var13 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH(
                  (CRORHCOICCROICICCIOHROHOCIROOR)var11,
                  new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(var7, var9),
                  var12,
                  com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CLICK
               )
         );
      if (var13 != null && var13.isCancelled()) {
         var5.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"onButton$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;mouseReleased(Lnet/minecraft/client/input/MouseButtonEvent;)Z"
      )},
      cancellable = true
   )
   private void lunar$mouseReleasedEvent$v1_21_9(long var1, MouseButtonInfo var3, int var4, CallbackInfo var5) {
      Window var6 = this.minecraft.getWindow();
      double var7 = this.xpos * (double)var6.getGuiScaledWidth() / (double)var6.getScreenWidth();
      double var9 = this.ypos * (double)var6.getGuiScaledHeight() / (double)var6.getScreenHeight();
      Screen var11 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? this.minecraft.gui.screen$v26_2 : this.minecraft.screen$v1_16_1;
      int var12 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40
         ? com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHICOHORCOHOOOHRIIHIOIHHHCOHRO(
            var3.button()
         )
         : var3.button();
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH var13 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH(
                  (CRORHCOICCROICICCIOHROHOCIROOR)var11,
                  new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(var7, var9),
                  var12,
                  com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RELEASE
               )
         );
      if (var13 != null && var13.isCancelled()) {
         var5.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Inject(
      method = {"onMove$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onMove$v1_16_1(long var1, double var3, double var5, CallbackInfo var7) {
      this.lunar$onMove(var1, var3, var5, var7);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"onMove$v26_3"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onMove$v26_3(long var1, double var3, double var5, double var7, double var9, CallbackInfo var11) {
      this.lunar$onMove(var1, var3, var5, var11);
   }

   @Unique
   private void lunar$onMove(long var1, double var3, double var5, CallbackInfo var7) {
      long var8 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33
         ? this.minecraft.getWindow().handle$v1_21_9()
         : this.minecraft.getWindow().getWindow$v1_16_1();
      if (var1 == var8) {
         if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            var3, var5, this.mouseGrabbed
         )) {
            var7.cancel();
         } else if (com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
            != null) {
            com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var10 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.ORIROHOHCORIIOIHCICORIRRRCRCIH();
            com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH var11 = new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH(
               var3, var5
            );
            if (var10 != null && !var10.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var11)) {
               com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
                  .CRRCORCHIOCRROCCCHRORCOORCCRCI(
                     new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH(-1.0, -1.0)
                  );
            } else if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .OCCIROIIRHHCICOOOIIHROHIHRCICI()
               .CRROROCORRCIRRHIIORHICIRIHICIH(
                  com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI::OHICIICOOHOHOIRRHOORIOIOCOORRR
               )) {
               com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
                  .CRRCORCHIOCRROCCCHRORCOORCCRCI(var11);
            }

            if (com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOIIOCIIIOCOIIOOICRCOIIICOCCOC()
                  != null
               && com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOIIOCIIIOCOIIOOICRCOIIICOCCOC()
                  .OORIOCHCCCRRHCROCCHHCORRROOCIC()) {
               CRORHCOICCROICICCIOHROHOCIROOR var12 = (CRORHCOICCROICICCIOHROHOCIROOR)(
                  OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? this.minecraft.gui.screen$v26_2 : this.minecraft.screen$v1_16_1
               );
               if (var12 == null || !var12.bridge$allowUserInput()) {
                  this.xpos = -1.0;
                  this.ypos = -1.0;
                  var7.cancel();
               }
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 8
   )
   @Inject(
      method = {"lambda$onPress$1$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;mouseReleased(DDI)Z"
      )},
      cancellable = true
   )
   private void lunar$mouseReleasedEvent$v1_16_1(boolean[] var1, double var2, double var4, int var6, CallbackInfo var7) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH var8 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH(
                  (CRORHCOICCROICICCIOHROHOCIROOR)this.minecraft.screen$v1_16_1,
                  new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(var2, var4),
                  var6,
                  com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RELEASE
               )
         );
      if (var8 != null && var8.isCancelled()) {
         var7.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 25
   )
   @Inject(
      method = {"lambda$onPress$1$v1_17_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;mouseReleased(DDI)Z"
      )},
      cancellable = true
   )
   private static void lunar$mouseReleasedEvent$v1_17_0(boolean[] var0, Screen var1, double var2, double var4, int var6, CallbackInfo var7) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH var8 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH(
                  (CRORHCOICCROICICCIOHROHOCIROOR)var1,
                  new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(var2, var4),
                  var6,
                  com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RELEASE
               )
         );
      if (var8 != null && var8.isCancelled()) {
         var7.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 32
   )
   @Inject(
      method = {"onPress$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;mouseReleased(DDI)Z"
      )},
      cancellable = true
   )
   private void lunar$mouseReleasedEvent$v1_21_2(long var1, int var3, int var4, int var5, CallbackInfo var6) {
      Window var7 = this.minecraft.getWindow();
      double var8 = this.xpos * (double)var7.getGuiScaledWidth() / (double)var7.getScreenWidth();
      double var10 = this.ypos * (double)var7.getGuiScaledHeight() / (double)var7.getScreenHeight();
      Screen var12 = this.minecraft.screen$v1_16_1;
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH var13 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH(
                  (CRORHCOICCROICICCIOHROHOCIROOR)var12,
                  new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(var8, var10),
                  var3,
                  com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RELEASE
               )
         );
      if (var13 != null && var13.isCancelled()) {
         var6.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 8
   )
   @Inject(
      method = {"lambda$onMove$11$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/events/GuiEventListener;mouseDragged(DDIDD)Z"
      )},
      cancellable = true
   )
   @Dynamic
   private void lunar$mouseReleasedEvent(GuiEventListener var1, double var2, double var4, double var6, double var8, CallbackInfo var10) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH var11 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.class,
            () -> {
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH var10x = new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH(
                  (CRORHCOICCROICICCIOHROHOCIROOR)var1,
                  new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(var2, var4),
                  this.activeButton$v1_16_1,
                  com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RELEASE
               );
               var10x.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI(var6);
               var10x.IIHCRRRORCCHCOCRHOIHICRHROHRHO(var8);
               return var10x;
            }
         );
      if (var11 != null && var11.isCancelled()) {
         var10.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Inject(
      method = {"lambda$onMove$11$v1_17_0", "lambda$handleAccumulatedMovement$11$v1_20_5", "handleAccumulatedMovement$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;mouseDragged(DDIDD)Z"
      ), @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;mouseDragged(Lnet/minecraft/client/input/MouseButtonEvent;DD)Z"
      )},
      require = 1,
      cancellable = true
   )
   @Dynamic
   private void lunar$mouseDraggedEvent(CallbackInfo var1) {
      Window var2 = this.minecraft.getWindow();
      double var3 = this.xpos * (double)var2.getGuiScaledWidth() / (double)var2.getScreenWidth();
      double var5 = this.ypos * (double)var2.getGuiScaledHeight() / (double)var2.getScreenHeight();
      double var7 = this.accumulatedDX * (double)var2.getGuiScaledWidth() / (double)var2.getScreenWidth();
      double var9 = this.accumulatedDY * (double)var2.getGuiScaledHeight() / (double)var2.getScreenHeight();
      Screen var11 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? this.minecraft.gui.screen$v26_2 : this.minecraft.screen$v1_16_1;
      int var12;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         var12 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHICOHORCOHOOOHRIIHIOIHHHCOHRO(
            this.activeButton$v1_21_9.button()
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         var12 = this.activeButton$v1_21_9.button();
      } else {
         var12 = this.activeButton$v1_16_1;
      }

      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH var13 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.class,
            () -> {
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH var10 = new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH(
                  (CRORHCOICCROICICCIOHROHOCIROOR)var11,
                  new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(var3, var5),
                  var12,
                  com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.DRAG
               );
               var10.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI(var7);
               var10.IIHCRRRORCCHCOCRHOIHICRHROHRHO(var9);
               return var10;
            }
         );
      if (var13 != null && var13.isCancelled()) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 18
   )
   @WrapOperation(
      method = {"onScroll"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;mouseScrolled(DDD)Z"
      )}
   )
   @Dynamic
   private boolean lunar$mouseScrolled$v1_16_1(Screen var1, double var2, double var4, double var6, Operation<Boolean> var8) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH var9 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.class,
            () -> {
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH var7 = new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH(
                  (CRORHCOICCROICICCIOHROHOCIROOR)this.minecraft.screen$v1_16_1,
                  new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(var2, var4),
                  -1,
                  com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.SCROLL
               );
               var7.OOCOCHORHCRCROHCICCHIIRCHCOIIR(var6);
               return var7;
            }
         );
      return var9 != null && var9.isCancelled() ? false : (Boolean)var8.call(new Object[]{var1, var2, var4, var6});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   @WrapOperation(
      method = {"onScroll"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;mouseScrolled(DDDD)Z"
      )}
   )
   private boolean lunar$mouseScrolled$v1_20_2(Screen var1, double var2, double var4, double var6, double var8, Operation<Boolean> var10) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH var11 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.class,
            () -> {
               Screen var9 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? this.minecraft.gui.screen$v26_2 : this.minecraft.screen$v1_16_1;
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH var10x = new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH(
                  (CRORHCOICCROICICCIOHROHOCIROOR)var9,
                  new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(var2, var4),
                  -1,
                  com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.SCROLL
               );
               var10x.COIIHHICRRRHRRCHHOIIORHHICIOOO(var6);
               var10x.OOCOCHORHCRCROHCICCHIIRCHCOIIR(var8);
               return var10x;
            }
         );
      return var11 != null && var11.isCancelled() ? false : (Boolean)var10.call(new Object[]{var1, var2, var4, var6, var8});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @WrapOperation(
      method = {"releaseMouse"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/platform/InputConstants;grabOrReleaseMouse$v1_16_1(JIDD)V"
      )}
   )
   private void lunar$warpCursorOnScreenOpen$v1_16_1(long var1, int var3, double var4, double var6, Operation<Void> var8) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var9 = this.lunar$seedWarpTarget();
      if (var9 == null) {
         var8.call(new Object[]{var1, var3, var4, var6});
      } else {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var1, var9, () -> var8.call(new Object[]{var1, var3, (double)var9.x(), (double)var9.y()})
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 39
   )
   @WrapOperation(
      method = {"releaseMouse"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/platform/InputConstants;grabOrReleaseMouse$v1_21_9(Lcom/mojang/blaze3d/platform/Window;IDD)V"
      )}
   )
   private void lunar$warpCursorOnScreenOpen$v1_21_9(Window var1, int var2, double var3, double var5, Operation<Void> var7) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var8 = this.lunar$seedWarpTarget();
      if (var8 == null) {
         var7.call(new Object[]{var1, var2, var3, var5});
      } else {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var1.handle$v1_21_9, var8, () -> var7.call(new Object[]{var1, var2, (double)var8.x(), (double)var8.y()})
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"releaseMouse"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/platform/InputConstants;releaseMouse$v26_3(Lcom/mojang/blaze3d/platform/Window;DD)V"
      )}
   )
   private void lunar$warpCursorOnScreenOpen$v26_3(Window var1, double var2, double var4, Operation<Void> var6) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = this.lunar$seedWarpTarget();
      if (var7 == null) {
         var6.call(new Object[]{var1, var2, var4});
      } else {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var1.handle$v1_21_9, var7, () -> var6.call(new Object[]{var1, (double)var7.x(), (double)var7.y()})
         );
      }
   }

   @Unique
   private com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI lunar$seedWarpTarget() {
      Screen var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? this.minecraft.gui.screen$v26_2 : this.minecraft.screen$v1_16_1;
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1, this.minecraft.getWindow()
      );
      if (var2 != null) {
         this.xpos = (double)var2.x();
         this.ypos = (double)var2.y();
      }

      return var2;
   }

   @Inject(
      method = {"onPress$v1_16_1", "onMove$v1_16_1", "onMove$v26_3", "onScroll", "onButton$v1_21_9", "handleAccumulatedMovement$v1_20_5"},
      at = {@At("HEAD")}
   )
   private void lunar$inventoryScale$pre(CallbackInfo var1) {
      if (this.lunar$inventoryGuiScale == -1) {
         CRORHCOICCROICICCIOHROHOCIROOR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getCurrentScreen();
         int var3 = var2 == null ? 0 : var2.bridge$getInventoryScale();
         if (var3 > 0) {
            this.lunar$inventoryGuiScale = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30
               ? this.minecraft.window.guiScale$v1_21_6
               : (int)this.minecraft.window.guiScale$v1_16_1;
            this.lunar$inventoryGuiScale = (int)(
               (double)this.lunar$inventoryGuiScale
                  / com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.IRIHCIRRIRIHIOICRHCCOICOCOCOHH()
            );
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
               this.minecraft
                  .window
                  .setGuiScale$v1_21_6(
                     (int)com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHROOHRCHRHHHHROHIIOIRHCRROCR(
                        (double)var3
                     )
                  );
            } else {
               this.minecraft
                  .window
                  .setGuiScale$v1_16_1(
                     com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHROOHRCHRHHHHROHIIOIRHCRROCR(
                        (double)var3
                     )
                  );
            }
         }
      }
   }

   @Inject(
      method = {"onPress$v1_16_1", "onMove$v1_16_1", "onMove$v26_3", "onScroll", "onButton$v1_21_9", "handleAccumulatedMovement$v1_20_5"},
      at = {@At("TAIL")}
   )
   private void lunar$inventoryScale$post(CallbackInfo var1) {
      if (this.lunar$inventoryGuiScale != -1) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            this.minecraft
               .window
               .setGuiScale$v1_21_6(
                  (int)com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHROOHRCHRHHHHROHIIOIRHCRROCR(
                     (double)this.lunar$inventoryGuiScale
                  )
               );
         } else {
            this.minecraft
               .window
               .setGuiScale$v1_16_1(
                  com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHROOHRCHRHHHHROHIIOIRHCRROCR(
                     (double)this.lunar$inventoryGuiScale
                  )
               );
         }

         this.lunar$inventoryGuiScale = -1;
      }
   }
}
