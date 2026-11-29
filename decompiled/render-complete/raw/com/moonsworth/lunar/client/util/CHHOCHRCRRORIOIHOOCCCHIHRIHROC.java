/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.RHOOCIRCIOICHIOOOCHOIHRRROIIOC;
import java.awt.AWTException;
import java.awt.Image;
import java.awt.SystemTray;
import java.awt.TrayIcon;
import java.io.IOException;
import java.util.function.BooleanSupplier;
import javax.imageio.ImageIO;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public class CHHOCHRCRRORIOIHOOCCCHIHRIHROC {
    private static final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIHHOHIOCRIHCHOCCOOHHORORICCCR;
    private static final Image CHIHHIIIIHHHIICORIRRCRIIICOOCR;

    public CHHOCHRCRRORIOIHOOCCCHIHRIHROC() {
        super();
    }

    public static boolean IOHRRRRRIRHROOIHIIIIROCCOIROIH() {
        return CIHHOHIOCRIHCHOCCOOHHORORICCCR != CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.NONE;
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2, TrayIcon.MessageType messageType) {
        if (CIHHOHIOCRIHCHOCCOOHHORORICCCR != CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.NONE) {
            CHHOCHRCRRORIOIHOOCCCHIHRIHROC.CIHHOHIOCRIHCHOCCOOHHORORICCCR.runner.send(string, string2, messageType);
        }
    }

    @Nullable
    private static Image IRRRIIORIRORRHCORCCIOCICHORRCC() {
        try {
            ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getResourceManager().bridge$getResource(HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "logo/logo-64x64.png"));
            if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO == null) {
                return null;
            }
            return ImageIO.read(iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getInputStream());
        }
        catch (IOException iOException) {
            return null;
        }
    }

    static {
        if (COIRICIRIIORIRCORHOHICHOHHHRHO.ROICCHCIICCCCRRIHCIHHHRHOIIIHC) {
            CIHHOHIOCRIHCHOCCOOHHORORICCCR = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.NONE;
            CHIHHIIIIHHHIICORIRRCRIIICOOCR = null;
        } else {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.NONE;
            Image image = null;
            for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 : CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.values()) {
                if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 == CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.NONE) continue;
                if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.needsIcon) {
                    if (image == null) {
                        image = CHHOCHRCRRORIOIHOOCCCHIHRIHROC.IRRRIIORIRORRHCORCCIOCICHORRCC();
                    }
                    if (image == null) continue;
                }
                if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.tester.getAsBoolean()) continue;
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2;
                break;
            }
            CIHHOHIOCRIHCHOCCOOHHORORICCCR = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
            CHIHHIIIIHHHIICORIRRCRIIICOOCR = CHHOCHRCRRORIOIHOOCCCHIHRIHROC.CIHHOHIOCRIHCHOCCOOHHORORICCCR.needsIcon ? image : null;
        }
    }

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        NONE(false, null, null),
        NOTIFY(false, () -> {
            if (!RHOOCIRCIOICHIOOOCHOIHRRROIIOC.isLinux()) {
                return false;
            }
            try {
                return Runtime.getRuntime().exec(new String[]{"notify-send", "--help", ">", "nil"}).waitFor() == 0;
            }
            catch (Exception exception) {
                return false;
            }
        }, (string, string2, messageType) -> {
            String string3 = switch (messageType) {
                case TrayIcon.MessageType.ERROR -> "critical";
                case TrayIcon.MessageType.WARNING -> "normal";
                default -> "low";
            };
            ProcessBuilder processBuilder = new ProcessBuilder("notify-send", string, string2, "--app-name=Lunar Client", "--urgency=" + string3);
            try {
                processBuilder.start();
            }
            catch (IOException iOException) {
                throw new RuntimeException(iOException);
            }
        }),
        SYSTEM_TRAY(true, SystemTray::isSupported, (string, string2, messageType) -> {
            SystemTray systemTray = SystemTray.getSystemTray();
            TrayIcon trayIcon = new TrayIcon(CHIHHIIIIHHHIICORIRRCRIIICOOCR, "Lunar Client");
            trayIcon.setImageAutoSize(true);
            try {
                systemTray.add(trayIcon);
                trayIcon.displayMessage(string, string2, messageType);
            }
            catch (AWTException aWTException) {
                throw new RuntimeException(aWTException);
            }
        }),
        APPLE_SCRIPT(false, () -> {
            if (!RHOOCIRCIOICHIOOOCHOIHRRROIIOC.isMacos()) {
                return false;
            }
            try {
                Process process = Runtime.getRuntime().exec(new String[]{"osascript", "-?"});
                return process.waitFor() != 2 && process.exitValue() != 0;
            }
            catch (Exception exception) {
                return false;
            }
        }, (string, string2, messageType) -> {
            ProcessBuilder processBuilder = new ProcessBuilder("osascript", "-e", "display notification \"" + string2 + "\" with title \"" + string + "\"");
            try {
                processBuilder.start();
            }
            catch (IOException iOException) {
                throw new RuntimeException(iOException);
            }
        });

        private final boolean needsIcon;
        private final BooleanSupplier tester;
        private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO runner;

        @Generated
        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(boolean bl, BooleanSupplier booleanSupplier, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
            this.needsIcon = bl;
            this.tester = booleanSupplier;
            this.runner = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        }

        static {
        }
    }

    @FunctionalInterface
    private static interface OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        public void send(String var1, String var2, TrayIcon.MessageType var3);
    }
}

