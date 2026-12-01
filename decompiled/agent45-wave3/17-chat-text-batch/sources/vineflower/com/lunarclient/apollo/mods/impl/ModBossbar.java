package com.lunarclient.apollo.mods.impl;

import com.lunarclient.apollo.option.NumberOption;
import com.lunarclient.apollo.option.SimpleOption;
import com.lunarclient.apollo.option.NumberOption.NumberOptionBuilder;
import com.lunarclient.apollo.option.SimpleOption.SimpleOptionBuilder;
import io.leangen.geantyref.TypeToken;
import java.awt.Color;

public final class ModBossbar {
   public static final SimpleOption<Boolean> ENABLED = ((SimpleOptionBuilder)((SimpleOptionBuilder)((SimpleOptionBuilder)((SimpleOptionBuilder)SimpleOption.builder()
                  .node("bossbar", "enabled"))
               .type(TypeToken.get(Boolean.class)))
            .defaultValue(true))
         .notifyClient())
      .build();
   public static final NumberOption<Float> SCALE = ((NumberOptionBuilder)NumberOption.number().node("bossbar", "scale"))
      .type(TypeToken.get(Float.class))
      .min(0.5F)
      .max(1.5F)
      .defaultValue(1.0F)
      .notifyClient()
      .build();
   public static final SimpleOption<Boolean> RENDER_BAR = ((SimpleOptionBuilder)((SimpleOptionBuilder)((SimpleOptionBuilder)((SimpleOptionBuilder)SimpleOption.builder()
                  .node("bossbar", "render-bar"))
               .type(TypeToken.get(Boolean.class)))
            .defaultValue(true))
         .notifyClient())
      .build();
   public static final SimpleOption<Boolean> RENDER_BOSS_TEXT = ((SimpleOptionBuilder)((SimpleOptionBuilder)((SimpleOptionBuilder)((SimpleOptionBuilder)SimpleOption.builder()
                  .node("bossbar", "render-boss-text"))
               .type(TypeToken.get(Boolean.class)))
            .defaultValue(true))
         .notifyClient())
      .build();
   public static final SimpleOption<Boolean> CUSTOM_BOSS_BAR = ((SimpleOptionBuilder)((SimpleOptionBuilder)((SimpleOptionBuilder)((SimpleOptionBuilder)SimpleOption.builder()
                  .node("bossbar", "custom-boss-bar"))
               .type(TypeToken.get(Boolean.class)))
            .defaultValue(true))
         .notifyClient())
      .build();
   public static final SimpleOption<Color> BAR_COLOR = ((SimpleOptionBuilder)((SimpleOptionBuilder)((SimpleOptionBuilder)((SimpleOptionBuilder)SimpleOption.builder()
                  .node("bossbar", "bar-color"))
               .type(TypeToken.get(Color.class)))
            .defaultValue(new Color(242, 73, 242)))
         .notifyClient())
      .build();
   public static final SimpleOption<Boolean> USE_MINECRAFT_GUISCALE = ((SimpleOptionBuilder)((SimpleOptionBuilder)((SimpleOptionBuilder)((SimpleOptionBuilder)SimpleOption.builder()
                  .node("bossbar", "use-minecraft-g-u-i-scale"))
               .type(TypeToken.get(Boolean.class)))
            .defaultValue(true))
         .notifyClient())
      .build();

   private ModBossbar() {
   }
}
