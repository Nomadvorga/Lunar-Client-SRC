/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  org.apache.commons.io.IOUtils
 */
package mchorse.emoticons;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.io.File;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import mchorse.emoticons.client.EntityModelHandler;
import mchorse.emoticons.skin_n_bones.api.animation.Animation;
import mchorse.emoticons.skin_n_bones.api.animation.AnimationManager;
import mchorse.emoticons.skin_n_bones.api.animation.AnimationMeshConfig;
import mchorse.emoticons.skin_n_bones.api.animation.model.AnimatorConfig;
import mchorse.emoticons.skin_n_bones.api.bobj.BOBJArmature;
import mchorse.emoticons.skin_n_bones.api.bobj.BOBJLoader;
import org.apache.commons.io.IOUtils;

public class ClientProxy {
    public static final List<String> actions = new ArrayList<String>();
    public static final List<String> props = new ArrayList<String>();
    public static final Map<String, AnimationMeshConfig> extraMeshes = new HashMap<String, AnimationMeshConfig>();
    public static File configFolder;

    public ClientProxy() {
        super();
    }

    private static List<EmotePlayerModelSpec> initModelSpecs() {
        boolean bl = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion() == OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IOOHHIHIRCOIRRCRROCHIOHIHHRCCH;
        ArrayList<EmotePlayerModelSpec> arrayList = new ArrayList<EmotePlayerModelSpec>();
        arrayList.add(new EmotePlayerModelSpec("default", "lunar:emotes/models/entity/default.bobj", false));
        arrayList.add(new EmotePlayerModelSpec("default_simple", "lunar:emotes/models/entity/default_simple.bobj", true));
        arrayList.add(new EmotePlayerModelSpec("slim", "lunar:emotes/models/entity/slim.bobj", false));
        arrayList.add(new EmotePlayerModelSpec("slim_simple", "lunar:emotes/models/entity/slim_simple.bobj", true));
        arrayList.add(new EmotePlayerModelSpec("legacy", String.format("lunar:emotes/models/entity/default%s.bobj", bl ? "_1_7" : ""), false));
        return arrayList;
    }

    private static List<BOBJLoader.BOBJData> loadCommonEmoteActions(Class<?> clazz) {
        ArrayList<BOBJLoader.BOBJData> arrayList = new ArrayList<BOBJLoader.BOBJData>();
        for (String string : actions) {
            arrayList.add(BOBJLoader.readData(OCCCRIOCCCOCOHHROCOICRIIHCICIC.IIRCCHHCCIRRRCHROCCRRRCRRIRHOC(string)));
        }
        return arrayList;
    }

    private static void auditLoadedModels(Map<String, BOBJLoader.BOBJData> map) {
        HashSet<String> hashSet = new HashSet<String>();
        for (BOBJLoader.BOBJData bOBJData2 : map.values()) {
            BOBJArmature bOBJArmature = Objects.requireNonNull(bOBJData2.armatures.get("Armature"));
            hashSet.addAll(bOBJArmature.bones.keySet());
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        map.forEach((string, bOBJData) -> {
            BOBJArmature bOBJArmature = Objects.requireNonNull(bOBJData.armatures.get("Armature"));
            if (!hashSet.equals(bOBJArmature.bones.keySet())) {
                HashSet hashSet = new HashSet(hashSet);
                hashSet.removeAll(bOBJArmature.bones.keySet());
                System.err.println("FATAL: Player model at " + string + " is missing some bones: " + String.valueOf(hashSet));
                atomicBoolean.set(true);
            }
        });
        if (atomicBoolean.get()) {
            throw new AssertionError((Object)"Some player models are missing bones, see the log for details. Crashing the game to prevent silently broken emotes on certain player models!");
        }
    }

    public void init() {
        EntityModelHandler entityModelHandler = new EntityModelHandler();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(() -> {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHICOCHHHIRRCIRCCRIIHRHRROICOH().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.class, entityModelHandler::onPlayerUpdate);
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHICOCHHHIRRCIRCCRIIHRHRROICOH().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.class, entityModelHandler::onRenderPlayer);
        });
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COICOHIIRHIHIRRICCROCCIHCHRCOI().HICOHOOHHOCICHIRROIROIROOICRRC();
        try {
            Class<?> clazz = this.getClass();
            AnimationManager animationManager = AnimationManager.INSTANCE;
            List<EmotePlayerModelSpec> list = ClientProxy.initModelSpecs();
            List<BOBJLoader.BOBJData> list2 = ClientProxy.loadCommonEmoteActions(clazz);
            BOBJLoader.BOBJData bOBJData = BOBJLoader.readData(OCCCRIOCCCOCOHHROCOICRIIHCICIC.HCCROCCCIOOCIORICICOICCCCIIIOI(HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "emotes/models/props.bobj")));
            BOBJLoader.BOBJData bOBJData2 = BOBJLoader.readData(OCCCRIOCCCOCOHHROCOICRIIHCICIC.HCCROCCCIOOCIORICICOICCCCIIIOI(HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "emotes/models/props_simple.bobj")));
            HashMap<String, BOBJLoader.BOBJData> hashMap = new HashMap<String, BOBJLoader.BOBJData>();
            for (EmotePlayerModelSpec emotePlayerModelSpec : list) {
                Object object;
                BOBJLoader.BOBJData bOBJData3 = BOBJLoader.readData(OCCCRIOCCCOCOHHROCOICRIIHCICIC.IIRCCHHCCIRRRCHROCCRRRCRRIRHOC(emotePlayerModelSpec.path));
                for (BOBJLoader.BOBJData bOBJData4 : list2) {
                    bOBJData3.actions.putAll(bOBJData4.actions);
                }
                BOBJLoader.merge(bOBJData3, emotePlayerModelSpec.simple ? bOBJData2 : bOBJData);
                for (String string : props) {
                    object = BOBJLoader.readData(OCCCRIOCCCOCOHHROCOICRIIHCICIC.IIRCCHHCCIRRRCHROCCRRRCRRIRHOC(string));
                    BOBJLoader.merge(bOBJData3, (BOBJLoader.BOBJData)object);
                }
                hashMap.put(emotePlayerModelSpec.path, bOBJData3);
                Animation animation = new Animation(emotePlayerModelSpec.name, bOBJData3);
                animation.init();
                AnimationManager.AnimationEntry object22 = new AnimationManager.AnimationEntry(animation, configFolder, 1L);
                animationManager.animations.put(emotePlayerModelSpec.name, object22);
                object = "lunar:emotes/models/entity/" + emotePlayerModelSpec.name + ".json";
                String string = IOUtils.toString((InputStream)OCCCRIOCCCOCOHHROCOICRIIHCICIC.IIRCCHHCCIRRRCHROCCRRRCRRIRHOC((String)object), (Charset)Charset.defaultCharset());
                AnimatorConfig animatorConfig = animationManager.gson.fromJson(string, AnimatorConfig.class);
                animatorConfig.meshes.putAll(extraMeshes);
                animationManager.configs.put(emotePlayerModelSpec.name, new AnimatorConfig.AnimatorConfigEntry(animatorConfig, 1L));
            }
            ClientProxy.auditLoadedModels(hashMap);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    static {
    }

    private record EmotePlayerModelSpec(String name, String path, boolean simple) {
        private EmotePlayerModelSpec(String string, String string2, boolean bl) {
            super();
            this.name = string;
            this.path = string2;
            this.simple = bl;
        }
    }
}

