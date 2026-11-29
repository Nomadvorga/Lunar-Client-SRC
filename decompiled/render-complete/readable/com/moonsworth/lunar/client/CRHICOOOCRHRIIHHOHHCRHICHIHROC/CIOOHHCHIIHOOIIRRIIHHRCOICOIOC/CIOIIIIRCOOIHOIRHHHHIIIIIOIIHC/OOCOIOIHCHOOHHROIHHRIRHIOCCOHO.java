/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.sentry.Attachment
 *  io.sentry.Sentry
 *  org.apache.commons.io.IOUtils
 */
package com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import io.sentry.Attachment;
import io.sentry.Sentry;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Set;
import org.apache.commons.io.IOUtils;
import org.json.JSONException;
import software.bernie.geckolib3.core.builder.Animation;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRRRHIIOROHIIOHRHHHRHOHIHCROHC(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
        JsonObject jsonObject = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hHHIHHHCCHIORIOORIHOICHOORCOOR, hRIIORRRCCIIHRRIOHOHHIHROCIOHI);
        if (jsonObject == null) {
            return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        }
        Set<Map.Entry<String, JsonElement>> set = com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COCICIOHOOIIHHHIRCHORHIIHOHRIR(jsonObject);
        for (Map.Entry<String, JsonElement> entry : set) {
            String string = entry.getKey();
            try {
                Animation animation = com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO(jsonObject, string), hHHIHHHCCHIORIOORIHOICHOORCOOR);
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, animation);
            }
            catch (JSONException jSONException) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Object)"Could not load animation: {}", string, jSONException);
                throw new RuntimeException(jSONException);
            }
        }
        return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    private JsonObject CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
        String string = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(hHHIHHHCCHIORIOORIHOICHOORCOOR, hRIIORRRCCIIHRRIOHOHHIHROCIOHI);
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(string));
            return new Gson().getAdapter(JsonObject.class).read(jsonReader);
        }
        catch (Exception exception) {
            if (string != null) {
                byte[] byArray = string.getBytes(StandardCharsets.UTF_8);
                Attachment attachment = new Attachment(byArray, "animation-file-loader.json");
                Sentry.configureScope(iScope -> iScope.addAttachment(attachment));
            }
            throw exception;
        }
    }

    public static String OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
        String string;
        block9: {
            ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = hRIIORRRCCIIHRRIOHOHHIHROCIOHI.bridge$getResource(hHHIHHHCCHIORIOORIHOICHOORCOOR);
            if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO == null) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)("Couldn't find: " + String.valueOf(hHHIHHHCCHIORIOORIHOICHOORCOOR)), new Object[0]);
                throw new RuntimeException(new FileNotFoundException(hHHIHHHCCHIORIOORIHOICHOORCOOR.toString()));
            }
            InputStream inputStream = iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getInputStream();
            try {
                string = IOUtils.toString((InputStream)inputStream, (Charset)StandardCharsets.UTF_8);
                if (inputStream == null) break block9;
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
                catch (Exception exception) {
                    com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.warn("Couldn't load: " + String.valueOf(hHHIHHHCCHIORIOORIHOICHOORCOOR), exception);
                    throw new RuntimeException("Failed to load " + hHHIHHHCCHIORIOORIHOICHOORCOOR.toString(), exception);
                }
            }
            inputStream.close();
        }
        return string;
    }
}

