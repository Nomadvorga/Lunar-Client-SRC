/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.io.Files
 *  lombok.Generated
 *  org.apache.commons.io.FileUtils
 */
package com.moonsworth.lunar.client.util;

import com.google.common.io.Files;
import com.luciad.imageio.webp.WebP;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.ComponentColorModel;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import lombok.Generated;
import org.apache.commons.io.FileUtils;
import org.jetbrains.annotations.Nullable;

public final class RCIHRICOHHRRCHICIICHOHCCIROROH {
    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static BufferedImage CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(InputStream inputStream, @Nullable File file) {
        BufferedImage bufferedImage;
        block27: {
            bufferedImage = null;
            if (file != null) {
                if (inputStream != null) {
                    FileUtils.copyInputStreamToFile((InputStream)inputStream, (File)file);
                }
                if ("webp".equals(Files.getFileExtension((String)file.getName()))) {
                    ImageReader imageReader = null;
                    try (ImageInputStream imageInputStream = ImageIO.createImageInputStream(file);){
                        imageReader = WebP.IMAGE_READER.createReaderInstance("webp");
                        imageReader.setInput(imageInputStream, true, true);
                        bufferedImage = imageReader.read(0);
                        break block27;
                    }
                    finally {
                        if (imageReader != null) {
                            imageReader.dispose();
                        }
                    }
                }
                bufferedImage = ImageIO.read(file);
            } else {
                block28: {
                    if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 15 || inputStream instanceof BufferedInputStream || inputStream instanceof ImageInputStream || inputStream instanceof FileInputStream) {
                        ImageInputStream imageInputStream = ImageIO.createImageInputStream(inputStream);
                        if (WebP.IMAGE_READER.canDecodeInput(imageInputStream)) {
                            ImageReader imageReader = null;
                            try (ImageInputStream imageInputStream2 = imageInputStream;){
                                imageReader = WebP.IMAGE_READER.createReaderInstance("webp");
                                imageReader.setInput(imageInputStream, true, true);
                                bufferedImage = imageReader.read(0);
                                break block28;
                            }
                            finally {
                                if (imageReader != null) {
                                    imageReader.dispose();
                                }
                            }
                        }
                        bufferedImage = ImageIO.read(imageInputStream);
                    }
                }
                if (bufferedImage == null) {
                    bufferedImage = ImageIO.read(inputStream);
                }
            }
        }
        return bufferedImage;
    }

    public static int[] CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(BufferedImage bufferedImage, int n, int n2, int n3, int n4, int[] nArray, int n5, int n6) {
        int n7 = n5;
        int n8 = bufferedImage.getRaster().getNumBands();
        int n9 = bufferedImage.getRaster().getDataBuffer().getDataType();
        Object[] objectArray = switch (n9) {
            case 0 -> new byte[n8];
            case 1 -> (Object[])new short[n8];
            case 3 -> (Object[])new int[n8];
            case 4 -> (Object[])new float[n8];
            case 5 -> (Object[])new double[n8];
            default -> throw new IllegalArgumentException("Unknown data buffer type: " + n9);
        };
        if (nArray == null) {
            nArray = new int[n5 + n4 * n6];
        }
        int n10 = n2;
        while (n10 < n2 + n4) {
            int n11 = n7;
            for (int i = n; i < n + n3; ++i) {
                Object object = bufferedImage.getRaster().getDataElements(i, n10, objectArray);
                int n12 = bufferedImage.getColorModel().getAlpha(object) << 24 | bufferedImage.getColorModel().getBlue(object) << 16 | bufferedImage.getColorModel().getGreen(object) << 8 | bufferedImage.getColorModel().getRed(object) << 0;
                nArray[n11++] = n12;
            }
            ++n10;
            n7 += n6;
        }
        return nArray;
    }

    public static BufferedImage HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(BufferedImage bufferedImage) {
        int n = bufferedImage.getWidth();
        int n2 = bufferedImage.getHeight();
        ColorModel colorModel = bufferedImage.getColorModel();
        int[] nArray = new int[n * n2];
        if (colorModel.getNumColorComponents() == 1 && colorModel.getColorSpace() != null && colorModel.getColorSpace().getType() == 6) {
            for (int i = 0; i < n2; ++i) {
                for (int j = 0; j < n; ++j) {
                    int n3 = bufferedImage.getRaster().getSample(j, i, 0);
                    int n4 = colorModel.hasAlpha() ? bufferedImage.getRaster().getSample(j, i, 1) : 255;
                    nArray[j + i * n] = n4 << 24 | n3 << 16 | n3 << 8 | n3;
                }
            }
        } else {
            if (colorModel.hasAlpha() && colorModel.isAlphaPremultiplied() && colorModel instanceof ComponentColorModel) {
                bufferedImage = new BufferedImage(colorModel, bufferedImage.getRaster(), false, null);
                colorModel = bufferedImage.getColorModel();
            }
            Object object = null;
            int n5 = 0;
            for (int i = 0; i < n2; ++i) {
                for (int j = 0; j < n; ++j) {
                    object = bufferedImage.getRaster().getDataElements(j, i, object);
                    nArray[n5++] = OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION > 5 ? colorModel.getAlpha(object) << 24 | colorModel.getBlue(object) << 16 | colorModel.getGreen(object) << 8 | colorModel.getRed(object) : colorModel.getAlpha(object) << 24 | colorModel.getRed(object) << 16 | colorModel.getGreen(object) << 8 | colorModel.getBlue(object);
                }
            }
        }
        bufferedImage = new BufferedImage(n, n2, 2);
        bufferedImage.setRGB(0, 0, n, n2, nArray, 0, n);
        return bufferedImage;
    }

    @Nullable
    public static BufferedImage RRRHHRIRCHOHIRORRCRCHIROOHCHRO(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR) {
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getResourceManager().bridge$getResource(hHHIHHHCCHIORIOORIHOICHOORCOOR);
        if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO != null) {
            BufferedImage bufferedImage;
            block9: {
                InputStream inputStream = iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getInputStream();
                try {
                    bufferedImage = ImageIO.read(inputStream);
                    if (inputStream == null) break block9;
                }
                catch (Throwable throwable) {
                    try {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            }
                            catch (Throwable throwable2) {
                                throwable.addSuppressed(throwable2);
                            }
                        }
                        throw throwable;
                    }
                    catch (IOException iOException) {
                        // empty catch block
                    }
                }
                inputStream.close();
            }
            return bufferedImage;
        }
        return null;
    }

    @Generated
    private RCIHRICOHHRRCHICIICHOHCCIROROH() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

