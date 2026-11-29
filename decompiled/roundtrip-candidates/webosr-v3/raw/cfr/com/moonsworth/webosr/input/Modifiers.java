/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.webosr.input;

public enum Modifiers {
    CAPS_LOCK(1),
    SHIFT(2),
    CONTROL(4),
    ALT(8),
    SUPER(16),
    LEFT_MOUSE_BUTTON(32),
    RIGHT_MOUSE_BUTTON(64),
    MIDDLE_MOUSE_BUTTON(128),
    NUM_LOCK(256),
    KEY_PAD(512),
    LEFT(1024),
    RIGHT(2048),
    REPEAT(4096),
    SYSTEM_KEY(8192);

    private final int mask;

    private Modifiers(int n2) {
        this.mask = n2;
    }

    public static int toMask(Modifiers ... modifiersArray) {
        int n = 0;
        for (Modifiers modifiers : modifiersArray) {
            n |= modifiers.getMask();
        }
        return n;
    }

    public int getMask() {
        return this.mask;
    }
}

