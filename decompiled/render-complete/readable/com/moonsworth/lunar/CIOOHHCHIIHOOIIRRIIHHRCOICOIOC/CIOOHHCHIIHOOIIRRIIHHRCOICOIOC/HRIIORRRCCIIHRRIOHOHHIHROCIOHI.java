/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.Buffer;
import okio.BufferedSink;
import okio.GzipSink;
import okio.Okio;

class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
implements Interceptor {
    HRIIORRRCCIIHRRIOHOHHIHROCIOHI() {
        super();
    }

    @Override
    public Response intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        if (request.body() == null || request.header("Content-Encoding") != null) {
            return chain.proceed(request);
        }
        Request request2 = request.newBuilder().header("Content-Encoding", "gzip").method(request.method(), this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(request.body()))).build();
        return chain.proceed(request2);
    }

    private RequestBody OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(final RequestBody requestBody) {
        final Buffer buffer = new Buffer();
        requestBody.writeTo(buffer);
        return new RequestBody(){

            @Override
            public MediaType contentType() {
                return requestBody.contentType();
            }

            @Override
            public long contentLength() {
                return buffer.size();
            }

            @Override
            public void writeTo(BufferedSink bufferedSink) {
                bufferedSink.write(buffer.snapshot());
            }
        };
    }

    private RequestBody CRRRHIIOROHIIOHRHHHRHOHIHCROHC(final RequestBody requestBody) {
        return new RequestBody(){

            @Override
            public MediaType contentType() {
                return requestBody.contentType();
            }

            @Override
            public long contentLength() {
                return -1L;
            }

            @Override
            public void writeTo(BufferedSink bufferedSink) {
                BufferedSink bufferedSink2 = Okio.buffer(new GzipSink(bufferedSink));
                requestBody.writeTo(bufferedSink2);
                bufferedSink2.close();
            }
        };
    }
}

