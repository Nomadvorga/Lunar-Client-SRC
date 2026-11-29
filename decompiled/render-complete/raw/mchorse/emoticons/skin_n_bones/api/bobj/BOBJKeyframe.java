/*
 * Decompiled with CFR 0.152.
 */
package mchorse.emoticons.skin_n_bones.api.bobj;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.RCORHCHCCORHIOICHIHCOOHHHOOHHH;
import mchorse.mclib.utils.Interpolations;

public class BOBJKeyframe {
    public float frame;
    public float value;
    public Interpolation interpolation = Interpolation.LINEAR;
    public float leftX;
    public float leftY;
    public float rightX;
    public float rightY;

    public BOBJKeyframe(float f, float f2) {
        super();
        this.frame = f;
        this.value = f2;
    }

    public BOBJKeyframe(float f, float f2, String string) {
        this(f, f2);
        this.interpolation = BOBJKeyframe.interpolationFromString(string);
    }

    public BOBJKeyframe(float f, float f2, String string, float f3, float f4, float f5, float f6) {
        this(f, f2, string);
        this.leftX = f3;
        this.leftY = f4;
        this.rightX = f5;
        this.rightY = f6;
    }

    public static BOBJKeyframe parse(String[] stringArray) {
        if (stringArray.length == 8) {
            float f = Float.parseFloat(stringArray[4]);
            float f2 = Float.parseFloat(stringArray[5]);
            float f3 = Float.parseFloat(stringArray[6]);
            float f4 = Float.parseFloat(stringArray[7]);
            return new BOBJKeyframe(Float.parseFloat(stringArray[1]), Float.parseFloat(stringArray[2]), stringArray[3], f, f2, f3, f4);
        }
        if (stringArray.length == 4) {
            return new BOBJKeyframe(Float.parseFloat(stringArray[1]), Float.parseFloat(stringArray[2]), stringArray[3]);
        }
        if (stringArray.length == 3) {
            return new BOBJKeyframe(Float.parseFloat(stringArray[1]), Float.parseFloat(stringArray[2]));
        }
        return null;
    }

    public static Interpolation interpolationFromString(String string) {
        if (string.equals("CONSTANT")) {
            return Interpolation.CONSTANT;
        }
        if (string.equals("BEZIER")) {
            return Interpolation.BEZIER;
        }
        return Interpolation.LINEAR;
    }

    public float interpolate(float f, BOBJKeyframe bOBJKeyframe) {
        return this.interpolation.interpolate(this, f, bOBJKeyframe);
    }

    /*
     * Uses 'sealed' constructs - enablewith --sealed true
     */
    public static enum Interpolation {
        CONSTANT{

            @Override
            public float interpolate(BOBJKeyframe bOBJKeyframe, float f, BOBJKeyframe bOBJKeyframe2) {
                return bOBJKeyframe.value;
            }
        }
        ,
        LINEAR{

            @Override
            public float interpolate(BOBJKeyframe bOBJKeyframe, float f, BOBJKeyframe bOBJKeyframe2) {
                return Interpolations.lerp(bOBJKeyframe.value, bOBJKeyframe2.value, f);
            }
        }
        ,
        BEZIER{

            @Override
            public float interpolate(BOBJKeyframe bOBJKeyframe, float f, BOBJKeyframe bOBJKeyframe2) {
                if (f <= 0.0f) {
                    return bOBJKeyframe.value;
                }
                if (f >= 1.0f) {
                    return bOBJKeyframe2.value;
                }
                float f2 = bOBJKeyframe2.frame - bOBJKeyframe.frame;
                float f3 = bOBJKeyframe2.value - bOBJKeyframe.value;
                if (f3 == 0.0f) {
                    f3 = 1.0E-5f;
                }
                float f4 = (bOBJKeyframe.rightX - bOBJKeyframe.frame) / f2;
                float f5 = (bOBJKeyframe.rightY - bOBJKeyframe.value) / f3;
                float f6 = (bOBJKeyframe2.leftX - bOBJKeyframe.frame) / f2;
                float f7 = (bOBJKeyframe2.leftY - bOBJKeyframe.value) / f3;
                float f8 = 5.0E-4f;
                f8 = Math.max(Math.min(f8, 1.0f / f3 * f8), 1.0E-5f);
                f4 = RCORHCHCCORHIOICHIHCOOHHHOOHHH.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(f4, 0.0f, 1.0f);
                f6 = RCORHCHCCORHIOICHIHCOOHHHOOHHH.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(f6, 0.0f, 1.0f);
                return Interpolations.bezier(0.0f, f5, f7, 1.0f, Interpolations.bezierX(f4, f6, f, f8)) * f3 + bOBJKeyframe.value;
            }
        };


        private Interpolation() {
        }

        public abstract float interpolate(BOBJKeyframe var1, float var2, BOBJKeyframe var3);

        static {
        }
    }
}

