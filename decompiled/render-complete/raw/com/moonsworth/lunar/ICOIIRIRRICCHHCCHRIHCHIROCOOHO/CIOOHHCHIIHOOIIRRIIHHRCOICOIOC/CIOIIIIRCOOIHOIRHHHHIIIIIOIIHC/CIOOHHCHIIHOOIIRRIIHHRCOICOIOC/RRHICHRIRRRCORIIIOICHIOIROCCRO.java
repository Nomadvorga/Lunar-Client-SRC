/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CICIOCIOOCROCIORCRHOHHRRIOOHHI;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OICHIRCRICRRCCOCCIRIIOCOOHOHCR;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.math.BigInteger;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.error.MarkedYAMLException;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.events.AliasEvent;
import org.yaml.snakeyaml.events.CollectionStartEvent;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.events.MappingStartEvent;
import org.yaml.snakeyaml.events.NodeEvent;
import org.yaml.snakeyaml.events.ScalarEvent;
import org.yaml.snakeyaml.nodes.NodeId;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.parser.ParserImpl;
import org.yaml.snakeyaml.reader.StreamReader;
import org.yaml.snakeyaml.resolver.Resolver;

public class RRHICHRIRRRCORIIIOICHIOIROCCRO
extends com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    protected OICHIRCRICRRCCOCCIRIIOCOOHOHCR ICORCRHHIRRRIHRCHOOIORORRORHRI;
    protected int RIIRHOORRHOIIRRHIOROOHIIHRICCC;
    protected boolean OOIHOCOIROCRRIRCCHOCRHOCIICRHR;
    protected final Reader RIHOIIRHCHIRHIROHROICRIRHOOIOH;
    protected final ParserImpl IOHHICCOIIHOROCRCCHIIOROOCHOCH;
    protected final Resolver HOIHOICCHOOHCHRCHHCICRIIOCCROI = new Resolver();
    protected Event HOORHOIHRHOICIICIRROCOCOCRRCIO;
    protected Event HRICHOHIORHIHRHOCRCIIOHOORIORR;
    protected String IOOHRHHHIICRHRRIHCIRCRHCIRRCIO;
    protected String OIHHICHCRHIHHIRORCCHHCOOHCOIOI;
    protected String RHOIIOOCCRCCRIIHROHRRHIRHIIOHC;
    protected boolean HCHHIIICCIIRIIRRCRRHIRHIOORRCO;
    protected String HCOHIOIHCIRORRICHROIOCCHIROORH;

    @Deprecated
    public RRHICHRIRRRCORIIIOICHIOIROCCRO(OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int n, int n2, OICHIRCRICRRCCOCCIRIIOCOOHOHCR oICHIRCRICRRCCOCCIRIIOCOOHOHCR, Reader reader) {
        this(oOOIOHCCCRHHIIRHHIORRIOIRORICO, n, n2, null, oICHIRCRICRRCCOCCIRIIOCOOHOHCR, reader);
    }

    public RRHICHRIRRRCORIIIOICHIOIROCCRO(OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, int n, int n2, LoaderOptions loaderOptions, OICHIRCRICRRCCOCCIRIIOCOOHOHCR oICHIRCRICRRCCOCCIRIIOCOOHOHCR, Reader reader) {
        super(oOOIOHCCCRHHIIRHHIORRIOIRORICO, n);
        this.ICORCRHHIRRRIHRCHOOIORORRORHRI = oICHIRCRICRRCCOCCIRIIOCOOHOHCR;
        this.RIIRHOORRHOIIRRHIOROOHIIHRICCC = n2;
        this.RIHOIIRHCHIRHIROHROICRIRHOOIOH = reader;
        if (loaderOptions == null) {
            loaderOptions = new LoaderOptions();
        }
        this.IOHHICCOIIHOROCRCCHIIOROOCHOCH = new ParserImpl(new StreamReader(reader), loaderOptions);
        this.OOIHOCOIROCRRIRCCHOCRHOCIICRHR = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.EMPTY_STRING_AS_NULL.enabledIn(n2);
    }

    @Override
    public OICHIRCRICRRCCOCCIRIIOCOOHOHCR RHRHIIHHICCRIIRCOIHRHCIOROHORO() {
        return this.ICORCRHHIRRRIHRCHOOIORORRORHRI;
    }

    @Override
    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(OICHIRCRICRRCCOCCIRIIOCOOHOHCR oICHIRCRICRRCCOCCIRIIOCOOHOHCR) {
        this.ICORCRHHIRRRIHRCHOOIORORRORHRI = oICHIRCRICRRCCOCCIRIIOCOOHOHCR;
    }

    public boolean ORHHRIORCOIOCCHIOHHOOORCCIRIRI() {
        return this.HCHHIIICCIIRIIRRCRRHIRHIOORRCO;
    }

    @Deprecated
    public String IIHOICIOOOIRHRHCRRCCRCOOCHOHOH() {
        return this.HCOHIOIHCIRORRICHROIOCCHIROORH;
    }

    @Override
    public CICIOCIOOCROCIORCRHOHHRRIOOHHI version() {
        return com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIHROCHIHRIIRRHORCOHCOORIIOHOO;
    }

    @Override
    public boolean IOCHICOCIRHCOCOHHHOIOHIICHRCIH() {
        return false;
    }

    @Override
    public boolean OICRRRRIOORIORHCOIROHHRCCRROHO() {
        return true;
    }

    @Override
    public boolean COOOHHCOICOIIOHCIOIOCRIOIOHRHO() {
        return true;
    }

    @Override
    public com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.RRHICHRIRRRCORIIIOICHIOIROCCRO<HHIICHROIRHHCIRCIIOCOOHICCRIOC> IORHCRHIHHRIHHIOCHROIICCROHHRO() {
        return OOHOCOCCCCIIRICHHHRCIRIOOORCCH;
    }

    @Override
    protected void HHIOHHRIICIHCHRCOIOIOOORRRCICI() {
        if (this.CCOICOCRCRRHOIHOHHOIIOIOCCHOCR.OCHIOIOHIIORRHCHCRHOHCCIHIRRRO() || this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.AUTO_CLOSE_SOURCE)) {
            this.RIHOIIRHCHIRHIROHROICRIRHOOIOH.close();
        }
    }

    @Override
    public int HORHRHCRIROCCCOCCCHHOCRHOHRHIH() {
        return this.RIIRHOORRHOIIRRHIOROOHIIHRICCC;
    }

    @Override
    public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH RRCOHHOROHOIOHORRROIHCOCRRHROR(int n, int n2) {
        this.RIIRHOORRHOIIRRHIOROOHIIHRICCC = this.RIIRHOORRHOIIRRHIOROOHIIHRICCC & ~n2 | n & n2;
        this.OOIHOCOIROCRRIRCCHOCRHOCIICRHR = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.EMPTY_STRING_AS_NULL.enabledIn(this.RIIRHOORRHOIIRRHIOROOHIIHRICCC);
        return this;
    }

    public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH CRIHCRIRROOHHOHCCHOCIICHHIRRHR(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this.RIIRHOORRHOIIRRHIOROOHIIHRICCC |= cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getMask();
        this.OOIHOCOIROCRRIRCCHOCRHOCIICRHR = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.EMPTY_STRING_AS_NULL.enabledIn(this.RIIRHOORRHOIIRRHIOROOHIIHRICCC);
        return this;
    }

    public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH RRHICHRIRRRCORIIIOICHIOIROCCRO(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this.RIIRHOORRHOIIRRHIOROOHIIHRICCC &= ~cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getMask();
        this.OOIHOCOIROCRRIRCCHOCRHOCIICRHR = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.EMPTY_STRING_AS_NULL.enabledIn(this.RIIRHOORRHOIIRRHIOROOHIIHRICCC);
        return this;
    }

    public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH ICOIIRIRRICCHHCCHRIHCHIROCOOHO(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, boolean bl) {
        if (bl) {
            this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        } else {
            this.RRHICHRIRRRCORIIIOICHIOIROCCRO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        }
        return this;
    }

    public boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        return (this.RIIRHOORRHOIIRRHIOROOHIIHRICCC & cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getMask()) != 0;
    }

    @Override
    public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR RRORCOCOICICICCCROCIIIIORHIIRC() {
        if (this.HOORHOIHRHOICIICIRROCOCOCRRCIO == null) {
            return OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.RRIHOOCROORROROHRIOOCORHROHCHR;
        }
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.HOORHOIHRHOICIICIRROCOCOCRRCIO.getStartMark());
    }

    @Override
    public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR IHIRRCHICHICCORCICIOIRCIRIHIIO() {
        if (this.HOORHOIHRHOICIICIRROCOCOCRRCIO == null) {
            return OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.RRIHOOCROORROROHRIOOCORHROHCHR;
        }
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.HOORHOIHRHOICIICIRROCOCOCRRCIO.getEndMark());
    }

    protected OCOCOCCRHCHOHCCHOROCHRHOIIIIRR CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Mark mark) {
        if (mark == null) {
            return new OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(this.CCOICOCRCRRHOIHOHHOIIOIOCCHOCR.CCHRIOOHCIHRRRIICIIIIORROOOCCI(), -1L, -1, -1);
        }
        return new OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(this.CCOICOCRCRRHOIHOHHOIIOIOCCHOCR.CCHRIOOHCIHRRRIICIIIIORROOOCCI(), (long)mark.getIndex(), mark.getLine() + 1, mark.getColumn() + 1);
    }

    @Override
    public COIRICIRIIORIRCORHOHICHOHHHRHO IRROIIIHHCRRRCCHRRHHIRCHOCRIHI() {
        this.HCHHIIICCIIRIIRRCRRHIRHIOORRCO = false;
        this.OCRORCCIOORICCHCOCIHCCIIOHOICI = null;
        if (this.RIROIROOICIHCRIHCCCIORICHROICR) {
            return null;
        }
        while (true) {
            Event event;
            try {
                event = this.IOHHICCOIIHOROCRCCHIIOROOCHOCH.getEvent();
            }
            catch (YAMLException yAMLException) {
                if (yAMLException instanceof MarkedYAMLException) {
                    throw OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((HCOOHOOCIIIHOICIOCHCOCCOIIIIIH)this, (MarkedYAMLException)yAMLException);
                }
                throw new com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((HCOOHOOCIIIHOICIOCHCOCCOIIIIIH)this, yAMLException.getMessage(), yAMLException);
            }
            if (event == null) {
                this.HCOHIOIHCIRORRICHROIOCCHIROORH = null;
                this.HRICHOHIORHIHRHOCRCIIOHOORIORR = null;
                this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = null;
                return null;
            }
            this.HOORHOIHRHOICIICIRROCOCOCRRCIO = event;
            if (this.ORIRRORCCIHIIRCCCCHRIRHOIHIOIO.IRCORRCCICHIOOCHRRCHIROIOCRRII()) {
                if (this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO != COIRICIRIIORIRCORHOHICHOHHHRHO.FIELD_NAME) {
                    String string;
                    boolean bl;
                    if (!event.is(Event.ID.Scalar)) {
                        this.HCOHIOIHCIRORRICHROIOCCHIROORH = null;
                        this.HRICHOHIORHIHRHOCRCIIOHOORIORR = null;
                        if (event.is(Event.ID.MappingEnd)) {
                            if (!this.ORIRRORCCIHIIRCCCCHRIRHOIHIOIO.IRCORRCCICHIOOCHRRCHIROIOCRRII()) {
                                this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(125, ']');
                            }
                            this.ORIRRORCCIHIIRCCCCHRIRHOIHIOIO = this.ORIRRORCCIHIIRCCCCHRIRHOIHIOIO.HOIHRHIHRHRHORHRHIHHCCCIHRHCOH();
                            this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.END_OBJECT;
                            return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
                        }
                        this.ORRCOOOIRRCRCCORCROOIRIOCRHRCR("Expected a field name (Scalar value in YAML), got this instead: " + event);
                    }
                    ScalarEvent scalarEvent = (ScalarEvent)event;
                    String string2 = scalarEvent.getAnchor();
                    boolean bl2 = bl = this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO == COIRICIRIIORIRCORHOHICHOHHHRHO.START_OBJECT;
                    if (string2 != null || !bl) {
                        this.HCOHIOIHCIRORRICHROIOCCHIROORH = scalarEvent.getAnchor();
                    }
                    if (!bl) {
                        this.HRICHOHIORHIHRHOCRCIIOHOORIORR = event;
                    }
                    this.RHOIIOOCCRCCRIIHROHRRHIRHIIOHC = string = scalarEvent.getValue();
                    this.ORIRRORCCIHIIRCCCCHRIRHOIHIOIO.CICCCHHCOCHCHOCIHOIHCCCRIRRROC(string);
                    this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.FIELD_NAME;
                    return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
                }
            } else if (this.ORIRRORCCIHIIRCCCCHRIRHOIHIOIO.CRRORHRIROOICIHICIOICRROOOCIOC()) {
                this.ORIRRORCCIHIIRCCCCHRIRHOIHIOIO.CRICCCIHIRHICCCCHCOOOOCCIRHHHC();
            }
            this.HCOHIOIHCIRORRICHROIOCCHIROORH = null;
            this.HRICHOHIORHIHRHOCRCIIOHOORIORR = event;
            if (event.is(Event.ID.Scalar)) {
                COIRICIRIIORIRCORHOHICHOHHHRHO cOIRICIRIIORIRCORHOHICHOHHHRHO;
                this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = cOIRICIRIIORIRCORHOHICHOHHHRHO = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((ScalarEvent)event);
                return cOIRICIRIIORIRCORHOHICHOHHHRHO;
            }
            if (event.is(Event.ID.MappingStart)) {
                Mark mark = event.getStartMark();
                MappingStartEvent mappingStartEvent = (MappingStartEvent)event;
                this.HCOHIOIHCIRORRICHROIOCCHIROORH = mappingStartEvent.getAnchor();
                this.ORIRRORCCIHIIRCCCCHRIRHOIHIOIO = this.ORIRRORCCIHIIRCCCCHRIRHOIHIOIO.OCCHRIHOHCRHRROIRHOOCHICOHHRCR(mark.getLine(), mark.getColumn());
                this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.START_OBJECT;
                return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
            }
            if (event.is(Event.ID.MappingEnd)) {
                this.ORRCOOOIRRCRCCORCROOIRIOCRHRCR("Not expecting END_OBJECT but a value");
            }
            if (event.is(Event.ID.SequenceStart)) {
                Mark mark = event.getStartMark();
                this.HCOHIOIHCIRORRICHROIOCCHIROORH = ((NodeEvent)event).getAnchor();
                this.ORIRRORCCIHIIRCCCCHRIRHOIHIOIO = this.ORIRRORCCIHIIRCCCCHRIRHOIHIOIO.IIOCORIORHRIIHHRIOIIHHRIHOCRRC(mark.getLine(), mark.getColumn());
                this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.START_ARRAY;
                return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
            }
            if (event.is(Event.ID.SequenceEnd)) {
                if (!this.ORIRRORCCIHIIRCCCCHRIRHOIHIOIO.CRRORHRIROOICIHICIOICRROOOCIOC()) {
                    this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(93, '}');
                }
                this.ORIRRORCCIHIIRCCCCHRIRHOIHIOIO = this.ORIRRORCCIHIIRCCCCHRIRHOIHIOIO.HOIHRHIHRHRHORHRHIHHCCCIHRHCOH();
                this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.END_ARRAY;
                return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
            }
            if (event.is(Event.ID.DocumentEnd) || event.is(Event.ID.DocumentStart)) continue;
            if (event.is(Event.ID.Alias)) {
                AliasEvent aliasEvent = (AliasEvent)event;
                this.HCHHIIICCIIRIIRRCRRHIRHIOORRCO = true;
                this.IOOHRHHHIICRHRRIHCIRCRHCIRRCIO = aliasEvent.getAnchor();
                this.OIHHICHCRHIHHIRORCCHHCOOHCOIOI = null;
                this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_STRING;
                return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO;
            }
            if (event.is(Event.ID.StreamEnd)) break;
        }
        this.close();
        this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO = null;
        return null;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    protected COIRICIRIIORIRCORHOHICHOHHHRHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ScalarEvent scalarEvent) {
        Object object;
        String string;
        this.IOOHRHHHIICRHRRIHCIRCRHCIRRCIO = string = scalarEvent.getValue();
        this.OIHHICHCRHIHHIRORCCHHCOOHCOIOI = null;
        if (!this.OOIHOCOIROCRRIRCCHOCRHOCIICRHR && string.isEmpty()) {
            return COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_STRING;
        }
        String string2 = scalarEvent.getTag();
        int n = string.length();
        if (string2 == null || string2.equals("!")) {
            Tag tag = this.HOIHOICCHOOHCHRCHHCICRIIOCCROI.resolve(NodeId.scalar, string, scalarEvent.getImplicit().canOmitTagInPlainScalar());
            if (tag == Tag.STR) {
                return COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_STRING;
            }
            if (tag == Tag.INT) {
                return this.RRIIHIRHRCOROIRHHIRRIROHCOCRRH(string, n);
            }
            if (tag == Tag.FLOAT) {
                this.CCHOHRCIROHOOOOHCOHRORRICOIIOI = 0;
                return this.HHCRHOORHRRCIHIHORIROOIOCCRCRI(string);
            }
            if (tag == Tag.BOOL) {
                Boolean bl = this.CROHIIIHCIROOIIIRHORHOIIHOICHO(string, n);
                if (bl == null) return COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_STRING;
                return bl != false ? COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_TRUE : COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_FALSE;
            }
            if (tag != Tag.NULL) return COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_STRING;
            return COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NULL;
        }
        if (string2.startsWith("tag:yaml.org,2002:") && (string2 = string2.substring("tag:yaml.org,2002:".length())).contains(",")) {
            object = string2.split(",");
            String string3 = string2 = ((String[])object).length == 0 ? "" : object[0];
        }
        if ("binary".equals(string2)) {
            string = string.trim();
            try {
                this.OCRORCCIOORICCHCOCIHCCIIOHOICI = com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRIHIROHHCIIOOHIRROHIHRHIORHOO.decode(string);
                return COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_EMBEDDED_OBJECT;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                this.ORRCOOOIRRCRCCORCROOIRIOCRHRCR(illegalArgumentException.getMessage());
            }
            return COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_EMBEDDED_OBJECT;
        }
        if ("bool".equals(string2)) {
            object = this.CROHIIIHCIROOIIIRHORHOIIHOICHO(string, n);
            if (object == null) return COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_STRING;
            return ((Boolean)object).booleanValue() ? COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_TRUE : COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_FALSE;
        }
        if (n <= 0) return COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_STRING;
        if ("int".equals(string2)) {
            return this.RRIIHIRHRCOROIRHHIRRIROHCOCRRH(string, n);
        }
        if ("float".equals(string2)) {
            this.CCHOHRCIROHOOOOHCOHRORRICOIIOI = 0;
            return this.HHCRHOORHRRCIHIHORIROOIOCCRCRI(string);
        }
        if (!"null".equals(string2)) return COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_STRING;
        return COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NULL;
    }

    protected Boolean CROHIIIHCIROOIIIRHORHOIIHOICHO(String string, int n) {
        if (this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.PARSE_BOOLEAN_LIKE_WORDS_AS_STRINGS)) {
            if ("true".equalsIgnoreCase(string)) {
                return Boolean.TRUE;
            }
            if ("false".equalsIgnoreCase(string)) {
                return Boolean.FALSE;
            }
        } else {
            switch (n) {
                case 1: {
                    switch (string.charAt(0)) {
                        case 'Y': 
                        case 'y': {
                            return Boolean.TRUE;
                        }
                        case 'N': 
                        case 'n': {
                            return Boolean.FALSE;
                        }
                    }
                    break;
                }
                case 2: {
                    if ("no".equalsIgnoreCase(string)) {
                        return Boolean.FALSE;
                    }
                    if (!"on".equalsIgnoreCase(string)) break;
                    return Boolean.TRUE;
                }
                case 3: {
                    if ("yes".equalsIgnoreCase(string)) {
                        return Boolean.TRUE;
                    }
                    if (!"off".equalsIgnoreCase(string)) break;
                    return Boolean.FALSE;
                }
                case 4: {
                    if (!"true".equalsIgnoreCase(string)) break;
                    return Boolean.TRUE;
                }
                case 5: {
                    if (!"false".equalsIgnoreCase(string)) break;
                    return Boolean.FALSE;
                }
            }
        }
        return null;
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO RRIIHIRHRCOROIRHHIRRIROHCOCRRH(String string, int n) {
        block15: {
            int n2;
            char c = string.charAt(0);
            if (c == '-') {
                this.RCOHROOHRCHRORHCRHOIHHICIOCHIH = true;
                n2 = 1;
            } else if (c == '+') {
                this.RCOHROOHRCHRORHCRHOIHHICIOCHIH = false;
                if (n == 1) {
                    return null;
                }
                n2 = 1;
            } else {
                this.RCOHROOHRCHRORHCRHOIHHICIOCHIH = false;
                n2 = 0;
            }
            if (n == n2) {
                return null;
            }
            if (string.charAt(n2) == '0') {
                if (++n2 == n) {
                    this.HOHHRCCIRRHHIOICRRROIHCRCIHRIR = 0;
                    this.CCHOHRCIROHOOOOHCOHRORRICOIIOI = 1;
                    return COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NUMBER_INT;
                }
                c = string.charAt(n2);
                switch (c) {
                    case 'B': 
                    case 'b': {
                        return this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(string, n2 + 1, n, this.RCOHROOHRCHRORHCRHOIHHICIOCHIH);
                    }
                    case 'X': 
                    case 'x': {
                        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(string, n2 + 1, n, this.RCOHROOHRCHRORHCRHOIHHICIOCHIH);
                    }
                    case '0': 
                    case '1': 
                    case '2': 
                    case '3': 
                    case '4': 
                    case '5': 
                    case '6': 
                    case '7': 
                    case '8': 
                    case '9': 
                    case '_': {
                        return this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(string, n2, n, this.RCOHROOHRCHRORHCRHOIHHICIOCHIH);
                    }
                }
                return COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_STRING;
            }
            boolean bl = false;
            do {
                char c2;
                if ((c2 = string.charAt(n2)) <= '9' && c2 >= '0') continue;
                if (c2 != '_') break block15;
                bl = true;
            } while (++n2 != n);
            this.CCHOHRCIROHOOOOHCOHRORRICOIIOI = 0;
            if (bl) {
                return this.OHOHHRORHRCROCORCOIOCICOIIRRRC(string);
            }
            this.OIHHICHCRHIHHIRORCCHHCOOHCOIOI = this.IOOHRHHHIICRHRRIHCIRCRHCIRRCIO;
            return COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NUMBER_INT;
        }
        return COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_STRING;
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string, int n, int n2, boolean bl) {
        String string2 = this.CRHICOOOCRHRIIHHOHHCRHICHIHROC(string, n, n2);
        int n3 = string2.length();
        if (n3 <= 31) {
            int n4 = this.HCHOIHIRCROIOHHRHIOIOIOORRRIRC(string2, 2);
            if (bl) {
                n4 = -n4;
            }
            this.HOHHRCCIRRHHIOICRRROIHCRCIHRIR = n4;
            this.CCHOHRCIROHOOOOHCOHRORRICOIIOI = 1;
            return COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NUMBER_INT;
        }
        if (n3 <= 63) {
            return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.HHRORCOIORCORROCIRORIIOROOCOHC(string2, 2), bl, n3 == 32);
        }
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.IIOCHICCOCIOOHOOIRIROHRHHIOIHH(string2, 2), bl);
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String string, int n, int n2, boolean bl) {
        String string2 = this.CRHICOOOCRHRIIHHOHHCRHICHIHROC(string, n, n2);
        int n3 = string2.length();
        if (n3 <= 10) {
            int n4 = this.HCHOIHIRCROIOHHRHIOIOIOORRRIRC(string2, 8);
            if (bl) {
                n4 = -n4;
            }
            this.HOHHRCCIRRHHIOICRRROIHCRCIHRIR = n4;
            this.CCHOHRCIROHOOOOHCOHRORRICOIIOI = 1;
            return COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NUMBER_INT;
        }
        if (n3 <= 21) {
            return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.HHRORCOIORCORROCIRORIIOROOCOHC(string2, 8), bl, false);
        }
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.IIOCHICCOCIOOHOOIRIROHRHHIOIHH(string2, 8), bl);
    }

    protected COIRICIRIIORIRCORHOHICHOHHHRHO ICOIIRIRRICCHHCCHRIHCHIROCOOHO(String string, int n, int n2, boolean bl) {
        String string2 = this.CRHICOOOCRHRIIHHOHHCRHICHIHROC(string, n, n2);
        int n3 = string2.length();
        if (n3 <= 7) {
            int n4 = this.HCHOIHIRCROIOHHRHIOIOIOORRRIRC(string2, 16);
            if (bl) {
                n4 = -n4;
            }
            this.HOHHRCCIRRHHIOICRRROIHCRCIHRIR = n4;
            this.CCHOHRCIROHOOOOHCOHRORRICOIIOI = 1;
            return COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NUMBER_INT;
        }
        if (n3 <= 15) {
            return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.HHRORCOIORCORROCIRORIIOROOCOHC(string2, 16), bl, n3 == 8);
        }
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.IIOCHICCOCIOOHOOIRIROHRHHIOIHH(string2, 16), bl);
    }

    private COIRICIRIIORIRCORHOHICHOHHHRHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(long l, boolean bl, boolean bl2) {
        long l2;
        if (bl) {
            l2 = -l;
            if (bl2 && l2 >= Integer.MIN_VALUE) {
                this.HOHHRCCIRRHHIOICRRROIHCRCIHRIR = (int)l2;
                this.CCHOHRCIROHOOOOHCOHRORRICOIIOI = 1;
                return COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NUMBER_INT;
            }
        } else {
            if (bl2 && l < Integer.MAX_VALUE) {
                this.HOHHRCCIRRHHIOICRRROIHCRCIHRIR = (int)l;
                this.CCHOHRCIROHOOOOHCOHRORRICOIIOI = 1;
                return COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NUMBER_INT;
            }
            l2 = l;
        }
        this.CIIOOICICOOOIRHRHOOIOHORIRRRII = l2;
        this.CCHOHRCIROHOOOOHCOHRORRICOIIOI = 2;
        return COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NUMBER_INT;
    }

    private COIRICIRIIORIRCORHOHICHOHHHRHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(BigInteger bigInteger, boolean bl) {
        this.HCOOICCRHORRRCRORHOIOIIOIIIHOR = bl ? bigInteger.negate() : bigInteger;
        this.CCHOHRCIROHOOOOHCOHRORRICOIIOI = 4;
        return COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NUMBER_INT;
    }

    private int HCHOIHIRCROIOHHRHIOIOIOORRRIRC(String string, int n) {
        try {
            return Integer.parseInt(string, n);
        }
        catch (NumberFormatException numberFormatException) {
            return (Integer)this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, n, numberFormatException);
        }
    }

    private long HHRORCOIORCORROCIRORIIOROOCOHC(String string, int n) {
        try {
            return Long.parseLong(string, n);
        }
        catch (NumberFormatException numberFormatException) {
            return (Long)this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, n, numberFormatException);
        }
    }

    private BigInteger IIOCHICCOCIOOHOOIRIROHRHHIOIHH(String string, int n) {
        this.CCRIOIIIHHOCIOIOOCHIICCIRCOCIH().HOOCHRRHOOHHOOHOICCCIOHRRCRRHC(string.length());
        try {
            return n == 10 ? COCIOCRRHIIRIROIHICIROOIIHCHIR.IHIHROICRRHCROCIIIOOHIIHICORIH(string, this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.USE_FAST_BIG_NUMBER_PARSER)) : COCIOCRRHIIRIROIHICIROOIIHCHIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(string, n, this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.USE_FAST_BIG_NUMBER_PARSER));
        }
        catch (NumberFormatException numberFormatException) {
            return (BigInteger)this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, n, numberFormatException);
        }
    }

    private <T> T CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, int n, Exception exception) {
        this.ORRCOOOIRRCRCCORCROOIRIOCRHRCR(String.format("Invalid base-%d number ('%s'), problem: %s", n, string, exception.getMessage()));
        return null;
    }

    @Override
    public boolean CRHHCRROHIIRIHCHCHCORIOICRHROO() {
        return false;
    }

    @Override
    public String getText() {
        if (this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO == COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_STRING) {
            return this.IOOHRHHHIICRHRRIHCIRCRHCIRRCIO;
        }
        if (this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO == COIRICIRIIORIRCORHOHICHOHHHRHO.FIELD_NAME) {
            return this.RHOIIOOCCRCCRIIHROHRRHIRHIIOHC;
        }
        if (this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO != null) {
            if (this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO.isScalarValue()) {
                return this.IOOHRHHHIICRHRRIHCIRCRHCIRRCIO;
            }
            return this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO.asString();
        }
        return null;
    }

    @Override
    public String OCHIHHCOCRRCRHOIHOCHCOROICIICI() {
        if (this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO == COIRICIRIIORIRCORHOHICHOHHHRHO.FIELD_NAME) {
            return this.RHOIIOOCCRCCRIIHROHRRHIRHIIOHC;
        }
        return super.OCHIHHCOCRRCRHOIHOCHCOROICIICI();
    }

    @Override
    public char[] RCHOICIRHRRHCIHRIRICICORCICOCR() {
        String string = this.getText();
        return string == null ? null : string.toCharArray();
    }

    @Override
    public int OOOICHIOCIROORCOIIRIHHHCHOHHOI() {
        String string = this.getText();
        return string == null ? 0 : string.length();
    }

    @Override
    public int IHROIIRRORICRIROIIOIRROIOCCHOR() {
        return 0;
    }

    @Override
    public int CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Writer writer) {
        String string = this.getText();
        if (string == null) {
            return 0;
        }
        writer.write(string);
        return string.length();
    }

    @Override
    public Object HOHIICRCHIHRCCROCHRHCHIRHRIOOH() {
        if (this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO == COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_EMBEDDED_OBJECT) {
            return this.OCRORCCIOORICCHCOCIHCCIIOHOICI;
        }
        return null;
    }

    @Override
    public int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, OutputStream outputStream) {
        byte[] byArray = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        outputStream.write(byArray);
        return byArray.length;
    }

    @Override
    public Object CORHOOIRHCIHRCOCRCRCCRHRHROHHO() {
        if (this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO == COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NUMBER_INT) {
            if (this.OIHHICHCRHIHHIRORCCHHCOOHCOIOI.length() <= 18) {
                return this.CROCRHHHIIRRCHHHRCCRHCHHIOHROO();
            }
            return this.OIHHICHCRHIHHIRORCCHHCOOHCOIOI;
        }
        if (this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO != COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NUMBER_FLOAT) {
            this.ORRCOOOIRRCRCCORCROOIRIOCRHRCR("Current token (" + (Object)((Object)this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO) + ") not numeric, can not use numeric value accessors");
        }
        if ((this.CCHOHRCIROHOOOOHCOHRORRICOIIOI & 0x10) != 0) {
            return this.HCOHRRIICORHHHOHRORCOIOCHROOCR();
        }
        if ((this.CCHOHRCIROHOOOOHCOHRORRICOIIOI & 8) != 0) {
            return this.OIHRCOIOROOIIHRCCICRCIIRCIROCR();
        }
        if ((this.CCHOHRCIROHOOOOHCOHRORRICOIIOI & 0x20) != 0) {
            return Float.valueOf(this.RIRHCOIOIIOCORRCCOCIHCOOCIHCRC());
        }
        return this.OIHHICHCRHIHHIRORCCHHCOOHCOIOI;
    }

    @Override
    protected void HIHOROOIHRHOOOHORHHHORHHRHHIHO(int n) {
        if (this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO == COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NUMBER_INT) {
            int n2 = this.OIHHICHCRHIHHIRORCCHHCOOHCOIOI.length();
            if (this.RCOHROOHRCHRORHCRHOIHHICIOCHIH) {
                --n2;
            }
            if (n2 <= 9) {
                this.HOHHRCCIRRHHIOICRRROIHCRCIHRIR = Integer.parseInt(this.OIHHICHCRHIHHIRORCCHHCOOHCOIOI);
                this.CCHOHRCIROHOOOOHCOHRORRICOIIOI = 1;
                return;
            }
            if (n2 <= 18) {
                long l = Long.parseLong(this.OIHHICHCRHIHHIRORCCHHCOOHCOIOI);
                if (n2 == 10) {
                    if (this.RCOHROOHRCHRORHCRHOIHHICIOCHIH) {
                        if (l >= Integer.MIN_VALUE) {
                            this.HOHHRCCIRRHHIOICRRROIHCRCIHRIR = (int)l;
                            this.CCHOHRCIROHOOOOHCOHRORRICOIIOI = 1;
                            return;
                        }
                    } else if (l <= Integer.MAX_VALUE) {
                        this.HOHHRCCIRRHHIOICRRROIHCRCIHRIR = (int)l;
                        this.CCHOHRCIROHOOOOHCOHRORRICOIIOI = 1;
                        return;
                    }
                }
                this.CIIOOICICOOOIRHRHOOIOHORIRRRII = l;
                this.CCHOHRCIROHOOOOHCOHRORRICOIIOI = 2;
                return;
            }
            String string = this.OIHHICHCRHIHHIRORCCHHCOOHCOIOI;
            try {
                this.CCRIOIIIHHOCIOIOOCHIICCIRCOCIH().HOOCHRRHOOHHOOHOICCCIOHRRCRRHC(string.length());
                BigInteger bigInteger = COCIOCRRHIIRIROIHICIROOIIHCHIR.IHIHROICRRHCROCIIIOOHIIHICORIH(string, this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.USE_FAST_BIG_NUMBER_PARSER));
                if (n2 == 19 && bigInteger.bitLength() <= 63) {
                    this.CIIOOICICOOOIRHRHOOIOHORIRRRII = bigInteger.longValue();
                    this.CCHOHRCIROHOOOOHCOHRORRICOIIOI = 2;
                    return;
                }
                this.HCOOICCRHORRRCRORHOIOIIOIIIHOR = bigInteger;
                this.CCHOHRCIROHOOOOHCOHRORRICOIIOI = 4;
                return;
            }
            catch (NumberFormatException numberFormatException) {
                this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("Malformed numeric value '" + this.IOOHRHHHIICRHRRIHCIRCRHCIRRCIO + "'", numberFormatException);
            }
        }
        if (this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO == COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NUMBER_FLOAT) {
            String string = this.OIHHICHCRHIHHIRORCCHHCOOHCOIOI;
            try {
                if (n == 16) {
                    this.CCRIOIIIHHOCIOIOOCHIICCIRCOCIH().HCHRHHOCIOCHRHHIRROOOHHIRIRRCH(string.length());
                    this.OICHCCHRROCCRCHHROOROCRHORCICC = COCIOCRRHIIRIROIHICIROOIIHCHIR.IROOICRHIOHHCHCHOCCRCROCRRCOHR(string, this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.USE_FAST_BIG_NUMBER_PARSER));
                    this.CCHOHRCIROHOOOOHCOHRORRICOIIOI = 16;
                } else {
                    this.CCRIOIIIHHOCIOIOOCHIICCIRCOCIH().HCHRHHOCIOCHRHHIRROOOHHIRIRRCH(string.length());
                    this.RIIOORIIOHHHRIRCRCCIROCIORCHIR = COCIOCRRHIIRIROIHICIROOIIHCHIR.RCRCIRCCHIIHOCCRRICHICCCRHRHIH(string, this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.USE_FAST_DOUBLE_PARSER));
                    this.CCHOHRCIROHOOOOHCOHRORRICOIIOI = 8;
                }
            }
            catch (NumberFormatException numberFormatException) {
                this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("Malformed numeric value '" + this.IOOHRHHHIICRHRRIHCIRCRHCIRRCIO + "'", numberFormatException);
            }
            return;
        }
        this.ORRCOOOIRRCRCCORCROOIRIOCRHRCR("Current token (" + (Object)((Object)this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO) + ") not numeric, can not use numeric value accessors");
    }

    @Override
    protected int IRCHCORCIHHICHHCIHORORIHROIIOR() {
        if (this.ORRRRRRIRCRIHCCIORCRRRRIRRCIHO == COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NUMBER_INT) {
            int n = this.OIHHICHCRHIHHIRORCCHHCOOHCOIOI.length();
            if (this.RCOHROOHRCHRORHCRHOIHHICIOCHIH) {
                --n;
            }
            if (n <= 9) {
                this.CCHOHRCIROHOOOOHCOHRORRICOIIOI = 1;
                this.HOHHRCCIRRHHIOICRRROIHCRCIHRIR = Integer.parseInt(this.OIHHICHCRHIHHIRORCCHHCOOHCOIOI);
                return this.HOHHRCCIRRHHIOICRRROIHCRCIHRIR;
            }
        }
        this.HIHOROOIHRHOOOHORHHHORHHRHHIHO(1);
        if ((this.CCHOHRCIROHOOOOHCOHRORRICOIIOI & 1) == 0) {
            this.CCCOOICOOIICHCHOCIOHIOOOORCRII();
        }
        return this.HOHHRCCIRRHHIOICRRROIHCRCIHRIR;
    }

    public String HICHCOHOCOHIRHORIHROOROCRCHHII() {
        return this.HCOHIOIHCIRORRICHROIOCCHIROORH;
    }

    public String HCIORIIHROCCRHRRCIICHRCIOHRRHC() {
        String string;
        if (this.HRICHOHIORHIHRHOCRCIIOHOORIORR instanceof CollectionStartEvent) {
            string = ((CollectionStartEvent)this.HRICHOHIORHIHRHOCRCIIOHOORIORR).getTag();
        } else if (this.HRICHOHIORHIHRHOCRCIIOHOORIORR instanceof ScalarEvent) {
            string = ((ScalarEvent)this.HRICHOHIORHIHRHOCRCIIOHOORIORR).getTag();
        } else {
            return null;
        }
        if (string != null) {
            while (string.startsWith("!")) {
                string = string.substring(1);
            }
            return string;
        }
        return null;
    }

    private COIRICIRIIORIRCORHOHICHOHHHRHO OHOHHRORHRCROCORCOIOCICOIIRRRC(String string) {
        int n;
        int n2 = string.length();
        StringBuilder stringBuilder = new StringBuilder(n2);
        int n3 = n = string.charAt(0) == '+' ? 1 : 0;
        while (n < n2) {
            char c = string.charAt(n);
            if (c != '_') {
                stringBuilder.append(c);
            }
            ++n;
        }
        this.OIHHICHCRHIHHIRORCCHHCOOHCOIOI = stringBuilder.toString();
        return COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NUMBER_INT;
    }

    private String CRHICOOOCRHRIIHHOHHCRHICHIHROC(String string, int n, int n2) {
        StringBuilder stringBuilder = new StringBuilder(n2);
        while (n < n2) {
            char c = string.charAt(n);
            if (c != '_') {
                stringBuilder.append(c);
            }
            ++n;
        }
        if (stringBuilder.length() == n2) {
            return string;
        }
        return stringBuilder.toString();
    }

    private COIRICIRIIORIRCORHOHICHOHHHRHO HHCRHOORHRRCIHIHORIROOIOCCRCRI(String string) {
        int n;
        int n2 = string.length();
        int n3 = string.indexOf(95);
        if (n3 < 0 || n2 == 0) {
            this.OIHHICHCRHIHHIRORCCHHCOOHCOIOI = string;
            return COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NUMBER_FLOAT;
        }
        StringBuilder stringBuilder = new StringBuilder(n2);
        int n4 = n = string.charAt(0) == '+' ? 1 : 0;
        while (n < n2) {
            char c = string.charAt(n);
            if (c != '_') {
                stringBuilder.append(c);
            }
            ++n;
        }
        this.OIHHICHCRHIHHIRORCCHHCOOHCOIOI = stringBuilder.toString();
        return COIRICIRIIORIRCORHOHICHOHHHRHO.VALUE_NUMBER_FLOAT;
    }

    @Override
    public /* synthetic */ Object getTypeId() {
        return this.HCIORIIHROCCRHRRCIICHRCIOHRRHC();
    }

    @Override
    public /* synthetic */ Object RRHCROHROCOHCRROCHIIRHHHHCICII() {
        return this.HICHCOHOCOHIRHORIHROOROCRCHHII();
    }

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC implements CRRRHIIOROHIIOHRHHHRHOHIHCROHC
    {
        EMPTY_STRING_AS_NULL(true),
        PARSE_BOOLEAN_LIKE_WORDS_AS_STRINGS(false);

        final boolean _defaultState;
        final int _mask;

        public static int collectDefaults() {
            int n = 0;
            for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.values()) {
                if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.enabledByDefault()) continue;
                n |= cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getMask();
            }
            return n;
        }

        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(boolean bl) {
            this._defaultState = bl;
            this._mask = 1 << this.ordinal();
        }

        @Override
        public boolean enabledByDefault() {
            return this._defaultState;
        }

        @Override
        public boolean enabledIn(int n) {
            return (n & this._mask) != 0;
        }

        @Override
        public int getMask() {
            return this._mask;
        }

        static {
        }
    }
}

