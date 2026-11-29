/*
 * Decompiled with CFR 0.152.
 */
package mchorse.emoticons.skin_n_bones.api.animation;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import mchorse.emoticons.skin_n_bones.api.animation.Animation;
import mchorse.emoticons.skin_n_bones.api.animation.AnimationMeshConfig;
import mchorse.emoticons.skin_n_bones.api.animation.json.ActionConfigAdapter;
import mchorse.emoticons.skin_n_bones.api.animation.json.AnimationMeshConfigAdapter;
import mchorse.emoticons.skin_n_bones.api.animation.json.AnimatorActionsConfigAdapter;
import mchorse.emoticons.skin_n_bones.api.animation.json.AnimatorConfigAdapter;
import mchorse.emoticons.skin_n_bones.api.animation.json.AnimatorHeldItemConfigAdapter;
import mchorse.emoticons.skin_n_bones.api.animation.model.ActionConfig;
import mchorse.emoticons.skin_n_bones.api.animation.model.AnimatorActionsConfig;
import mchorse.emoticons.skin_n_bones.api.animation.model.AnimatorConfig;
import mchorse.emoticons.skin_n_bones.api.animation.model.AnimatorHeldItemConfig;
import mchorse.emoticons.skin_n_bones.api.bobj.BOBJLoader;

public class AnimationManager {
    public static final AnimationManager INSTANCE = new AnimationManager();
    public Map<String, AnimationEntry> animations = new HashMap<String, AnimationEntry>();
    public Map<String, AnimatorConfig.AnimatorConfigEntry> configs = new HashMap<String, AnimatorConfig.AnimatorConfigEntry>();
    public AnimatorConfig.AnimatorConfigEntry defaultConfig = new AnimatorConfig.AnimatorConfigEntry(new AnimatorConfig(), 0L);
    public Gson gson;

    private AnimationManager() {
        super();
        this.defaultConfig.config.rightHands.put("right_hand", new AnimatorHeldItemConfig("right_hand"));
        this.defaultConfig.config.leftHands.put("left_hand", new AnimatorHeldItemConfig("left_hand"));
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter((Type)((Object)AnimationMeshConfig.class), new AnimationMeshConfigAdapter());
        gsonBuilder.registerTypeAdapter((Type)((Object)AnimatorConfig.class), new AnimatorConfigAdapter());
        gsonBuilder.registerTypeAdapter((Type)((Object)AnimatorActionsConfig.class), new AnimatorActionsConfigAdapter());
        gsonBuilder.registerTypeAdapter((Type)((Object)AnimatorHeldItemConfig.class), new AnimatorHeldItemConfigAdapter());
        gsonBuilder.registerTypeAdapter((Type)((Object)ActionConfig.class), new ActionConfigAdapter());
        this.gson = gsonBuilder.create();
    }

    public Animation getAnimation(String string) {
        AnimationEntry animationEntry = this.animations.get(string);
        return animationEntry == null ? null : animationEntry.animation;
    }

    public AnimatorConfig.AnimatorConfigEntry getConfig(String string) {
        AnimatorConfig.AnimatorConfigEntry animatorConfigEntry = this.configs.get(string);
        return animatorConfigEntry == null ? this.defaultConfig : animatorConfigEntry;
    }

    static {
    }

    public static class AnimationEntry {
        public Animation animation;
        public File directory;
        public long lastModified;

        public AnimationEntry(Animation animation, File file, long l) {
            super();
            this.animation = animation;
            this.directory = file;
            this.lastModified = l;
        }

        public void reloadAnimation(BOBJLoader.BOBJData bOBJData, long l) {
            this.animation.reload(bOBJData);
            this.lastModified = l;
        }
    }
}

