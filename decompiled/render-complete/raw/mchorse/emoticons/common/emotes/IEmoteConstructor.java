/*
 * Decompiled with CFR 0.152.
 */
package mchorse.emoticons.common.emotes;

import mchorse.emoticons.common.emotes.Emote;

@FunctionalInterface
public interface IEmoteConstructor {
    public Emote create(String var1, int var2, boolean var3);
}

