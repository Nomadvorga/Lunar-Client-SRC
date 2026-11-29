/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.CaseFormat
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.RRHICHRIRRRCORIIIOICHIOIROCCRO;

import com.google.common.base.CaseFormat;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OCOIRIOIHHHOOIRICRIOCRORIIOROI;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.client.util.CCCIIRCCRROOHRROOHRICOCRRIIHOO;
import com.moonsworth.lunar.client.util.CCHRCIIOCOOCHICHORRHRRORCHOIOH;
import com.moonsworth.lunar.client.util.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.HOCOROROOHOOCRHOROHHCIOOHIIIRO;
import java.awt.Color;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Type;
import java.lang.runtime.ObjectMethods;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import org.jetbrains.annotations.Nullable;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
extends CRRRHIIOROHIIOHRHHHRHOHIHCROHC<String, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC>
implements OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    @Nullable
    public static final Path HRRORHCICICCIOHRCCHHOOOIHOHOCI;
    public static final CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC CHCHIIOIHRICRCHCRIIROHCIHRRHRR;
    private com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OICCROHRROCICHIRIIROIHRORIHORI;
    private JsonObject HCORORHHIRRIHOHOIRRRROIIRCOORC = new JsonObject();
    private CompletableFuture<HttpResponse<String>> IRIROIHIHCIHCIHRHRCHIROCIOIIRH;

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
        super();
        if (HRRORHCICICCIOHRCCHHOOOIHOHOCI != null) {
            this.OICCROHRROCICHIRIIROIHRORIHORI = new com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
        } else if (com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.MOD_METADATA.isEnabled()) {
            this.OICIHCCOHORRCORIRCICHOHCIROCHI();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC HCHHCHROHCROCHRIIHRCCHIHHRIIII(String string) {
        block11: {
            if (HRRORHCICICCIOHRCCHHOOOIHOHOCI != null) {
                return CHCHIIOIHRICRCHCRIIROHCIHRRHRR;
            }
            if (this.IRIROIHIHCIHCIHRHRCHIROCIOIIRH != null) {
                try {
                    HttpResponse<String> httpResponse = this.IRIROIHIHCIHCIHRHRCHIROCIOIIRH.get();
                    if (httpResponse.statusCode() == 200) {
                        String string2 = httpResponse.body();
                        Gson gson = new GsonBuilder().setLenient().create();
                        JsonObject jsonObject = gson.fromJson(string2, JsonObject.class);
                        try {
                            if (jsonObject.has("mods")) {
                                this.load(jsonObject);
                                break block11;
                            }
                            this.IOHICCCIICRHRCRRRHROIHCOCIOICI();
                        }
                        catch (IOException iOException) {
                            iOException.printStackTrace();
                            this.IOHICCCIICRHRCRRRHROIHCOCIOICI();
                        }
                        break block11;
                    }
                    this.IOHICCCIICRHRCRRRHROIHCOCIOICI();
                }
                catch (InterruptedException | ExecutionException exception) {
                    exception.printStackTrace();
                    this.IOHICCCIICRHRCRRRHROIHCOCIOICI();
                }
                finally {
                    this.IRIROIHIHCIHCIHRHRCHIROCIOIIRH = null;
                }
            }
        }
        return this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().getOrDefault(string, CHCHIIOIHRICRCHCRIIROHCIHRRHRR);
    }

    public void CCIHRCIHIIRIRCCRORROORHRRRICCC(Set<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC> set) {
        set.forEach(cRRRHIIOROHIIOHRHHHRHOHIHCROHC -> {
            com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.ROCOCICIOIIIRHRHOHRRHROORROOHC);
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getId(), (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC)cRRRHIIOROHIIOHRHHHRHOHIHCROHC, oOOIOHCCCRHHIIRHHIORRIOIRORICO);
        });
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, @Nullable com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO) {
        Set<String> set;
        Set<String> set2;
        Set<String> set3;
        if (oOOIOHCCCRHHIIRHHIORRIOIRORICO != null) {
            set3 = new HashSet();
            for (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC object2 : oOOIOHCCCRHHIIRHHIORRIOIRORICO.HIIHCIRCRCCIIIOOCICIICRCRCRCCR()) {
                if (object2 == com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HOHORCOROIOIRICCRHRICCHICRIHOH) {
                    return;
                }
                set3.add(object2.getName());
            }
            set2 = oOOIOHCCCRHHIIRHHIORRIOIRORICO.IRRIHHIORIOIOHCIHORHHOOOHORICI();
            set = oOOIOHCCCRHHIIRHHIORRIOIRORICO.OHCHOORCROIRCHCIHIRORHOROIRRCH();
        } else {
            set3 = Collections.emptySet();
            set2 = Collections.emptySet();
            set = Collections.emptySet();
        }
        CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(set2, set3, set, null);
        this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().put(string, cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC);
        LinkedList linkedList = new LinkedList();
        cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CORCRIRHROCICICHRHCIRCIHRHCIIO(CRHICOOOCRHRIIHHOHHCRHICHIHROC.RCCICIHRCHHHCHRCOHHCRROCOHROOR).flatMap(OHICCRROROHOORIOHHOIHIHHIRCOHC::CIRHCRCOOHRICHHIIRRRICIRRRICHH).ifPresent(linkedList::add);
        RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.ICIRCRIHROIOOORRIRRHOCRRICIICH);
        if (rHRIIIOICIOOICOHOIHHIIRORHORIR != null) {
            for (HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> hHIICHROIRHHCIRCIIOCOOHICCRIOC : rHRIIIOICIOOICOHOIHHIIRORHORIR.RRRIIIRIORHCIHRRORIRCOCHOCHRHC()) {
                if (hHIICHROIRHHCIRCIIOCOOHICCRIOC.OOCCOOOHIOORRRIICRHCIHCRHOCOHC()) continue;
                if (hHIICHROIRHHCIRCIIOCOOHICCRIOC instanceof HRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
                    HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI = (HRIIORRRCCIIHRRIOHOHHIHROCIOHI)hHIICHROIRHHCIRCIIOCOOHICCRIOC;
                    for (HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> hHIICHROIRHHCIRCIIOCOOHICCRIOC2 : hRIIORRRCCIIHRRIOHOHHIHROCIOHI.ICHCCIHRRRICCCRIHCHIIRICHCIOOI()) {
                        if (!ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hHIICHROIRHHCIRCIIOCOOHICCRIOC2)) continue;
                        linkedList.add(hHIICHROIRHHCIRCIIOCOOHICCRIOC2);
                    }
                    continue;
                }
                if (!ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hHIICHROIRHHCIRCIIOCOOHICCRIOC)) continue;
                linkedList.add(hHIICHROIRHHCIRCIIOCOOHICCRIOC);
            }
        }
        this.OICCROHRROCICHIRIIROIHRORIHORI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, new com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CCHOOIIRHOIOCRHCHCRCHHIOCRHIHR(string) + ".details", linkedList));
    }

    @Override
    protected Map<String, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> RCRROOHROIHRCRIOHRRIRICOCHIHRI() {
        return new HashMap<String, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC>();
    }

    @Override
    public String CHHCIHCHCHIIHOCICIICHHCRCOOOOI() {
        return "mod_fallback.json";
    }

    @Override
    public void load(JsonObject jsonObject) {
        this.HCORORHHIRRIHOHOIRRRROIIRCOORC = jsonObject = jsonObject.get("mods").getAsJsonObject();
        Gson gson = new Gson();
        Map map = this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII();
        map.clear();
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            map.put(entry.getKey(), gson.fromJson(entry.getValue(), CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class));
        }
        this.HHRCIRORROORRCRIICRRHCROCOHOOH();
    }

    @Override
    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject) {
        jsonObject.add("mods", this.HCORORHHIRRIHOHOIRRRROIIRCOORC);
    }

    public void OICIHCCOHORRCORIRCICHOHCIROCHI() {
        try {
            HttpRequest httpRequest = HttpRequest.newBuilder().uri(URI.create(com.moonsworth.lunar.client.util.CCIHRCIHIIRIRCCRORROORHRRRICCC.HIICICROHRCCOCCIHOHRCCIHCCHHII() + "/game/metadata/mod")).header("X-Installation-Id", CCCIIRCCRROOHRROOHRICOCRRIIHOO.CRRCRRHCCRIRHCHHHIRCICRHROHHIC).header("X-Overwolf-Muid", CCCIIRCCRROOHRROOHRICOCRRIIHOO.CCCIIHHCHCHHORHRHIOCHRIOORIIRI).GET().build();
            this.IRIROIHIHCIHCIHRHRCHIROCIOIIRH = HttpClient.newHttpClient().sendAsync(httpRequest, HttpResponse.BodyHandlers.ofString());
        }
        catch (Exception exception) {
            exception.printStackTrace();
            this.IOHICCCIICRHRCRRRHROIHCOCIOICI();
        }
    }

    @Override
    public void close() {
        if (HRRORHCICICCIOHRCCHHOOOIHOHOCI != null) {
            this.HOOOIICHCHIHORHOCRRHCCCHOOOIOH();
            try {
                this.OICCROHRROCICHIRIIROIHRORIHORI.OOOIOHCCCRHHIIRHHIORRIOIRORICO(HRRORHCICICCIOHRCCHHOOOIHOHOCI.resolve("api"));
                this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(HRRORHCICICCIOHRCCHHOOOIHOHOCI);
            }
            catch (IOException iOException) {
                throw new RuntimeException(iOException);
            }
            System.exit(0);
            return;
        }
        this.clear();
        this.HCORORHHIRRIHOHOIRRRROIIRCOORC = null;
    }

    private void HOOOIICHCHIHORHOCRRHCCCHOOOIOH() {
        Gson gson = new GsonBuilder().setPrettyPrinting().registerTypeAdapter((Type)((Object)String.class), new CCHRCIIOCOOCHICHORRHRRORCHOIOH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC()).registerTypeHierarchyAdapter(Set.class, new CCHRCIIOCOOCHICHORRHRRORCHOIOH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC()).registerTypeHierarchyAdapter(Map.class, new CCHRCIIOCOOCHICHORRHRRORCHOIOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO()).create();
        JsonObject jsonObject = gson.fromJson(gson.toJson(this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII()), JsonObject.class);
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.add("mods", jsonObject);
        File file = Paths.get(".", new String[0]).normalize().toAbsolutePath().toFile();
        File file2 = new File(file, "mod_metadata.json");
        try {
            file.mkdirs();
            file2.createNewFile();
            gson.toJson((JsonElement)jsonObject2, (Appendable)new FileWriter(file2));
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    private void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(Path path) {
        Path path2 = path.resolve("docs").resolve("developers").resolve("mods");
        Files.createDirectories(path2, new FileAttribute[0]);
        com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRHICOOOCRHRIIHHOHHCRHICHIHROC cRHICOOOCRHRIIHHOHHCRHICHIHROC = com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().OIHIOICCCIHOCIHIHHIIOIHICIICCI();
        String string = "_meta.json";
        File file = path2.resolve(string).toFile();
        file.createNewFile();
        FileWriter fileWriter = new FileWriter(file, false);
        fileWriter.write("{\n");
        List list = this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().entrySet().stream().sorted(Map.Entry.comparingByKey()).toList();
        int n = 0;
        for (Map.Entry entry : list) {
            String string2 = (String)entry.getKey();
            CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)entry.getValue();
            String string3 = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CCHOOIIRHOIOCRHCHCRCHHIOCRHIHR(string2) + ".details";
            String string4 = HOCOROROOHOOCRHOROHHCIOOHIIIRO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(string2, false).toLowerCase() + ".mdx";
            File file2 = path2.resolve(string4).toFile();
            file2.createNewFile();
            String string5 = ++n != this.HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().entrySet().size() ? "," : "";
            fileWriter.write(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIICCOOIHHCICCHOOIHRRCOHIROOHC(1) + "\"" + string4.replace(".mdx", "") + "\": \"" + HOCOROROOHOOCRHOROHHCIOOHIIIRO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(string2, true) + "\"" + string5 + "\n");
            FileWriter fileWriter2 = new FileWriter(file2, false);
            String string6 = cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string3, "name", new Object[0]);
            fileWriter2.write("# " + string6 + "\n\n");
            String string7 = cRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string3, "description", new Object[0]);
            if (!"description".equals(string7)) {
                fileWriter2.write(string7 + "\n\n");
            }
            fileWriter2.write("## Integration\n\n");
            fileWriter2.write("### How to toggle the mod\n\n");
            fileWriter2.write("```java\npublic void toggle%sExample(Player viewer, boolean value) {\n    Optional<ApolloPlayer> apolloPlayerOpt = Apollo.getPlayerManager().getPlayer(viewer.getUniqueId());\n    apolloPlayerOpt.ifPresent(apolloPlayer -> this.modSettingModule.getOptions().set(apolloPlayer, %s.ENABLED, value));\n}\n```\n\n".formatted(string6.replaceAll("[ ./]", ""), "Mod" + ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HIIOIOCHCOOIRORHCCCCHIICOOCOOH(string2)));
            fileWriter2.write("## Available options\n\n");
            List<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> list2 = this.OICCROHRROCICHIRIIROIHRORIHORI.getOptions(string2);
            for (HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> hHIICHROIRHHCIRCIIOCOOHICCRIOC : list2) {
                Object obj = hHIICHROIRHHCIRCIIOCOOHICCRIOC.get();
                String string8 = hHIICHROIRHHCIRCIIOCOOHICCRIOC instanceof com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOOIOHCCCRHHIIRHHIORRIOIRORICO ? "String" : obj.getClass().getSimpleName();
                String string9 = hHIICHROIRHHCIRCIIOCOOHICCRIOC instanceof OCOIRIOIHHHOOIRICRIOCRORIIOROI ? ((OCOIRIOIHHHOOIRICRIOCRORIIOROI)hHIICHROIRHHCIRCIIOCOOHICCRIOC).RIRCIHCCROORCHCOCHOCOIROCRICHR().get() : hHIICHROIRHHCIRCIIOCOOHICCRIOC.getId();
                String string10 = string9 + "Description";
                String string11 = hHIICHROIRHHCIRCIIOCOOHICCRIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(string10, new Object[0]);
                fileWriter2.write("- __`" + HOCOROROOHOOCRHOROHHCIOOHIIIRO.ICORIIHHHHOCIHIOOCRHCROHRHHCII(hHIICHROIRHHCIRCIIOCOOHICCRIOC.getId()) + "`__\n");
                if (!string10.equals(string11)) {
                    fileWriter2.write("    - " + string11 + "\n");
                }
                fileWriter2.write("    - Config Key: `" + CaseFormat.LOWER_CAMEL.to(CaseFormat.LOWER_HYPHEN, string9) + "`\n");
                fileWriter2.write("    - Values\n");
                fileWriter2.write("        - Type: `" + string8 + "`\n");
                fileWriter2.write("        - Default: `" + ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(hHIICHROIRHHCIRCIIOCOOHICCRIOC, obj) + "`\n");
                if (!(hHIICHROIRHHCIRCIIOCOOHICCRIOC instanceof com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOOIOHCCCRHHIIRHHIORRIOIRORICO) && hHIICHROIRHHCIRCIIOCOOHICCRIOC instanceof CCIHRCIHIIRIRCCRORROORHRRRICCC) {
                    CCIHRCIHIIRIRCCRORROORHRRRICCC cCIHRCIHIIRIRCCRORROORHRRRICCC = (CCIHRCIHIIRIRCCRORROORHRRRICCC)hHIICHROIRHHCIRCIIOCOOHICCRIOC;
                    fileWriter2.write("        - Minimum: `" + ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(hHIICHROIRHHCIRCIIOCOOHICCRIOC, cCIHRCIHIIRIRCCRORROORHRRRICCC.getMin()) + "`\n");
                    fileWriter2.write("        - Maximum: `" + ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(hHIICHROIRHHCIRCIIOCOOHICCRIOC, cCIHRCIHIIRIRCCRORROORHRRRICCC.getMax()) + "`\n\n");
                    continue;
                }
                fileWriter2.write("\n");
            }
            fileWriter2.close();
        }
        fileWriter.write("}");
        fileWriter.close();
    }

    public static boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> hHIICHROIRHHCIRCIIOCOOHICCRIOC) {
        return !hHIICHROIRHHCIRCIIOCOOHICCRIOC.OOCCOOOHIOORRRIICRHCIHCRHOCOHC() && (hHIICHROIRHHCIRCIIOCOOHICCRIOC instanceof CCIHRCIHIIRIRCCRORROORHRRRICCC || hHIICHROIRHHCIRCIIOCOOHICCRIOC instanceof com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
    }

    protected static String HIIOIOCHCOOIRORHCCCCHIICOOCOOH(String string) {
        return HOCOROROOHOOCRHOROHHCIOOHIIIRO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(string.replace('.', '_'), true);
    }

    protected static String CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> hHIICHROIRHHCIRCIIOCOOHICCRIOC, Object object) {
        if (object instanceof Integer) {
            Integer n = (Integer)object;
            if (hHIICHROIRHHCIRCIIOCOOHICCRIOC instanceof com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOOIOHCCCRHHIIRHHIORRIOIRORICO) {
                Color color = new Color(n, true);
                int n2 = color.getRed();
                int n3 = color.getGreen();
                int n4 = color.getBlue();
                int n5 = color.getAlpha();
                if (n5 < 255) {
                    return String.format("new Color(%d, %d, %d, %d)", n2, n3, n4, n5);
                }
                return String.format("new Color(%d, %d, %d)", n2, n3, n4);
            }
        }
        return object.toString() + ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RIHCHRHCOIHIIOIRIHOROCOCCCROHH(object);
    }

    protected static String ICOIIRIRRICCHHCCHRIHCHIROCOOHO(HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> hHIICHROIRHHCIRCIIOCOOHICCRIOC, Object object) {
        if (object instanceof Integer) {
            Integer n = (Integer)object;
            if (hHIICHROIRHHCIRCIIOCOOHICCRIOC instanceof com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOOIOHCCCRHHIIRHHIORRIOIRORICO) {
                return "#" + Integer.toHexString(n).toUpperCase();
            }
        }
        return object.toString() + ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RIHCHRHCOIHIIOIRIHOROCOCCCROHH(object);
    }

    protected static String RIHCHRHCOIHIIOIRIHOROCOCCCROHH(Object object) {
        if (object instanceof Float) {
            return "F";
        }
        if (object instanceof Double) {
            return "D";
        }
        if (object instanceof Long) {
            return "L";
        }
        return "";
    }

    static {
        CHCHIIOIHRICRCHCRIIROHCIHRRHRR = new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(null, null, null, null);
        String string = System.getProperty("lunar.generateModClasses");
        HRRORHCICICCIOHRCCHHOOOIHOHOCI = string == null || string.isEmpty() ? null : Path.of(string, new String[0]);
    }

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        private final String ROHROHHHIROORCHOCCRHRCHRCOHCOR;
        private final com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC IIOHHRHCHIHHOCICCOOOHHRIRIHIRR;
        private final com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO CRCCCRIHOOHOIHIHHIOIHRIHCRIOCR;
        private final boolean IIHHOIRIHRCOOOCOCHOOIRROOCCHOC;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, boolean bl) {
            super();
            this.ROHROHHHIROORCHOCCRHRCHRCOHCOR = string;
            this.IIOHHRHCHIHHOCICCOOOHHRIRIHIRR = cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
            this.CRCCCRIHOOHOIHIHHIOIHRIHCRIOCR = oOOIOHCCCRHHIIRHHIORRIOIRORICO;
            this.IIHHOIRIHRCOOOCOCHOOIRROOCCHOC = bl;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "modId;feature;details;enabledByDefault", "ROHROHHHIROORCHOCCRHRCHRCOHCOR", "IIOHHRHCHIHHOCICCOOOHHRIRIHIRR", "CRCCCRIHOOHOIHIHHIOIHRIHCRIOCR", "IIHHOIRIHRCOOOCOCHOOIRROOCCHOC"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "modId;feature;details;enabledByDefault", "ROHROHHHIROORCHOCCRHRCHRCOHCOR", "IIOHHRHCHIHHOCICCOOOHHRIRIHIRR", "CRCCCRIHOOHOIHIHHIOIHRIHCRIOCR", "IIHHOIRIHRCOOOCOCHOOIRROOCCHOC"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "modId;feature;details;enabledByDefault", "ROHROHHHIROORCHOCCRHRCHRCOHCOR", "IIOHHRHCHIHHOCICCOOOHHRIRIHIRR", "CRCCCRIHOOHOIHIHHIOIHRIHCRIOCR", "IIHHOIRIHRCOOOCOCHOOIRROOCCHOC"}, this, object);
        }

        public String CRHCRRHIIORRHRRHORRHHOCOHCRCCO() {
            return this.ROHROHHHIROORCHOCCRHRCHRCOHCOR;
        }

        public com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC OOHIRRIICRRCROOIHROHORHRCOHOCO() {
            return this.IIOHHRHCHIHHOCICCOOOHHRIRIHIRR;
        }

        public com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO RRIOCHRRRRHCHRIOCRHIRIRRCROCCC() {
            return this.CRCCCRIHOOHOIHIHHIOIHRIHCRIOCR;
        }

        public boolean enabledByDefault() {
            return this.IIHHOIRIHRCOOOCOCHOOIRROOCCHOC;
        }
    }
}

