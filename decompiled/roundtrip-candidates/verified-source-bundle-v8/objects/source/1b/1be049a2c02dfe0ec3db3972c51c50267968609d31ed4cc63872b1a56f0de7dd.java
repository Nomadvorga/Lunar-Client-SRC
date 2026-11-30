/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.util.CRIHCRIRROOHHOHCCHOCIICHHIRRHR
 *  com.sun.jna.Native
 *  com.sun.jna.Pointer
 *  com.sun.jna.Structure
 *  com.sun.jna.Structure$FieldOrder
 *  com.sun.jna.platform.win32.COM.IUnknown
 *  com.sun.jna.platform.win32.COM.Unknown
 *  com.sun.jna.platform.win32.Guid$GUID
 *  com.sun.jna.platform.win32.WinNT$HANDLE
 *  com.sun.jna.platform.win32.WinNT$HRESULT
 *  com.sun.jna.ptr.IntByReference
 *  com.sun.jna.ptr.PointerByReference
 *  com.sun.jna.win32.StdCallLibrary
 *  com.sun.jna.win32.W32APIOptions
 */
package com.moonsworth.lunar.client.util;

import com.moonsworth.lunar.ichor.util.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.Structure;
import com.sun.jna.platform.win32.COM.IUnknown;
import com.sun.jna.platform.win32.COM.Unknown;
import com.sun.jna.platform.win32.Guid;
import com.sun.jna.platform.win32.WinNT;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.PointerByReference;
import com.sun.jna.win32.StdCallLibrary;
import com.sun.jna.win32.W32APIOptions;
import java.util.Map;

@CRIHCRIRROOHHOHCCHOCIICHHIRRHR
public interface Wasapi {
    public static final int EDataFlow_eRender = 0;
    public static final int ERole_eConsole = 0;
    public static final int AUDCLNT_SHAREMODE_SHARED = 0;
    public static final int AUDCLNT_STREAMFLAGS_LOOPBACK = 131072;
    public static final int AUDCLNT_STREAMFLAGS_EVENTCALLBACK = 262144;
    public static final int CLSCTX_ALL = 23;
    public static final Guid.GUID CLSID_MMDeviceEnumerator = new Guid.GUID("BCDE0395-E52F-467C-8E3D-C4579291692E");
    public static final Guid.GUID IID_IMMDeviceEnumerator = new Guid.GUID("A95664D2-9614-4F35-A746-DE8DB63617E6");
    public static final Guid.GUID IID_IAudioClient = new Guid.GUID("1CB9AD4C-DBFA-4c32-B178-C2F568A703B2");
    public static final Guid.GUID IID_IAudioCaptureClient = new Guid.GUID("C8ADBD64-E71E-48a0-A4DE-185C395CD317");

    static {
    }

    @CRIHCRIRROOHHOHCCHOCIICHHIRRHR
    public static class IAudioCaptureClient
    extends Unknown
    implements IUnknown {
        public IAudioCaptureClient(Pointer pointer) {
            super(pointer);
        }

        public WinNT.HRESULT GetBuffer(PointerByReference pointerByReference, IntByReference intByReference, IntByReference intByReference2, Pointer pointer, Pointer pointer2) {
            return new WinNT.HRESULT(this._invokeNativeInt(3, new Object[]{this.getPointer(), pointerByReference, intByReference, intByReference2, pointer, pointer2}));
        }

        public WinNT.HRESULT ReleaseBuffer(int n) {
            return new WinNT.HRESULT(this._invokeNativeInt(4, new Object[]{this.getPointer(), n}));
        }

        public WinNT.HRESULT GetNextPacketSize(IntByReference intByReference) {
            return new WinNT.HRESULT(this._invokeNativeInt(5, new Object[]{this.getPointer(), intByReference}));
        }
    }

