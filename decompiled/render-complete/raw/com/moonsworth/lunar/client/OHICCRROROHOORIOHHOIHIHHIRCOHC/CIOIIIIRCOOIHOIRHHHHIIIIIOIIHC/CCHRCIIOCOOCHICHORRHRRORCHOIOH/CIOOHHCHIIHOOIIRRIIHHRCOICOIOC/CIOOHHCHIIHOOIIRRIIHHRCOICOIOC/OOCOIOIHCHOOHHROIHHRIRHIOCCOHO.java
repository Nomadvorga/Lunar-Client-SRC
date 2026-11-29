/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.cache.CacheBuilder
 *  com.google.common.cache.CacheLoader
 *  com.google.common.cache.LoadingCache
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CCHRCIIOCOOCHICHORRHRRORCHOIOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.Generated;
import org.intellij.lang.annotations.RegExp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    @RegExp
    private static final String RIHOCCIHRIOIORCORCHRRRCOCROHHR = "(?<target>\\b[a-zA-Z0-9_-]{3,16}\\b)";
    private static final LoadingCache<String, Pattern> CIRCRCOIIHORRHCORRCHICORRHCORR = CacheBuilder.newBuilder().expireAfterWrite(5L, TimeUnit.MINUTES).build((CacheLoader)new CacheLoader<String, Pattern>(){

        public Pattern OIHOHIIHIRICCOIIHICHCHRRHRCIRR(@NotNull String string) {
            return Pattern.compile(string);
        }

        public /* synthetic */ Object load(@NotNull Object object) {
            return this.OIHOHIIHIRICCOIIHICHCHRRHRCIRR((String)object);
        }
    });
    @SerializedName(value="name")
    private final String ORIRHRICRORHOCHHRICIHOCRORROIC;
    @SerializedName(value="patterns")
    private final List<String> IICCOORIORIOORCRCHIHHHORIOIOCI;
    @SerializedName(value="type")
    private final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HIIOICRCHHCIOIOOCCCRICCCOIOHHR;
    @SerializedName(value="gameTypes")
    private final Set<String> HICHHHHOIRCOHIHHRIRHIIOICHHRHC;

    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(boolean bl, @Nullable String string) {
        boolean bl2 = this.HIIOICRCHHCIOIOOCCCRICCCOIOHHR == CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ALL || this.HIIOICRCHHCIOIOOCCCRICCCOIOHHR == CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HYPIXEL == bl;
        boolean bl3 = string == null || this.HICHHHHOIRCOHIHHRIRHIIOICHHRHC.isEmpty() || this.HICHHHHOIRCOHIHHRIRHIIOICHHRHC.contains(string);
        return bl2 && bl3;
    }

    public Optional<String> CRHICOOOCRHRIIHHOHHCRHICHIHROC(String string, String string2) {
        return this.IICCOORIORIOORCRCHIHHHORIOIOCI.stream().map(string3 -> this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((String)string3, string, string2)).flatMap(Optional::stream).findFirst();
    }

    private Optional<String> OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, String string2, String string3) {
        String string4 = string.replace("<username>", Pattern.quote(string2)).replace("<target>", "(?<target>\\b[a-zA-Z0-9_-]{3,16}\\b)");
        Matcher matcher = ((Pattern)CIRCRCOIIHORRHCORRCHICORRHCORR.getUnchecked((Object)string4)).matcher(string3);
        if (matcher.find()) {
            String string5 = matcher.group("target");
            return Optional.ofNullable(string5);
        }
        return Optional.empty();
    }

    public String getName() {
        return this.ORIRHRICRORHOCHHRICIHOCRORROIC != null ? this.ORIRHRICRORHOCHHRICIHOCRORROIC : "UNKNOWN_FILTER";
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, List<String> list, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, Set<String> set) {
        super();
        this.ORIRHRICRORHOCHHRICIHOCRORROIC = string;
        this.IICCOORIORIOORCRCHIHHHORIOIOCI = list;
        this.HIIOICRCHHCIOIOOCCCRICCCOIOHHR = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        this.HICHHHHOIRCOHIHHRIRHIIOICHHRHC = set;
    }

    static {
    }

    private static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        HYPIXEL,
        OTHER,
        ALL;


        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        }

        static {
        }
    }
}

