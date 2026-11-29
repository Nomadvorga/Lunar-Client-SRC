/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.apollo.api.request;

import com.lunarclient.apollo.api.ApiRequest;
import com.lunarclient.apollo.api.ApiRequestType;
import com.lunarclient.apollo.api.ApiServiceType;
import com.lunarclient.apollo.api.response.DownloadFileResponse;
import java.nio.file.Path;
import lombok.Generated;

public final class DownloadFileRequest
implements ApiRequest<DownloadFileResponse> {
    private final String url;
    private final Path target;

    @Override
    public ApiServiceType getService() {
        return null;
    }

    @Override
    public ApiRequestType getType() {
        return null;
    }

    @Override
    public String getRoute() {
        return null;
    }

    @Generated
    DownloadFileRequest(String string, Path path) {
        super();
        this.url = string;
        this.target = path;
    }

    @Generated
    public static DownloadFileRequestBuilder builder() {
        return new DownloadFileRequestBuilder();
    }

    @Generated
    public DownloadFileRequestBuilder toBuilder() {
        return new DownloadFileRequestBuilder().url(this.url).target(this.target);
    }

    @Generated
    public String toString() {
        return "DownloadFileRequest(url=" + this.getUrl() + ", target=" + this.getTarget() + ")";
    }

    @Generated
    public String getUrl() {
        return this.url;
    }

    @Generated
    public Path getTarget() {
        return this.target;
    }

    @Generated
    public static class DownloadFileRequestBuilder {
        @Generated
        private String url;
        @Generated
        private Path target;

        @Generated
        DownloadFileRequestBuilder() {
            super();
        }

        @Generated
        public DownloadFileRequestBuilder url(String string) {
            this.url = string;
            return this;
        }

        @Generated
        public DownloadFileRequestBuilder target(Path path) {
            this.target = path;
            return this;
        }

        @Generated
        public DownloadFileRequest build() {
            return new DownloadFileRequest(this.url, this.target);
        }

        @Generated
        public String toString() {
            return "DownloadFileRequest.DownloadFileRequestBuilder(url=" + this.url + ", target=" + this.target + ")";
        }
    }
}

