/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  lombok.Generated
 *  org.apache.commons.io.FileUtils
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.CCCIIRCCRROOHRROOHRICOCRRIIHOO;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.time.Duration;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import lombok.Generated;
import org.apache.commons.io.FileUtils;
import org.jetbrains.annotations.Nullable;

public abstract class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<T> {
    private static final Executor ROORRIRCOCRIROCCIIOIOOIIRRHIIR = Executors.newCachedThreadPool(new ThreadFactoryBuilder().setNameFormat("jit-http-thread-%d").build());
    private static final HttpClient OCOOCHORRICHHHOCIIIHIRIIOOHIHH = HttpClient.newBuilder().executor(ROORRIRCOCRIROCCIIOIOOIIRRHIIR).connectTimeout(Duration.ofSeconds(10L)).build();
    protected final CRRRHIIOROHIIOHRHHHRHOHIHCROHC HOCHIOHIHCIRORORHICRROCCROCIRO;
    protected final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCCCORHCCCIIHIIRIICOOOHCROCHHC;
    protected final AtomicBoolean CRIROHIHIICORROOHRHIIORICICRII = new AtomicBoolean();
    @Nullable
    protected volatile T value;
    private volatile int CICOCOICHCOCOHCCCOOCCCIHCRRICC;

    protected OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        super();
        this.HOCHIOHIHCIRORORHICRROCCROCIRO = cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        this.RCCCORHCCCIIHIIRIICOOOHCROCHHC = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    public Optional<T> IIRCHCHHRCHCCRRCORRCRHCCHIHHRI() {
        this.RCIHRICHIRHCOOIRICRHORCRCCCCHR();
        return this.RRHIOIIHORIORORHIRIIHCROIORIIR();
    }

    public Optional<T> RRHIOIIHORIORORHIRIIHCROIORIIR() {
        return Optional.ofNullable(this.value);
    }

    @CanIgnoreReturnValue
    public boolean RCIHRICHIRHCOOIRICRHORCRCCCCHR() {
        if (this.CRIROHIHIICORROOHRHIIORICICRII.compareAndSet(false, true)) {
            CompletionStage<T> completionStage = this.OHCIOIORHOHCRCOHIIHOOOOHCIOCRI() ? this.HIOHIRRROOHIHICRCORIIRHOCIOHHH().thenCompose(void_ -> this.IRCOIHICOOIOHIRHICCICOORIHICHH()) : this.IRCOIHICOOIOHIRHICCICOORIHICHH();
            ((CompletableFuture)completionStage.thenAccept(object -> {
                this.value = object;
            })).exceptionally(throwable -> {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("JIT", (Object)"Failed to compute JIT resource value for '%s': %s", this.HOCHIOHIHCIRORORHICRROCCROCIRO, throwable.getMessage());
                throwable.printStackTrace();
                return null;
            });
        }
        return this.value != null;
    }

