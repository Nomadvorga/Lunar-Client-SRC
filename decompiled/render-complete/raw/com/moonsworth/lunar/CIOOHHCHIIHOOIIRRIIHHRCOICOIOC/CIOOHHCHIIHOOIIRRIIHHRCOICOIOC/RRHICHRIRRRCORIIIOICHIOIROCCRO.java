/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.ForwardingSink;
import okio.Okio;
import okio.Sink;

public class RRHICHRIRRRCORIIIOICHIOIROCCRO
extends RequestBody {
    private final RequestBody IICCRHRCRICCROHHHHHIOHIHICHCRH;
    private final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HHIICOHCRCHCOHRCRHHROHRRRIRCCC;

    public RRHICHRIRRRCORIIIOICHIOIROCCRO(RequestBody requestBody, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        super();
        this.IICCRHRCRICCROHHHHHIOHIHICHCRH = requestBody;
        this.HHIICOHCRCHCOHRCRHHROHRRRIRCCC = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    @Override
    public MediaType contentType() {
        return this.IICCRHRCRICCROHHHHHIOHIHICHCRH.contentType();
    }

    @Override
    public long contentLength() {
        return this.IICCRHRCRICCROHHHHHIOHIHICHCRH.contentLength();
    }

    @Override
    public void writeTo(BufferedSink bufferedSink) {
        BufferedSink bufferedSink2 = Okio.buffer(this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(bufferedSink));
        this.IICCRHRCRICCROHHHHHIOHIHICHCRH.writeTo(bufferedSink2);
        bufferedSink2.flush();
    }

    private Sink CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Sink sink) {
        return new ForwardingSink(sink){
            long bytesWritten;
            long contentLength;
            {
                this.bytesWritten = 0L;
                this.contentLength = 0L;
            }

            @Override
            public void write(Buffer buffer, long l) {
                super.write(buffer, l);
                if (this.contentLength == 0L) {
                    this.contentLength = RRHICHRIRRRCORIIIOICHIOIROCCRO.this.contentLength();
                }
                this.bytesWritten += l;
                RRHICHRIRRRCORIIIOICHIOIROCCRO.this.HHIICOHCRCHCOHRCRHHROHRRRIRCCC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.bytesWritten, this.contentLength, this.bytesWritten == this.contentLength);
            }
        };
    }
}

