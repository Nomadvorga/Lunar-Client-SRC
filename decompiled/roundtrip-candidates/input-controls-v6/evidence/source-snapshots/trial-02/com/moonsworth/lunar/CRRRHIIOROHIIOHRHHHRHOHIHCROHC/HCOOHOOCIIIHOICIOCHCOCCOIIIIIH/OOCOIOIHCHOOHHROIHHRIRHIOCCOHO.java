/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;

import java.util.Locale;
import lombok.Generated;
import org.intellij.lang.annotations.Subst;

public enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    KEY_NONE(0),
    KEY_0(48),
    KEY_1(49),
    KEY_2(50),
    KEY_3(51),
    KEY_4(52),
    KEY_5(53),
    KEY_6(54),
    KEY_7(55),
    KEY_8(56),
    KEY_9(57),
    KEY_A(65),
    KEY_B(66),
    KEY_C(67),
    KEY_D(68),
    KEY_E(69),
    KEY_F(70),
    KEY_G(71),
    KEY_H(72),
    KEY_I(73),
    KEY_J(74),
    KEY_K(75),
    KEY_L(76),
    KEY_M(77),
    KEY_N(78),
    KEY_O(79),
    KEY_P(80),
    KEY_Q(81),
    KEY_R(82),
    KEY_S(83),
    KEY_T(84),
    KEY_U(85),
    KEY_V(86),
    KEY_W(87),
    KEY_X(88),
    KEY_Y(89),
    KEY_Z(90),
    KEY_RSHIFT(16),
    KEY_LSHIFT(16),
    KEY_FUNCTION(63),
    KEY_LCONTROL(17),
    KEY_RCONTROL(17),
    KEY_LCOMMAND(55),
    KEY_RCOMMAND(55),
    KEY_LWINDOWS(91),
    KEY_RWINDOWS(92),
    KEY_CLEAR(218),
    KEY_LMENU(18),
    KEY_RMENU(18),
    KEY_RETURN(13),
    KEY_ESCAPE(27),
    KEY_GRAVE(192),
    KEY_TAB(9),
    KEY_UP(38),
    KEY_BACK(8),
    KEY_LEFT(37),
    KEY_RIGHT(39),
    KEY_HOME(36),
    KEY_PGUP(33),
    KEY_PGDOWN(34),
    KEY_PG(93),
    KEY_END(35),
    KEY_DELETE(46),
    KEY_F1(112),
    KEY_F2(113),
    KEY_F3(114),
    KEY_F4(115),
    KEY_F5(116),
    KEY_F6(117),
    KEY_F7(118),
    KEY_F8(119),
    KEY_F9(120),
    KEY_F10(121),
    KEY_F11(122),
    KEY_F12(123),
    KEY_DOWN(40),
    KEY_SPACE(32),
    KEY_MOUSE1(0),
    KEY_MOUSE2(0),
    KEY_MOUSE3(0),
    KEY_MOUSE4(0),
    KEY_MOUSE5(0),
    KEY_MOUSE6(0),
    KEY_MOUSE7(0),
    KEY_MOUSE8(0),
    KEY_MOUSE9(0),
    KEY_MOUSE10(0),
    KEY_MOUSE11(0),
    KEY_MOUSE12(0),
    KEY_MOUSE13(0),
    KEY_MOUSE14(0),
    KEY_MOUSE15(0),
    KEY_MOUSE16(0),
    KEY_MINUS(189),
    KEY_EQUALS(187),
    KEY_LBRACKET(219),
    KEY_RBRACKET(221),
    KEY_SEMICOLON(186),
    KEY_APOSTROPHE(222),
    KEY_BACKSLASH(220),
    KEY_COMMA(188),
    KEY_PERIOD(190),
    KEY_SLASH(191),
    KEY_MULTIPLY(106),
    KEY_CAPITAL(20),
    KEY_NUMLOCK(144),
    KEY_SCROLL(145),
    KEY_PRINTSC(44),
    KEY_NUMPAD7(103),
    KEY_NUMPAD8(104),
    KEY_NUMPAD9(105),
    KEY_SUBTRACT(109),
    KEY_NUMPAD4(100),
    KEY_NUMPAD5(101),
    KEY_NUMPAD6(102),
    KEY_ADD(107),
    KEY_NUMPAD1(97),
    KEY_NUMPAD2(98),
    KEY_NUMPAD3(99),
    KEY_NUMPAD0(96),
    KEY_DECIMAL(110),
    KEY_F13(124),
    KEY_F14(125),
    KEY_F15(126),
    KEY_F16(127),
    KEY_F17(128),
    KEY_F18(129),
    KEY_F19(130),
    KEY_NUMPADEQUALS(187),
    KEY_NUMPADENTER(13),
    KEY_DIVIDE(111),
    KEY_PAUSE(19),
    KEY_INSERT(45);

    final int vk;

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO fromMouse(int n) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.valueOf("KEY_MOUSE" + (n + 1));
    }

    @Subst(value="KEY_NAME")
    public String getName() {
        String string;
        if (!this.name().contains("_")) {
            string = this.name();
        } else {
            string = this.name().split("_")[1];
        }
        string = string.replace("MENU", "ALT");
        if (string.contains("META")) {
            if (System.getProperty("os.name").toLowerCase(Locale.ROOT).contains("mac")) {
                string = string.replace("META", "COMMAND");
            } else {
                string = string.replace("META", "WINDOWS");
            }
        }
        return string.toUpperCase(Locale.ROOT);
    }

    public boolean isMouse() {
        return this.name().startsWith("KEY_MOUSE");
    }

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO fromMouseButton(int n) {
        return switch (n) {
            case 0 -> KEY_MOUSE1;
            case 1 -> KEY_MOUSE2;
            case 2 -> KEY_MOUSE3;
            case 3 -> KEY_MOUSE4;
            case 4 -> KEY_MOUSE5;
            case 5 -> KEY_MOUSE6;
            case 6 -> KEY_MOUSE7;
            case 7 -> KEY_MOUSE8;
            case 8 -> KEY_MOUSE9;
            case 9 -> KEY_MOUSE10;
            case 10 -> KEY_MOUSE11;
            case 11 -> KEY_MOUSE12;
            case 12 -> KEY_MOUSE13;
            case 13 -> KEY_MOUSE14;
            case 14 -> KEY_MOUSE15;
            case 15 -> KEY_MOUSE16;
            default -> null;
        };
    }

    @Generated
    public int getVk() {
        return this.vk;
    }

    @Generated
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int n2) {
        this.vk = n2;
    }

    static {
    }
}
