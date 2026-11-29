/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.FileUtils
 *  org.apache.commons.io.filefilter.IOFileFilter
 *  org.apache.commons.io.filefilter.TrueFileFilter
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.IIOHIHHOIRROOCCRCRIRCRCRCCCRRI;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.zip.ZipFile;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.filefilter.IOFileFilter;
import org.apache.commons.io.filefilter.TrueFileFilter;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
extends CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    private final ExecutorService IOHRHOOIRCCOOOCORCHOOHRROOHROI = Executors.newSingleThreadExecutor();
    private final IOFileFilter RRHRIRORIIHHOIRRICRHHCRIRHORCH = new IOFileFilter(){

        public boolean accept(File file) {
            return file.isFile() && file.getName().endsWith(".rewind") || file.isFile() && file.getName().equals("project.json") && !file.getParentFile().getName().equals("backups");
        }

        public boolean accept(File file, String string) {
            return false;
        }
    };
    private boolean loaded = false;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    public void IROHIOCRHIOHIRIRROCCHOCCHIHIIR() {
        this.IOHRHOOIRCCOOOCORCHOOHRROOHROI.submit(() -> {
            OHICCRROROHOORIOHHOIHIHHIRCOHC.COIRIRRHOOOIHCRHCHOCOHOHRIIHCC.mkdirs();
            OHICCRROROHOORIOHHOIHIHHIRCOHC.ROHIIIIHHROCOIIIOHCIOHRRHRCIHC.mkdirs();
            File file = new File(OHICCRROROHOORIOHHOIHIHHIRCOHC.ROHIIIIHHROCOIIIOHCIOHRRHRCIHC, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion().HRCIRHOCOCHHOHOCCIHICCHOOOHIHC());
            List<File> list = Arrays.asList(OHICCRROROHOORIOHHOIHIHHIRCOHC.IICCHRIRRHIRRCHCOORHHICCIRIORR, file, OHICCRROROHOORIOHHOIHIHHIRCOHC.ROHIIIIHHROCOIIIOHCIOHRRHRCIHC, OHICCRROROHOORIOHHOIHIHHIRCOHC.COIRIRRHOOOIHCRHCHOCOHOHRIIHCC);
            int n = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getProtocolVersion();
            JsonArray jsonArray = new JsonArray();
            for (int i = 0; i < list.size(); ++i) {
                File[] fileArray;
                File file2 = list.get(i);
                if (!file2.isDirectory()) continue;
                Collection collection = FileUtils.listFiles((File)file2, (IOFileFilter)this.RRHRIRORIIHHOIRRICRHHCRIRHORCH, (IOFileFilter)TrueFileFilter.TRUE);
                for (File file3 : fileArray = (File[])collection.stream().sorted(Comparator.comparingLong(File::lastModified).reversed()).toArray(File[]::new)) {
                    boolean bl = false;
                    for (int j = 0; j < i; ++j) {
                        File file4 = list.get(j);
                        if (!file3.toPath().startsWith(file4.toPath())) continue;
                        bl = true;
                        break;
                    }
                    if (bl) continue;
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(file3, n, jsonArray);
                }
                if (this.loaded) continue;
                this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("entries", this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonArray));
            }
            this.loaded = true;
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(() -> this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR("entries", this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonArray)));
        });
    }

    private JsonArray OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonArray jsonArray) {
        ArrayList<JsonObject> arrayList = new ArrayList<JsonObject>();
        for (int i = 0; i < jsonArray.size(); ++i) {
            arrayList.add(jsonArray.get(i).getAsJsonObject());
        }
        arrayList.sort((jsonObject, jsonObject2) -> {
            long l = jsonObject.get("lastModifiedValue").getAsLong();
            long l2 = jsonObject2.get("lastModifiedValue").getAsLong();
            return Long.compare(l2, l);
        });
        JsonArray jsonArray2 = new JsonArray();
        for (JsonObject jsonObject3 : arrayList) {
            jsonArray2.add(jsonObject3);
        }
        return jsonArray2;
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(File file, int n, JsonArray jsonArray) {
        Object object;
        JsonObject jsonObject = new JsonObject();
        JsonArray jsonArray2 = new JsonArray();
        JsonArray jsonArray3 = new JsonArray();
        if (file.getName().equals("project.json")) {
            Object object2;
            File file2 = new File(file = file.getParentFile(), "project.json");
            if (!file2.isFile()) {
                return;
            }
            try {
                object2 = new FileInputStream(file2);
                try {
                    object = COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.fromJson((Reader)new InputStreamReader((InputStream)object2, StandardCharsets.UTF_8), CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class);
                }
                finally {
                    ((FileInputStream)object2).close();
                }
            }
            catch (Exception exception) {
                return;
            }
            if (object == null) {
                return;
            }
            jsonObject.addProperty("minecraftVersion", ((CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)object).COCCOICCHCIOHCHHOHOCIHOHOICIIH());
            jsonObject.addProperty("duration", "");
            jsonObject.addProperty("compatible", n == ((CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)object).IHIIRICIRHRIRIOROCOIOHCRHHRIRR());
            jsonObject.addProperty("type", "PROJECT");
            object2 = new JsonObject();
            if (((CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)object).HOOROHHRROCHOIOCHRHRROHHHOIIRR() != null) {
                for (Map.Entry<String, String> entry : ((CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)object).HOOROHHRROCHOIOCHRHRROHHHOIIRR().entrySet()) {
                    ((JsonObject)object2).addProperty(entry.getKey(), entry.getValue());
                }
            }
            jsonObject.add("mods", (JsonElement)object2);
            File file3 = new File(new File(file, "thumbnails"), "project.png");
            if (file3.isFile()) {
                jsonArray2.add(OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(file3.toPath(), OHICCRROROHOORIOHHOIHIHHIRCOHC.ROHIIIIHHROCOIIIOHCIOHRRHRCIHC.toPath()).toString().replace("\\", "/"));
            }
        } else {
            try {
                object = new ZipFile(file, StandardCharsets.UTF_8);
                CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.fromJson((Reader)new InputStreamReader(((ZipFile)object).getInputStream(((ZipFile)object).getEntry("metadata.json")), StandardCharsets.UTF_8), CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class);
                ((ZipFile)object).close();
                jsonObject.addProperty("minecraftVersion", cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COCCOICCHCIOHCHHOHOCIHOHOICIIH());
                jsonObject.addProperty("duration", IIOHIHHOIRROOCCRCRIRCRCRCCCRRI.RHOOIOOIORIIOOICHOOIICOHORIIHI(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HORCOCCRIOHRHCIHIORHRRHICCIHCI()));
                jsonObject.addProperty("compatible", n == cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IHIIRICIRHRIRIOROCOIOHCRHHRIRR());
                jsonObject.addProperty("type", cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHOOCHCRROHRHCRRHOHOOCHHRHOHRC() ? "SHADOW" : "REWIND");
                JsonObject jsonObject2 = new JsonObject();
                for (Map.Entry<String, String> fileArray : cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HOOROHHRROCHOIOCHRHRROHHHOIIRR().entrySet()) {
                    jsonObject2.addProperty(fileArray.getKey(), fileArray.getValue());
                }
                jsonObject.add("mods", jsonObject2);
                for (Map.Entry<String, String> entry : cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHCCHCIORHRCHOOIIOORCIROCRHORC().entrySet()) {
                    JsonObject jsonObject3 = new JsonObject();
                    jsonObject3.addProperty("id", entry.getKey());
                    jsonObject3.addProperty("name", entry.getValue());
                    jsonArray3.add(jsonObject3);
                }
                File file4 = new File(new File(file.getParentFile(), ".thumbnails"), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getId().toString());
                if (file4.isDirectory()) {
                    for (File file2 : Objects.requireNonNull(file4.listFiles())) {
                        jsonArray2.add(OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(file2.toPath(), OHICCRROROHOORIOHHOIHIHHIRCOHC.COIRIRRHOOOIHCRHCHOCOHOHRIIHCC.toPath()).toString().replace("\\", "/"));
                    }
                }
            }
            catch (Exception exception) {
                return;
            }
        }
        jsonObject.add("thumbnails", jsonArray2);
        jsonObject.add("locations", jsonArray3);
        jsonObject.addProperty("date", IIOHIHHOIRROOCCRCRIRCRCRCCCRRI.HHICRHICCCHHHHCHIRORCOHIOIOOOH(file.lastModified()));
        jsonObject.addProperty("lastModified", IIOHIHHOIRROOCCRCRIRCRCRCCCRRI.COCCOICCHCIOHCHHOHOCIHOHOICIIH(file.lastModified()));
        jsonObject.addProperty("lastModifiedValue", file.lastModified());
        object = file.getName();
        if (((String)object).endsWith(".rewind")) {
            object = ((String)object).substring(0, file.getName().length() - ".rewind".length());
        }
        jsonObject.addProperty("name", (String)object);
        jsonObject.addProperty("file", file.getAbsolutePath());
        jsonArray.add(jsonObject);
    }
}

