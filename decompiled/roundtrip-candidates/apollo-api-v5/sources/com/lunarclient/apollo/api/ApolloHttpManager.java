/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.api;

import com.lunarclient.apollo.Apollo;
import com.lunarclient.apollo.ApolloManager;
import com.lunarclient.apollo.api.ApiRequest;
import com.lunarclient.apollo.api.ApiRequestType;
import com.lunarclient.apollo.api.ApiResponse;
import com.lunarclient.apollo.api.request.DownloadFileRequest;
import com.lunarclient.apollo.api.response.DownloadFileResponse;
import com.lunarclient.apollo.async.Future;
import com.lunarclient.apollo.async.future.UncertainFuture;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.lang.reflect.Type;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jetbrains.annotations.Nullable;

public final class ApolloHttpManager {
    private final ExecutorService requestExecutor = Executors.newSingleThreadExecutor();

    public ApolloHttpManager() {
        super();
    }

    public <T extends ApiResponse> Future<T> request(ApiRequest<T> apiRequest) {
        UncertainFuture uncertainFuture = new UncertainFuture();
        ApiRequestType apiRequestType = apiRequest.getType();
        Type type = apiRequest.getResponseType();
        this.requestExecutor.submit(() -> {
            block53: {
                try {
                    URL uRL = new URL("https://" + apiRequest.getService().getUrl() + apiRequest.getRoute());
                    HttpURLConnection httpURLConnection = (HttpURLConnection)uRL.openConnection();
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    httpURLConnection.setRequestMethod(apiRequestType.name());
                    httpURLConnection.setConnectTimeout(5000);
                    httpURLConnection.setReadTimeout(5000);
                    try {
                        int n;
                        Object object;
                        if (apiRequestType == ApiRequestType.POST) {
                            httpURLConnection.setDoOutput(true);
                            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream());
                            object = null;
                            try {
                                ApolloManager.GSON.toJson((Object)apiRequest, (Appendable)outputStreamWriter);
                            }
                            catch (Throwable throwable) {
                                object = throwable;
                                throw throwable;
                            }
                            finally {
                                if (outputStreamWriter != null) {
                                    if (object != null) {
                                        try {
                                            outputStreamWriter.close();
                                        }
                                        catch (Throwable throwable) {
                                            ((Throwable)object).addSuppressed(throwable);
                                        }
                                    } else {
                                        outputStreamWriter.close();
                                    }
                                }
                            }
                        }
                        if ((n = httpURLConnection.getResponseCode()) == 200) {
                            String string;
                            try (Object object2 = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));){
                                string = ((BufferedReader)object2).readLine();
                                object = (ApiResponse)ApolloManager.GSON.fromJson(string, type);
                            }
                            if (object == null) {
                                object2 = new Throwable(String.format("Failed to parse %s with output %s", type.getTypeName(), string));
                                uncertainFuture.handleFailure((Throwable)object2);
                                return;
                            }
                            uncertainFuture.handleSuccess(object);
                            break block53;
                        }
                        StringBuilder stringBuilder = new StringBuilder();
                        try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));){
                            while ((object = bufferedReader.readLine()) != null) {
                                stringBuilder.append((String)object);
                            }
                        }
                        uncertainFuture.handleFailure(new Throwable(String.format("Failed to send %s with output %s", type.getTypeName(), stringBuilder)));
                    }
                    catch (IOException iOException) {
                        if (iOException instanceof UnknownHostException) {
                            return;
                        }
                        ApolloHttpManager.handleError("Failed to parse request!", iOException, apiRequest);
                    }
                    finally {
                        httpURLConnection.disconnect();
                    }
                }
                catch (Throwable throwable) {
                    if (throwable instanceof UnknownHostException) {
                        return;
                    }
                    ApolloHttpManager.handleError("Failed to open connection!", throwable, apiRequest);
                }
            }
        });
        return uncertainFuture;
    }

    public Future<DownloadFileResponse> download(DownloadFileRequest downloadFileRequest) {
        UncertainFuture<DownloadFileResponse> uncertainFuture = new UncertainFuture<DownloadFileResponse>();
        String string = downloadFileRequest.getUrl();
        this.requestExecutor.submit(() -> {
            try {
                InputStream inputStream = new URL(string).openStream();
                Files.copy(inputStream, downloadFileRequest.getTarget(), StandardCopyOption.REPLACE_EXISTING);
                uncertainFuture.handleSuccess(new DownloadFileResponse());
            }
            catch (Throwable throwable) {
                uncertainFuture.handleFailure(new Throwable(String.format("Failed to download file %s", string)));
                throwable.printStackTrace();
            }
        });
        return uncertainFuture;
    }

    public static void handleError(String string, Throwable throwable, @Nullable ApiRequest<?> apiRequest) {
        Logger logger = Apollo.getPlatform().getPlatformLogger();
        if (apiRequest == null) {
            logger.log(Level.SEVERE, string, throwable);
            return;
        }
        logger.severe(string);
        logger.log(Level.SEVERE, String.format("%s (%s) [%s]: %s", new Object[]{apiRequest.getClass().getSimpleName(), apiRequest.getRoute(), apiRequest.getType(), apiRequest}), throwable);
    }
}

