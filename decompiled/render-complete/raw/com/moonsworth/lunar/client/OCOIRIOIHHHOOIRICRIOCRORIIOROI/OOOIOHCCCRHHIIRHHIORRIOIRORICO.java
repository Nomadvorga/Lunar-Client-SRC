/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.io.Files
 *  io.sentry.Attachment
 *  io.sentry.Hint
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI;

import com.google.common.io.Files;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import io.sentry.Attachment;
import io.sentry.Hint;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.Charset;

public interface OOOIOHCCCRHHIIRHHIORRIOIRORICO
extends CRIHCRIRROOHHOHCCHOCIICHHIRRHR {
    public String CHHCIHCHCHIIHOCICIICHHCRCOOOOI();

    default public File ORCHOHHRRIHOOOHIHRRHHOOROIOORR() {
        return new File(COIRICIRIIORIRCORHOHICHOHHHRHO.OCRCHRCCOHHRCHHHCHIORHRIHROHHI, this.CHHCIHCHCHIIHOCICIICHHCRCOOOOI());
    }

    default public boolean IOIHHHICIOICIOCCCCHOIICRCHHHCC() {
        return false;
    }

    default public boolean RIHHCOORHOIOORCHCHICRCHRCIOCIO() {
        return false;
    }

    default public boolean IOHICCCIICRHRCRRRHROIHCOCIOICI() {
        File file = this.ORCHOHHRRIHOOOHIHRRHHOOROIOORR();
        if (!file.exists()) {
            return false;
        }
        try (BufferedReader bufferedReader = Files.newReader((File)file, (Charset)Charset.defaultCharset());){
            JsonElement jsonElement = COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.fromJson((Reader)bufferedReader, JsonElement.class);
            if (jsonElement != null && jsonElement.isJsonObject()) {
                this.load(jsonElement.getAsJsonObject());
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Object)"Loaded File: [%s]", this.CHHCIHCHCHIIHOCICIICHHCRCOOOOI());
            }
        }
        catch (Exception exception) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Object)"Couldn't load file %s [%s]", this.CHHCIHCHCHIIHOCICIICHHCRCOOOOI(), exception.getMessage());
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, file);
            return false;
        }
        return true;
    }

    default public void HHRCIRORROORRCRIICRRHCROCOHOOH() {
        this.RCCCHHOIROHHRCCHROIRHCOCCCOICO(false);
    }

    default public void RCCCHHOIROHHRCCHROIRHCOCCCOICO(boolean bl) {
        Closeable closeable;
        JsonObject jsonObject;
        boolean bl2;
        File file;
        block20: {
            if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC() != null && OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI() != null && OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().ICHORIOHHRRRHHHICOIRHCIOHHIIHH().HIHOORCRIIHRIRIOCOCCOCIHIICCIC() && this != OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IHHOORORHOHIOIORRIIRRIIIRHCIHO()) {
                return;
            }
            file = this.ORCHOHHRRIHOOOHIHRRHHOOROIOORR();
            bl2 = file.exists();
            jsonObject = new JsonObject();
            try {
                if (bl || !this.RIHHCOORHOIOORCHCHICRCHRCIOCIO() || !bl2) break block20;
                closeable = Files.newReader((File)file, (Charset)Charset.defaultCharset());
                try {
                    JsonElement jsonElement = COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.fromJson((Reader)closeable, JsonElement.class);
                    if (jsonElement != null && jsonElement.isJsonObject()) {
                        jsonObject = jsonElement.getAsJsonObject();
                    }
                }
                finally {
                    if (closeable != null) {
                        ((Reader)closeable).close();
                    }
                }
            }
            catch (Exception exception) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Object)"Couldn't load file %s [%s]", this.CHHCIHCHCHIIHOCICIICHHCRCOOOOI(), exception.getMessage());
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, file);
            }
        }
        try {
            if (!bl2 && !file.createNewFile()) {
                return;
            }
            this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject);
            closeable = new FileWriter(file);
            try {
                if (this.IOIHHHICIOICIOCCCCHOIICRCHHHCC()) {
                    COIRICIRIIORIRCORHOHICHOHHHRHO.IIHRHHIIIIIICIIHORICCRIHHIIRCC.toJson((JsonElement)jsonObject, (Appendable)((Object)closeable));
                } else {
                    COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.toJson((JsonElement)jsonObject, (Appendable)((Object)closeable));
                }
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Object)"Saved File: [%s]", this.CHHCIHCHCHIIHOCICIICHHCRCOOOOI());
            }
            finally {
                ((Writer)closeable).close();
            }
        }
        catch (Exception exception) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Object)("Couldn't save to " + this.CHHCIHCHCHIIHOCICIICHHCRCOOOOI() + " [%s]"), exception.getMessage());
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, file);
        }
    }

    default public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Exception exception, File file) {
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, "Savable", !CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHICOHHCOICORRHIRICCOOCIICHC, file == null ? null : Hint.withAttachment((Attachment)new Attachment(file.getAbsolutePath())));
    }
}

