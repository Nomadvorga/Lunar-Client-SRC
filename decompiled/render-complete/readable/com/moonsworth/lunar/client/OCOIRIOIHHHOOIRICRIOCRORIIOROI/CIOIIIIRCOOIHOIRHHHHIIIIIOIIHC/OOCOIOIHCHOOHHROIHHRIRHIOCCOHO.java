/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.apache.commons.io.FileUtils
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import java.io.File;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Path;
import java.util.List;
import lombok.Generated;
import org.apache.commons.io.FileUtils;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements Runnable {
    final private List<com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> COCHOCROIICIORIHORROCOHOROOCHH;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        Path path = COIRICIRIIORIRCORHOHICHOHHHRHO.CRHCOCOIHROCHHIOOHCOIOHCHHICIR;
        for (com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : this.COCHOCROIICIORIHORROCOHOROOCHH) {
            File file = path.resolve(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getHash() + "." + com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COIHOHROHIOHIRHHICIIHRCOIHRIIC.subtype()).toFile();
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("BlogPost", (Object)"Downloading http texture from %s to %s", cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getImageUrl(), file.getName());
            HttpURLConnection httpURLConnection = null;
            try {
                httpURLConnection = (HttpURLConnection)new URL(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getImageUrl()).openConnection();
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(false);
                httpURLConnection.connect();
                if (httpURLConnection.getResponseCode() != 200) continue;
                FileUtils.copyInputStreamToFile((InputStream)httpURLConnection.getInputStream(), (File)file);
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HIRORCRIIHIOCHHHOCHHICRROICCHH(file.getName());
            }
            catch (Exception exception) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("BlogPost", (Object)"Couldn't download http texture", exception);
            }
            finally {
                if (httpURLConnection == null) continue;
                httpURLConnection.disconnect();
            }
        }
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().RHIRIOOOICIHIHRRIIRIORIOHORRCC().ICRORRRHIRCRCOHCCRRIIHRHROIOIO();
    }

    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(List<com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> list) {
        super();
        this.COCHOCROIICIORIHORROCOHOROOCHH = list;
    }
}

