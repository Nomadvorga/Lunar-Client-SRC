/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.glfw.GLFW
 */
package com.moonsworth.lunar.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.util.Locale;
import org.lwjgl.glfw.GLFW;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    @Override
    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_NONE) {
            return false;
        }
        long l = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRIOCCRRHOHIRHCIHIRHHHRIORRCR().bridge$getWindowId();
        int n;
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.isMouse()) {
            n = GLFW.glfwGetMouseButton((long)l, (int)(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COIRICIRIIORIRCORHOHICHOHHHRHO(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) + 100));
        } else {
            n = GLFW.glfwGetKey((long)l, (int)CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COIRICIRIIORIRCORHOHICHOHHHRHO(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO));
        }
        return n == 1;
    }

    @Override
    public String OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        int n = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COIRICIRIIORIRCORHOHICHOHHHRHO(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
        int n2 = GLFW.glfwGetKeyScancode((int)n);
        return GLFW.glfwGetKeyName((int)n, (int)n2);
    }

    @Override
    public void CRHICOOOCRHRIIHHOHHCRHICHIHROC(boolean bl) {
        if (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRIOCCRRHOHIRHCIHIRHHHRIORRCR() != null) {
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRIOCCRRHOHIRHCIHIRHHHRIORRCR().bridge$setRepeatEventsEnabled(bl);
        }
    }

    @Override
    public int CRRRHIIOROHIIOHRHHHRHOHIHCROHC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COIRICIRIIORIRCORHOHICHOHHHRHO(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
    }

    public static int COIRICIRIIORIRCORHOHICHOHHHRHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        switch (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
            case KEY_LCOMMAND: 
            case KEY_LWINDOWS: {
                return 343;
            }
            case KEY_RCOMMAND: 
            case KEY_RWINDOWS: {
                return 347;
            }
            case KEY_NONE: {
                return -1;
            }
            case KEY_0: {
                return 48;
            }
            case KEY_1: {
                return 49;
            }
            case KEY_2: {
                return 50;
            }
            case KEY_3: {
                return 51;
            }
            case KEY_4: {
                return 52;
            }
            case KEY_5: {
                return 53;
            }
            case KEY_6: {
                return 54;
            }
            case KEY_7: {
                return 55;
            }
            case KEY_8: {
                return 56;
            }
            case KEY_9: {
                return 57;
            }
            case KEY_A: {
                return 65;
            }
            case KEY_B: {
                return 66;
            }
            case KEY_C: {
                return 67;
            }
            case KEY_D: {
                return 68;
            }
            case KEY_E: {
                return 69;
            }
            case KEY_F: {
                return 70;
            }
            case KEY_G: {
                return 71;
            }
            case KEY_H: {
                return 72;
            }
            case KEY_I: {
                return 73;
            }
            case KEY_J: {
                return 74;
            }
            case KEY_K: {
                return 75;
            }
            case KEY_L: {
                return 76;
            }
            case KEY_M: {
                return 77;
            }
            case KEY_N: {
                return 78;
            }
            case KEY_O: {
                return 79;
            }
            case KEY_P: {
                return 80;
            }
            case KEY_Q: {
                return 81;
            }
            case KEY_R: {
                return 82;
            }
            case KEY_S: {
                return 83;
            }
            case KEY_T: {
                return 84;
            }
            case KEY_U: {
                return 85;
            }
            case KEY_V: {
                return 86;
            }
            case KEY_W: {
                return 87;
            }
            case KEY_X: {
                return 88;
            }
            case KEY_Y: {
                return 89;
            }
            case KEY_Z: {
                return 90;
            }
            case KEY_CLEAR: {
                return 218;
            }
            case KEY_RSHIFT: {
                return 344;
            }
            case KEY_LSHIFT: {
                return 340;
            }
            case KEY_RMENU: {
                return 346;
            }
            case KEY_LMENU: {
                return 342;
            }
            case KEY_LCONTROL: {
                return 341;
            }
            case KEY_RETURN: {
                return 257;
            }
            case KEY_ESCAPE: {
                return 256;
            }
            case KEY_TAB: {
                return 258;
            }
            case KEY_GRAVE: {
                return 96;
            }
            case KEY_UP: {
                return 265;
            }
            case KEY_DOWN: {
                return 264;
            }
            case KEY_LEFT: {
                return 263;
            }
            case KEY_RIGHT: {
                return 262;
            }
            case KEY_HOME: {
                return 268;
            }
            case KEY_END: {
                return 269;
            }
            case KEY_DELETE: {
                return 261;
            }
            case KEY_BACK: {
                return 259;
            }
            case KEY_F1: {
                return 290;
            }
            case KEY_F2: {
                return 291;
            }
            case KEY_F3: {
                return 292;
            }
            case KEY_F4: {
                return 293;
            }
            case KEY_F5: {
                return 294;
            }
            case KEY_F6: {
                return 295;
            }
            case KEY_F7: {
                return 296;
            }
            case KEY_F8: {
                return 297;
            }
            case KEY_F9: {
                return 298;
            }
            case KEY_F10: {
                return 299;
            }
            case KEY_F11: {
                return 300;
            }
            case KEY_F12: {
                return 301;
            }
            case KEY_MINUS: {
                return 45;
            }
            case KEY_EQUALS: {
                return 61;
            }
            case KEY_LBRACKET: {
                return 91;
            }
            case KEY_RBRACKET: {
                return 93;
            }
            case KEY_SEMICOLON: {
                return 59;
            }
            case KEY_APOSTROPHE: {
                return 39;
            }
            case KEY_BACKSLASH: {
                return 92;
            }
            case KEY_COMMA: {
                return 44;
            }
            case KEY_PERIOD: {
                return 46;
            }
            case KEY_SLASH: {
                return 47;
            }
            case KEY_MULTIPLY: {
                return 332;
            }
            case KEY_CAPITAL: {
                return 280;
            }
            case KEY_NUMLOCK: {
                return 282;
            }
            case KEY_SCROLL: {
                return 281;
            }
            case KEY_NUMPAD7: {
                return 327;
            }
            case KEY_NUMPAD8: {
                return 328;
            }
            case KEY_NUMPAD9: {
                return 329;
            }
            case KEY_SUBTRACT: {
                return 333;
            }
            case KEY_NUMPAD4: {
                return 324;
            }
            case KEY_NUMPAD5: {
                return 325;
            }
            case KEY_NUMPAD6: {
                return 326;
            }
            case KEY_ADD: {
                return 334;
            }
            case KEY_NUMPAD1: {
                return 321;
            }
            case KEY_NUMPAD2: {
                return 322;
            }
            case KEY_NUMPAD3: {
                return 323;
            }
            case KEY_NUMPAD0: {
                return 320;
            }
            case KEY_DECIMAL: {
                return 330;
            }
            case KEY_F13: {
                return 302;
            }
            case KEY_F14: {
                return 303;
            }
            case KEY_F15: {
                return 304;
            }
            case KEY_F16: {
                return 305;
            }
            case KEY_F17: {
                return 306;
            }
            case KEY_F18: {
                return 307;
            }
            case KEY_F19: {
                return 308;
            }
            case KEY_NUMPADEQUALS: {
                return 336;
            }
            case KEY_NUMPADENTER: {
                return 335;
            }
            case KEY_DIVIDE: {
                return 331;
            }
            case KEY_PAUSE: {
                return 284;
            }
            case KEY_INSERT: {
                return 260;
            }
            case KEY_SPACE: {
                return 32;
            }
            case KEY_RCONTROL: {
                return 345;
            }
            case KEY_MOUSE1: {
                return -100;
            }
            case KEY_MOUSE2: {
                return -99;
            }
            case KEY_MOUSE3: {
                return -98;
            }
            case KEY_MOUSE4: {
                return -97;
            }
            case KEY_MOUSE5: {
                return -96;
            }
            case KEY_PGUP: {
                return 266;
            }
            case KEY_PGDOWN: {
                return 267;
            }
            case KEY_PG: {
                return 221;
            }
            case KEY_PRINTSC: {
                return 283;
            }
        }
        System.err.println("Can't translate key " + oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.name());
        return -1;
    }

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HICRRCCRRRHICHCHICCIICOIOOOOCH(int n) {
        switch (n) {
            case 343: {
                if (System.getProperty("os.name").toLowerCase(Locale.ROOT).contains("mac")) {
                    return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LCOMMAND;
                }
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LWINDOWS;
            }
            case 347: {
                if (System.getProperty("os.name").toLowerCase(Locale.ROOT).contains("mac")) {
                    return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_RCOMMAND;
                }
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_RWINDOWS;
            }
            case -1: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_NONE;
            }
            case 48: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_0;
            }
            case 49: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_1;
            }
            case 50: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_2;
            }
            case 51: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_3;
            }
            case 52: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_4;
            }
            case 53: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_5;
            }
            case 54: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_6;
            }
            case 55: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_7;
            }
            case 56: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_8;
            }
            case 57: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_9;
            }
            case 65: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_A;
            }
            case 66: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_B;
            }
            case 67: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_C;
            }
            case 68: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_D;
            }
            case 69: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_E;
            }
            case 70: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_F;
            }
            case 71: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_G;
            }
            case 72: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_H;
            }
            case 73: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_I;
            }
            case 74: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_J;
            }
            case 75: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_K;
            }
            case 76: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_L;
            }
            case 77: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_M;
            }
            case 78: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_N;
            }
            case 79: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_O;
            }
            case 80: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_P;
            }
            case 81: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_Q;
            }
            case 82: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_R;
            }
            case 83: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_S;
            }
            case 84: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_T;
            }
            case 85: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_U;
            }
            case 86: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_V;
            }
            case 87: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_W;
            }
            case 88: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_X;
            }
            case 89: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_Y;
            }
            case 90: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_Z;
            }
            case 218: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_CLEAR;
            }
            case 344: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_RSHIFT;
            }
            case 340: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LSHIFT;
            }
            case 346: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_RMENU;
            }
            case 342: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LMENU;
            }
            case 341: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LCONTROL;
            }
            case 257: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_RETURN;
            }
            case 256: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_ESCAPE;
            }
            case 258: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_TAB;
            }
            case 265: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_UP;
            }
            case 264: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_DOWN;
            }
            case 263: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LEFT;
            }
            case 262: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_RIGHT;
            }
            case 268: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_HOME;
            }
            case 269: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_END;
            }
            case 261: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_DELETE;
            }
            case 259: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_BACK;
            }
            case 96: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_GRAVE;
            }
            case 290: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_F1;
            }
            case 291: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_F2;
            }
            case 292: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_F3;
            }
            case 293: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_F4;
            }
            case 294: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_F5;
            }
            case 295: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_F6;
            }
            case 296: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_F7;
            }
            case 297: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_F8;
            }
            case 298: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_F9;
            }
            case 299: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_F10;
            }
            case 300: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_F11;
            }
            case 301: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_F12;
            }
            case 45: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_MINUS;
            }
            case 61: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_EQUALS;
            }
            case 91: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LBRACKET;
            }
            case 93: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_RBRACKET;
            }
            case 59: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_SEMICOLON;
            }
            case 39: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_APOSTROPHE;
            }
            case 92: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_BACKSLASH;
            }
            case 44: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_COMMA;
            }
            case 46: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_PERIOD;
            }
            case 47: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_SLASH;
            }
            case 332: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_MULTIPLY;
            }
            case 280: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_CAPITAL;
            }
            case 282: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_NUMLOCK;
            }
            case 281: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_SCROLL;
            }
            case 327: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_NUMPAD7;
            }
            case 328: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_NUMPAD8;
            }
            case 329: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_NUMPAD9;
            }
            case 333: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_SUBTRACT;
            }
            case 324: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_NUMPAD4;
            }
            case 325: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_NUMPAD5;
            }
            case 326: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_NUMPAD6;
            }
            case 334: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_ADD;
            }
            case 321: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_NUMPAD1;
            }
            case 322: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_NUMPAD2;
            }
            case 323: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_NUMPAD3;
            }
            case 320: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_NUMPAD0;
            }
            case 330: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_DECIMAL;
            }
            case 302: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_F13;
            }
            case 303: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_F14;
            }
            case 304: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_F15;
            }
            case 305: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_F16;
            }
            case 306: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_F17;
            }
            case 307: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_F18;
            }
            case 308: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_F19;
            }
            case 336: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_NUMPADEQUALS;
            }
            case 335: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_NUMPADENTER;
            }
            case 331: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_DIVIDE;
            }
            case 284: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_PAUSE;
            }
            case 260: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_INSERT;
            }
            case 32: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_SPACE;
            }
            case 345: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_RCONTROL;
            }
            case -100: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_MOUSE1;
            }
            case -99: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_MOUSE2;
            }
            case -98: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_MOUSE3;
            }
            case -97: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_MOUSE4;
            }
            case -96: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_MOUSE5;
            }
            case 266: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_PGUP;
            }
            case 267: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_PGDOWN;
            }
            case 221: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_PG;
            }
            case 283: {
                return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_PRINTSC;
            }
            default: {
                System.err.println("Can't translate key " + n);
            }
            case 0: 
        }
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_NONE;
    }
}
