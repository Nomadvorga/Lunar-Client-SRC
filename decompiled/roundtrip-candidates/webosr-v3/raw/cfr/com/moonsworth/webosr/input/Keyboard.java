/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.webosr.input;

public final class Keyboard {

    public static enum Action {
        DOWN,
        UP,
        CHAR,
        RAW_DOWN;


        public int getValue() {
            return this.ordinal();
        }

        public Action fromValue(int n) {
            return Action.values()[n];
        }
    }
}

