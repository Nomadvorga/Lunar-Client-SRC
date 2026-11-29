/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class OICHOCHRCHHIOORCOHIOROOROHOIOO {
    public OICHOCHRCHHIOORCOHIOROOROHOIOO() {
        super();
    }

    public static int OROOHIIIOOCRRHRROHIOHCOHOCHCRH() {
        try {
            ServerSocket serverSocket = new ServerSocket(0);
            int n;
            try {
                n = serverSocket.getLocalPort();
            }
            catch (Throwable primary) {
                try {
                    serverSocket.close();
                }
                catch (Throwable suppressed) {
                    primary.addSuppressed(suppressed);
                }
                throw primary;
            }
            serverSocket.close();
            return n;
        }
        catch (IOException iOException) {
            return 25564;
        }
    }

    public static boolean RHOIOHIHROOCRCOOHRHHRHHIOOOOOR(int n) {
        try {
            new Socket("localhost", n).close();
            return true;
        }
        catch (IOException iOException) {
            return false;
        }
    }
}

