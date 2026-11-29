/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.IOOIRIRICCIHRCHRIRIROHIRHICROH;
import java.io.Closeable;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchEvent;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements Closeable {
    private final static WatchEvent.Kind<?>[] RCHHIOOIRHIIOOCCHOHCROHHIRIOIO = new WatchEvent.Kind[]{StandardWatchEventKinds.ENTRY_CREATE, StandardWatchEventKinds.ENTRY_DELETE, StandardWatchEventKinds.ENTRY_MODIFY, StandardWatchEventKinds.OVERFLOW};
    private final Path ORICHHCOHOIIHHIOCRRRRRCIHOOICC;
    private final Consumer<List<WatchEvent<?>>> CRRCCOIIOOOCRRCOIHCOOHIOCOIOCC;
    @Nullable
    private WatchService HICRIOIROCOHOHOHOHRORIIHRRHRCC;
    @Nullable
    private ScheduledFuture<?> IOOHCHHOORIRRRHHHIOCIHIHCHHIIC;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Path path, Consumer<List<WatchEvent<?>>> consumer) {
        this(path, consumer, RCHHIOOIRHIIOOCCHOHCROHHIRIOIO);
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Path path, Consumer<List<WatchEvent<?>>> consumer, WatchEvent.Kind<?> ... kindArray) {
        super();
        this.ORICHHCOHOIIHHIOCRRRRRCIHOOICC = path;
        this.CRRCCOIIOOOCRRCOIHCOOHIOCOIOCC = consumer;
        try {
            this.HICRIOIROCOHOHOHOHRORIIHRRHRCC = FileSystems.getDefault().newWatchService();
            WatchKey watchKey = path.register(this.HICRIOIROCOHOHOHOHRORIIHRRHRCC, kindArray);
            this.IOOHCHHOORIRRRHHHIOCIHIHCHHIIC = IOOIRIRICCIHRCHRIRIROHIRHICROH.HRCICHRCOCCRCOIHIHHCRHRRIOCRHH().scheduleAtFixedRate(() -> this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(watchKey), 0L, 1L, TimeUnit.SECONDS);
        }
        catch (Exception exception) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"Could not create watch service!", exception.getMessage());
        }
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(WatchKey watchKey) {
        List<WatchEvent<?>> list = watchKey.pollEvents();
        if (!list.isEmpty()) {
            this.CRRCCOIIOOOCRRCOIHCOOHIOCOIOCC.accept(list);
        }
    }

    @Override
    public void close() {
        if (this.IOOHCHHOORIRRRHHHIOCIHIHCHHIIC != null) {
            this.IOOHCHHOORIRRRHHHIOCIHIHCHHIIC.cancel(false);
        }
        if (this.HICRIOIROCOHOHOHOHRORIIHRRHRCC != null) {
            try {
                this.HICRIOIROCOHOHOHOHRORIIHRRHRCC.close();
            }
            catch (Exception exception) {
                CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"Could not close watch service!", exception.getMessage());
            }
        }
    }

    @Generated
    public Path CRHCCOCRCCIIHCCHRCIOHHRHCRCOCR() {
        return this.ORICHHCOHOIIHHIOCRRRRRCIHOOICC;
    }

    @Generated
    public Consumer<List<WatchEvent<?>>> OIHCORHOROOCORORORORICCHCHRRRC() {
        return this.CRRCCOIIOOOCRRCOIHCOOHIOCOIOCC;
    }

    @Nullable
    @Generated
    public WatchService OCOIIRHIHIORHICCIOHOCRRIHHIHRO() {
        return this.HICRIOIROCOHOHOHOHRORIIHRRHRCC;
    }

    @Nullable
    @Generated
    public ScheduledFuture<?> IRRHCORHOOHOHRRICOCOCRROHROCRR() {
        return this.IOOHCHHOORIRRRHHHIOCIHIHCHHIIC;
    }

    static {
    }
}

