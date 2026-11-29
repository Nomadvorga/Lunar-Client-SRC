/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.util.opus.Opus
 */
package com.moonsworth.lunar.client.util.COCIOCRRHIIRIROIHICIROOIIHCHIR;

import com.moonsworth.lunar.client.util.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.util.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.RCIROCCCRORRRCOCCOIRIOIROCIICH;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.sound.sampled.AudioFileFormat;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.sound.sampled.spi.AudioFileReader;
import org.lwjgl.actually3.BufferUtils;
import org.lwjgl.util.opus.Opus;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends AudioFileReader {
    private static final AudioFileFormat.Type ROIOCHRRRCRCCRIHHOOOIHRCRRCOIO = new AudioFileFormat.Type("OGG_OPUS", "opus");
    private static final ExecutorService CHRCCHHOOHHHOOORRORHOOHHRRCHOI = Executors.newCachedThreadPool(runnable -> {
        Thread thread = Executors.defaultThreadFactory().newThread(runnable);
        thread.setDaemon(true);
        thread.setName("OggOpusDecodingThread-" + thread.getId());
        return thread;
    });
    private static final int ROCCOROHCOIOOCICIHCRRIROIOHOCI = 16384;
    private static final int CHIRIOCRRRCOCOROCRICHRHHCROIRO = 262144;
    private static final int ORHCIRCOOHOCCIHIHIOIOCIRHOHHIH = 5760;
    private static final int HCHROIROOHIRIRIRRIICRCHIOOORIO = 8192;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    @Override
    public AudioFileFormat getAudioFileFormat(File file) {
        try (BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));){
            bufferedInputStream.mark(4);
            byte[] byArray = new byte[4];
            if (bufferedInputStream.read(byArray) != 4 || !"OggS".equals(new String(byArray, StandardCharsets.US_ASCII))) {
                throw new UnsupportedAudioFileException("Not an Ogg stream");
            }
            bufferedInputStream.reset();
            int n = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(bufferedInputStream);
            int n2 = 48000;
            AudioFormat audioFormat = new AudioFormat(AudioFormat.Encoding.PCM_SIGNED, n2, 16, n, n * 2, n2, false);
            AudioFileFormat audioFileFormat = new AudioFileFormat(ROIOCHRRRCRCCRIHHOOOIHRCRRCOIO, audioFormat, -1);
            return audioFileFormat;
        }
    }

    private static int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(BufferedInputStream bufferedInputStream) {
        CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO(bufferedInputStream);
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OIRRHROCRHCHIHIHRRIOCCORICHOHR();
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null || cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HICOOCIORRIIRCHRIIHIHCIHOHOICO().isEmpty()) {
            throw new UnsupportedAudioFileException("Empty or invalid Ogg stream (no first page/packets)");
        }
        byte[] byArray = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HICOOCIORRIIRCHRIIHIHCIHOHOICO().get(0);
        if (byArray.length < 19 || byArray[0] != 79 || byArray[1] != 112 || byArray[2] != 117 || byArray[3] != 115 || byArray[4] != 72 || byArray[5] != 101 || byArray[6] != 97 || byArray[7] != 100) {
            throw new UnsupportedAudioFileException("Not an Opus stream (Missing 'OpusHead' signature)");
        }
        int n = byArray[9] & 0xFF;
        if (n == 0 || n > 255) {
            throw new UnsupportedAudioFileException("Invalid channel count in OpusHead: " + n);
        }
        return n;
    }

    @Override
    public AudioInputStream getAudioInputStream(File file) {
        AudioFileFormat audioFileFormat = this.getAudioFileFormat(file);
        AudioFormat audioFormat = audioFileFormat.getFormat();
        int n = audioFormat.getChannels() * (audioFormat.getSampleSizeInBits() / 8) * (int)audioFormat.getSampleRate();
        int n2 = (int)((double)n * 0.2);
        n2 = Math.min(n2, 131072);
        n2 = Math.max(n2, 16384);
        RCIROCCCRORRRCOCCOIRIOIROCIICH rCIROCCCRORRRCOCCOIRIOIROCIICH = new RCIROCCCRORRRCOCCOIRIOIROCIICH(262144, n2);
        CHRCCHHOOHHHOOORRORHOOHHRRCHOI.execute(() -> {
            long l = 0L;
            int n = 0;
            long l2 = 0L;
            try (BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));){
                CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
                CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO(bufferedInputStream);
                IntBuffer intBuffer = BufferUtils.createIntBuffer(1);
                l = Opus.opus_decoder_create((int)((int)audioFormat.getSampleRate()), (int)audioFormat.getChannels(), (IntBuffer)intBuffer);
                if (intBuffer.get(0) != 0) {
                    System.err.println("Opus decoder create failed: " + Opus.opus_strerror((int)intBuffer.get(0)));
                    rCIROCCCRORRRCOCCOIRIOIROCIICH.HOCOCHCHIOIHOCCIHRRIIOORHCRIHC();
                    return;
                }
                ShortBuffer shortBuffer = BufferUtils.createShortBuffer(audioFormat.getChannels() * 5760);
                ByteBuffer byteBuffer = BufferUtils.createByteBuffer(8192);
                ByteBuffer byteBuffer2 = BufferUtils.createByteBuffer(shortBuffer.capacity() * 2);
                byte[] byArray = new byte[byteBuffer2.capacity()];
                boolean bl = false;
                boolean bl2 = false;
                while (!Thread.currentThread().isInterrupted() && !rCIROCCCRORRRCOCCOIRIOIROCIICH.CHOORIHCOROIOIHHHCORRIHRHHHIHI() && (cRRRHIIOROHIIOHRHHHRHOHIHCROHC = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OIRRHROCRHCHIHIHRRIOCCORICHOHR()) != null) {
                    for (byte[] byArray2 : cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HICOOCIORRIIRCHRIIHIHCIHOHOICO()) {
                        if (Thread.currentThread().isInterrupted() || rCIROCCCRORRRCOCCOIRIOIROCIICH.CHOORIHCOROIOIHHHCORRIHRHHHIHI()) break;
                        if (byArray2.length == 0) continue;
                        if (!bl && byArray2.length == 19 && byArray2[0] == 79 && byArray2[1] == 112 && byArray2[2] == 117 && byArray2[3] == 115 && byArray2[4] == 72 && byArray2[5] == 101 && byArray2[6] == 97 && byArray2[7] == 100) {
                            bl = true;
                            n = (byArray2[11] & 0xFF) << 8 | byArray2[10] & 0xFF;
                            continue;
                        }
                        if (bl && !bl2 && byArray2.length >= 8 && byArray2[0] == 79 && byArray2[1] == 112 && byArray2[2] == 117 && byArray2[3] == 115 && byArray2[4] == 84 && byArray2[5] == 97 && byArray2[6] == 103 && byArray2[7] == 115) {
                            bl2 = true;
                            continue;
                        }
                        if (!bl || !bl2) {
                            System.err.println("Warning: Decoding data packet before Opus headers fully processed.");
                            bl = true;
                            bl2 = true;
                        }
                        byteBuffer.clear();
                        if (byArray2.length > byteBuffer.capacity()) {
                            byteBuffer = BufferUtils.createByteBuffer(byArray2.length);
                        }
                        byteBuffer.put(byArray2).flip();
                        shortBuffer.clear();
                        int n2 = Opus.opus_decode((long)l, (ByteBuffer)byteBuffer, (ShortBuffer)shortBuffer, (int)5760, (int)0);
                        if (n2 < 0) {
                            System.err.println("Opus decode error: " + Opus.opus_strerror((int)n2) + " (Code: " + n2 + ")");
                            continue;
                        }
                        if (n2 == 0) continue;
                        int n3 = n2;
                        int n4 = 0;
                        int n5 = n3 * audioFormat.getChannels();
                        if (l2 < (long)n) {
                            long l3 = (long)n - l2;
                            if (l3 >= (long)n3) {
                                l2 += (long)n3;
                                continue;
                            }
                            n4 = (int)l3 * audioFormat.getChannels();
                            l2 = n;
                        }
                        shortBuffer.position(n4);
                        shortBuffer.limit(n5);
                        if (shortBuffer.remaining() <= 0) continue;
                        int n6 = shortBuffer.remaining() * 2;
                        byteBuffer2.clear();
                        byteBuffer2.asShortBuffer().put(shortBuffer);
                        byteBuffer2.limit(n6);
                        if (n6 <= 0) continue;
                        byteBuffer2.get(byArray, 0, n6);
                        rCIROCCCRORRRCOCCOIRIOIROCIICH.write(byArray, 0, n6);
                    }
                    if (!rCIROCCCRORRRCOCCOIRIOIROCIICH.CHOORIHCOROIOIHHHCORRIHRHHHIHI()) continue;
                    break;
                }
            }
            catch (EOFException eOFException) {
            }
            catch (IOException iOException) {
                if (!(rCIROCCCRORRRCOCCOIRIOIROCIICH.CHOORIHCOROIOIHHHCORRIHRHHHIHI() || iOException.getMessage() != null && (iOException.getMessage().contains("Write interrupted") || iOException.getMessage().contains("Stream closed by reader")))) {
                    System.err.println("I/O Exception in Opus decoding thread: " + iOException.getClass().getName() + ": " + iOException.getMessage());
                }
            }
            catch (Exception exception) {
                System.err.println("Unexpected exception in Opus decoding thread: " + exception.getClass().getName() + ": " + exception.getMessage());
                exception.printStackTrace();
            }
            finally {
                if (l != 0L) {
                    Opus.opus_decoder_destroy((long)l);
                }
                rCIROCCCRORRRCOCCOIRIOIROCIICH.HOCOCHCHIOIHOCCIHRRIIOORHCRIHC();
            }
        });
        BufferedInputStream bufferedInputStream = new BufferedInputStream(rCIROCCCRORRRCOCCOIRIOIROCIICH, 16384);
        return new AudioInputStream(bufferedInputStream, audioFormat, -1L);
    }

    @Override
    public AudioFileFormat getAudioFileFormat(InputStream inputStream) {
        throw new UnsupportedAudioFileException("InputStream processing not supported.");
    }

    @Override
    public AudioInputStream getAudioInputStream(InputStream inputStream) {
        throw new UnsupportedAudioFileException("InputStream processing not supported.");
    }

    @Override
    public AudioFileFormat getAudioFileFormat(URL uRL) {
        if (!"file".equalsIgnoreCase(uRL.getProtocol())) {
            throw new UnsupportedAudioFileException("Only file:// URLs are supported.");
        }
        try {
            return this.getAudioFileFormat(new File(uRL.toURI()));
        }
        catch (URISyntaxException uRISyntaxException) {
            throw new IOException("Invalid URL syntax: " + uRISyntaxException.getMessage(), uRISyntaxException);
        }
    }

    @Override
    public AudioInputStream getAudioInputStream(URL uRL) {
        if (!"file".equalsIgnoreCase(uRL.getProtocol())) {
            throw new UnsupportedAudioFileException("Only file:// URLs are supported.");
        }
        try {
            return this.getAudioInputStream(new File(uRL.toURI()));
        }
        catch (URISyntaxException uRISyntaxException) {
            throw new IOException("Invalid URL syntax: " + uRISyntaxException.getMessage(), uRISyntaxException);
        }
    }

    static {
    }
}

