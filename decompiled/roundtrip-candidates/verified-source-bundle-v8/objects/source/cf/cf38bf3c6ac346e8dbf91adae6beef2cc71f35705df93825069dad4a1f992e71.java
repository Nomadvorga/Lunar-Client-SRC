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
            int n;
            try (ServerSocket serverSocket = new ServerSocket(0);){
                n = serverSocket.getLocalPort();
            }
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

