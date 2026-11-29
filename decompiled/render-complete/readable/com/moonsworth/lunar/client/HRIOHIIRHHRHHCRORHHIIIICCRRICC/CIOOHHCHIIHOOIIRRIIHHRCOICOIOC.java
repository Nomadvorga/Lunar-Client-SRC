/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.apache.commons.io.FileUtils
 */
package com.moonsworth.lunar.client.HRIOHIIRHHRHHCRORHHIIIICCRRICC;

import com.moonsworth.lunar.client.HRIOHIIRHHRHHCRORHHIIIICCRRICC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import java.io.File;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Path;
import lombok.Generated;
import org.apache.commons.io.FileUtils;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements Runnable {
    final private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIORIHRCOCHRCORRCRIRRRORHCIHIO;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        Path path = COIRICIRIIORIRCORHOHICHOHHHRHO.IOORIOOCORORRHHCHIHOHHRCICHRRR;
        String string = this.CIORIHRCOCHRCORRCRIRRRORHCIHIO.OHOCHHIRIOHRROOHICCRIROIIROCRR().toString() + ".png";
        String string2 = CCIHRCIHIIRIRCCRORROORHRRRICCC.ORHHIRCRHIIRIRIOHCIRIIIIHROHHH() + "/face/" + String.valueOf(this.CIORIHRCOCHRCORRCRIRRRORHCIHIO.OHOCHHIRIOHRROOHICCRIROIIROCRR());
        File file = path.resolve(string).toFile();
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("Avatar", (Object)"Downloading http texture from %s to %s", string2, file.getName());
        HttpURLConnection httpURLConnection = null;
        try {
            httpURLConnection = (HttpURLConnection)new URL(string2).openConnection();
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(false);
            httpURLConnection.connect();
            if (httpURLConnection.getResponseCode() == 200) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("Avatar", (Object)"Updated user avatar successfully", new Object[0]);
                FileUtils.copyInputStreamToFile((InputStream)httpURLConnection.getInputStream(), (File)file);
                this.CIORIHRCOCHRCORRCRIRRRORHCIHIO.HIRORCRIIHIOCHHHOCHHICRROICCHH(file.getName());
            }
        }
        catch (Exception exception) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("Avatar", (Object)"Couldn't download http texture", exception);
        }
        finally {
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
        }
        com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().RCIOICOHHROROCCIOHCIOHCRRRIOIR().CCRIHRICHCCCOHIIHOORHHHORHHIOR();
    }

    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        super();
        this.CIORIHRCOCHRCORRCRIRRRORHCIHIO = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
    }
}

