/*
 * Decompiled with CFR 0.152.
 */
package mchorse.emoticons.common;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import mchorse.emoticons.capabilities.cosmetic.EmoteController;
import mchorse.emoticons.capabilities.cosmetic.ICosmetic;
import mchorse.emoticons.common.emotes.Emote;
import mchorse.emoticons.common.emotes.Emotes;

public class EmoteAPI {
    public EmoteAPI() {
        super();
    }

    public static void setEmoteClient(String string, CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, int n) {
        ICosmetic iCosmetic = EmoteController.get(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
        if (iCosmetic == null) {
            return;
        }
        Emote emote2 = Emotes.get(string).map(emote -> emote.applyMetadata(n)).orElse(null);
        ICosmetic.CosmeticMode cosmeticMode = iCosmetic.getMode();
        if (cosmeticMode == ICosmetic.CosmeticMode.CLIENT || emote2 == null) {
            iCosmetic.setEmote(emote2, cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
        }
    }

    public static void setEmoteProgress(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, float f) {
        EmoteController emoteController;
        block5: {
            block4: {
                ICosmetic iCosmetic = EmoteController.get(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
                if (!(iCosmetic instanceof EmoteController)) break block4;
                emoteController = (EmoteController)iCosmetic;
                if (emoteController.emote != null) break block5;
            }
            return;
        }
        int n = (int)((float)emoteController.emote.duration * f);
        for (int i = 0; i < n; ++i) {
            com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHICOCHHHIRRCIRCCRIIHRHRROICOH().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.class, () -> new HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(cRRRHIIOROHIIOHRHHHRHOHIHCROHC));
            for (OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO : OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CCHIRICOHHIIOROCCORHIHCCHCRRRI().RCOICIHIROCHHIHOICCIIOOIRHOHII(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getUniqueID())) {
                oOOIOHCCCRHHIIRHHIORRIOIRORICO.IRHHOOCRCOIIROOHICHCIHCOHROCCC();
            }
        }
    }
}