    public void IHOHIOCIIOHCOHRCHOHOHHHIOCOCII(int n) {
        this.CICOCOICHCOCOHCCCOOCCCIHCRRICC = n;
        com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OIOHOOIOIRHOIHCICHORRCCHOHRIOR();
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IOHHHIOCIRHHIIHOIHOOHOIHHRIOOH().ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.HOCHIOHIHCIRORORHICRROCCROCIRO);
    }

    private boolean OHCIOIORHOHCRCOHIIHOOOOHCIOCRI() {
        if (!this.RCCCORHCCCIIHIIRIICOOOHCROCHHC.CRRIRCIOHCHHOOOCHHHHROCHOHHRII()) {
            return false;
        }
        if (!CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCIHRICOHHRRCHICIICHOHCCIROROH(this.HOCHIOHIHCIRORORHICRROCCROCIRO.RCCCRORCHCIHHORROOICCHICRRHCIR())) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("JIT", (Object)"Cannot download resource with invalid domain: %s", this.HOCHIOHIHCIRORORHICRROCCROCIRO.RCCCRORCHCIHHORROOICCHICRRHCIR());
            return false;
        }
        String string = this.HOCHIOHIHCIRORORHICRROCCROCIRO.RCCCRORCHCIHHORROOICCHICRRHCIR().bridge$getPath();
        return !Files.exists(COIRICIRIIORIRCORHOHICHOHHHRHO.RICRRHIIHIIIHICOHIOOOCHIIRHIIC.resolve(string), new LinkOption[0]);
    }

    private CompletableFuture<Void> HIOHIRRROOHIHICRCORIIRHOCIOHHH() {
        CompletableFuture<Void> completableFuture = this.IHRHRICROCIOROHHHOHIIOIIRIRCRI(false);
        if (this.RCCCORHCCCIIHIIRIICOOOHCROCHHC.hasMetadata()) {
            CompletableFuture<Void> completableFuture2 = this.IHRHRICROCIOROHHHOHIIOIIRIRCRI(true);
            return completableFuture.thenCombine(completableFuture2, (void_, void_2) -> null);
        }
        return completableFuture;
    }

    private CompletableFuture<Void> IHRHRICROCIOROHHHOHIIOIIRIRCRI(boolean bl) {
        com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OIOHOOIOIRHOIHCICHORRCCHOHRIOR();
        Optional<URI> optional = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.HOCHIOHIHCIRORORHICRROCCROCIRO.RCCCRORCHCIHHORROOICCHICRRHCIR(), bl);
        if (optional.isEmpty()) {
            return CompletableFuture.completedFuture(null);
        }
        HttpRequest httpRequest = HttpRequest.newBuilder().uri(optional.get()).header("User-Agent", "LunarClient/" + com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIRHCRIIRHRIROCCOIHHROHHCCCORR).header("X-Installation-Id", CCCIIRCCRROOHRROOHRICOCRRIIHOO.CRRCRRHCCRIRHCHHHIRCICRHROHHIC).GET().build();
        CompletableFuture<HttpResponse<InputStream>> completableFuture = OCOOCHORRICHHHOCIIIHIRIIOOHIHH.sendAsync(httpRequest, HttpResponse.BodyHandlers.ofInputStream());
        return completableFuture.thenAccept(httpResponse -> {
            if (httpResponse.statusCode() != 200) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)("Failed to locate asset: " + String.valueOf(this.HOCHIOHIHCIRORORHICRROCCROCIRO.RCCCRORCHCIHHORROOICCHICRRHCIR()) + " - status: " + httpResponse.statusCode()), new Object[0]);
                return;
            }
            try (InputStream inputStream = (InputStream)httpResponse.body();){
                Object object = this.HOCHIOHIHCIRORORHICRROCCROCIRO.RCCCRORCHCIHHORROOICCHICRRHCIR().bridge$getPath();
                if (bl) {
                    object = (String)object + ".mcmeta";
                }
                FileUtils.copyInputStreamToFile((InputStream)inputStream, (File)COIRICIRIIORIRCORHOHICHOHHHRHO.RICRRHIIHIIIHICOHIOOOCHIIRHIIC.resolve((String)object).toFile());
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOCOCCROCCCOROICIRIIHIHIIRRO().CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.HOCHIOHIHCIRORORHICRROCCROCIRO.RCCCRORCHCIHHORROOICCHICRRHCIR(), bl);
            }
            catch (IOException iOException) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Object)("Failed to download JIT resource: " + String.valueOf(this.HOCHIOHIHCIRORORHICRROCCROCIRO.RCCCRORCHCIHHORROOICCHICRRHCIR())), new Object[0]);
                throw new RuntimeException(iOException);
            }
        });
    }

    public void tick() {
    }

    public void cleanUp() {
    }

    protected abstract CompletableFuture<T> IRCOIHICOOIOHIRHICCICOORIHICHH();

    @Generated
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC HCICHRORRRIICIOHIOCROORORIRORI() {
        return this.HOCHIOHIHCIRORORHICRROCCROCIRO;
    }

    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CCIHRIORCRHROOOHRIRROORCRRIRII() {
        return this.RCCCORHCCCIIHIIRIICOOOHCROCHHC;
    }

    @Generated
    public int HIHHHIHHCRCHHHCHRIRICOHHHIORRH() {
        return this.CICOCOICHCOCOHCCCOOCCCIHCRRICC;
    }

    static {
    }

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        private final boolean IICRCOOHHOHIHCCRIHHCHOIRIIRORH;
        private final boolean IIRIORIIHIRHIOIOOHRRHRHCCRCOCR;
        private final boolean RIHORORRHHCOOHCIOIHCORHRCIRRIO;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(boolean bl, boolean bl2, boolean bl3) {
            super();
            this.IICRCOOHHOHIHCCRIHHCHOIRIIRORH = bl;
            this.IIRIORIIHIRHIOIOOHRRHRHCCRCOCR = bl2;
            this.RIHORORRHHCOOHCIOIHCORHRCIRRIO = bl3;
        }

        public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRCHCCHCIHHHHIICOOHRHROHHCOOHC() {
            return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(false, false, true);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "hasMetadata;tickable;downloadable", "IICRCOOHHOHIHCCRIHHCHOIRIIRORH", "IIRIORIIHIRHIOIOOHRRHRHCCRCOCR", "RIHORORRHHCOOHCIOIHCORHRCIRRIO"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "hasMetadata;tickable;downloadable", "IICRCOOHHOHIHCCRIHHCHOIRIIRORH", "IIRIORIIHIRHIOIOOHRRHRHCCRCOCR", "RIHORORRHHCOOHCIOIHCORHRCIRRIO"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "hasMetadata;tickable;downloadable", "IICRCOOHHOHIHCCRIHHCHOIRIIRORH", "IIRIORIIHIRHIOIOOHRRHRHCCRCOCR", "RIHORORRHHCOOHCIOIHCORHRCIRRIO"}, this, object);
        }

        public boolean hasMetadata() {
            return this.IICRCOOHHOHIHCCRIHHCHOIRIIRORH;
        }

        public boolean RRRCHCIORHHHRCRHOIROHOCIHOCOCI() {
            return this.IIRIORIIHIRHIOIOOHRRHRHCCRCOCR;
        }

        public boolean CRRIRCIOHCHHOOOCHHHHROCHOHHRII() {
            return this.RIHORORRHHCOOHCIOIHCORHRCIRRIO;
        }
    }
}

