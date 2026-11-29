/*
 * Decompiled with CFR 0.152.
 */
package software.bernie.geckolib3.core.util;

public final class Color {
    private final int color;
    static public final Color WHITE = new Color(-1);
    static public final Color LIGHT_GRAY = new Color(-4144960);
    static public final Color GRAY = new Color(-8355712);
    static public final Color DARK_GRAY = new Color(-12566464);
    static public final Color BLACK = new Color(-16777216);
    static public final Color RED = new Color(-65536);
    static public final Color PINK = new Color(-20561);
    static public final Color ORANGE = new Color(-14336);
    static public final Color YELLOW = new Color(-256);
    static public final Color GREEN = new Color(-16711936);
    static public final Color MAGENTA = new Color(-65281);
    static public final Color CYAN = new Color(-16711681);
    static public final Color BLUE = new Color(-16776961);

    private Color(int n) {
        super();
        this.color = n;
    }

    public static Color ofTransparent(int n) {
        return new Color(n);
    }

    public static Color ofOpaque(int n) {
        return new Color(0xFF000000 | n);
    }

    public static Color ofRGB(float f, float f2, float f3) {
        return Color.ofRGBA(f, f2, f3, 1.0f);
    }

    public static Color ofRGB(int n, int n2, int n3) {
        return Color.ofRGBA(n, n2, n3, 255);
    }

    public static Color ofRGBA(float f, float f2, float f3, float f4) {
        return Color.ofRGBA((int)((double)(f * 255.0f) + 0.5), (int)((double)(f2 * 255.0f) + 0.5), (int)((double)(f3 * 255.0f) + 0.5), (int)((double)(f4 * 255.0f) + 0.5));
    }

    public static Color ofRGBA(int n, int n2, int n3, int n4) {
        return new Color((n4 & 0xFF) << 24 | (n & 0xFF) << 16 | (n2 & 0xFF) << 8 | n3 & 0xFF);
    }

    public static Color ofHSB(float f, float f2, float f3) {
        return Color.ofOpaque(Color.HSBtoRGB(f, f2, f3));
    }

    public static int HSBtoRGB(float f, float f2, float f3) {
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        if (f2 == 0.0f) {
            n2 = n3 = (int)(f3 * 255.0f + 0.5f);
            n = n3;
        } else {
            float f4 = (f - (float)Math.floor(f)) * 6.0f;
            float f5 = f4 - (float)Math.floor(f4);
            float f6 = f3 * (1.0f - f2);
            float f7 = f3 * (1.0f - f2 * f5);
            float f8 = f3 * (1.0f - f2 * (1.0f - f5));
            switch ((int)f4) {
                case 0: {
                    n = (int)(f3 * 255.0f + 0.5f);
                    n2 = (int)(f8 * 255.0f + 0.5f);
                    n3 = (int)(f6 * 255.0f + 0.5f);
                    break;
                }
                case 1: {
                    n = (int)(f7 * 255.0f + 0.5f);
                    n2 = (int)(f3 * 255.0f + 0.5f);
                    n3 = (int)(f6 * 255.0f + 0.5f);
                    break;
                }
                case 2: {
                    n = (int)(f6 * 255.0f + 0.5f);
                    n2 = (int)(f3 * 255.0f + 0.5f);
                    n3 = (int)(f8 * 255.0f + 0.5f);
                    break;
                }
                case 3: {
                    n = (int)(f6 * 255.0f + 0.5f);
                    n2 = (int)(f7 * 255.0f + 0.5f);
                    n3 = (int)(f3 * 255.0f + 0.5f);
                    break;
                }
                case 4: {
                    n = (int)(f8 * 255.0f + 0.5f);
                    n2 = (int)(f6 * 255.0f + 0.5f);
                    n3 = (int)(f3 * 255.0f + 0.5f);
                    break;
                }
                case 5: {
                    n = (int)(f3 * 255.0f + 0.5f);
                    n2 = (int)(f6 * 255.0f + 0.5f);
                    n3 = (int)(f7 * 255.0f + 0.5f);
                }
            }
        }
        return 0xFF000000 | n << 16 | n2 << 8 | n3;
    }

    public int getColor() {
        return this.color;
    }

    public int getAlpha() {
        return this.color >> 24 & 0xFF;
    }

    public int getRed() {
        return this.color >> 16 & 0xFF;
    }

    public int getGreen() {
        return this.color >> 8 & 0xFF;
    }

    public int getBlue() {
        return this.color & 0xFF;
    }

    public Color brighter(double d) {
        int n = this.getRed();
        int n2 = this.getGreen();
        int n3 = this.getBlue();
        int n4 = (int)(1.0 / (1.0 - 1.0 / d));
        if (n == 0 && n2 == 0 && n3 == 0) {
            return Color.ofRGBA(n4, n4, n4, this.getAlpha());
        }
        if (n > 0 && n < n4) {
            n = n4;
        }
        if (n2 > 0 && n2 < n4) {
            n2 = n4;
        }
        if (n3 > 0 && n3 < n4) {
            n3 = n4;
        }
        return Color.ofRGBA(Math.min((int)((double)n / (1.0 / d)), 255), Math.min((int)((double)n2 / (1.0 / d)), 255), Math.min((int)((double)n3 / (1.0 / d)), 255), this.getAlpha());
    }

    public Color darker(double d) {
        return Color.ofRGBA(Math.max((int)((double)this.getRed() * (1.0 / d)), 0), Math.max((int)((double)this.getGreen() * (1.0 / d)), 0), Math.max((int)((double)this.getBlue() * (1.0 / d)), 0), this.getAlpha());
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        return this.color == ((Color)object).color;
    }

    public int hashCode() {
        return this.color;
    }

    public String toString() {
        return String.valueOf(this.color);
    }

    static {
    }
}

