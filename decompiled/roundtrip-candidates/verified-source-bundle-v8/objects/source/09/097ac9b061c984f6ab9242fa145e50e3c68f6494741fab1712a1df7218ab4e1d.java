/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.FilenameUtils
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.luciad.imageio.webp.WebP;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.RRIRRIHICRHRRHORRCIRIRRCRHHROR;
import com.moonsworth.webosr.handler.FileSystem;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import org.apache.commons.io.FilenameUtils;

public class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
implements FileSystem {
    private static final Set<String> HIHCOCOHIIOCHORCHIIRROHRCOOIHR = Set.of("lunar", "minecraft");
    private final boolean ICIRRHCOOHHCRHCHCRICRHRHOOCCRH;
    private final Set<File> COHHHRRRCOIRIRIOORHHHORHIRICCR = new HashSet<File>();

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(boolean bl) {
        super();
        this.ICIRRHCOOHHCRHCHCRICRHRHOOCCRH = bl;
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IOOHCCOROICHHHOIIOCOOCRCRHHCIO().ifPresent(this.COHHHRRRCOIRIRIOORHHHORHIRICCR::add);
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRHRCORCHIROCORHIRHRCRCOOCOCHH().ifPresent(this.COHHHRRRCOIRIRIOORHHHORHIRICCR::add);
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHHRRIHRIIIORHHRIHICHROCRHORHH().ifPresent(file -> this.COHHHRRRCOIRIRIOORHHHORHIRICCR.add(new File((File)file, "/assets/lunar")));
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCCHRHCHRROCOCICCHIHIROIIHROH().ifPresent(file -> this.COHHHRRRCOIRIRIOORHHHORHIRICCR.add(new File((File)file, "/assets/lunar-jit")));
        this.COHHHRRRCOIRIRIOORHHHORHIRICCR.add(COIRICIRIIORIRCORHOHICHOHHHRHO.CRHCOCOIHROCHHIOOHCOIOHCHHICIR.toFile());
        this.COHHHRRRCOIRIRIOORHHHORHIRICCR.add(COIRICIRIIORIRCORHOHICHOHHHRHO.IOORIOOCORORRHHCHIHOHHRCICHRRR.toFile());
        this.COHHHRRRCOIRIRIOORHHHORHIRICCR.add(OHICCRROROHOORIOHHOIHIHHIRCOHC.ROHIIIIHHROCOIIIOHCIOHRRHRCIHC);
        this.COHHHRRRCOIRIRIOORHHHORHIRICCR.add(OHICCRROROHOORIOHHOIHIHHIRCOHC.COIRIRRHOOOIHCRHCHOCOHOHRIIHCC);
        this.COHHHRRRCOIRIRIOORHHHORHIRICCR.add(COIRICIRIIORIRCORHOHICHOHHHRHO.IIOHCICIOCIHRCIHROOORCCHHIIOCH.toFile());
        this.COHHHRRRCOIRIRIOORHHHORHIRICCR.add(COIRICIRIIORIRCORHOHICHOHHHRHO.OCCHHHCHOCRCROIIIORRROOIHOCHCH.toFile());
        this.COHHHRRRCOIRIRIOORHHHORHIRICCR.add(new File(OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getMcDataDir(), "resourcepacks"));
        this.COHHHRRRCOIRIRIOORHHHORHIRICCR.add(new File(OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getMcDataDir(), "assets"));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public FileSystem.Payload onRequest(String string) {
        try {
            if (string.endsWith(".imgsrc")) {
                return this.CRIHCCHCOROHCHRRHRCRCOHORIIIOI(string);
            }
            File file = this.RHORCCRCIRCRROCOIRCICCOHRIHHCC(string);
            if (file != null && file.isFile() && !string.toLowerCase().endsWith(file.getName().toLowerCase())) {
                int n = string.toLowerCase().replace("\\", "/").indexOf(file.getName().toLowerCase()) + file.getName().length() + 1;
                String string2 = string.substring(n);
                try (ZipFile zipFile = new ZipFile(file);){
                    ZipEntry zipEntry = zipFile.getEntry(string2);
                    if (zipEntry != null) {
                        FileSystem.Payload payload = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, zipFile.getInputStream(zipEntry));
                        return payload;
                    }
                }
            }
            if (file != null && file.exists()) {
                return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, new FileInputStream(file));
            }
            ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = this.RIORCHRIICCIIIRIRCHRCROOCORIIR(string);
            if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO != null) {
                return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getInputStream());
            }
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            throw new RuntimeException(iOException);
        }
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("WebOSR-REQ", (Object)("Attempted to load URL that does not exist: " + string), new Object[0]);
        return new FileSystem.Payload(null, 0, "application/octet-stream", 404);
    }

    private FileSystem.Payload CRIHCCHCOROHCHRRHRCRCOHORIIIOI(String string) {
        String string2 = string.replace("file:///", "").replace(".imgsrc", "");
        String string3 = "IMGSRC-V1\n" + string2;
        ByteBuffer byteBuffer = ByteBuffer.allocateDirect(string3.length()).order(ByteOrder.nativeOrder()).put(string3.getBytes());
        return new FileSystem.Payload(byteBuffer, string3.length(), "text/plain", 200);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public FileSystem.Payload CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, InputStream inputStream) {
        try (BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);){
            String string2 = URLConnection.guessContentTypeFromStream(bufferedInputStream);
            if (string2 == null) {
                string2 = this.OCRROOHRCCRCHCOHCICOIHOHRORCIO(string);
            }
            byte[] byArray = bufferedInputStream.readAllBytes();
            if (this.ICIRRHCOOHHCRHCHCRICRHRHOOCCRH && Objects.equals(string2, "image/webp")) {
                BufferedImage bufferedImage;
                Object object;
                string2 = "image/png";
                ImageReader imageReader = WebP.IMAGE_READER.createReaderInstance("webp");
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    object = ImageIO.createImageInputStream(new ByteArrayInputStream(byArray));
                    try {
                        imageReader.setInput(object, true, true);
                        bufferedImage = imageReader.read(0);
                    }
                    finally {
                        if (object != null) {
                            object.close();
                        }
                    }
                }
                finally {
                    imageReader.dispose();
                }
                if (bufferedImage == null) {
                    com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("WebOSR-REQ", (Object)("Could not load image from " + string), new Object[0]);
                    object = new FileSystem.Payload(null, 0, "application/octet-stream", 500);
                    return object;
                }
                ImageIO.write((RenderedImage)bufferedImage, "PNG", byteArrayOutputStream);
                object = ByteBuffer.allocateDirect(byteArrayOutputStream.size()).order(ByteOrder.nativeOrder()).put(byteArrayOutputStream.toByteArray());
                FileSystem.Payload payload = new FileSystem.Payload((ByteBuffer)object, byteArrayOutputStream.size(), string2, 200);
                return payload;
            }
            ByteBuffer byteBuffer = ByteBuffer.allocateDirect(byArray.length).order(ByteOrder.nativeOrder()).put(byArray);
            FileSystem.Payload payload = new FileSystem.Payload(byteBuffer, byArray.length, string2, 200);
            return payload;
        }
    }

    private String OCRROOHRCCRCHCOHCICOIHOHRORCIO(String string) {
        return RRIRRIHICRHRRHORRCIRIRRCRHHROR.COCRCHCOORIIIORHRRCHIRIOICHORH(string);
    }

    @Override
    public boolean doesResourceExist(String string) {
        try {
            if (string.endsWith(".imgsrc")) {
                return true;
            }
            return this.RHORCCRCIRCRROCOIRCICCOHRIHHCC(string) != null || this.RIORCHRIICCIIIRIRCHRCROOCORIIR(string) != null;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            throw new RuntimeException(iOException);
        }
    }

    private File RHORCCRCIRCRROCOIRCICCOHRIHHCC(String string) {
        File file = new File(string = this.ORHIHRCHRCICCCOHHRIOHIOCIIRRRI(new URL(string).getPath()));
        if (file.isAbsolute() && file.exists()) {
            return file;
        }
        for (File file2 : this.COHHHRRRCOIRIRIOORHHHORHIRICCR) {
            try {
                int n;
                File file3;
                String string2;
                File file4;
                String string3 = string.startsWith("/") ? string.substring(1) : string;
                File file5 = file4 = Files.exists(Path.of(string3, new String[0]), new LinkOption[0]) ? new File(string3) : new File(file2, string);
                if (file4.exists() && (string2 = FilenameUtils.normalize((String)file4.getAbsolutePath())).startsWith(file2.getAbsolutePath())) {
                    return file4;
                }
                if (!file4.getParentFile().isFile() || !(file3 = new File(file2, string3.substring(0, n = string3.toLowerCase().indexOf(file4.getParentFile().getName().toLowerCase()) + file4.getParentFile().getName().length()))).exists() || !file3.isFile()) continue;
                return file3;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        return null;
    }

    private ICOIIRIRRICCHHCCHRIHCHIROCOOHO RIORCHRIICCIIIRIRCHRCROOCORIIR(String string) {
        String string2 = string.replace("file:///", "");
        for (String string3 : HIHCOCOHIIOCHORCHIIRROHRCOOIHR) {
            HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR = HHHIHHHCCHIORIOORIHOICHOORCOOR.create(string3, string2);
            ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getResourceManager().bridge$getResource(hHHIHHHCCHIORIOORIHOICHOORCOOR);
            if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO == null) continue;
            return iCOIIRIRRICCHHCCHRIHCHIROCOOHO;
        }
        return null;
    }

    private String ORHIHRCHRCICCCOHHRIOHIOCIIRRRI(String string) {
        String string2 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getUrl().replaceFirst("file:///", "") + "/";
        if (string.equals(string2)) {
            return string;
        }
        return string.replaceFirst(string2, "");
    }

    static {
    }
}

