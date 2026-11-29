/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.webosr.handler.FileSystem;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    final private HttpServer CIHIICHHICIICIHCCRRHHIIRCIOHIC;
    final private FileSystem RCHROCRIHCCIROIOOHOCRCOHIIRHHR;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(FileSystem fileSystem) {
        super();
        try {
            this.CIHIICHHICIICIHCCRRHHIIRCIOHIC = HttpServer.create(new InetSocketAddress(8222), 0);
            this.RCHROCRIHCCIROIOOHOCRCOHIIRHHR = fileSystem;
            this.CIHIICHHICIICIHCCRRHHIIRCIOHIC.createContext("/", new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC());
            this.CIHIICHHICIICIHCCRRHHIIRCIOHIC.setExecutor(null);
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    public void start() {
        this.CIHIICHHICIICIHCCRRHHIIRCIOHIC.start();
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("GameUI Asset", (Object)("Started on port " + this.CIHIICHHICIICIHCCRRHHIIRCIOHIC.getAddress().getPort()), new Object[0]);
    }

    class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements HttpHandler {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        @Override
        public void handle(HttpExchange httpExchange) {
            block16: {
                try {
                    Object object = httpExchange.getRequestURI().toString();
                    if (object == null || ((String)object).isEmpty() || ((String)object).equals("/")) {
                        httpExchange.sendResponseHeaders(404, -1L);
                        return;
                    }
                    if (!((String)object).startsWith("file:")) {
                        object = "file://" + (String)object;
                    }
                    if (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.this.RCHROCRIHCCIROIOOHOCRCOHIIRHHR.doesResourceExist((String)object)) {
                        FileSystem.Payload payload = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.this.RCHROCRIHCCIROIOOHOCRCOHIIRHHR.onRequest((String)object);
                        if (payload.buffer() != null && payload.length() > 0) {
                            httpExchange.getResponseHeaders().set("Content-Type", payload.mimeType());
                            httpExchange.sendResponseHeaders(payload.statusCode(), payload.length());
                            ByteBuffer byteBuffer = payload.buffer();
                            byteBuffer.rewind();
                            byte[] byArray = new byte[byteBuffer.remaining()];
                            byteBuffer.get(byArray);
                            try (OutputStream outputStream = httpExchange.getResponseBody();){
                                outputStream.write(byArray);
                                break block16;
                            }
                        }
                        httpExchange.sendResponseHeaders(404, -1L);
                        break block16;
                    }
                    com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("GameUI Asset", (Object)("Could not find: " + (String)object), new Object[0]);
                    httpExchange.sendResponseHeaders(404, -1L);
                }
                catch (Exception exception) {
                    com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("GameUI Asset", (Object)("Failed to proxy request: " + exception.getMessage()), new Object[0]);
                    httpExchange.sendResponseHeaders(500, -1L);
                }
                finally {
                    httpExchange.close();
                }
            }
        }
    }
}

