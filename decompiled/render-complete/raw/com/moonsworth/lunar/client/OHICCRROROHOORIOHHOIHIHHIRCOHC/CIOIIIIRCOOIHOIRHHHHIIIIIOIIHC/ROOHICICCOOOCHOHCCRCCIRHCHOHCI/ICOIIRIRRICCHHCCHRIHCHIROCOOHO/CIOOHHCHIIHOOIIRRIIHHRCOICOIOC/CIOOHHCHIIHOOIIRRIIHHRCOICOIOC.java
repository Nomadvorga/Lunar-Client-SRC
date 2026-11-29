/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int n, int n2) {
        for (int i = 0; i < n; ++i) {
            int n3 = i * n2 * 4;
            float f = byteBuffer.getFloat(n3);
            float f2 = n2 > 1 ? byteBuffer.getFloat(n3 + 4) : f;
            float f3 = 0.5f * (f + f2);
            short s2 = (short)Math.max(Math.min(f3 * 32767.0f, 32767.0f), -32768.0f);
            byteBuffer2.putShort(s2);
        }
        byteBuffer2.flip();
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, float f, float f2, int n, int n2) {
        byte[] byArray = new byte[byteBuffer.limit()];
        byteBuffer.get(byArray);
        boolean bl = byteBuffer.order() == ByteOrder.BIG_ENDIAN;
        AudioFormat audioFormat = new AudioFormat(f, 16, n, true, bl);
        AudioFormat audioFormat2 = new AudioFormat(f2, 16, n, true, bl);
        if (!AudioSystem.isConversionSupported(audioFormat2, audioFormat)) {
            throw new IllegalArgumentException("Audio conversion not supported from " + f + "Hz to " + f2 + "Hz");
        }
        try (ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
             ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();){
            int n3;
            AudioInputStream audioInputStream = new AudioInputStream(byteArrayInputStream, audioFormat, byArray.length / audioFormat.getFrameSize());
            AudioInputStream audioInputStream2 = AudioSystem.getAudioInputStream(audioFormat2, audioInputStream);
            byte[] byArray2 = new byte[4096];
            while ((n3 = audioInputStream2.read(byArray2)) != -1) {
                byteArrayOutputStream.write(byArray2, 0, n3);
            }
            audioInputStream2.close();
            byte[] byArray3 = byteArrayOutputStream.toByteArray();
            if (byArray3.length >= n2) {
                byteBuffer2.put(byArray3, byArray3.length - n2, n2);
            } else {
                byteBuffer2.put(byArray3);
                for (int i = byArray3.length; i < n2; ++i) {
                    byteBuffer2.put((byte)0);
                }
            }
            byteBuffer2.flip();
        }
        catch (IOException iOException) {
            throw new RuntimeException("IOException during in-memory audio resampling", iOException);
        }
    }
}

