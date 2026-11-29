/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.cache.CacheBuilder
 *  com.google.common.cache.CacheLoader
 *  com.google.common.cache.LoadingCache
 *  com.google.common.collect.ImmutableList
 *  com.google.common.net.InternetDomainName
 *  com.google.common.util.concurrent.Futures
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.google.common.collect.ImmutableList;
import com.google.common.net.InternetDomainName;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.IICICHCOORCHOCOHHHRIICIRCOOROC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR;
import java.awt.Point;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import javax.imageio.ImageIO;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    private static final ExecutorService CHCCHHIHOORIICIHHIRIICIHHHCORR = Executors.newFixedThreadPool(1, new ThreadFactoryBuilder().setNameFormat("Hover Image Preview Downloader #%d").setDaemon(true).build());
    private final LoadingCache<String, Future<BufferedImage>> CHRHOOOIOIIIRHRRHHOCHIRIICCIOO = CacheBuilder.newBuilder().maximumSize(10L).expireAfterAccess(5L, TimeUnit.MINUTES).softValues().build((CacheLoader)new CacheLoader<String, Future<BufferedImage>>(){

        public Future<BufferedImage> CRICRRRRCICCOHOOOCCHOOROIHCRCH(String string) {
            return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.this.OICOHRRRIIROHHCIHCRRRIOHCCRROC(string);
        }

        public /* synthetic */ Object load(Object object) {
            return this.CRICRRRRCICCOHOOOCCHOOROIHCRCH((String)object);
        }
    });
    private static final HHHIHHHCCHIORIOORIHOICHOORCOOR IIOICOORHCOROIROIIIRHIROICOIHR = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "hover_image");
    private static final List<String> OORCIRIRHHROCCIRCOCIRHRIOHCOHC = ImmutableList.of((Object)"lunr.pics", (Object)"imgur.com", (Object)"i.imgur.com", (Object)"discordapp.com", (Object)"discordapp.net", (Object)"media.discordapp.net", (Object)"hypixel.net", (Object)"prnt.sc", (Object)"ibb.co", (Object)"wixmp.com", (Object)"fbcdn.net", (Object)"cdninstagram.com", (Object[])new String[]{"redd.it", "gyazo.com", "twimg.com", "mcstats.com", "lunarclientcdn.com", "moonsworth.store"});
    private static final Pattern IIOOIHRRHCCCIOROIIOORCIHRIIIOI = Pattern.compile("https://[^\\s\"']+");
    private CRIHCRIRROOHHOHCCHOCIICHHIRRHR OIOOOHROICRRICCIHOOCORIOCROOII = null;
    private boolean OIOICHIICCIOHHCCCRCIOIIICCRCOO = false;
    private String CRCROIRORCOOORRIROICCHOOHOROCC;
    private Future<BufferedImage> IOIHROIHCOOICOOOIHHOICCIOCROCR;
    private final HRIIORRRCCIIHRRIOHOHHIHROCIOHI HIOHIOCIRORHOICCHOHOIHROHRCORH;
    private final List<String> ORRRHRHIOORIRIOHCIIOCOHHOICRIH = new ArrayList<String>();
    private List<String> urls = new ArrayList<String>(2);
    private int HRRCOORRIHHROCIIRCRRHOIOOORCOH;

    protected CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
        this.HIOHIOCIRORHOICCHOHOIHROHRCORH = new HRIIORRRCCIIHRRIOHOHHIHROCIOHI(250L);
    }

    protected void COOCOOOHIOOOOCHRIRIRORHOHIOCHR(String[] stringArray) {
        this.ORRRHRHIOORIRIOHCIIOCOHHOICRIH.clear();
        Arrays.stream(stringArray).map(string -> string.toLowerCase(Locale.ROOT)).forEach(this.ORRRHRHIOORIRIOHCIIOCOHHOICRIH::add);
    }

    protected void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().CRIOCHHCCIHIRORROOIOROOIHHOIIC();
        if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.OIRCRCRRRRRORIRHIIROHOIICOIRRH().CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
            return;
        }
        if (!this.OIOICHIICCIOHHCCCRCIOIIICCRCOO || this.IOIHROIHCOOICOOOIHHOICCIOCROCR == null || !this.IOIHROIHCOOICOOOIHHOICCIOCROCR.isDone()) {
            return;
        }
        HRRIHIOIRHRCOCIHRHIRIHRROCOOHI hRRIHIOIRHRCOCIHRHIRIHRROCOOHI = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getCurrentScreenOrRewind();
        if (!(hRRIHIOIRHRCOCIHRHIRIHRROCOOHI instanceof com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR) && !(hRRIHIOIRHRCOCIHRHIRIHRROCOOHI instanceof CCIHRCIHIIRIRCCRORROORHRRRICCC)) {
            this.IHCICOHCHCCHOHHCIRRRHOCOCIICHI();
            return;
        }
        try {
            double d;
            BufferedImage bufferedImage = this.IOIHROIHCOOICOOOIHHOICCIOCROCR.get();
            if (bufferedImage == null) {
                return;
            }
            Point point = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ORHOHOICRICHRORIOCRHOHOICIOHOR();
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().ICHORIOHHRRRHHHICOIRHCIOHHIIHH().ORIIHCRRCCHORRIHCIRIRHRCIOHCOH();
            if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO != null) {
                com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIHHORIOCIOICCHHCHCOICORCHRHCO().get().COCHICOCROHCRIOOIRHOOHICHOCCCR();
                IICICHCOORCHOCOHHHRIICIRCOOROC iICICHCOORCHOCOHHHRIICIRCOOROC = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.IROICCOROICCRCOCCOHHHRORCHRIRR();
                point = new Point(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getTimer().RRRHOOHHCCRHIIROCCHOOHOIHRCHCI(), iICICHCOORCHOCOHHHRIICIRCOOROC.getScaledWidth()), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getTimer().RRRHOOHHCCRHIIROCCHOOHOIHRCHCI(), iICICHCOORCHOCOHHHRIICIRCOOROC.getScaledHeight()));
            }
            double d2 = bufferedImage.getHeight();
            double d3 = bufferedImage.getWidth();
            double d4 = (Double)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.RHOICHRRRORCCOCCCOOROIRCICHORC().get();
            double d5 = (Double)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.CIRORORCHIHCHRHRHHRCHCICCOIOOO().get();
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.OHIHHOIICORHRHIHRICCHORCHHRCCR().CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue() && d5 < 100.0) {
                if (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LSHIFT) && !this.HIOHIOCIRORHOICCHOHOIHROHRCORH.RCCRRIHCCIOHICHCOCIICIRORORIHR()) {
                    if (!this.HIOHIOCIRORHOICCHOHOIHROHRCORH.COIHRCRCHIRHCHHICHHCIRHHRCIICC()) {
                        this.HIOHIOCIRORHOICCHOHOIHROHRCORH.ICCRRORCICHHCRHROIOHOIOROHHROH(false);
                        this.HIOHIOCIRORHOICCHOHOIHROHRCORH.start();
                    } else if (this.HIOHIOCIRORHOICCHOHOIHROHRCORH.HHICRRIHHOHORRHOOHOOOIHCIHIHRO()) {
                        this.HIOHIOCIRORHOICCHOHOIHROHRCORH.stop();
                        this.HIOHIOCIRORHOICCHOHOIHROHRCORH.ICCRRORCICHHCRHROIOHOIOROHHROH(!this.HIOHIOCIRORHOICCHOHOIHROHRCORH.CCCCOHOOHHCHIOROOHHHHOIIRCIRIH());
                        this.HIOHIOCIRORHOICCHOHOIHROHRCORH.start();
                    }
                }
                d5 += (100.0 - d5) * (double)this.HIOHIOCIRORHOICCHOHOIHROHRCORH.RRCCOOCROOIICIIHROCRHCOHHCCOIR();
            }
            double d6 = d3 / d2;
            if (d2 / cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getHeight() > d3 / cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getWidth()) {
                d2 = com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.clamp(d2, d4 / 100.0 * cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getHeight(), d5 / 100.0 * cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getHeight());
                d3 = d2 * d6;
            } else {
                d3 = com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.clamp(d3, d4 / 100.0 * cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getWidth(), d5 / 100.0 * cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getWidth());
                d2 = d3 / d6;
            }
            double d7 = point.getX();
            double d8 = d = OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 6 ? cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getHeight() - point.getY() - d2 : point.getY() - d2;
            if (d < 0.0 || d + d2 > cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getHeight()) {
                d = 0.0;
            }
            if (d7 + d3 > cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getWidth()) {
                d7 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getWidth() - d3;
            }
            if (this.OIOOOHROICRRICCIHOOCORIOCROOII == null) {
                this.OIOOOHROICRRICCIHOOCORIOCROOII = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(bufferedImage);
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getTextureManager().bridge$deleteTexture(IIOICOORHCOROIROIIIRHIROICOIHR);
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getTextureManager().bridge$loadTexture(IIOICOORHCOROIROIIIRHIROICOIHR, this.OIOOOHROICRRICCIHOOCORIOCROOII);
            }
            OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOICIOIRHOIOORIHORHORCIOOHIICR();
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.ORHRRCORORRHIRIHHHICIOORIHOOIR();
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.COHHCRIOIOOIIIHRCIHIIICHOCCOHH();
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.translate(0.0, 0.0, 200.0);
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CROHOCIIIIIRRCRIICOCHIIHHICIRR.get(IIOICOORHCOROIROIIIRHIROICOIHR)).HRICHORICCCRCCHOICIRRHOROORIHI().ICOIIRIRRICCHHCCHRIHCHIROCOOHO(d7, d + d2, 0.0).ICOIIRIRRICCHHCCHRIHCHIROCOOHO(0.0f, 1.0f).ICOIIRIRRICCHHCCHRIHCHIROCOOHO(255, 255, 255, 255).OCHCHHRHHCIIIHRHIROOIHRCIRIHHI().ICOIIRIRRICCHHCCHRIHCHIROCOOHO(d7 + d3, d + d2, 0.0).ICOIIRIRRICCHHCCHRIHCHIROCOOHO(1.0f, 1.0f).ICOIIRIRRICCHHCCHRIHCHIROCOOHO(255, 255, 255, 255).OCHCHHRHHCIIIHRHIROOIHRCIRIHHI().ICOIIRIRRICCHHCCHRIHCHIROCOOHO(d7 + d3, d, 0.0).ICOIIRIRRICCHHCCHRIHCHIROCOOHO(1.0f, 0.0f).ICOIIRIRRICCHHCCHRIHCHIROCOOHO(255, 255, 255, 255).OCHCHHRHHCIIIHRHIROOIHRCIRIHHI().ICOIIRIRRICCHHCCHRIHCHIROCOOHO(d7, d, 0.0).ICOIIRIRRICCHHCCHRIHCHIROCOOHO(0.0f, 0.0f).ICOIIRIRRICCHHCCHRIHCHIROCOOHO(255, 255, 255, 255).OCHCHHRHHCIIIHRHIROOIHRCIRIHHI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.BATCHED);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private Future<BufferedImage> OICOHRRRIIROHHCIHCRRRIOHCCRROC(String string) {
        String string2;
        URL uRL;
        try {
            uRL = new URL(string);
            string2 = InternetDomainName.from((String)uRL.getHost()).topPrivateDomain().toString();
        }
        catch (Exception exception) {
            return Futures.immediateFuture(null);
        }
        if (!OORCIRIRHHROCCIRCOCIRHRIOHCOHC.contains(string2) && !this.ORRRHRHIOORIRIOHCIIOCOHHOICRIH.contains(string2)) {
            return Futures.immediateFuture(null);
        }
        Callable<BufferedImage> callable = () -> {
            HttpURLConnection httpURLConnection = null;
            try {
                Object object;
                block19: {
                    BufferedImage bufferedImage;
                    InputStream inputStream;
                    block17: {
                        BufferedImage bufferedImage2;
                        block18: {
                            httpURLConnection = (HttpURLConnection)uRL.openConnection();
                            httpURLConnection.setRequestMethod("GET");
                            httpURLConnection.addRequestProperty("Accept", "image/*");
                            httpURLConnection.addRequestProperty("User-Agent", "LunarClient-Java");
                            inputStream = httpURLConnection.getInputStream();
                            bufferedImage = ImageIO.read(inputStream);
                            if (bufferedImage != null) break block17;
                            bufferedImage2 = null;
                            if (inputStream == null) break block18;
                            inputStream.close();
                        }
                        return bufferedImage2;
                    }
                    try {
                        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 6) {
                            object = bufferedImage.getRGB(0, 0, bufferedImage.getWidth(), bufferedImage.getHeight(), null, 0, bufferedImage.getWidth());
                            for (int i = 0; i < ((Object)object).length; ++i) {
                                object[i] = ROHRORIOICHORHHHCRCIIRRHCCCOIR.RCOHCIHCCCHCRORRCRIIIRHRRHORIR((int)object[i]);
                            }
                            bufferedImage.setRGB(0, 0, bufferedImage.getWidth(), bufferedImage.getHeight(), (int[])object, 0, bufferedImage.getWidth());
                        }
                        object = bufferedImage;
                        if (inputStream == null) break block19;
                    }
                    catch (Throwable throwable) {
                        try {
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                }
                                catch (Throwable throwable2) {
                                    throwable.addSuppressed(throwable2);
                                }
                            }
                            throw throwable;
                        }
                        catch (Throwable throwable3) {
                            if (!(throwable3 instanceof IOException)) {
                                throwable3.printStackTrace();
                            }
                            bufferedImage = null;
                            return bufferedImage;
                        }
                    }
                    inputStream.close();
                }
                return object;
            }
            finally {
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
            }
        };
        return CHCCHHIHOORIICIHHIRIICIHHHCORR.submit(callable);
    }

    @NotNull
    private String HRRCOOIIOIIICOCOCCIROHHRIOIRRC(@NotNull String object) {
        if (((String)object).startsWith("https://lunr.pics/")) {
            return ((String)object).replace("https://lunr.pics/", "https://lunr.pics/i/") + ".png";
        }
        if (((String)object).startsWith("https://imgur.com/")) {
            object = ((String)object).replace("https://imgur.com/", "https://i.imgur.com/") + ".png";
        }
        return object;
    }

    public boolean ROCOHOOIRICOHRRCORHOROOCHOHIRC(@Nullable String string) {
        Object object;
        String string2;
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().CRIOCHHCCIHIRORROOIOROOIHHOIIC();
        if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OIRCRCRRRRRORIRHIIROHOIICOIRRH().CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
            return false;
        }
        this.urls.clear();
        if (string != null) {
            this.urls.add(string);
        } else {
            Component component = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getGuiIngame().bridge$getChatGUI().bridge$getMessageContentByLunarId(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCRICOCHHCRCCIORCIIRHRCHIRCIHI());
            if (component == null) {
                return false;
            }
            string2 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextWithoutFormattingCodes(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextContent(component));
            object = IIOOIHRRHCCCIOROIIOORCIHRIIIOI.matcher(string2);
            while (((Matcher)object).find()) {
                this.urls.add(this.HRRCOOIIOIIICOCOCCIROHHRIOIRRC(((Matcher)object).group()));
            }
        }
        if (this.urls.isEmpty()) {
            return false;
        }
        int n = this.HRRCOORRIHHROCIIRCRRHOIOOORCOH % this.urls.size();
        string2 = this.urls.get(n);
        if (this.OIOICHIICCIOHHCCCRCIOIIICCRCOO && string2.equals(this.CRCROIRORCOOORRIROICCHOOHOROCC)) {
            return true;
        }
        try {
            object = (Future)this.CHRHOOOIOIIIRHRRHHOCHIRIICCIOO.get((Object)string2);
            if (this.urls.size() > 1 && this.OIOICHIICCIOHHCCCRCIOIIICCRCOO && this.IOIHROIHCOOICOOOIHHOICCIOCROCR != null && this.IOIHROIHCOOICOOOIHHOICCIOCROCR.isDone() && !object.isDone()) {
                return true;
            }
            this.IOIHROIHCOOICOOOIHHOICCIOCROCR = object;
            this.OIOICHIICCIOHHCCCRCIOIIICCRCOO = true;
            this.CRCROIRORCOOORRIROICCHOOHOROCC = string2;
            this.OIOOOHROICRRICCIHOOCORIOCROOII = null;
            return true;
        }
        catch (ExecutionException executionException) {
            executionException.printStackTrace();
            return false;
        }
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        if (!oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCOHIROHORIIHHOHHRIHRCIOROOIOC() && oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CCCHIHHCOHOROHIHOCROOCCOCROOIO() == com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.DOWN && oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RHOIOCIROICIOCIROOOOIHRROOHRCO() == com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LCONTROL) {
            ++this.HRRCOORRIHHROCIIRCRRHOIOOORCOH;
        }
    }

    public void IHCICOHCHCCHOHHCIRRRHOCOCIICHI() {
        this.OIOICHIICCIOHHCCCRCIOIIICCRCOO = false;
        this.IOIHROIHCOOICOOOIHHOICCIOCROCR = null;
        this.OIOOOHROICRRICCIHOOCORIOCROOII = null;
        this.HIOHIOCIRORHOICCHOHOIHROHRCORH.stop();
        this.HIOHIOCIRORHOICCHOHOIHROHRCORH.ICCRRORCICHHCRHROIOHOIOROHHROH(false);
    }

    protected void clearCache() {
        this.CHRHOOOIOIIIRHRRHHOCHIRIICCIOO.invalidateAll();
    }

    static {
    }
}

