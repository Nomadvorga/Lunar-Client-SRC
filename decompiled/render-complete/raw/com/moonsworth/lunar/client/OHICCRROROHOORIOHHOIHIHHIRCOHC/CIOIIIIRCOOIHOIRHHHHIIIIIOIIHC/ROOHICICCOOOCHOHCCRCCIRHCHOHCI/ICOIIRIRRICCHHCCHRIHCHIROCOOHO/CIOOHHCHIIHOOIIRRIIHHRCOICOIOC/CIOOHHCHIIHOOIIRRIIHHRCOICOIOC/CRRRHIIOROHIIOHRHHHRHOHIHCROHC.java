/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sun.jna.Pointer
 *  com.sun.jna.platform.win32.Guid
 *  com.sun.jna.platform.win32.Guid$GUID
 *  com.sun.jna.platform.win32.Ole32
 *  com.sun.jna.platform.win32.WinNT
 *  com.sun.jna.platform.win32.WinNT$HANDLE
 *  com.sun.jna.platform.win32.WinNT$HRESULT
 *  com.sun.jna.ptr.IntByReference
 *  com.sun.jna.ptr.PointerByReference
 *  org.lwjgl.util.opus.Opus
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.Wasapi;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Guid;
import com.sun.jna.platform.win32.Ole32;
import com.sun.jna.platform.win32.WinNT;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.PointerByReference;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import java.util.Objects;
import org.lwjgl.actually3.BufferUtils;
import org.lwjgl.util.opus.Opus;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    private static final com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CCICOHCHIOOHIIRRIIIIHOIRHCRCIC = com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.MONO16;
    private final Wasapi.IMMDeviceEnumerator IROHOHIOHIHHHCRRCOHHOCHOCRCIIH;
    private final Wasapi.IMMDevice CRROOICCIIRCRHOIOCCCIHRHCHHIRH;
    private final Wasapi.IAudioClient CROOIRCIRIHCRHCRCORHORCIHIHRIO;
    private final Wasapi.IAudioCaptureClient OIHHRIRHHHRCCIROIHCHRCHOHOHRII;
    private final WinNT.HANDLE RHIRHICCHHOOIIIIHCIORCHCHICIRI;
    private final Pointer ROOHIIOHICOHHCICCCIRCORRCOOOHO;
    private final Wasapi.WAVEFORMATEX HRCIIOCORCOROCCHOHCICIRRCCOIRH;
    private final boolean CHRRRCCORIIHIIIHIIHOHHRRCOOHOH;
    private WinNT.HRESULT IIHICOICOHHHIRIHOOCOHIHRIIRHCR = Ole32.INSTANCE.CoInitializeEx(null, 2);

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
        if (Objects.equals(this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR, WinNT.S_OK)) {
            this.CHRRRCCORIIHIIIHIIHOHHRRCOOHOH = true;
        } else if (Objects.equals(this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR, WinNT.S_FALSE)) {
            this.CHRRRCCORIIHIIIHIIHOHHRRCOOHOH = false;
        } else {
            throw new RuntimeException("CoInitializeEx failed with HRESULT: 0x" + Long.toHexString(this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR.longValue()));
        }
        this.RHIRHICCHHOOIIIIHCIORCHCHICIRI = Wasapi.Kernel32.INSTANCE.CreateEvent(null, false, false, null);
        if (this.RHIRHICCHHOOIIIIHCIORCHCHICIRI == null || this.RHIRHICCHHOOIIIIHCIORCHCHICIRI.getPointer() == null) {
            throw new RuntimeException("Unable to create event.");
        }
        PointerByReference pointerByReference = new PointerByReference();
        this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR = Ole32.INSTANCE.CoCreateInstance(Wasapi.CLSID_MMDeviceEnumerator, null, 23, Wasapi.IID_IMMDeviceEnumerator, pointerByReference);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR, "CoCreateInstance");
        this.IROHOHIOHIHHHCRRCOHHOCHOCRCIIH = new Wasapi.IMMDeviceEnumerator(pointerByReference.getValue());
        PointerByReference pointerByReference2 = new PointerByReference();
        this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR = this.IROHOHIOHIHHHCRRCOHHOCHOCRCIIH.GetDefaultAudioEndpoint(0, 0, pointerByReference2);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR, "GetDefaultAudioEndpoint");
        this.CRROOICCIIRCRHOIOCCCIHRHCHHIRH = new Wasapi.IMMDevice(pointerByReference2.getValue());
        PointerByReference pointerByReference3 = new PointerByReference();
        this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR = this.CRROOICCIIRCRHOIOCCCIHRHCHHIRH.Activate(Wasapi.IID_IAudioClient, 23, null, pointerByReference3);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR, "Activate");
        this.CROOIRCIRIHCRHCRCORHORCIHIHRIO = new Wasapi.IAudioClient(pointerByReference3.getValue());
        PointerByReference pointerByReference4 = new PointerByReference();
        this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR = this.CROOIRCIRIHCRHCRCORHORCIHIHRIO.GetMixFormat(pointerByReference4);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR, "GetMixFormat");
        this.ROOHIIOHICOHHCICCCIRCORRCOOOHO = pointerByReference4.getValue();
        this.HRCIIOCORCOROCCHOHCICIRRCCOIRH = new Wasapi.WAVEFORMATEX(this.ROOHIIOHICOHHCICCCIRCORRCOOOHO);
        this.HRCIIOCORCOROCCHOHCICIRRCCOIRH.read();
        int n = 393216;
        this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR = this.CROOIRCIRIHCRHCRCORHORCIHIHRIO.Initialize(0, n, 0L, 0L, this.ROOHIIOHICOHHCICCCIRCORRCOOOHO, (Guid.GUID)Guid.IID_NULL);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR, "Initialize");
        IntByReference intByReference = new IntByReference();
        this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR = this.CROOIRCIRIHCRHCRCORHORCIHIHRIO.GetBufferSize(intByReference);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR, "GetBufferSize");
        this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR = this.CROOIRCIRIHCRHCRCORHORCIHIHRIO.SetEventHandle(this.RHIRHICCHHOOIIIIHCIORCHCHICIRI);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR, "SetEventHandle");
        PointerByReference pointerByReference5 = new PointerByReference();
        this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR = this.CROOIRCIRIHCRHCRCORHORCIHIHRIO.GetService(Wasapi.IID_IAudioCaptureClient, pointerByReference5);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR, "GetService");
        this.OIHHRIRHHHRCCIROIHCHRCHOHOHRII = new Wasapi.IAudioCaptureClient(pointerByReference5.getValue());
        this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.IRRRHCCICRHCRIOOCIRHRIHHORHORI(CCICOHCHIOOHIIRRIIIIHOIRHCRCIC.getChannels());
        this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.OCRRHOIHRICOCOOCCCCRCRRORRRIRR(Math.min(48000, this.HRCIIOCORCOROCCHOHCICIRRCCOIRH.nSamplesPerSec));
        this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.setFrameSize((int)((double)this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.getFrequency() * 0.02));
        this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.OOIRHICIRHHHCOIRRRHIRCHCIOCOII(CCICOHCHIOOHIIRRIIIIHOIRHCRCIC.getBytesPerSample());
        this.ORRCIOCIOHHICHOHCHOIIRRICCHOCR();
    }

    @Override
    public void start() {
        int n = this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.getFrameSize() * this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.getChannels();
        int n2 = n * this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.getBytesPerSample();
        ByteBuffer byteBuffer = BufferUtils.createByteBuffer(n2).order(ByteOrder.LITTLE_ENDIAN);
        ByteBuffer byteBuffer2 = BufferUtils.createByteBuffer(n2).order(ByteOrder.LITTLE_ENDIAN);
        byte[] byArray = new byte[n2];
        double d = (double)this.HRCIIOCORCOROCCHOHCICIRRCCOIRH.nSamplesPerSec / (double)this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.getFrequency();
        int n3 = (int)((double)(this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.getFrameSize() * this.HRCIIOCORCOROCCHOHCICIRRCCOIRH.nChannels * this.HRCIIOCORCOROCCHOHCICIRRCCOIRH.wBitsPerSample) / 8.0 * d);
        ByteBuffer byteBuffer3 = BufferUtils.createByteBuffer(n3).order(ByteOrder.LITTLE_ENDIAN);
        ByteBuffer byteBuffer4 = BufferUtils.createByteBuffer(n3).order(ByteOrder.LITTLE_ENDIAN);
        ShortBuffer shortBuffer = byteBuffer.asShortBuffer();
        ByteBuffer byteBuffer5 = ByteBuffer.allocate(n3 * 3).order(ByteOrder.LITTLE_ENDIAN);
        this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR = this.CROOIRCIRIHCRHCRCORHORCIHIHRIO.Start();
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR, "Start");
        this.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                int n2 = Wasapi.Kernel32.INSTANCE.WaitForSingleObject(this.RHIRHICCHHOOIIIIHCIORCHCHICIRI, 2000);
                if (n2 != 0) continue;
                IntByReference intByReference = new IntByReference();
                this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR = this.OIHHRIRHHHRCCIROIHCHRCHOHOHRII.GetNextPacketSize(intByReference);
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR, "GetNextPacketSize");
                while (intByReference.getValue() > 0) {
                    PointerByReference pointerByReference = new PointerByReference();
                    IntByReference intByReference2 = new IntByReference();
                    IntByReference intByReference3 = new IntByReference();
                    this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR = this.OIHHRIRHHHRCCIROIHCHRCHOHOHRII.GetBuffer(pointerByReference, intByReference2, intByReference3, null, null);
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR, "GetBuffer");
                    int n3 = intByReference2.getValue();
                    int n4 = n3 * this.HRCIIOCORCOROCCHOHCICIRRCCOIRH.nBlockAlign;
                    if (n4 > 0) {
                        byte[] byArray2 = pointerByReference.getValue().getByteArray(0L, n4);
                        if (!this.CCHRRIRROICCRCOCOICCORHRHORIHR()) {
                            byteBuffer5.put(byArray2);
                        }
                        try {
                            while (byteBuffer5.position() >= n3) {
                                byteBuffer5.flip();
                                byteBuffer4.clear().put(byteBuffer5.array(), 0, n3).flip();
                                byteBuffer5.position(n3).compact();
                                if (this.HRCIIOCORCOROCCHOHCICIRRCCOIRH.wBitsPerSample == 32) {
                                    byteBuffer3.clear().put(byteBuffer4).flip();
                                    byteBuffer4.clear();
                                    CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(byteBuffer3, byteBuffer4, (int)((double)this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.getFrameSize() * d), this.HRCIIOCORCOROCCHOHCICIRRCCOIRH.nChannels);
                                }
                                if (this.HRCIIOCORCOROCCHOHCICIRRCCOIRH.nSamplesPerSec != this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.getFrequency()) {
                                    byteBuffer3.clear().put(byteBuffer4).flip();
                                    byteBuffer4.clear();
                                    CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(byteBuffer3, byteBuffer4, this.HRCIIOCORCOROCCHOHCICIRRCCOIRH.nSamplesPerSec, this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.getFrequency(), this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.getChannels(), this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.getFrameSize() * this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.getBytesPerSample());
                                }
                                byteBuffer.clear().put(byteBuffer4).flip();
                                byteBuffer2.clear();
                                int n5 = Opus.opus_encode((long)this.CORHIORRRIHIIIHIHCIRHOCHHRRICC, (ShortBuffer)shortBuffer, (int)this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.getFrameSize(), (ByteBuffer)byteBuffer2);
                                byteBuffer2.get(byArray, 0, n5);
                                for (DataOutputStream dataOutputStream : this.IHCHIHCIHRIIHROORIIIOCHHCCROHO) {
                                    RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(dataOutputStream, n5);
                                    dataOutputStream.write(byArray, 0, n5);
                                }
                            }
                        }
                        catch (IOException iOException) {
                            com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(iOException, "Rewind");
                        }
                    }
                    this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR = this.OIHHRIRHHHRCCIROIHCHRCHOHOHRII.ReleaseBuffer(intByReference2.getValue());
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR, "ReleaseBuffer");
                    this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR = this.OIHHRIRHHHRCCIROIHCHRCHOHOHRII.GetNextPacketSize(intByReference);
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.IIHICOICOHHHIRIHOOCOHIHRIIRHCR, "GetNextPacketSize");
                }
            }
        });
    }

    @Override
    public void stop() {
        super.stop();
        if (this.CROOIRCIRIHCRHCRCORHORCIHIHRIO != null) {
            this.CROOIRCIRIHCRHCRCORHORCIHIHRIO.Stop();
        }
        if (this.OIHHRIRHHHRCCIROIHCHRCHOHOHRII != null) {
            this.OIHHRIRHHHRCCIROIHCHRCHOHOHRII.Release();
        }
        if (this.CROOIRCIRIHCRHCRCORHORCIHIHRIO != null) {
            this.CROOIRCIRIHCRHCRCORHORCIHIHRIO.Release();
        }
        if (this.CRROOICCIIRCRHOIOCCCIHRHCHHIRH != null) {
            this.CRROOICCIIRCRHOIOCCCIHRHCHHIRH.Release();
        }
        if (this.IROHOHIOHIHHHCRRCOHHOCHOCRCIIH != null) {
            this.IROHOHIOHIHHHCRRCOHHOCHOCRCIIH.Release();
        }
        if (this.RHIRHICCHHOOIIIIHCIORCHCHICIRI != null) {
            Wasapi.Kernel32.INSTANCE.CloseHandle(this.RHIRHICCHHOOIIIIHCIORCHCHICIRI);
        }
        if (this.ROOHIIOHICOHHCICCCIRCORRCOOOHO != null) {
            Ole32.INSTANCE.CoTaskMemFree(this.ROOHIIOHICOHHCICCCIRCORRCOOOHO);
        }
        if (this.CHRRRCCORIIHIIIHIIHOHHRRCOOHOH) {
            Ole32.INSTANCE.CoUninitialize();
        }
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(WinNT.HRESULT hRESULT, String string) {
        if (!Objects.equals(hRESULT, WinNT.S_OK)) {
            throw new RuntimeException("Function " + string + " failed with HRESULT: 0x" + Long.toHexString(hRESULT.longValue()));
        }
    }

    static {
    }
}

