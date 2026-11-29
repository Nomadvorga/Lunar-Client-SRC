/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 */
package com.moonsworth.lunar.client.util;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.image.BufferedImage;
import org.apache.commons.lang3.StringUtils;

public class HCOOHOOCIIIHOICIOCHCOCCOIIIIIH {
    public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH() {
        super();
    }

    public static String ORRCRRRRIHOORHIHIOCRRCHIHOCCHI() {
        if (COIRICIRIIORIRCORHOHICHOHHHRHO.ROICCHCIICCCCRRIHCIHHHRHOIIIHC) {
            return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OICHCOHRIHROHHICHRHIIOOHCIIOIH().OCOORRHHHHCRHCIRCCHCCCORCRRRHO();
        }
        try {
            Transferable transferable = Toolkit.getDefaultToolkit().getSystemClipboard().getContents(null);
            if (transferable != null && transferable.isDataFlavorSupported(DataFlavor.stringFlavor)) {
                return (String)transferable.getTransferData(DataFlavor.stringFlavor);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return "";
    }

    public static void HRRRRRORHOHOHHHROCOIOOIIOHICCR(String string) {
        if (!StringUtils.isEmpty((CharSequence)string)) {
            if (COIRICIRIIORIRCORHOHICHOHHHRHO.ROICCHCIICCCCRRIHCIHHHRHOIIIHC) {
                OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OICHCOHRIHROHHICHRHIIOOHCIIOIH().HCHOROIRRCCORHROCICIRIIROCHCHR(string);
                return;
            }
            try {
                StringSelection stringSelection = new StringSelection(string);
                Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    public static void COCIOCRRHIIRIROIHICIROOIIHCHIR(BufferedImage bufferedImage) {
        if (!COIRICIRIIORIRCORHOHICHOHHHRHO.ROICCHCIICCCCRRIHCIHHHRHOIIIHC) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(bufferedImage);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, null);
        }
    }

    private static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements Transferable {
        private final Image HCCRICOCCCIIRCRRHRCIORORCROOHH;

        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Image image) {
            super();
            this.HCCRICOCCCIIRCRRHRCIORORCROOHH = image;
        }

        @Override
        public DataFlavor[] getTransferDataFlavors() {
            return new DataFlavor[]{DataFlavor.imageFlavor};
        }

        @Override
        public boolean isDataFlavorSupported(DataFlavor dataFlavor) {
            return DataFlavor.imageFlavor == dataFlavor;
        }

        @Override
        public Object getTransferData(DataFlavor dataFlavor) {
            if (DataFlavor.imageFlavor != dataFlavor) {
                throw new UnsupportedFlavorException(dataFlavor);
            }
            return this.HCCRICOCCCIIRCRRHRCIORORCROOHH;
        }
    }
}

