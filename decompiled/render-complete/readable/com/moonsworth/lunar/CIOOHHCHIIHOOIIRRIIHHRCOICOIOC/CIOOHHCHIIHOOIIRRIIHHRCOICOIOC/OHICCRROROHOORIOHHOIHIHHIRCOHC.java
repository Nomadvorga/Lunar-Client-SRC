/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;

public class OHICCRROROHOORIOHHOIHIHHIRCOHC
extends ResponseBody {
    final private ResponseBody HHOOHHCICIICOHRRCORRHIOOCORHII;
    final private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OCRRHOIHRICOCOOCCCCRCRRORRRIRR;
    private BufferedSource IRRRHCCICRHCRIOOCIRHRIHHORHORI;

    public OHICCRROROHOORIOHHOIHIHHIRCOHC(ResponseBody responseBody, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        super();
        this.HHOOHHCICIICOHRRCORRHIOOCORHII = responseBody;
        this.OCRRHOIHRICOCOOCCCCRCRRORRRIRR = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    @Override
    public MediaType contentType() {
        return this.HHOOHHCICIICOHRRCORRHIOOCORHII.contentType();
    }

    @Override
    public long contentLength() {
        return this.HHOOHHCICIICOHRRCORRHIOOCORHII.contentLength();
    }

    @Override
    public BufferedSource source() {
        if (this.IRRRHCCICRHCRIOOCIRHRIHHORHORI == null) {
            this.IRRRHCCICRHCRIOOCIRHRIHHORHORI = Okio.buffer(this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.HHOOHHCICIICOHRRCORRHIOOCORHII.source()));
        }
        return this.IRRRHCCICRHCRIOOCIRHRIHHORHORI;
    }

    private Source CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Source source) {
        return new ForwardingSource(source){
            long OOIRHICIRHHHCOIRRRHIRCHCIOCOII;
            {
                this.OOIRHICIRHHHCOIRRRHIRCHCIOCOII = 0L;
            }

            @Override
            public long read(Buffer buffer, long l) {
                long l2 = super.read(buffer, l);
                this.OOIRHICIRHHHCOIRRRHIRCHCIOCOII += l2 != -1L ? l2 : 0L;
                OHICCRROROHOORIOHHOIHIHHIRCOHC.this.OCRRHOIHRICOCOOCCCCRCRRORRRIRR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(this.OOIRHICIRHHHCOIRRRHIRCHCIOCOII, OHICCRROROHOORIOHHOIHIHHIRCOHC.this.HHOOHHCICIICOHRRCORRHIOOCORHII.contentLength(), l2 == -1L);
                return l2;
            }
        };
    }
}

