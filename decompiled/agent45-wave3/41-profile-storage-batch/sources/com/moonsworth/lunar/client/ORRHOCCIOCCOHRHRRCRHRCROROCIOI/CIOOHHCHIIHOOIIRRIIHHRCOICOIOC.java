/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.ORRHOCCIOCCOHRHRRCRHRCROROCIOI;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.io.File;
import lombok.Generated;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private HHHIHHHCCHIORIOORIHOICHOORCOOR CCIIRHOCCHOOCIIHIIORHIORCIRCRO = null;
    private String name;
    private String displayName;
    private boolean IRIORIHHCOCRIICICIOCHOICIOORRR;
    private boolean active;
    private String iconName;
    private String server;
    private File file;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2, boolean bl, boolean bl2, String string3) {
        this(OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HHOOIRRROIHOCRHHHOICCHCRRRORIR().OHCHRRCIIICHCIIIRCRCRHIIRIIOOR(), string, string2, bl, bl2, string3);
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, String string, String string2, boolean bl, boolean bl2, String string3) {
        super();
        this.name = string;
        this.displayName = string2;
        this.IRIORIHHCOCRIICICIOCHOICIOORRR = bl;
        this.active = bl2;
        this.iconName = string3;
        this.CCIIRHOCCHOOCIIHIIORHIORCIRCRO = null;
        this.server = "";
        if (!string3.equalsIgnoreCase("")) {
            this.CCIIRHOCCHOOCIIHIIORHIORCIRCRO = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/profiles/" + string3 + ".png");
        }
        this.file = new File(String.valueOf(COIRICIRIIORIRCORHOHICHOHHHRHO.OCRCHRCCOHHRCHHHCHIORHRIHROHHI) + File.separator + string);
        if (!this.file.exists()) {
            if (!bl2 && !OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICICIIHOROOCCRIICOROIRHHROHRIC.contains((Object)string)) {
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HHOOIRRROIHOCRHHHOICCHCRRRORIR().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
            }
            if (!this.file.mkdirs()) {
                com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Object)("Can't make directory for " + string + " profile."), new Object[0]);
            }
        }
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, String string, boolean bl, boolean bl2) {
        this(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, string, string, bl, bl2, "");
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, boolean bl, boolean bl2) {
        this(string, string, bl, bl2, "");
    }

    public void HCICORIRRHCCIRIIIRCCIHCHIHORRI(String string) {
        this.iconName = string;
        if (string.equalsIgnoreCase("")) {
            this.CCIIRHOCCHOOCIIHIIORHIORCIRCRO = null;
            return;
        }
        this.CCIIRHOCCHOOCIIHIIORHIORCIRCRO = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/profiles/" + string + ".png");
    }

    @Generated
    public HHHIHHHCCHIORIOORIHOICHOORCOOR getIcon() {
        return this.CCIIRHOCCHOOCIIHIIORHIORCIRCRO;
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public String getDisplayName() {
        return this.displayName;
    }

    @Generated
    public boolean RICCHOCHIHHIRCCOICRIRHOCIHIIII() {
        return this.IRIORIHHCOCRIICICIOCHOICIOORRR;
    }

    @Generated
    public boolean isActive() {
        return this.active;
    }

    @Generated
    public String COOIOIHHCOHORHRORROROHRHRRCROC() {
        return this.iconName;
    }

    @Generated
    public String getServer() {
        return this.server;
    }

    @Generated
    public File getFile() {
        return this.file;
    }

    @Generated
    public void COCRHOOHOCCIIRORRHHCRCHOHHCHCI(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR) {
        this.CCIIRHOCCHOOCIIHIIORHIORCIRCRO = hHHIHHHCCHIORIOORIHOICHOORCOOR;
    }

    @Generated
    public void setName(String string) {
        this.name = string;
    }

    @Generated
    public void setDisplayName(String string) {
        this.displayName = string;
    }

    @Generated
    public void OIHRCRHROHCOHOHHRIOIHOCIOOCRIC(boolean bl) {
        this.IRIORIHHCOCRIICICIOCHOICIOORRR = bl;
    }

    @Generated
    public void setActive(boolean bl) {
        this.active = bl;
    }

    @Generated
    public void RHOHOHIRCCOIIRIRIHOROIIOCCRHHC(String string) {
        this.server = string;
    }

    @Generated
    public void CCIHRCIHIIRIRCCRORROORHRRRICCC(File file) {
        this.file = file;
    }

    @Generated
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)) {
            return false;
        }
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)object;
        if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.canEqual(this)) {
            return false;
        }
        if (this.RICCHOCHIHHIRCCOICRIRHOCIHIIII() != cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RICCHOCHIHHIRCCOICRIRHOCIHIIII()) {
            return false;
        }
        if (this.isActive() != cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.isActive()) {
            return false;
        }
        HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR = this.getIcon();
        HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getIcon();
        if (hHHIHHHCCHIORIOORIHOICHOORCOOR == null ? hHHIHHHCCHIORIOORIHOICHOORCOOR2 != null : !hHHIHHHCCHIORIOORIHOICHOORCOOR.equals(hHHIHHHCCHIORIOORIHOICHOORCOOR2)) {
            return false;
        }
        String string = this.getName();
        String string2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getName();
        if (string == null ? string2 != null : !((Object)string).equals(string2)) {
            return false;
        }
        String string3 = this.getDisplayName();
        String string4 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getDisplayName();
        if (string3 == null ? string4 != null : !((Object)string3).equals(string4)) {
            return false;
        }
        String string5 = this.COOIOIHHCOHORHRORROROHRHRRCROC();
        String string6 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COOIOIHHCOHORHRORROROHRHRRCROC();
        if (string5 == null ? string6 != null : !((Object)string5).equals(string6)) {
            return false;
        }
        String string7 = this.getServer();
        String string8 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getServer();
        if (string7 == null ? string8 != null : !((Object)string7).equals(string8)) {
            return false;
        }
        File file = this.getFile();
        File file2 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getFile();
        return !(file == null ? file2 != null : !((Object)file).equals(file2));
    }

    @Generated
    protected boolean canEqual(Object object) {
        return object instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    @Generated
    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + (this.RICCHOCHIHHIRCCOICRIRHOCIHIIII() ? 79 : 97);
        n2 = n2 * 59 + (this.isActive() ? 79 : 97);
        HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR = this.getIcon();
        n2 = n2 * 59 + (hHHIHHHCCHIORIOORIHOICHOORCOOR == null ? 43 : hHHIHHHCCHIORIOORIHOICHOORCOOR.hashCode());
        String string = this.getName();
        n2 = n2 * 59 + (string == null ? 43 : ((Object)string).hashCode());
        String string2 = this.getDisplayName();
        n2 = n2 * 59 + (string2 == null ? 43 : ((Object)string2).hashCode());
        String string3 = this.COOIOIHHCOHORHRORROROHRHRRCROC();
        n2 = n2 * 59 + (string3 == null ? 43 : ((Object)string3).hashCode());
        String string4 = this.getServer();
        n2 = n2 * 59 + (string4 == null ? 43 : ((Object)string4).hashCode());
        File file = this.getFile();
        n2 = n2 * 59 + (file == null ? 43 : ((Object)file).hashCode());
        return n2;
    }

    @Generated
    public String toString() {
        return "Profile(icon=" + String.valueOf(this.getIcon()) + ", name=" + this.getName() + ", displayName=" + this.getDisplayName() + ", defaultProfile=" + this.RICCHOCHIHHIRCCOICRIRHOCIHIIII() + ", active=" + this.isActive() + ", iconName=" + this.COOIOIHHCOHORHRORROROHRHRRCROC() + ", server=" + this.getServer() + ", file=" + String.valueOf(this.getFile()) + ")";
    }
}
