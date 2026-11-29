/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.text.DateFormat;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.internal.http.HttpMethod;
import okhttp3.internal.tls.OkHostnameVerifier;
import okhttp3.logging.HttpLoggingInterceptor;
import okio.Buffer;
import okio.BufferedSink;
import okio.Okio;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    private String basePath = "https://analytics.lunarclientprod.com";
    protected List<OCOCOCCRHCHOHCCHOROCHRHOIIIIRR> servers = new ArrayList<OCOCOCCRHCHOHCCHOROCHRHOIIIIRR>(Arrays.asList(new OCOCOCCRHCHOHCCHOROCHRHOIIIIRR("https://analytics.lunarclientprod.com", "Production", new HashMap<String, COCIOCRRHIIRIROIHICIROOIIHCHIR>()), new OCOCOCCRHCHOHCCHOROCHRHOIIIIRR("https://analytics.lunarclientdev.com", "Development", new HashMap<String, COCIOCRRHIIRIROIHICIROOIIHCHIR>())));
    protected Integer RHOOCIRCIOICHIOOOCHOIHRRROIIOC = 0;
    protected Map<String, String> RRRHHRIRCHOHIRORRCRCHIROOHCHRO = null;
    private boolean HCCROCCCIOOCIORICICOICCCCIIIOI = false;
    private Map<String, String> ICIRHCORRIORIIHIHICIIIHIOROHRC = new HashMap<String, String>();
    private Map<String, String> CHROIIOOOOICOOOROICIRHHOOORHHR = new HashMap<String, String>();
    private String IIHCHIIHCOIICRRCIOCOIRHHHHHRHR = null;
    private Map<String, com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> OCHHHHHRIHRHHOORORCIHOOOIOHIRC;
    private DateFormat HCCHCOOHHRCRCCOROCHHCHRIIRCIRR;
    private DateFormat CCIOOIIHCICRRIRHCOHCOIOCORRIRC;
    private boolean HRRIRIIHRHHHCHCRIHCRROCOOCOICI;
    private int RCOICIHIROCHHIHOICCIIOOIRHOHII;
    private InputStream OCCCRIOCCCOCOHHROCOICRIIHCICIC;
    private boolean HIICRROROOHOHROORCHHCIIRRCIORC;
    private KeyManager[] RHOOIOOIORIIOOICHOOIICOHORIIHI;
    private OkHttpClient COCCOICCHCIOHCHHOHOCIHOHOICIIH;
    private OOOIOHCCCRHHIIRHHIORRIOIRORICO HHICRHICCCHHHHCHIRORCOHIOIOOOH;
    private HttpLoggingInterceptor RCIROCCCRORRRCOCCOIRIOIROCIICH;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
        this.init();
        this.HIHIOORROORIICRIHCRIIHRRHIRHOR();
        this.OCHHHHHRIHRHHOORORCIHOOOIOHIRC = Collections.unmodifiableMap(this.OCHHHHHRIHRHHOORORCIHOOOIOHIRC);
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OkHttpClient okHttpClient) {
        super();
        this.init();
        this.COCCOICCHCIOHCHHOHOCIHOHOICIIH = okHttpClient;
        this.OCHHHHHRIHRHHOORORCIHOOOIOHIRC = Collections.unmodifiableMap(this.OCHHHHHRIHRHHOORORCIHOOOIOHIRC);
    }

    private void HIHIOORROORIICRIHCRIIHRRHIRHOR() {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Collections.emptyList());
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(List<Interceptor> list) {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.addNetworkInterceptor(this.RHOIROOICIIRHHIHICCHOCCHIOHROO());
        for (Interceptor interceptor : list) {
            builder.addInterceptor(interceptor);
        }
        this.COCCOICCHCIOHCHHOHOCIHOHOICIIH = builder.build();
    }

    private void init() {
        this.HIICRROROOHOHROORCHHCIIRRCIORC = true;
        this.HHICRHICCCHHHHCHIRORCOHIOIOOOH = new OOOIOHCCCRHHIIRHHIORRIOIRORICO();
        this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH("OpenAPI-Generator/0.1.0-SNAPSHOT/java");
        this.OCHHHHHRIHRHHOORORCIHOOOIOHIRC = new HashMap<String, com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>();
    }

    public String getBasePath() {
        return this.basePath;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OOOIOHCCCRHHIIRHHIORRIOIRORICO(String string) {
        this.basePath = string;
        this.RHOOCIRCIOICHIOOOCHOIHRRROIIOC = null;
        return this;
    }

    public List<OCOCOCCRHCHOHCCHOROCHRHOIIIIRR> IRIRRICCOHORHCCCIIOHOOCOIIROHI() {
        return this.servers;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(List<OCOCOCCRHCHOHCCHOROCHRHOIIIIRR> list) {
        this.servers = list;
        return this;
    }

    public Integer RCOOHCHOIROIOIOHIOHIHIOOIRHOOR() {
        return this.RHOOCIRCIOICHIOOOCHOIHRRROIIOC;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Integer n) {
        this.RHOOCIRCIOICHIOOOCHOIHRRROIIOC = n;
        return this;
    }

    public Map<String, String> CROHIIIHCIROOIIIRHORHOIIHOICHO() {
        return this.RRRHHRIRCHOHIRORRCRCHIROOHCHRO;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Map<String, String> map) {
        this.RRRHHRIRCHOHIRORRCRCHIROOHCHRO = map;
        return this;
    }

    public OkHttpClient RRIIHIRHRCOROIRHHIRRIROHCOCRRH() {
        return this.COCCOICCHCIOHCHHOHOCIHOHOICIIH;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OkHttpClient okHttpClient) {
        this.COCCOICCHCIOHCHHOHOCIHOHOICIIH = Objects.requireNonNull(okHttpClient, "HttpClient must not be null!");
        return this;
    }

    public OOOIOHCCCRHHIIRHHIORRIOIRORICO HCHOIHIRCROIOHHRHIOIOIOORRRIRC() {
        return this.HHICRHICCCHHHHCHIRORCOHIOIOOOH;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO) {
        this.HHICRHICCCHHHHCHIRORCOHIOIOOOH = oOOIOHCCCRHHIIRHHIORRIOIRORICO;
        return this;
    }

    public boolean HHRORCOIORCORROCIRORIIOROOCOHC() {
        return this.HIICRROROOHOHROORCHHCIIRRCIORC;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(boolean bl) {
        this.HIICRROROOHOHROORCHHCIIRRCIORC = bl;
        this.RIHCHRHCOIHIIOIRIHOROCOCCCROHH();
        return this;
    }

    public InputStream IIOCHICCOCIOOHOOIRIROHRHHIOIHH() {
        return this.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(InputStream inputStream) {
        this.OCCCRIOCCCOCOHHROCOICRIIHCICIC = inputStream;
        this.RIHCHRHCOIHIIOIRIHOROCOCCCROHH();
        return this;
    }

    public KeyManager[] RROCCHHCCCHHOOHOIIHHHRRICIROHO() {
        return this.RHOOIOOIORIIOOICHOOIICOHORIIHI;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(KeyManager[] keyManagerArray) {
        this.RHOOIOOIORIIOOICHOOIICOHORIIHI = keyManagerArray;
        this.RIHCHRHCOIHIIOIRIHOROCOCCCROHH();
        return this;
    }

    public DateFormat getDateFormat() {
        return this.HCCHCOOHHRCRCCOROCHHCHRIIRCIRR;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(DateFormat dateFormat) {
        OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(dateFormat);
        return this;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(DateFormat dateFormat) {
        OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(dateFormat);
        return this;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(DateTimeFormatter dateTimeFormatter) {
        OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(dateTimeFormatter);
        return this;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(DateTimeFormatter dateTimeFormatter) {
        OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(dateTimeFormatter);
        return this;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(boolean bl) {
        OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(bl);
        return this;
    }

    public Map<String, com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> CCHCCRIHHCROOCROOIHHOOORCOOHIO() {
        return this.OCHHHHHRIHRHHOORORCIHOOOIOHIRC;
    }

    public com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CRIHCRIRROOHHOHCCHOCIICHHIRRHR(String string) {
        return this.OCHHHHHRIHRHHOORORCIHOOOIOHIRC.get(string);
    }

    public void setUsername(String string) {
        for (com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO : this.OCHHHHHRIHRHHOORORCIHOOOIOHIRC.values()) {
            if (!(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO instanceof CRRRHIIOROHIIOHRHHHRHOHIHCROHC)) continue;
            ((CRRRHIIOROHIIOHRHHHRHOHIHCROHC)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO).setUsername(string);
            return;
        }
        throw new RuntimeException("No HTTP basic authentication configured!");
    }

    public void RRHICHRIRRRCORIIIOICHIOIROCCRO(String string) {
        for (com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO : this.OCHHHHHRIHRHHOORORCIHOOOIOHIRC.values()) {
            if (!(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO instanceof CRRRHIIOROHIIOHRHHHRHOHIHCROHC)) continue;
            ((CRRRHIIOROHIIOHRHHHRHOHIHCROHC)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO).RRHICHRIRRRCORIIIOICHIOIROCCRO(string);
            return;
        }
        throw new RuntimeException("No HTTP basic authentication configured!");
    }

    public void OHICCRROROHOORIOHHOIHIHHIRCOHC(String string) {
        for (com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO : this.OCHHHHHRIHRHHOORORCIHOOOIOHIRC.values()) {
            if (!(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO instanceof com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)) continue;
            ((com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO).OHICCRROROHOORIOHHOIHIHHIRCOHC(string);
            return;
        }
        throw new RuntimeException("No API key authentication configured!");
    }

    public void OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(String string) {
        for (com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO : this.OCHHHHHRIHRHHOORORCIHOOOIOHIRC.values()) {
            if (!(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO instanceof com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)) continue;
            ((com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO).OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(string);
            return;
        }
        throw new RuntimeException("No API key authentication configured!");
    }

    public void COCIOCRRHIIRIROIHICIROOIIHCHIR(String string) {
        throw new RuntimeException("No OAuth2 authentication configured!");
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2, String string3, String string4) {
        throw new RuntimeException("No AWS4 authentication configured!");
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2, String string3, String string4, String string5) {
        throw new RuntimeException("No AWS4 authentication configured!");
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(String string) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("User-Agent", string);
        return this;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2) {
        this.ICIRHCORRIORIIHIHICIIIHIOROHRC.put(string, string2);
        return this;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, String string2) {
        this.CHROIIOOOOICOOOROICIRHHOOORHHR.put(string, string2);
        return this;
    }

    public boolean HCRCOOIIRICOIRIOORHHHHIICHIRCC() {
        return this.HCCROCCCIOOCIORICICOICCCCIIIOI;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CRRRHIIOROHIIOHRHHHRHOHIHCROHC(boolean bl) {
        if (bl != this.HCCROCCCIOOCIORICICOICCCCIIIOI) {
            if (bl) {
                this.RCIROCCCRORRRCOCCOIRIOIROCIICH = new HttpLoggingInterceptor();
                this.RCIROCCCRORRRCOCCOIRIOIROCIICH.setLevel(HttpLoggingInterceptor.Level.BODY);
                this.COCCOICCHCIOHCHHOHOCIHOHOICIIH = this.COCCOICCHCIOHCHHOHOCIHOHOICIIH.newBuilder().addInterceptor(this.RCIROCCCRORRRCOCCOIRIOIROCIICH).build();
            } else {
                OkHttpClient.Builder builder = this.COCCOICCHCIOHCHHOHOCIHOHOICIIH.newBuilder();
                builder.interceptors().remove(this.RCIROCCCRORRRCOCCOIRIOIROCIICH);
                this.COCCOICCHCIOHCHHOHOCIHOHOICIIH = builder.build();
                this.RCIROCCCRORRRCOCCOIRIOIROCIICH = null;
            }
        }
        this.HCCROCCCIOOCIORICICOICCCCIIIOI = bl;
        return this;
    }

    public String IHCIOIHHOIIRHHRCCCICOHCCRHOHCI() {
        return this.IIHCHIIHCOIICRRCIOCOIRHHHHHRHR;
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO ROHRORIOICHORHHHCRCIIRRHCCCOIR(String string) {
        this.IIHCHIIHCOIICRRCIOCOIRHHHHHRHR = string;
        return this;
    }

    public int CROHOCIHCIORCIRRCHOHHRORIOHRHH() {
        return this.COCCOICCHCIOHCHHOHOCIHOHOICIIH.connectTimeoutMillis();
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n) {
        this.COCCOICCHCIOHCHHOHOCIHOHOICIIH = this.COCCOICCHCIOHCHHOHOCIHOHOICIIH.newBuilder().connectTimeout(n, TimeUnit.MILLISECONDS).build();
        return this;
    }

    public int IOOIRIRICCIHRCHRIRIROHIRHICROH() {
        return this.COCCOICCHCIOHCHHOHOCIHOHOICIIH.readTimeoutMillis();
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int n) {
        this.COCCOICCHCIOHCHHOHOCIHOHOICIIH = this.COCCOICCHCIOHCHHOHOCIHOHOICIIH.newBuilder().readTimeout(n, TimeUnit.MILLISECONDS).build();
        return this;
    }

    public int RCIHRICOHHRRCHICIICHOHCCIROROH() {
        return this.COCCOICCHCIOHCHHOHOCIHOHOICIIH.writeTimeoutMillis();
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CRRRHIIOROHIIOHRHHHRHOHIHCROHC(int n) {
        this.COCCOICCHCIOHCHHOHOCIHOHOICIIH = this.COCCOICCHCIOHCHHOHOCIHOHOICIIH.newBuilder().writeTimeout(n, TimeUnit.MILLISECONDS).build();
        return this;
    }

    public String CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Object object) {
        if (object == null) {
            return "";
        }
        if (object instanceof Date || object instanceof OffsetDateTime || object instanceof LocalDate) {
            String string = OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(object);
            return string.substring(1, string.length() - 1);
        }
        if (object instanceof Collection) {
            StringBuilder stringBuilder = new StringBuilder();
            for (Object e : (Collection)object) {
                if (stringBuilder.length() > 0) {
                    stringBuilder.append(",");
                }
                stringBuilder.append(e);
            }
            return stringBuilder.toString();
        }
        return String.valueOf(object);
    }

    public List<CRIHCRIRROOHHOHCCHOCIICHHIRRHR> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, Object object) {
        ArrayList<CRIHCRIRROOHHOHCCHOCIICHHIRRHR> arrayList = new ArrayList<CRIHCRIRROOHHOHCCHOCIICHHIRRHR>();
        if (string == null || string.isEmpty() || object == null || object instanceof Collection) {
            return arrayList;
        }
        arrayList.add(new CRIHCRIRROOHHOHCCHOCIICHHIRRHR(string, this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(object)));
        return arrayList;
    }

    public List<CRIHCRIRROOHHOHCCHOCIICHHIRRHR> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2, Collection collection) {
        ArrayList<CRIHCRIRROOHHOHCCHOCIICHHIRRHR> arrayList = new ArrayList<CRIHCRIRROOHHOHCCHOCIICHHIRRHR>();
        if (string2 == null || string2.isEmpty() || collection == null || collection.isEmpty()) {
            return arrayList;
        }
        if ("multi".equals(string)) {
            for (Object e : collection) {
                arrayList.add(new CRIHCRIRROOHHOHCCHOCIICHHIRRHR(string2, this.escapeString(this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(e))));
            }
            return arrayList;
        }
        String string3 = ",";
        if ("ssv".equals(string)) {
            string3 = this.escapeString(" ");
        } else if ("tsv".equals(string)) {
            string3 = this.escapeString("\t");
        } else if ("pipes".equals(string)) {
            string3 = this.escapeString("|");
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (Object e : collection) {
            stringBuilder.append(string3);
            stringBuilder.append(this.escapeString(this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(e)));
        }
        arrayList.add(new CRIHCRIRROOHHOHCCHOCIICHHIRRHR(string2, stringBuilder.substring(string3.length())));
        return arrayList;
    }

    public String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, Collection collection) {
        if ("multi".equals(string)) {
            return this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(collection);
        }
        String string2 = ",";
        if ("ssv".equals(string)) {
            string2 = " ";
        } else if ("tsv".equals(string)) {
            string2 = "\t";
        } else if ("pipes".equals(string)) {
            string2 = "|";
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (Object e : collection) {
            stringBuilder.append(string2);
            stringBuilder.append(this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(e));
        }
        return stringBuilder.substring(string2.length());
    }

    public String COOCOOOHIOOOOCHRIRIRORHOHIOCHR(String string) {
        return string.replaceAll(".*[/\\\\]", "");
    }

    public boolean RHRIIIOICIOOICOHOIHHIIRORHORIR(String string) {
        String string2 = "(?i)^(application/json|[^;/ \t]+/[^;/ \t]+[+]json)[ \t]*(;.*)?$";
        return string != null && (string.matches(string2) || string.equals("*/*"));
    }

    public String OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String[] stringArray) {
        if (stringArray.length == 0) {
            return null;
        }
        for (String string : stringArray) {
            if (!this.RHRIIIOICIOOICOHOIHHIIRORHORIR(string)) continue;
            return string;
        }
        return HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.join(stringArray, ",");
    }

    public String CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String[] stringArray) {
        if (stringArray.length == 0) {
            return null;
        }
        if (stringArray[0].equals("*/*")) {
            return "application/json";
        }
        for (String string : stringArray) {
            if (!this.RHRIIIOICIOOICOHOIHHIIRORHORIR(string)) continue;
            return string;
        }
        return stringArray[0];
    }

    public String escapeString(String string) {
        try {
            return URLEncoder.encode(string, "utf8").replaceAll("\\+", "%20");
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            return string;
        }
    }

    public <T> T CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Response response, Type type) {
        String string;
        if (response == null || type == null) {
            return null;
        }
        if ("byte[]".equals(type.toString())) {
            try {
                return (T)response.body().bytes();
            }
            catch (IOException iOException) {
                throw new com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(iOException);
            }
        }
        if (type.equals(File.class)) {
            return (T)this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(response);
        }
        try {
            string = response.body() != null ? response.body().string() : null;
        }
        catch (IOException iOException) {
            throw new com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(iOException);
        }
        if (string == null || "".equals(string)) {
            return null;
        }
        String string2 = response.headers().get("Content-Type");
        if (string2 == null) {
            string2 = "application/json";
        }
        if (this.RHRIIIOICIOOICOHOIHHIIRORHORIR(string2)) {
            return OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, type);
        }
        if (type.equals(String.class)) {
            return (T)string;
        }
        throw new com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("Content type \"" + string2 + "\" is not supported for type: " + String.valueOf(type), response.code(), response.headers().toMultimap(), string);
    }

    public RequestBody CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Object object, String string) {
        if (object instanceof byte[]) {
            return RequestBody.create(MediaType.parse(string), (byte[])object);
        }
        if (object instanceof File) {
            return RequestBody.create(MediaType.parse(string), (File)object);
        }
        if ("text/plain".equals(string) && object instanceof String) {
            return RequestBody.create(MediaType.parse(string), (String)object);
        }
        if (this.RHRIIIOICIOOICOHOIHHIIRORHORIR(string)) {
            String string2 = object != null ? OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(object) : "";
            return RequestBody.create(MediaType.parse(string), string2);
        }
        if (object instanceof String) {
            return RequestBody.create(MediaType.parse(string), (String)object);
        }
        throw new com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("Content type \"" + string + "\" is not supported");
    }

    public File CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Response response) {
        try {
            File file = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(response);
            BufferedSink bufferedSink = Okio.buffer(Okio.sink(file));
            bufferedSink.writeAll(response.body().source());
            bufferedSink.close();
            return file;
        }
        catch (IOException iOException) {
            throw new com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(iOException);
        }
    }

    public File OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Response response) {
        Object object;
        Object object2;
        String string = null;
        String string2 = response.header("Content-Disposition");
        if (string2 != null && !"".equals(string2) && ((Matcher)(object2 = ((Pattern)(object = Pattern.compile("filename=['\"]?([^'\"\\s]+)['\"]?"))).matcher(string2))).find()) {
            string = this.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(((Matcher)object2).group(1));
        }
        object = null;
        object2 = null;
        if (string == null) {
            object = "download-";
            object2 = "";
        } else {
            int n = string.lastIndexOf(".");
            if (n == -1) {
                object = string + "-";
            } else {
                object = string.substring(0, n) + "-";
                object2 = string.substring(n);
            }
            if (((String)object).length() < 3) {
                object = "download-";
            }
        }
        if (this.IIHCHIIHCOIICRRCIOCOIRHHHHHRHR == null) {
            return Files.createTempFile((String)object, (String)object2, new FileAttribute[0]).toFile();
        }
        return Files.createTempFile(Paths.get(this.IIHCHIIHCOIICRRCIOCOIRHHHHHRHR, new String[0]), (String)object, (String)object2, new FileAttribute[0]).toFile();
    }

    public <T> CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<T> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Call call) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(call, (Type)null);
    }

    public <T> CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<T> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Call call, Type type) {
        try {
            Response response = call.execute();
            T t2 = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(response, type);
            return new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<T>(response.code(), response.headers().toMultimap(), t2);
        }
        catch (IOException iOException) {
            throw new com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(iOException);
        }
    }

    public <T> void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Call call, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(call, null, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    public <T> void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Call call, final Type type, final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        call.enqueue(new Callback(){

            @Override
            public void onFailure(Call call, IOException iOException) {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(iOException), 0, (Map<String, List<String>>)null);
            }

            @Override
            public void onResponse(Call call, Response response) {
                Object t2;
                try {
                    t2 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(response, type);
                }
                catch (com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
                    cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC, response.code(), response.headers().toMultimap());
                    return;
                }
                catch (Exception exception) {
                    cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(exception), response.code(), response.headers().toMultimap());
                    return;
                }
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(t2, response.code(), response.headers().toMultimap());
            }
        });
    }

    public <T> T OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Response response, Type type) {
        if (response.isSuccessful()) {
            if (type == null || response.code() == 204) {
                if (response.body() != null) {
                    try {
                        response.body().close();
                    }
                    catch (Exception exception) {
                        throw new com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(response.message(), (Throwable)exception, response.code(), response.headers().toMultimap());
                    }
                }
                return null;
            }
            return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(response, type);
        }
        String string = null;
        if (response.body() != null) {
            try {
                string = response.body().string();
            }
            catch (IOException iOException) {
                throw new com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(response.message(), (Throwable)iOException, response.code(), response.headers().toMultimap());
            }
        }
        throw new com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(response.message(), response.code(), response.headers().toMultimap(), string);
    }

    public Call CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2, String string3, List<CRIHCRIRROOHHOHCCHOCIICHHIRRHR> list, List<CRIHCRIRROOHHOHCCHOCIICHHIRRHR> list2, Object object, Map<String, String> map, Map<String, String> map2, Map<String, Object> map3, String[] stringArray, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        Request request = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(string, string2, string3, list, list2, object, map, map2, map3, stringArray, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        return this.COCCOICCHCIOHCHHOHOCIHOHOICIIH.newCall(request);
    }

    public Request OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, String string2, String string3, List<CRIHCRIRROOHHOHCCHOCIICHHIRRHR> list, List<CRIHCRIRROOHHOHCCHOCIICHHIRRHR> list2, Object object, Map<String, String> map, Map<String, String> map2, Map<String, Object> map3, String[] stringArray, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        String string4;
        ArrayList<CRIHCRIRROOHHOHCCHOCIICHHIRRHR> arrayList = new ArrayList<CRIHCRIRROOHHOHCCHOCIICHHIRRHR>(list);
        arrayList.addAll(list2);
        String string5 = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, string2, list, list2);
        String string6 = string4 = map.get("Content-Type");
        if (string6 != null && string6.contains(";")) {
            string6 = string4.substring(0, string4.indexOf(";"));
        }
        Object object2 = !HttpMethod.permitsRequestBody(string3) ? null : ("application/x-www-form-urlencoded".equals(string6) ? this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(map3) : ("multipart/form-data".equals(string6) ? this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(map3) : (object == null ? ("DELETE".equals(string3) ? null : RequestBody.create(string4 == null ? null : MediaType.parse(string4), "")) : this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(object, string4))));
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(stringArray, arrayList, map, map2, this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((RequestBody)object2), string3, URI.create(string5));
        Request.Builder builder = new Request.Builder().url(string5);
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(map, builder);
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(map2, builder);
        builder.tag(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        Request request = null;
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC != null && object2 != null) {
            RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO = new RRHICHRIRRRCORIIIOICHIOIROCCRO((RequestBody)object2, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
            request = builder.method(string3, rRHICHRIRRRCORIIIOICHIOIROCCRO).build();
        } else {
            request = builder.method(string3, (RequestBody)object2).build();
        }
        return request;
    }

    public String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2, List<CRIHCRIRROOHHOHCCHOCIICHHIRRHR> list, List<CRIHCRIRROOHHOHCCHOCIICHHIRRHR> list2) {
        String string3;
        String string4;
        StringBuilder stringBuilder = new StringBuilder();
        if (string != null) {
            stringBuilder.append(string).append(string2);
        } else {
            if (this.RHOOCIRCIOICHIOOOCHOIHRRROIIOC != null) {
                if (this.RHOOCIRCIOICHIOOOCHOIHRRROIIOC < 0 || this.RHOOCIRCIOICHIOOOCHOIHRRROIIOC >= this.servers.size()) {
                    throw new ArrayIndexOutOfBoundsException(String.format("Invalid index %d when selecting the host settings. Must be less than %d", this.RHOOCIRCIOICHIOOOCHOIHRRROIIOC, this.servers.size()));
                }
                string4 = this.servers.get(this.RHOOCIRCIOICHIOOOCHOIHRRROIIOC).CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(this.RRRHHRIRCHOHIRORRCRCHIROOHCHRO);
            } else {
                string4 = this.basePath;
            }
            stringBuilder.append(string4).append(string2);
        }
        if (list != null && !list.isEmpty()) {
            string4 = string2.contains("?") ? "&" : "?";
            for (CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR : list) {
                if (cRIHCRIRROOHHOHCCHOCIICHHIRRHR.getValue() == null) continue;
                if (string4 != null) {
                    stringBuilder.append(string4);
                    string4 = null;
                } else {
                    stringBuilder.append("&");
                }
                string3 = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(cRIHCRIRROOHHOHCCHOCIICHHIRRHR.getValue());
                stringBuilder.append(this.escapeString(cRIHCRIRROOHHOHCCHOCIICHHIRRHR.getName())).append("=").append(this.escapeString(string3));
            }
        }
        if (list2 != null && !list2.isEmpty()) {
            string4 = stringBuilder.toString().contains("?") ? "&" : "?";
            for (CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR : list2) {
                if (cRIHCRIRROOHHOHCCHOCIICHHIRRHR.getValue() == null) continue;
                if (string4 != null) {
                    stringBuilder.append(string4);
                    string4 = null;
                } else {
                    stringBuilder.append("&");
                }
                string3 = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(cRIHCRIRROOHHOHCCHOCIICHHIRRHR.getValue());
                stringBuilder.append(this.escapeString(cRIHCRIRROOHHOHCCHOCIICHHIRRHR.getName())).append("=").append(string3);
            }
        }
        return stringBuilder.toString();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Map<String, String> map, Request.Builder builder) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            builder.header(entry.getKey(), this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(entry.getValue()));
        }
        for (Map.Entry<String, String> entry : this.ICIRHCORRIORIIHIHICIIIHIOROHRC.entrySet()) {
            if (map.containsKey(entry.getKey())) continue;
            builder.header(entry.getKey(), this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(entry.getValue()));
        }
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Map<String, String> map, Request.Builder builder) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            builder.addHeader("Cookie", String.format("%s=%s", entry.getKey(), entry.getValue()));
        }
        for (Map.Entry<String, String> entry : this.CHROIIOOOOICOOOROICIRHHOOORHHR.entrySet()) {
            if (map.containsKey(entry.getKey())) continue;
            builder.addHeader("Cookie", String.format("%s=%s", entry.getKey(), entry.getValue()));
        }
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String[] stringArray, List<CRIHCRIRROOHHOHCCHOCIICHHIRRHR> list, Map<String, String> map, Map<String, String> map2, String string, String string2, URI uRI) {
        for (String string3 : stringArray) {
            com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = this.OCHHHHHRIHRHHOORORCIHOOOIOHIRC.get(string3);
            if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == null) {
                throw new RuntimeException("Authentication undefined: " + string3);
            }
            oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(list, map, map2, string, string2, uRI);
        }
    }

    public RequestBody OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Map<String, Object> map) {
        FormBody.Builder builder = new FormBody.Builder();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            builder.add(entry.getKey(), this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(entry.getValue()));
        }
        return builder.build();
    }

    public RequestBody CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Map<String, Object> map) {
        MultipartBody.Builder builder = new MultipartBody.Builder().setType(MultipartBody.FORM);
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Object object;
            if (entry.getValue() instanceof File) {
                object = (File)entry.getValue();
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(builder, entry.getKey(), (File)object);
                continue;
            }
            if (entry.getValue() instanceof List) {
                object = (List)entry.getValue();
                Iterator iterator = object.iterator();
                while (iterator.hasNext()) {
                    Object e = iterator.next();
                    if (e instanceof File) {
                        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(builder, entry.getKey(), (File)e);
                        continue;
                    }
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(builder, entry.getKey(), entry.getValue());
                }
                continue;
            }
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(builder, entry.getKey(), entry.getValue());
        }
        return builder.build();
    }

    public String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(File file) {
        String string = URLConnection.guessContentTypeFromName(file.getName());
        if (string == null) {
            return "application/octet-stream";
        }
        return string;
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(MultipartBody.Builder builder, String string, File file) {
        Headers headers = Headers.of("Content-Disposition", "form-data; name=\"" + string + "\"; filename=\"" + file.getName() + "\"");
        MediaType mediaType = MediaType.parse(this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(file));
        builder.addPart(headers, RequestBody.create(mediaType, file));
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(MultipartBody.Builder builder, String string, Object object) {
        Object object2;
        RequestBody requestBody;
        if (object instanceof String) {
            requestBody = RequestBody.create(MediaType.parse("text/plain"), (String)object);
        } else {
            object2 = object != null ? OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(object) : null;
            requestBody = RequestBody.create(MediaType.parse("application/json"), (String)object2);
        }
        object2 = Headers.of("Content-Disposition", "form-data; name=\"" + string + "\"");
        builder.addPart((Headers)object2, requestBody);
    }

    private Interceptor RHOIROOICIIRHHIHICCHOCCHIOHROO() {
        return new Interceptor(){

            @Override
            public Response intercept(Interceptor.Chain chain) {
                Request request = chain.request();
                Response response = chain.proceed(request);
                if (request.tag() instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
                    CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)request.tag();
                    return response.newBuilder().body(new OHICCRROROHOORIOHHOIHIHHIRCOHC(response.body(), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC)).build();
                }
                return response;
            }
        };
    }

    private void RIHCHRHCOIHIIOIRIHOROCOCCCROHH() {
        try {
            Object object;
            HostnameVerifier hostnameVerifier;
            TrustManager[] trustManagerArray;
            if (!this.HIICRROROOHOHROORCHHCIIRRCIORC) {
                trustManagerArray = new TrustManager[]{new X509TrustManager(){

                    @Override
                    public void checkClientTrusted(X509Certificate[] x509CertificateArray, String string) {
                    }

                    @Override
                    public void checkServerTrusted(X509Certificate[] x509CertificateArray, String string) {
                    }

                    @Override
                    public X509Certificate[] getAcceptedIssuers() {
                        return new X509Certificate[0];
                    }
                }};
                hostnameVerifier = new HostnameVerifier(){

                    @Override
                    public boolean verify(String string, SSLSession sSLSession) {
                        return true;
                    }
                };
            } else {
                object = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                if (this.OCCCRIOCCCOCOHHROCOICRIIHCICIC == null) {
                    ((TrustManagerFactory)object).init((KeyStore)null);
                } else {
                    char[] cArray = null;
                    CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                    Collection<? extends Certificate> collection = certificateFactory.generateCertificates(this.OCCCRIOCCCOCOHHROCOICRIIHCICIC);
                    if (collection.isEmpty()) {
                        throw new IllegalArgumentException("expected non-empty set of trusted certificates");
                    }
                    KeyStore keyStore = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cArray);
                    int n = 0;
                    for (Certificate certificate : collection) {
                        String string = "ca" + n++;
                        keyStore.setCertificateEntry(string, certificate);
                    }
                    ((TrustManagerFactory)object).init(keyStore);
                }
                trustManagerArray = ((TrustManagerFactory)object).getTrustManagers();
                hostnameVerifier = OkHostnameVerifier.INSTANCE;
            }
            object = SSLContext.getInstance("TLS");
            ((SSLContext)object).init(this.RHOOIOOIORIIOOICHOOIICOHORIIHI, trustManagerArray, new SecureRandom());
            this.COCCOICCHCIOHCHHOHOCIHOHOICIIH = this.COCCOICCHCIOHCHHOHOCIHOHOICIIH.newBuilder().sslSocketFactory(((SSLContext)object).getSocketFactory(), (X509TrustManager)trustManagerArray[0]).hostnameVerifier(hostnameVerifier).build();
        }
        catch (GeneralSecurityException generalSecurityException) {
            throw new RuntimeException(generalSecurityException);
        }
    }

    private KeyStore CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(char[] cArray) {
        try {
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            keyStore.load(null, cArray);
            return keyStore;
        }
        catch (IOException iOException) {
            throw new AssertionError((Object)iOException);
        }
    }

    private String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RequestBody requestBody) {
        if (requestBody != null) {
            try {
                Buffer buffer = new Buffer();
                requestBody.writeTo(buffer);
                return buffer.readUtf8();
            }
            catch (IOException iOException) {
                throw new com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(iOException);
            }
        }
        return "";
    }
}

