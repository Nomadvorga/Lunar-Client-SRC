/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  com.google.common.hash.Hashing
 *  com.google.common.net.MediaType
 *  io.netty.buffer.ByteBuf
 *  io.netty.buffer.ByteBufInputStream
 *  io.netty.buffer.Unpooled
 *  io.netty.handler.codec.base64.Base64
 *  lombok.Generated
 *  org.apache.commons.io.Charsets
 *  org.apache.commons.io.IOUtils
 */
package com.moonsworth.lunar.client.util;

import com.google.common.base.Charsets;
import com.google.common.hash.Hashing;
import com.google.common.net.MediaType;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOIRIOIHHHOOIRICRIOCRORIIOROI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufInputStream;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.base64.Base64;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Optional;
import javax.imageio.ImageIO;
import lombok.Generated;
import org.apache.commons.io.IOUtils;

public final class OIOOOOOHIHOOOCOOOIOHCIIRROHIOI {
    private final static Path IIROHIRRHCHHRHCHICRHCIHORRRROH = COIRICIRIIORIRCORHOHICHOHHHRHO.IHHIRHROHIOOCOOHOCCHORHRIOCORH.resolve("downloaded-images");
    private final static HHHIHHHCCHIORIOORIHOICHOORCOOR CORHIOROOIRRROHIHIRIOHIIRORIHR = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "backgrounds/dirt_background.png");

    public static InputStream RHRIIIOICIOOICOHOIHHIIRORHORIR(BufferedImage bufferedImage) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ImageIO.write((RenderedImage)bufferedImage, "jpeg", byteArrayOutputStream);
        return new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
    }

    public static BufferedImage HRIIORRRCCIIHRRIOHOHHIHROCIOHI(InputStream inputStream) {
        BufferedImage bufferedImage;
        if (inputStream == null) {
            return null;
        }
        try {
            bufferedImage = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(inputStream);
        }
        finally {
            IOUtils.closeQuietly((InputStream)inputStream);
        }
        return bufferedImage;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static Optional<BufferedImage> HRCHIRHHRIHRRHHORORRCCCOHCHIIR(String string) {
        ByteBuf byteBuf = Unpooled.copiedBuffer((CharSequence)string, (Charset)org.apache.commons.io.Charsets.UTF_8);
        ByteBuf byteBuf2 = Base64.decode((ByteBuf)byteBuf);
        try {
            Optional<BufferedImage> optional = Optional.ofNullable(OIOOOOOHIHOOOCOOOIOHCIIRROHIOI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI((InputStream)new ByteBufInputStream(byteBuf2)));
            return optional;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        finally {
            byteBuf.release();
            byteBuf2.release();
        }
        return Optional.empty();
    }

    private static String IIRHIHOIHIOHIRIRCHOICIRHHHCRHR(String string) {
        return Hashing.md5().hashString((CharSequence)string, Charsets.UTF_8).toString();
    }

    public static void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, String string) {
        Path path = IIROHIRRHCHHRHCHICRHCIHORRRROH;
        MediaType mediaType = MediaType.PNG;
        try {
            Files.createDirectories(path, new FileAttribute[0]);
        }
        catch (IOException iOException) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(iOException, "Loading Downloads");
            return;
        }
        String string2 = OIOOOOOHIHOOOCOOOIOHCIIRROHIOI.IIRHIHOIHIOHIRIRCHOICIRHHHCRHR(string);
        Path path2 = path.resolve(string2 + "." + mediaType.subtype());
        OCOIRIOIHHHOOIRICRIOCRORIIOROI oCOIRIOIHHHOOIRICRIOCRORIIOROI = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(path2.toFile(), string, hHHIHHHCCHIORIOORIHOICHOORCOOR, CORHIOROOIRRROHIHIRIOHIIRORIHR);
        oCOIRIOIHHHOOIRICRIOCRORIIOROI.setMimeType(MediaType.PNG);
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getTextureManager().bridge$loadTexture(hHHIHHHCCHIORIOORIHOICHOORCOOR, oCOIRIOIHHHOOIRICRIOCRORIIOROI);
    }

    @Generated
    private OIOOOOOHIHOOOCOOOIOHCIIRROHIOI() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    @Generated
    public static Path CCHIOOHRCORROIHRCRROOOHCIOIOIO() {
        return IIROHIRRHCHHRHCHICRHCIHORRRROH;
    }

    static {
    }
}

