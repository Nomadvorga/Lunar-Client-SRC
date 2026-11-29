/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.api;

import com.lunarclient.apollo.api.ApiRequestType;
import com.lunarclient.apollo.api.ApiResponse;
import com.lunarclient.apollo.api.ApiServiceType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public interface ApiRequest<T extends ApiResponse> {
    public ApiServiceType getService();

    public ApiRequestType getType();

    public String getRoute();

    default public Type getResponseType() {
        ParameterizedType parameterizedType = (ParameterizedType)this.getClass().getGenericInterfaces()[0];
        return parameterizedType.getActualTypeArguments()[0];
    }
}

