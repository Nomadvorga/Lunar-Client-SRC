/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.adventure.examiner;

import com.lunarclient.adventure.examiner.CompactStringExaminer;
import com.lunarclient.adventure.utils.AdventureUtils;
import java.awt.Color;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.util.HSVLike;
import net.kyori.ansi.ColorLevel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.TestOnly;

@TestOnly
public class TerminalStringExaminer
extends CompactStringExaminer {
    static private final ColorLevel COLOR_LEVEL = ColorLevel.compute();
    static private final String RESET_CODE = "\u001b[0m";
    static private final int COLOR_AMOUNT = 6;
    static private final String[] COLOR_CODES = TerminalStringExaminer.createColors();
    static private final String FIELD_COLOR = COLOR_LEVEL.determineEscape(new Color(124, 92, 144).getRGB());
    static private final String NUMBER_COLOR = COLOR_LEVEL.determineEscape(new Color(104, 151, 187).getRGB());
    static private final String BOOLEAN_COLOR = COLOR_LEVEL.determineEscape(new Color(204, 120, 50).getRGB());
    private int depth = -1;
    private int lastBracketSize = 2;

    public TerminalStringExaminer() {
        this(AdventureUtils.DEFAULT_ESCAPER, false);
    }

    public TerminalStringExaminer(@NotNull Function<String, String> function, boolean bl) {
        super(function, bl);
    }

    @Override
    protected void increaseDepth() {
        ++this.depth;
    }

    @Override
    protected void decreaseDepth() {
        --this.depth;
    }

    @Override
    protected int bracketSize() {
        return this.lastBracketSize;
    }

    @Override
    protected String modifyField(String string) {
        return "\u001b[" + FIELD_COLOR + "m" + string + "\u001b[0m";
    }

    @Override
    protected String modifyValue(String string) {
        try {
            int n = Integer.parseInt(string);
            if (n >= 0) {
                return "\u001b[" + NUMBER_COLOR + "m" + n + "\u001b[0m";
            }
            return "-\u001b[" + NUMBER_COLOR + "m" + Math.abs(n) + "\u001b[0m";
        }
        catch (NumberFormatException numberFormatException) {
            if (string.equals("true") || string.equals("false")) {
                return "\u001b[" + BOOLEAN_COLOR + "m" + string + "\u001b[0m";
            }
            return string;
        }
    }

    @Override
    protected Collector<CharSequence, ?, String> getCommaCurly() {
        String string = "\u001b[" + this.getColor() + "m";
        this.lastBracketSize = string.length() * 2 + "\u001b[0m".length() * 2 + 2;
        return Collectors.joining(", ", string + "{\u001b[0m", string + "}\u001b[0m");
    }

    @Override
    protected Collector<CharSequence, ?, String> getCommaSquare() {
        String string = "\u001b[" + this.getColor() + "m";
        this.lastBracketSize = string.length() * 2 + "\u001b[0m".length() * 2 + 2;
        return Collectors.joining(", ", string + "[\u001b[0m", string + "]\u001b[0m");
    }

    @NotNull
    public String examine(TextColor textColor) {
        return "\u001b[" + COLOR_LEVEL.determineEscape(textColor.value()) + "m\u2b1b\u001b[0m";
    }

    @Override
    @NotNull
    public String java_lang_String_examine(@Nullable Object object) {
        if (object instanceof TextColor) {
            TextColor textColor = (TextColor)object;
            return this.examine(textColor);
        }
        return (String)super.examine(object);
    }

    private String getColor() {
        return COLOR_CODES[this.depth % 6];
    }

    private static String[] createColors() {
        String[] stringArray = new String[6];
        for (int i = 0; i < 6; ++i) {
            HSV hSV = new HSV(0.16666667f * (float)i, 1.0f, 1.0f);
            TextColor textColor = TextColor.color(hSV);
            stringArray[i] = COLOR_LEVEL.determineEscape(textColor.value());
        }
        return stringArray;
    }

    @Override
    @NotNull
    public Object java_lang_Object_examine(@Nullable Object object) {
        return this.java_lang_String_examine(object);
    }

    static {
    }

    private record HSV(float h, float s, float v) implements HSVLike
    {
        private HSV(float f, float f2, float f3) {
            super();
            this.h = f;
            this.s = f2;
            this.v = f3;
        }
    }
}

