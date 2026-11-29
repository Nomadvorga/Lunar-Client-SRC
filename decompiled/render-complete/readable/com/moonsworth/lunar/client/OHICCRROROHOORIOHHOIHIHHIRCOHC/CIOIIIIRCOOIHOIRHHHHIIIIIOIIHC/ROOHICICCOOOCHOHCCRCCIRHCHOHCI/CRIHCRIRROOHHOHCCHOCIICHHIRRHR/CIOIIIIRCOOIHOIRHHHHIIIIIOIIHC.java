/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.system.MemoryStack
 *  org.lwjgl.util.tinyfd.TinyFileDialogs
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.awt.Dialog;
import java.awt.EventQueue;
import java.awt.FileDialog;
import java.awt.Frame;
import java.awt.Window;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;
import org.lwjgl.BufferUtils;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.util.tinyfd.TinyFileDialogs;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super();
    }

    private static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String[] stringArray) {
        if (string == null || stringArray.length == 0) {
            return string;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string).append(" (");
        for (int i = 0; i < stringArray.length; ++i) {
            stringBuilder.append("*.").append(stringArray[i]);
            if (i == stringArray.length - 1) continue;
            stringBuilder.append(", ");
        }
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, File file, String string2, String[] stringArray, boolean bl, boolean bl2) {
        string2 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string2, stringArray);
        try (MemoryStack memoryStack = MemoryStack.stackPush();){
            Object object2 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion().OICOHIHIOROHRIRIIHCHOCOHHCCHOH() ? BufferUtils.createPointerBuffer((int)stringArray.length) : org.lwjgl.actually3.BufferUtils.createPointerBuffer(stringArray.length);
            for (String string4 : stringArray) {
                object2.getClass().getDeclaredMethod("put", ByteBuffer.class).invoke(object2, memoryStack.UTF8((CharSequence)("*." + string4)));
            }
            object2.getClass().getMethod("flip", new Class[0]).invoke(object2, new Object[0]);
            if (bl2) {
                String throwable2 = (String)TinyFileDialogs.class.getDeclaredMethod("tinyfd_saveFileDialog", CharSequence.class, CharSequence.class, object2.getClass(), CharSequence.class).invoke(null, string, file == null ? null : file.getAbsolutePath() + (file.isDirectory() ? "/" : ""), object2, string2);
                return throwable2;
            }
            String string3 = (String)TinyFileDialogs.class.getDeclaredMethod("tinyfd_openFileDialog", CharSequence.class, CharSequence.class, object2.getClass(), CharSequence.class, Boolean.TYPE).invoke(null, string, file == null ? null : file.getAbsolutePath() + (file.isDirectory() ? "/" : ""), object2, string2, bl);
            return string3;
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    private static File[] OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, File file, String string2, String[] stringArray, boolean bl, boolean bl2) {
        AtomicReference atomicReference = new AtomicReference();
        try {
            EventQueue.invokeAndWait(() -> {
                Frame frame = new Frame();
                frame.setType(Window.Type.UTILITY);
                frame.setUndecorated(true);
                frame.setAlwaysOnTop(true);
                frame.setFocusableWindowState(true);
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
                frame.toFront();
                frame.requestFocus();
                final FileDialog fileDialog = new FileDialog(frame, string, bl2 ? 1 : 0);
                fileDialog.setModalityType(Dialog.ModalityType.APPLICATION_MODAL);
                fileDialog.setMultipleMode(bl);
                fileDialog.setAutoRequestFocus(true);
                fileDialog.setAlwaysOnTop(true);
                fileDialog.setDirectory(file.isDirectory() ? file.getAbsolutePath() : file.getParent());
                if (stringArray.length > 0) {
                    fileDialog.setFilenameFilter((file, string) -> {
                        String string2 = string.toLowerCase();
                        for (String string3 : stringArray) {
                            if (!string2.endsWith("." + string3.toLowerCase())) continue;
                            return true;
                        }
                        return false;
                    });
                }
                fileDialog.addWindowListener(new WindowAdapter(){

                    @Override
                    public void windowOpened(WindowEvent windowEvent) {
                        fileDialog.toFront();
                        fileDialog.requestFocus();
                    }
                });
                fileDialog.setVisible(true);
                File[] fileArray = fileDialog.getFiles();
                atomicReference.set(fileArray == null || fileArray.length == 0 ? null : fileArray);
                frame.dispose();
            });
        }
        catch (InterruptedException | InvocationTargetException exception) {
            atomicReference.set(null);
        }
        return (File[])atomicReference.get();
    }

    public static File CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, File file, String string2, String ... stringArray) {
        String string3;
        try {
            string3 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, file, string2, stringArray, false, false);
        }
        catch (Throwable throwable) {
            File[] fileArray = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(string, file, string2, stringArray, false, false);
            return fileArray != null && fileArray.length > 0 ? fileArray[0] : null;
        }
        return string3 == null ? null : new File(string3);
    }

    public static File[] OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, File file, String string2, String ... stringArray) {
        String string3;
        try {
            string3 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, file, string2, stringArray, true, false);
        }
        catch (Throwable throwable) {
            return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(string, file, string2, stringArray, true, false);
        }
        if (string3 == null) {
            return null;
        }
        String[] stringArray2 = string3.split("\\|");
        File[] fileArray = new File[stringArray2.length];
        for (int i = 0; i < stringArray2.length; ++i) {
            fileArray[i] = new File(stringArray2[i]);
        }
        return fileArray;
    }

    public static File CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string, File file, String string2, String ... stringArray) {
        String string3;
        try {
            string3 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, file, string2, stringArray, false, true);
        }
        catch (Throwable throwable) {
            File[] fileArray = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(string, file, string2, stringArray, false, true);
            return fileArray != null && fileArray.length > 0 ? fileArray[0] : null;
        }
        return string3 == null ? null : new File(string3);
    }
}

