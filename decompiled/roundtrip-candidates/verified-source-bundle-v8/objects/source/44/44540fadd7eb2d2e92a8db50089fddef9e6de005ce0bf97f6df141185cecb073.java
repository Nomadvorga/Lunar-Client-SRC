/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.BiMap
 *  com.google.common.collect.HashBiMap
 *  lombok.Generated
 *  org.apache.commons.lang3.ArrayUtils
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.util.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;
import java.io.File;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import lombok.Generated;
import org.apache.commons.lang3.ArrayUtils;

@HRRIHIOIRHRCOCIHRHIRIHRROCOOHI
public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public static final String[] RIHROROOCRCHIRHCOCOOCHHIOCHHHR = new String[]{"mp3", "wav", "aiff", "aif", "aifc", "au", "snd", "mid", "midi", "rmi", "ogg", "opus", "oga", "m4a", "caf"};
    public static final String[] HHHHHIIRRIHRHORRIIIRHHORIHHHCI = new String[]{"rewind"};
    public static final String[] IHIOOIRORHCHCCICCCHCOHCRCIIIOO = new String[]{"png", "jpg", "jpeg", "gif", "bmp", "tiff", "webp", "svg"};
    public static final String[] IIOIHCRHOROOORCIHRRRHIICHIROCC = (String[])ArrayUtils.addAll((Object[])RIHROROOCRCHIRHCOCOOCHHIOCHHHR, (Object[])((String[])ArrayUtils.addAll((Object[])HHHHHIIRRIHRHORRIIIRHHORIHHHCI, (Object[])IHIOOIRORHCHCCICCCHCOHCRCIIIOO)));
    private final BiMap<UUID, File> RCCCIOHCCCORCRIHCOOCCHRIOORRIC = HashBiMap.create();

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    public Set<Map.Entry<UUID, File>> entrySet() {
        return this.RCCCIOHCCCORCRIHCOOCCHRIOORRIC.entrySet();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(UUID uUID, File file) {
        if (!this.RCCCIOHCCCORCRIHCOOCCHRIOORRIC.containsValue((Object)file)) {
            this.RCCCIOHCCCORCRIHCOOCCHRIOORRIC.put((Object)uUID, (Object)file);
        }
    }

    public UUID OHICCRROROHOORIOHHOIHIHHIRCOHC(File file) {
        UUID uUID = (UUID)this.RCCCIOHCCCORCRIHCOOCCHRIOORRIC.inverse().get((Object)file);
        if (uUID != null) {
            return uUID;
        }
        uUID = UUID.randomUUID();
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(uUID, file);
        return uUID;
    }

    public File IROOICRHIOHHCHCHOCCRCROCRRCOHR(UUID uUID) {
        return (File)this.RCCCIOHCCCORCRIHCOOCCHRIOORRIC.remove((Object)uUID);
    }

    public File IHIHROICRRHCROCIIIOOHIIHICORIH(UUID uUID) {
        return (File)this.RCCCIOHCCCORCRIHCOOCCHRIOORRIC.get((Object)uUID);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, UUID uUID, Runnable runnable, Runnable runnable2, Runnable runnable3) {
        File file = this.IHIHROICRRHCROCIIIOOHIIHICORIH(uUID);
        com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HROOIOOHIROOHOHCIIRRCRIHIOOHRR();
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OIHCCHOIIHRHRORIORHCHIRROOHCHI().contains(file.getName())) {
            file = new File(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HOORCCRHHIHHHCRCCCRIIIHIHCCHIO(), file.getName());
        }
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(file, runnable, runnable2, runnable3);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(File file, Runnable runnable, Runnable runnable2, Runnable runnable3) {
        if (file == null || !file.isFile()) {
            return;
        }
        if (this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(file, HHHHHIIRRIHRHORRIIIRHHORIHHHCI)) {
            runnable.run();
        } else if (this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(file, RIHROROOCRCHIRHCOCOOCHHIOCHHHR)) {
            runnable2.run();
        } else if (this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(file, IHIOOIRORHCHCCICCCHCOHCRCIIIOO)) {
            runnable3.run();
        }
    }

    private boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(File file, String[] stringArray) {
        for (String string : stringArray) {
            if (!file.getName().endsWith(string)) continue;
            return true;
        }
        return false;
    }

    static {
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends TypeAdapter<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> {
        private final com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RIRRHIRICORIHHHOIRHRIHROHOIROH;

        public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
            JsonObject jsonObject = new JsonObject();
            for (Map.Entry entry : oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCCCIOHCCCORCRIHCOOCCHRIOORRIC.entrySet()) {
                String string = OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(((File)entry.getValue()).toPath(), this.RIRRHIRICORIHHHOIRHRIHROHOIROH.RIROCIIRIHIOHRCCCHHHHCICOCRHRR().toPath()).toString().replace("\\", "/");
                jsonObject.addProperty(((UUID)entry.getKey()).toString(), string);
            }
            this.RIRRHIRICORIHHHOIRHRIHROHOIROH.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().toJson((JsonElement)jsonObject, jsonWriter);
        }

        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HCHOIHIRCROIOHHRHIOIOIOORRRIRC(JsonReader jsonReader) {
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO();
            JsonObject jsonObject = (JsonObject)this.RIRRHIRICORIHHHOIRHRIHROHOIROH.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(jsonReader, (Type)((Object)JsonObject.class));
            for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                File file = this.RIRRHIRICORIHHHOIRHRIHROHOIROH.RIROCIIRIHIOHRCCCHHHHCICOCRHRR().toPath().resolve(entry.getValue().getAsString()).toFile();
                try {
                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCCCIOHCCCORCRIHCOOCCHRIOORRIC.put((Object)UUID.fromString(entry.getKey()), (Object)file);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
            return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            super();
            this.RIRRHIRICORIHHHOIRHRIHROHOIROH = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        }

        @Override
        public /* synthetic */ Object read(JsonReader jsonReader) {
            return this.HCHOIHIRCROIOHHRHIOIOIOORRRIRC(jsonReader);
        }

        @Override
        public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)object);
        }
    }
}

