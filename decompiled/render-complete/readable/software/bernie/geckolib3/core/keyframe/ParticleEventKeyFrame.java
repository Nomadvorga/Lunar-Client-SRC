/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib3.core.keyframe;

import software.bernie.geckolib3.core.keyframe.EventKeyFrame;

public class ParticleEventKeyFrame
extends EventKeyFrame<String> {
    public final String effect;
    public final String locator;
    public final String script;

    public ParticleEventKeyFrame(Double d, String string, String string2, String string3) {
        super(d, string + "\n" + string2 + "\n" + string3);
        this.script = string3;
        this.locator = string2;
        this.effect = string;
    }

    @Override
    public String java_lang_String_getEventData() {
        return (String)super.getEventData();
    }

    @Override
    public Object java_lang_Object_getEventData() {
        return this.java_lang_String_getEventData();
    }
}

