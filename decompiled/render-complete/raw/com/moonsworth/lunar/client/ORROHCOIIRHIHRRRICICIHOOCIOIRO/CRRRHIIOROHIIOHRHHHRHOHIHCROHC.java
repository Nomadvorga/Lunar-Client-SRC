/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.EvictingQueue
 *  com.google.common.collect.Queues
 *  com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  com.moonsworth.lunar.ichor.CRIHCRIRROOHHOHCCHOCIICHHIRRHR
 *  com.moonsworth.lunar.ichor.api.IchorAPI
 *  io.sentry.Breadcrumb
 *  io.sentry.Hint
 *  io.sentry.Sentry
 *  io.sentry.SentryEvent
 *  io.sentry.SentryLevel
 *  io.sentry.protocol.App
 *  io.sentry.protocol.Device
 *  io.sentry.protocol.OperatingSystem
 *  io.sentry.protocol.SentryId
 */
package com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO;

import com.google.common.collect.EvictingQueue;
import com.google.common.collect.Queues;
import com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.util.CCCIIRCCRROOHRROOHRICOCRRIIHOO;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.ichor.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.ichor.api.IchorAPI;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.Sentry;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.protocol.App;
import io.sentry.protocol.Device;
import io.sentry.protocol.OperatingSystem;
import io.sentry.protocol.SentryId;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.Queue;
import java.util.Set;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    private static final boolean RROOHOICRIRRCIHRIRIIOIOIIICOHC = Boolean.parseBoolean(System.getProperty("lunar.sentryDebug", "false"));
    private static final boolean CCIRHOCHHCRCORROOHCORHIOCIRIOO = Boolean.parseBoolean(System.getProperty("lunar.sentrySendErrors", Boolean.toString(com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHICOHHCOICORRHIRICCOOCIICHC)));
    private static final String CRHHROROCCHIRCROCCORHOOOOHOICH = "https://49db0029d2304d69bd80986185f7fafd@o923049.ingest.sentry.io/6029559";
    private static final String ICCRHIRIOOCHHICICICIRCORRCIIIR = "https://49c0ccff7276e28e55e9e82de4addd1d@o923049.ingest.sentry.io/6029559";
    private static final int CCOIOHOICCHCIHCRORRCCHORCHIIHI = 100;
    private static long HIOOCOIIRRRIRHRROHCOICRHHROCOH = 0L;
    private static int CIIROIRRIRHIOOROOHHIOHRHCCIHHH = 0;
    @NotNull
    private static final Queue<Breadcrumb> OCCOHCHHORICHOHCHHOCHICHHCIHHI = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.createBreadcrumbsList(50);

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    public static void init() {
        Sentry.init(sentryOptions -> {
            sentryOptions.setMaxBreadcrumbs(100);
            sentryOptions.setBeforeSend(CRRRHIIOROHIIOHRHHHRHOHIHCROHC::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
            sentryOptions.setAttachServerName(false);
            sentryOptions.setDsn(COIRICIRIIORIRCORHOHICHOHHHRHO.IHHIHCHOCOCIHCOCOHRRRHRORHOOCI ? "https://49db0029d2304d69bd80986185f7fafd@o923049.ingest.sentry.io/6029559" : "https://49c0ccff7276e28e55e9e82de4addd1d@o923049.ingest.sentry.io/6029559");
            sentryOptions.setEnvironment(com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCOCCHHCIHIHCRIIIHHCOIRRHCHORC.replaceAll("/", "_"));
            sentryOptions.setDebug(!com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHICOHHCOICORRHIRICCOOCIICHC && RROOHOICRIRRCIHRIRIIOIOIIICOHC);
            sentryOptions.setProguardUuid(com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IIIOIICHCRRHIORICICRIOCIHRHIIR);
            String string = com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCOCCHHCIHIHCRIIIHHCOIRRHCHORC + "@" + com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHHCOCIHRROHCHIIIHROHORICROO;
            sentryOptions.setRelease(string.replace('/', '_'));
            sentryOptions.setEnableUncaughtExceptionHandler(false);
            String string2 = CCCIIRCCRROOHRROOHRICOCRRIIHOO.IHIRRRCHHIHIHRCHICOICCIIHIIOHH;
            if (!Set.of("?", "not supplied").contains(string2)) {
                sentryOptions.addTracingOrigin(string2);
            }
            if (COIRICIRIIORIRCORHOHICHOHHHRHO.IHHIHCHOCOCIHCOCOHRRRHRORHOOCI) {
                sentryOptions.setTracesSampler(samplingContext -> {
                    if (com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SENTRY_TRACE_SAMPLING.isEnabled()) {
                        return 0.05;
                    }
                    return 0.0;
                });
            } else {
                sentryOptions.setTracesSampleRate(Double.valueOf(1.0));
            }
        }, (boolean)true);
        IchorAPI.getPipeline(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class).ifPresent(cRIHCRIRROOHHOHCCHOCIICHHIRRHR -> cRIHCRIRROOHHOHCCHOCIICHHIRRHR.IHROOICRORCICORCCOIHRCRHIOIHCR().CCHCCRIHHCROOCROOIHHOOORCOOHIO(throwable -> {
            throwable.printStackTrace();
            String string = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(SentryLevel.FATAL, "LCCR", "IchorPipeline Error Handler", throwable, null);
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("IchorPipeline Error Handler", (Object)("Submitting Sentry event with ID " + string), new Object[0]);
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Breadcrumb.error((String)(throwable.getClass().getName() + ": " + CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(throwable).getMessage())));
        }));
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Breadcrumb breadcrumb) {
        OCCOHCHHORICHOHCHHOCHICHHCIHHI.add(breadcrumb);
        Sentry.addBreadcrumb((Breadcrumb)breadcrumb);
    }

    private static SentryEvent CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@NotNull SentryEvent sentryEvent, @Nullable Object object) {
        Hint hint;
        Object object2;
        if (!CCIRHOCHHCRCORROOHCORHIOCIRIOO) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("Report Handler", (Object)"Dropping Sentry event as error sending is disabled.", new Object[0]);
            return null;
        }
        Throwable throwable = sentryEvent.getThrowable();
        if (throwable != null && !CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(throwable)) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("Report Handler", (Object)"Dropping Sentry event as error is not useful.", new Object[0]);
            return null;
        }
        if (sentryEvent.getLevel() != SentryLevel.FATAL) {
            if (HIOOCOIIRRRIRHRROHCOICRHHROCOH == 0L) {
                HIOOCOIIRRRIRHRROHCOICRHHROCOH = OCCCRIOCCCOCOHHROCOICRIIHCICIC.CHICIHRHOIIHOOCCRRIIOCRHRICHCO();
            }
            if (CIIROIRRIRHIOOROOHHIOHRHCCIHHH >= 5) {
                if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.CHICIHRHOIIHOOCCRRIIOCRHRICHCO() - HIOOCOIIRRRIRHRROHCOICRHHROCOH < 60000L) {
                    HIOOCOIIRRRIRHRROHCOICRHHROCOH = OCCCRIOCCCOCOHHROCOICRIIHCICIC.CHICIHRHOIIHOOCCRRIIOCRHRICHCO();
                    com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("Report Handler", (Object)"Dropping Sentry event due to rate limit.", new Object[0]);
                    return null;
                }
                HIOOCOIIRRRIRHRROHCOICRHHROCOH = OCCCRIOCCCOCOHHROCOICRIIHCICIC.CHICIHRHOIIHOOCCRRIIOCRHRICHCO();
                CIIROIRRIRHIOOROOHHIOHRHCCIHHH = 0;
            }
        }
        boolean bl = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC() != null && CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI() != null;
        Optional optional = IchorAPI.getPipeline((Object)CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class.getClassLoader());
        List<String> list = optional.isEmpty() ? List.of() : ((CRIHCRIRROOHHOHCCHOCIICHHIRRHR)optional.get()).RIRIRRORIOIRRRRIHORHIIOCRROOCC().map(cRRRHIIOROHIIOHRHHHRHOHIHCROHC -> cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getId() + "=" + cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getVersion()).sorted().toList();
        sentryEvent.setTag("minecraft_version", com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion().HRCIRHOCOCHHOHOCCIHICCHOOOHIHC());
        sentryEvent.setTag("launcher_version", CCCIIRCCRROOHRROOHRICOCRRIIHOO.IIOIICRRCCCIRHCHHOCOOROCIRCCIH);
        sentryEvent.setTag("canary_token", CCCIIRCCRROOHRROOHRICOCRRIIHOO.HCRCHCROIHHIHIRCCCOHIOIHRRHRRR);
        sentryEvent.setTag("lunar_version", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHICICIIIHIRCRIIIIHHROHHOIOORR());
        sentryEvent.setTag("ichor_modules", String.join((CharSequence)",", CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HOHIHCIHCHCOHRCOOCCHIOOCORCIHR()));
        sentryEvent.setTag("external_mods", list.isEmpty() ? "unknown" : CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HHIICOHCRCHCOHRCRHHROHRRRIRCCC(list));
        if (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ROHRCOCIOHCROOHCICRRCRHIHHOIOI().OIHRCRHROHCOHOHHRIOIHOCIOOCRIC()) {
            sentryEvent.setTag("gpu_vendor", com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ROHRCOCIOHCROOHCICRRCRHIHHOIOI().CIHCICHOROHCHRIRRORCRRHOHRHCHO().ROIIOIHICHIIHOOIOCROOCICIOCIOO);
        }
        if (object instanceof Hint && (object2 = (hint = (Hint)object).get("geckolib_cosmetic")) != null) {
            sentryEvent.setTag("geckolib_cosmetic", (String)object2);
        }
        hint = sentryEvent.getContexts();
        object2 = new OperatingSystem();
        object2.setName(COIRICIRIIORIRCORHOHICHOHHHRHO.CORRHRORRHOCIICCHHOCRRIHRCRCCC);
        object2.setVersion(System.getProperty("os.version"));
        hint.setOperatingSystem((OperatingSystem)object2);
        Device device = new Device();
        device.setCpuDescription(bl ? com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCRCOHOIRHIIRIIIOOOHIIHOCIICRI().IOHIORCICRCROHOCCOHROHCROHRCIR() : "unknown");
        device.setArchs(new String[]{COIRICIRIIORIRCORHOHICHOHHHRHO.CHHRRIHHCIHRCRIIOHIORRRRHRCIRR});
        if (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC() == null || CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().OIHIOICCCIHOCIHIHHIIOIHICIICCI() == null) {
            device.setLanguage(CCCIIRCCRROOHRROOHRICOCRRIIHOO.IORCICIIRRROOHCICCHHCRRHOIHIHI.split("_")[0]);
        } else {
            device.setLanguage(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().OIHIOICCCIHOCIHIHHIIOIHICIICCI().IHCCCCRHRHOIOROCHCHOICIHHHRHOR().getBase());
        }
        hint.setDevice(device);
        App app = new App();
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        Runtime runtime = Runtime.getRuntime();
        String string = bl ? (OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getCurrentServerData() == null ? "None" : OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getCurrentServerData().bridge$serverIP()) : "unknown";
        hashMap.put("connected_server", string);
        hashMap.put("total_memory_mb", (int)((double)runtime.totalMemory() / 1048576.0));
        hashMap.put("free_memory_mb", (int)((double)runtime.freeMemory() / 1048576.0));
        hashMap.put("max_memory_mb", (int)((double)runtime.maxMemory() / 1048576.0));
        hashMap.put("fps", bl ? OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getDebugFPS() : -1);
        hashMap.put("installation_id", CCCIIRCCRROOHRROOHRICOCRRIIHOO.CRRCRRHCCRIRHCHHHIRCICRHROHHIC);
        hashMap.put("overwolf_muid", CCCIIRCCRROOHRROOHRICOCRRIIHOO.CCCIIHHCHCHHORHRHIOCHRIOORIIRI);
        hashMap.put("resource_pack", OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSelectedResourcePack().bridge$getPackName());
        hashMap.put("external_mods", list.isEmpty() ? "unknown" : String.join((CharSequence)",", list));
        if (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ROHRCOCIOHCROOHCICRRCRHIHHOIOI().OIHRCRHROHCOHOHHRIOIHOCIOOCRIC()) {
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC2 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ROHRCOCIOHCROOHCICRRCRHIHHOIOI().CIHCICHOROHCHRIRRORCRRHOHRHCHO();
            hashMap.put("gpu_renderer", cRRRHIIOROHIIOHRHHHRHOHIHCROHC2.HHOOOCCIOCICROHHHCHRIICCHHHOOO);
            hashMap.put("gpu_vendor", cRRRHIIOROHIIOHRHHHRHOHIHCROHC2.ROIIOIHICHIIHOOIOCROOCICIOCIOO);
        }
        app.setUnknown(hashMap);
        hint.setApp(app);
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(sentryEvent);
        ++CIIROIRRIRHIOOROOHHIOHRHCCIHHH;
        return sentryEvent;
    }

    private static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(SentryEvent sentryEvent) {
        if (OCCOHCHHORICHOHCHHOCHICHHCIHHI.isEmpty()) {
            return;
        }
        List list = sentryEvent.getBreadcrumbs();
        if (list != null) {
            ArrayList<Object> arrayList = new ArrayList<Object>(list.size() + OCCOHCHHORICHOHCHHOCHICHHCIHHI.size());
            int n = 0;
            for (Breadcrumb breadcrumb : OCCOHCHHORICHOHCHHOCHICHHCIHHI) {
                if (!list.contains(breadcrumb)) {
                    arrayList.add(breadcrumb);
                    continue;
                }
                ++n;
            }
            int n2 = OCCOHCHHORICHOHCHHOCHICHHCIHHI.size() - n;
            if (list.size() + n2 > 100) {
                int n3 = 100 - n2;
                ArrayList<Breadcrumb> arrayList2 = new ArrayList<Breadcrumb>(100);
                for (int i = list.size() - 1; i > 0; --i) {
                    Breadcrumb breadcrumb = (Breadcrumb)list.get(i);
                    if (!OCCOHCHHORICHOHCHHOCHICHHCIHHI.contains(breadcrumb)) {
                        if (n3 == 0) continue;
                        --n3;
                    }
                    arrayList2.add(0, breadcrumb);
                }
                arrayList.addAll(arrayList2);
            } else {
                arrayList.addAll(list);
            }
            sentryEvent.setBreadcrumbs(arrayList);
        } else {
            sentryEvent.setBreadcrumbs(new ArrayList<Breadcrumb>(OCCOHCHHORICHOHCHHOCHICHHCIHHI));
        }
    }

    @Nullable
    private static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(SentryLevel sentryLevel, String string, String string2, Throwable throwable, @Nullable Hint hint) {
        SentryId sentryId = Sentry.captureException((Throwable)(throwable = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(throwable)), (Hint)hint, iScope -> {
            iScope.setLevel(sentryLevel);
            iScope.setTag("capture_location", string2);
        });
        if (sentryId.equals((Object)SentryId.EMPTY_ID)) {
            return null;
        }
        return string + "-" + String.valueOf(sentryId);
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Throwable throwable, String string) {
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(throwable, string, true, null);
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Throwable throwable, String string, boolean bl, @Nullable Hint hint) {
        if (bl) {
            throwable.printStackTrace();
        }
        String string2 = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(SentryLevel.ERROR, "LCEX", string, throwable, hint);
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(string, (Object)("Submitting Sentry event with ID " + string2), new Object[0]);
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        Throwable throwable = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getCause();
        String string = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(SentryLevel.FATAL, "LCCR", "Minecraft Crash Report Handler", throwable, null);
        if (string != null) {
            HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HRRRRRORHOHOHHHROCOIOOIIOHICCR(string);
        }
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (throwable instanceof OutOfMemoryError) {
            new Thread(() -> JOptionPane.showMessageDialog(null, "Your client has ran out of memory.\nYou can increase memory allocation in the launcher. \n\nPlease use the following code (also copied to your clipboard) when submitting a bug report: \n\n" + string, "Out of Memory", 2)).start();
        } else {
            new Thread(() -> JOptionPane.showMessageDialog(null, "Your client has crashed. \n\nPlease use the following code (also copied to your clipboard) when submitting a bug report: \n\n" + string, "Something went wrong", 2)).start();
        }
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)"==============================", new Object[0]);
        if (string != null) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)("Report Id: " + string), new Object[0]);
        }
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)("MC version: " + com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion().HRCIRHOCOCHHOHOCCIHICCHOOOHIHC()), new Object[0]);
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)("Branch: " + com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCOCCHHCIHIHCRIIIHHCOIRRHCHORC), new Object[0]);
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)("Commit: " + com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHHCOCIHRROHCHIIIHROHORICROO + " (" + com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIRHCRIIRHRIROCCOIHHROHHCCCORR + ")"), new Object[0]);
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)("Modules: " + Arrays.toString(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HOHIHCIHCHCOHRCOOCCHIOOCORCIHR())), new Object[0]);
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)("OS: " + COIRICIRIIORIRCORHOHICHOHHHRHO.CORRHRORRHOCIICCHHOCRRIHRCRCCC), new Object[0]);
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)("Arch: " + COIRICIRIIORIRCORHOHICHOHHHRHO.CHHRRIHHCIHRCRIIOHIORRRRHRCIRR), new Object[0]);
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)("Launcher Version: " + CCCIIRCCRROOHRROOHRICOCRRIIHOO.IIOIICRRCCCIRHCHHOCOOROCIRCCIH), new Object[0]);
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)("Launcher ID: " + CCCIIRCCRROOHRROOHRICOCRRIIHOO.CRRCRRHCCRIRHCHHHIRCICRHROHHIC), new Object[0]);
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)("Overwolf MUID: " + CCCIIRCCRROOHRROOHRICOCRRIIHOO.CCCIIHHCHCHHORHRHIOCHRIOORIIRI), new Object[0]);
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)("Launch ID: " + CCCIIRCCRROOHRROOHRICOCRRIIHOO.ICCIIHICHIIHRROCRORROHICCCICIH), new Object[0]);
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)("Sentry Trace ID: " + CCCIIRCCRROOHRROOHRICOCRRIIHOO.IHIRRRCHHIHIHRCHICOICCIIHIIOHH), new Object[0]);
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)"==============================", new Object[0]);
        if (com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHICOHHCOICORRHIRICCOOCIICHC) {
            try {
                Thread.sleep(5000L);
            }
            catch (InterruptedException interruptedException) {
                // empty catch block
            }
        }
    }

    public static String[] HOHIHCIHCHCOHRCOOCCHIOOCORCIHR() {
        return IchorAPI.getPipeline((Object)CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class.getClassLoader()).map(cRIHCRIRROOHHOHCCHOCIICHHIRRHR -> (String[])cRIHCRIRROOHHOHCCHOCIICHHIRRHR.RIRORCRICIRCIIICCRHHHORHCIRHRO().keySet().toArray(String[]::new)).orElse(new String[0]);
    }

    public static String HHIICOHCRCHCOHRCRHHROHRRRIRCCC(List<String> list) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(String.join((CharSequence)",", list).getBytes(StandardCharsets.UTF_8));
            return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IIHCHIIHCOIICRRCIOCOIRHHHHHRHR((byte[])messageDigest.digest());
        }
        catch (Exception exception) {
            return "unknown";
        }
    }

    @NotNull
    private static Queue<Breadcrumb> createBreadcrumbsList(int n) {
        return Queues.synchronizedQueue((Queue)EvictingQueue.create((int)n));
    }

    static {
    }
}

