/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRCICCIHHCRCROOIHHCIIHRHOIHOOI;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORROHCOIIRHIHRRRICICIHOOCIOIRO;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

public class RRHICHRIRRRCORIIIOICHIOIROCCRO
extends com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements Serializable {
    private static final Logger IRHIROHOCCIRICHHORHICHOCOHHOOC = Logger.getLogger(RRHICHRIRRRCORIIIOICHIOIROCCRO.class.getName());
    public static final Map<String, Class<?>> IOIHCHROCORHHCOHRHOIRRHIRCOCIH = new HashMap();

    public RRHICHRIRRRCORIIIOICHIOIROCCRO() {
        super("anyOf", Boolean.FALSE);
    }

    public RRHICHRIRRRCORIIIOICHIOIROCCRO(Object object) {
        super("anyOf", Boolean.FALSE);
        this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(object);
    }

    @Override
    public Map<String, Class<?>> ICIRHCORRIORIIHIHICIIIHIOROHRC() {
        return IOIHCHROCORHHCOHRHOIRRHIRCOCIH;
    }

    @Override
    public void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Object object) {
        if (object instanceof OHICCRROROHOORIOHHOIHIHHIRCOHC) {
            super.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(object);
            return;
        }
        if (object instanceof COOCOOOHIOOOOCHRIRIRORHOHIOCHR) {
            super.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(object);
            return;
        }
        if (object instanceof CRHICOOOCRHRIIHHOHHCRHICHIHROC) {
            super.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(object);
            return;
        }
        if (object instanceof ORRHOCCIOCCOHRHRRCRHRCROROCIOI) {
            super.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(object);
            return;
        }
        if (object instanceof ORROHCOIIRHIHRRRICICIHOOCIOIRO) {
            super.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(object);
            return;
        }
        if (object instanceof HRCICCIHHCRCROOIHHCIIHRHOIHOOI) {
            super.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(object);
            return;
        }
        if (object instanceof HCOOHOOCIIIHOICIOCHCOCCOIIIIIH) {
            super.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(object);
            return;
        }
        throw new RuntimeException("Invalid instance type. Must be GameBlogPostInteractionEvent, GameFailedParseEvent, GamePromotionInteractionEvent, GameRewindEditorSessionEvent, GameRewindLayerAddEvent, GameRewindProjectExportEvent, GameRewindRecordingEvent");
    }

    @Override
    public Object CHROIIOOOOICOOOROICIRHHOOORHHR() {
        return super.CHROIIOOOOICOOOROICIRHHOOORHHR();
    }

    public OHICCRROROHOORIOHHOIHIHHIRCOHC HHIICOHCRCHCOHRCRHHROHRRRIRCCC() {
        return (OHICCRROROHOORIOHHOIHIHHIRCOHC)super.CHROIIOOOOICOOOROICIRHHOOORHHR();
    }

    public COOCOOOHIOOOOCHRIRIRORHOHIOCHR OROIHHRCRICIRHHHCOIHRRCIICIHOO() {
        return (COOCOOOHIOOOOCHRIRIRORHOHIOCHR)super.CHROIIOOOOICOOOROICIRHHOOORHHR();
    }

    public CRHICOOOCRHRIIHHOHHCRHICHIHROC HHOOHHCICIICOHRRCORRHIOOCORHII() {
        return (CRHICOOOCRHRIIHHOHHCRHICHIHROC)super.CHROIIOOOOICOOOROICIRHHOOORHHR();
    }

    public ORRHOCCIOCCOHRHRRCRHRCROROCIOI OCRRHOIHRICOCOOCCCCRCRRORRRIRR() {
        return (ORRHOCCIOCCOHRHRRCRHRCROROCIOI)super.CHROIIOOOOICOOOROICIRHHOOORHHR();
    }

    public ORROHCOIIRHIHRRRICICIHOOCIOIRO IRRRHCCICRHCRIOOCIRHRIHHORHORI() {
        return (ORROHCOIIRHIHRRRICICIHOOCIOIRO)super.CHROIIOOOOICOOOROICIRHHOOORHHR();
    }

    public HRCICCIHHCRCROOIHHCIIHRHOIHOOI OOIRHICIRHHHCOIRRRHIRCHCIOCOII() {
        return (HRCICCIHHCRCROOIHHCIIHRHOIHOOI)super.CHROIIOOOOICOOOROICIRHHOOORHHR();
    }

    public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH OORHCRIROIRCRHHOHIORRHIIHHOIRH() {
        return (HCOOHOOCIIIHOICIOCHCOCCOIIIIIH)super.CHROIIOOOOICOOOROICIRHHOOORHHR();
    }

    public static void validateJsonElement(JsonElement jsonElement) {
        ArrayList<String> arrayList = new ArrayList<String>();
        try {
            OHICCRROROHOORIOHHOIHIHHIRCOHC.validateJsonElement(jsonElement);
            return;
        }
        catch (Exception exception) {
            arrayList.add(String.format("Deserialization for GameBlogPostInteractionEvent failed with `%s`.", exception.getMessage()));
            try {
                COOCOOOHIOOOOCHRIRIRORHOHIOCHR.validateJsonElement(jsonElement);
                return;
            }
            catch (Exception exception2) {
                arrayList.add(String.format("Deserialization for GamePromotionInteractionEvent failed with `%s`.", exception2.getMessage()));
                try {
                    CRHICOOOCRHRIIHHOHHCRHICHIHROC.validateJsonElement(jsonElement);
                    return;
                }
                catch (Exception exception3) {
                    arrayList.add(String.format("Deserialization for GameRewindEditorSessionEvent failed with `%s`.", exception3.getMessage()));
                    try {
                        ORRHOCCIOCCOHRHRRCRHRCROROCIOI.validateJsonElement(jsonElement);
                        return;
                    }
                    catch (Exception exception4) {
                        arrayList.add(String.format("Deserialization for GameRewindProjectExportEvent failed with `%s`.", exception4.getMessage()));
                        try {
                            ORROHCOIIRHIHRRRICICIHOOCIOIRO.validateJsonElement(jsonElement);
                            return;
                        }
                        catch (Exception exception5) {
                            arrayList.add(String.format("Deserialization for GameRewindRecordingEvent failed with `%s`.", exception5.getMessage()));
                            try {
                                HRCICCIHHCRCROOIHHCIIHRHOIHOOI.validateJsonElement(jsonElement);
                                return;
                            }
                            catch (Exception exception6) {
                                arrayList.add(String.format("Deserialization for GameRewindLayerAddEvent failed with `%s`.", exception6.getMessage()));
                                try {
                                    HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.validateJsonElement(jsonElement);
                                    return;
                                }
                                catch (Exception exception7) {
                                    arrayList.add(String.format("Deserialization for GameFailedParseEvent failed with `%s`.", exception7.getMessage()));
                                    throw new IOException(String.format("The JSON string is invalid for GameBatchEvent with anyOf schemas: GameBlogPostInteractionEvent, GameFailedParseEvent, GamePromotionInteractionEvent, GameRewindEditorSessionEvent, GameRewindLayerAddEvent, GameRewindProjectExportEvent, GameRewindRecordingEvent. no class match the result, expected at least 1. Detailed failure message for anyOf schemas: %s. JSON: %s", arrayList, jsonElement.toString()));
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static RRHICHRIRRRCORIIIOICHIOIROCCRO IROHHIRHRCOOHRHIOOCRHCHHIIRRII(String string) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, RRHICHRIRRRCORIIIOICHIOIROCCRO.class);
    }

    public String IIOHIHHOIRROOCCRCRIRCRCRCCCRRI() {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().toJson(this);
    }

    static {
        IOIHCHROCORHHCOHRHOIRRHIRCOCIH.put("GameBlogPostInteractionEvent", OHICCRROROHOORIOHHOIHIHHIRCOHC.class);
        IOIHCHROCORHHCOHRHOIRRHIRCOCIH.put("GamePromotionInteractionEvent", COOCOOOHIOOOOCHRIRIRORHOHIOCHR.class);
        IOIHCHROCORHHCOHRHOIRRHIRCOCIH.put("GameRewindEditorSessionEvent", CRHICOOOCRHRIIHHOHHCRHICHIHROC.class);
        IOIHCHROCORHHCOHRHOIRRHIRCOCIH.put("GameRewindProjectExportEvent", ORRHOCCIOCCOHRHRRCRHRCROROCIOI.class);
        IOIHCHROCORHHCOHRHOIRRHIRCOCIH.put("GameRewindRecordingEvent", ORROHCOIIRHIHRRRICICIHOOCIOIRO.class);
        IOIHCHROCORHHCOHRHOIRRHIRCOCIH.put("GameRewindLayerAddEvent", HRCICCIHHCRCROOIHHCIIHRHOIHOOI.class);
        IOIHCHROCORHHCOHRHOIRRHIRCOCIH.put("GameFailedParseEvent", HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.class);
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements TypeAdapterFactory {
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        @Override
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
            if (!RRHICHRIRRRCORIIIOICHIOIROCCRO.class.isAssignableFrom(typeToken.getRawType())) {
                return null;
            }
            final TypeAdapter<JsonElement> typeAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<OHICCRROROHOORIOHHOIHIHHIRCOHC> typeAdapter2 = gson.getDelegateAdapter(this, TypeToken.get(OHICCRROROHOORIOHHOIHIHHIRCOHC.class));
            final TypeAdapter<COOCOOOHIOOOOCHRIRIRORHOHIOCHR> typeAdapter3 = gson.getDelegateAdapter(this, TypeToken.get(COOCOOOHIOOOOCHRIRIRORHOHIOCHR.class));
            final TypeAdapter<CRHICOOOCRHRIIHHOHHCRHICHIHROC> typeAdapter4 = gson.getDelegateAdapter(this, TypeToken.get(CRHICOOOCRHRIIHHOHHCRHICHIHROC.class));
            final TypeAdapter<ORRHOCCIOCCOHRHRRCRHRCROROCIOI> typeAdapter5 = gson.getDelegateAdapter(this, TypeToken.get(ORRHOCCIOCCOHRHRRCRHRCROROCIOI.class));
            final TypeAdapter<ORROHCOIIRHIHRRRICICIHOOCIOIRO> typeAdapter6 = gson.getDelegateAdapter(this, TypeToken.get(ORROHCOIIRHIHRRRICICIHOOCIOIRO.class));
            final TypeAdapter<HRCICCIHHCRCROOIHHCIIHRHOIHOOI> typeAdapter7 = gson.getDelegateAdapter(this, TypeToken.get(HRCICCIHHCRCROOIHHCIIHRHOIHOOI.class));
            final TypeAdapter<HCOOHOOCIIIHOICIOCHCOCCOIIIIIH> typeAdapter8 = gson.getDelegateAdapter(this, TypeToken.get(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.class));
            return new TypeAdapter<RRHICHRIRRRCORIIIOICHIOIROCCRO>(){

                public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO) {
                    if (rRHICHRIRRRCORIIIOICHIOIROCCRO == null || rRHICHRIRRRCORIIIOICHIOIROCCRO.CHROIIOOOOICOOOROICIRHHOOORHHR() == null) {
                        typeAdapter.write(jsonWriter, null);
                        return;
                    }
                    if (rRHICHRIRRRCORIIIOICHIOIROCCRO.CHROIIOOOOICOOOROICIRHHOOORHHR() instanceof OHICCRROROHOORIOHHOIHIHHIRCOHC) {
                        JsonElement jsonElement = typeAdapter2.toJsonTree((OHICCRROROHOORIOHHOIHIHHIRCOHC)rRHICHRIRRRCORIIIOICHIOIROCCRO.CHROIIOOOOICOOOROICIRHHOOORHHR());
                        typeAdapter.write(jsonWriter, jsonElement);
                        return;
                    }
                    if (rRHICHRIRRRCORIIIOICHIOIROCCRO.CHROIIOOOOICOOOROICIRHHOOORHHR() instanceof COOCOOOHIOOOOCHRIRIRORHOHIOCHR) {
                        JsonElement jsonElement = typeAdapter3.toJsonTree((COOCOOOHIOOOOCHRIRIRORHOHIOCHR)rRHICHRIRRRCORIIIOICHIOIROCCRO.CHROIIOOOOICOOOROICIRHHOOORHHR());
                        typeAdapter.write(jsonWriter, jsonElement);
                        return;
                    }
                    if (rRHICHRIRRRCORIIIOICHIOIROCCRO.CHROIIOOOOICOOOROICIRHHOOORHHR() instanceof CRHICOOOCRHRIIHHOHHCRHICHIHROC) {
                        JsonElement jsonElement = typeAdapter4.toJsonTree((CRHICOOOCRHRIIHHOHHCRHICHIHROC)rRHICHRIRRRCORIIIOICHIOIROCCRO.CHROIIOOOOICOOOROICIRHHOOORHHR());
                        typeAdapter.write(jsonWriter, jsonElement);
                        return;
                    }
                    if (rRHICHRIRRRCORIIIOICHIOIROCCRO.CHROIIOOOOICOOOROICIRHHOOORHHR() instanceof ORRHOCCIOCCOHRHRRCRHRCROROCIOI) {
                        JsonElement jsonElement = typeAdapter5.toJsonTree((ORRHOCCIOCCOHRHRRCRHRCROROCIOI)rRHICHRIRRRCORIIIOICHIOIROCCRO.CHROIIOOOOICOOOROICIRHHOOORHHR());
                        typeAdapter.write(jsonWriter, jsonElement);
                        return;
                    }
                    if (rRHICHRIRRRCORIIIOICHIOIROCCRO.CHROIIOOOOICOOOROICIRHHOOORHHR() instanceof ORROHCOIIRHIHRRRICICIHOOCIOIRO) {
                        JsonElement jsonElement = typeAdapter6.toJsonTree((ORROHCOIIRHIHRRRICICIHOOCIOIRO)rRHICHRIRRRCORIIIOICHIOIROCCRO.CHROIIOOOOICOOOROICIRHHOOORHHR());
                        typeAdapter.write(jsonWriter, jsonElement);
                        return;
                    }
                    if (rRHICHRIRRRCORIIIOICHIOIROCCRO.CHROIIOOOOICOOOROICIRHHOOORHHR() instanceof HRCICCIHHCRCROOIHHCIIHRHOIHOOI) {
                        JsonElement jsonElement = typeAdapter7.toJsonTree((HRCICCIHHCRCROOIHHCIIHRHOIHOOI)rRHICHRIRRRCORIIIOICHIOIROCCRO.CHROIIOOOOICOOOROICIRHHOOORHHR());
                        typeAdapter.write(jsonWriter, jsonElement);
                        return;
                    }
                    if (rRHICHRIRRRCORIIIOICHIOIROCCRO.CHROIIOOOOICOOOROICIRHHOOORHHR() instanceof HCOOHOOCIIIHOICIOCHCOCCOIIIIIH) {
                        JsonElement jsonElement = typeAdapter8.toJsonTree((HCOOHOOCIIIHOICIOCHCOCCOIIIIIH)rRHICHRIRRRCORIIIOICHIOIROCCRO.CHROIIOOOOICOOOROICIRHHOOORHHR());
                        typeAdapter.write(jsonWriter, jsonElement);
                        return;
                    }
                    throw new IOException("Failed to serialize as the type doesn't match anyOf schemas: GameBlogPostInteractionEvent, GameFailedParseEvent, GamePromotionInteractionEvent, GameRewindEditorSessionEvent, GameRewindLayerAddEvent, GameRewindProjectExportEvent, GameRewindRecordingEvent");
                }

                public RRHICHRIRRRCORIIIOICHIOIROCCRO OHICCRROROHOORIOHHOIHIHHIRCOHC(JsonReader jsonReader) {
                    Object var2_2 = null;
                    JsonElement jsonElement = (JsonElement)typeAdapter.read(jsonReader);
                    ArrayList<String> arrayList = new ArrayList<String>();
                    TypeAdapter typeAdapter9 = typeAdapter;
                    try {
                        OHICCRROROHOORIOHHOIHIHHIRCOHC.validateJsonElement(jsonElement);
                        typeAdapter9 = typeAdapter2;
                        RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO = new RRHICHRIRRRCORIIIOICHIOIROCCRO();
                        rRHICHRIRRRCORIIIOICHIOIROCCRO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(typeAdapter9.fromJsonTree(jsonElement));
                        return rRHICHRIRRRCORIIIOICHIOIROCCRO;
                    }
                    catch (Exception exception) {
                        arrayList.add(String.format("Deserialization for GameBlogPostInteractionEvent failed with `%s`.", exception.getMessage()));
                        IRHIROHOCCIRICHHORHICHOCOHHOOC.log(Level.FINER, "Input data does not match schema 'GameBlogPostInteractionEvent'", exception);
                        try {
                            COOCOOOHIOOOOCHRIRIRORHOHIOCHR.validateJsonElement(jsonElement);
                            typeAdapter9 = typeAdapter3;
                            RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO = new RRHICHRIRRRCORIIIOICHIOIROCCRO();
                            rRHICHRIRRRCORIIIOICHIOIROCCRO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(typeAdapter9.fromJsonTree(jsonElement));
                            return rRHICHRIRRRCORIIIOICHIOIROCCRO;
                        }
                        catch (Exception exception2) {
                            arrayList.add(String.format("Deserialization for GamePromotionInteractionEvent failed with `%s`.", exception2.getMessage()));
                            IRHIROHOCCIRICHHORHICHOCOHHOOC.log(Level.FINER, "Input data does not match schema 'GamePromotionInteractionEvent'", exception2);
                            try {
                                CRHICOOOCRHRIIHHOHHCRHICHIHROC.validateJsonElement(jsonElement);
                                typeAdapter9 = typeAdapter4;
                                RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO = new RRHICHRIRRRCORIIIOICHIOIROCCRO();
                                rRHICHRIRRRCORIIIOICHIOIROCCRO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(typeAdapter9.fromJsonTree(jsonElement));
                                return rRHICHRIRRRCORIIIOICHIOIROCCRO;
                            }
                            catch (Exception exception3) {
                                arrayList.add(String.format("Deserialization for GameRewindEditorSessionEvent failed with `%s`.", exception3.getMessage()));
                                IRHIROHOCCIRICHHORHICHOCOHHOOC.log(Level.FINER, "Input data does not match schema 'GameRewindEditorSessionEvent'", exception3);
                                try {
                                    ORRHOCCIOCCOHRHRRCRHRCROROCIOI.validateJsonElement(jsonElement);
                                    typeAdapter9 = typeAdapter5;
                                    RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO = new RRHICHRIRRRCORIIIOICHIOIROCCRO();
                                    rRHICHRIRRRCORIIIOICHIOIROCCRO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(typeAdapter9.fromJsonTree(jsonElement));
                                    return rRHICHRIRRRCORIIIOICHIOIROCCRO;
                                }
                                catch (Exception exception4) {
                                    arrayList.add(String.format("Deserialization for GameRewindProjectExportEvent failed with `%s`.", exception4.getMessage()));
                                    IRHIROHOCCIRICHHORHICHOCOHHOOC.log(Level.FINER, "Input data does not match schema 'GameRewindProjectExportEvent'", exception4);
                                    try {
                                        ORROHCOIIRHIHRRRICICIHOOCIOIRO.validateJsonElement(jsonElement);
                                        typeAdapter9 = typeAdapter6;
                                        RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO = new RRHICHRIRRRCORIIIOICHIOIROCCRO();
                                        rRHICHRIRRRCORIIIOICHIOIROCCRO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(typeAdapter9.fromJsonTree(jsonElement));
                                        return rRHICHRIRRRCORIIIOICHIOIROCCRO;
                                    }
                                    catch (Exception exception5) {
                                        arrayList.add(String.format("Deserialization for GameRewindRecordingEvent failed with `%s`.", exception5.getMessage()));
                                        IRHIROHOCCIRICHHORHICHOCOHHOOC.log(Level.FINER, "Input data does not match schema 'GameRewindRecordingEvent'", exception5);
                                        try {
                                            HRCICCIHHCRCROOIHHCIIHRHOIHOOI.validateJsonElement(jsonElement);
                                            typeAdapter9 = typeAdapter7;
                                            RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO = new RRHICHRIRRRCORIIIOICHIOIROCCRO();
                                            rRHICHRIRRRCORIIIOICHIOIROCCRO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(typeAdapter9.fromJsonTree(jsonElement));
                                            return rRHICHRIRRRCORIIIOICHIOIROCCRO;
                                        }
                                        catch (Exception exception6) {
                                            arrayList.add(String.format("Deserialization for GameRewindLayerAddEvent failed with `%s`.", exception6.getMessage()));
                                            IRHIROHOCCIRICHHORHICHOCOHHOOC.log(Level.FINER, "Input data does not match schema 'GameRewindLayerAddEvent'", exception6);
                                            try {
                                                HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.validateJsonElement(jsonElement);
                                                typeAdapter9 = typeAdapter8;
                                                RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO = new RRHICHRIRRRCORIIIOICHIOIROCCRO();
                                                rRHICHRIRRRCORIIIOICHIOIROCCRO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(typeAdapter9.fromJsonTree(jsonElement));
                                                return rRHICHRIRRRCORIIIOICHIOIROCCRO;
                                            }
                                            catch (Exception exception7) {
                                                arrayList.add(String.format("Deserialization for GameFailedParseEvent failed with `%s`.", exception7.getMessage()));
                                                IRHIROHOCCIRICHHORHICHOCOHHOOC.log(Level.FINER, "Input data does not match schema 'GameFailedParseEvent'", exception7);
                                                throw new IOException(String.format("Failed deserialization for GameBatchEvent: no class matches result, expected at least 1. Detailed failure message for anyOf schemas: %s. JSON: %s", arrayList, jsonElement.toString()));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                @Override
                public /* synthetic */ Object read(JsonReader jsonReader) {
                    return this.OHICCRROROHOORIOHHOIHIHHIRCOHC(jsonReader);
                }

                @Override
                public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (RRHICHRIRRRCORIIIOICHIOIROCCRO)object);
                }
            }.nullSafe();
        }
    }
}