    @CRIHCRIRROOHHOHCCHOCIICHHIRRHR
    public static class IAudioClient
    extends Unknown
    implements IUnknown {
        public IAudioClient(Pointer pointer) {
            super(pointer);
        }

        public WinNT.HRESULT Initialize(int n, int n2, long l, long l2, Pointer pointer, Guid.GUID gUID) {
            return new WinNT.HRESULT(this._invokeNativeInt(3, new Object[]{this.getPointer(), n, n2, l, l2, pointer, gUID}));
        }

        public WinNT.HRESULT GetBufferSize(IntByReference intByReference) {
            return new WinNT.HRESULT(this._invokeNativeInt(4, new Object[]{this.getPointer(), intByReference}));
        }

        public WinNT.HRESULT GetMixFormat(PointerByReference pointerByReference) {
            return new WinNT.HRESULT(this._invokeNativeInt(8, new Object[]{this.getPointer(), pointerByReference}));
        }

        public WinNT.HRESULT Start() {
            return new WinNT.HRESULT(this._invokeNativeInt(10, new Object[]{this.getPointer()}));
        }

        public WinNT.HRESULT Stop() {
            return new WinNT.HRESULT(this._invokeNativeInt(11, new Object[]{this.getPointer()}));
        }

        public WinNT.HRESULT SetEventHandle(WinNT.HANDLE hANDLE) {
            return new WinNT.HRESULT(this._invokeNativeInt(13, new Object[]{this.getPointer(), hANDLE}));
        }

        public WinNT.HRESULT GetService(Guid.GUID gUID, PointerByReference pointerByReference) {
            return new WinNT.HRESULT(this._invokeNativeInt(14, new Object[]{this.getPointer(), gUID, pointerByReference}));
        }
    }

    @CRIHCRIRROOHHOHCCHOCIICHHIRRHR
    public static class IMMDevice
    extends Unknown
    implements IUnknown {
        public IMMDevice(Pointer pointer) {
            super(pointer);
        }

        public WinNT.HRESULT Activate(Guid.GUID gUID, int n, Pointer pointer, PointerByReference pointerByReference) {
            return new WinNT.HRESULT(this._invokeNativeInt(3, new Object[]{this.getPointer(), gUID, n, pointer, pointerByReference}));
        }
    }

    @CRIHCRIRROOHHOHCCHOCIICHHIRRHR
    public static class IMMDeviceEnumerator
    extends Unknown
    implements IUnknown {
        public IMMDeviceEnumerator(Pointer pointer) {
            super(pointer);
        }

        public WinNT.HRESULT GetDefaultAudioEndpoint(int n, int n2, PointerByReference pointerByReference) {
            return new WinNT.HRESULT(this._invokeNativeInt(4, new Object[]{this.getPointer(), n, n2, pointerByReference}));
        }
    }

    @Structure.FieldOrder(value={"wFormatTag", "nChannels", "nSamplesPerSec", "nAvgBytesPerSec", "nBlockAlign", "wBitsPerSample", "cbSize"})
    @CRIHCRIRROOHHOHCCHOCIICHHIRRHR
    public static class WAVEFORMATEX
    extends Structure {
        public short wFormatTag;
        public short nChannels;
        public int nSamplesPerSec;
        public int nAvgBytesPerSec;
        public short nBlockAlign;
        public short wBitsPerSample;
        public short cbSize;

        public WAVEFORMATEX(Pointer pointer) {
            super(pointer);
            this.read();
        }
    }

    @CRIHCRIRROOHHOHCCHOCIICHHIRRHR
    public static interface Kernel32
    extends StdCallLibrary {
        public static final Kernel32 INSTANCE = (Kernel32)Native.load((String)"kernel32", Kernel32.class, (Map)W32APIOptions.UNICODE_OPTIONS);

        public WinNT.HANDLE CreateEvent(Pointer var1, boolean var2, boolean var3, String var4);

        public int WaitForSingleObject(WinNT.HANDLE var1, int var2);

        public boolean CloseHandle(WinNT.HANDLE var1);

        static {
        }
    }
}

