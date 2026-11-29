/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.COIRICIRIIORIRCORHOHICHOHHHRHO;
import java.io.Writer;

public final class COOCOOOHIOOOOCHRIRIRORHOHIOCHR
extends Writer {
    private final COIRICIRIIORIRCORHOHICHOHHHRHO RRHIOIHORRHOOIIROICRCOIIHIOORO;

    public COOCOOOHIOOOOCHRIRIRORHOHIOCHR(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        super();
        this.RRHIOIHORRHOOIIROICRCOIIHIOORO = new COIRICIRIIORIRCORHOHICHOHHHRHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    @Override
    public Writer java_io_Writer_append(char c) {
        this.write(c);
        return this;
    }

    @Override
    public Writer java_io_Writer_append(CharSequence charSequence) {
        String string = charSequence.toString();
        this.RRHIOIHORRHOOIIROICRCOIIHIOORO.COIRICIRIIORIRCORHOHICHOHHHRHO(string, 0, string.length());
        return this;
    }

    @Override
    public Writer java_io_Writer_append(CharSequence charSequence, int n, int n2) {
        String string = charSequence.subSequence(n, n2).toString();
        this.RRHIOIHORRHOOIIROICRCOIIHIOORO.COIRICIRIIORIRCORHOHICHOHHHRHO(string, 0, string.length());
        return this;
    }

    @Override
    public void close() {
    }

    @Override
    public void flush() {
    }

    @Override
    public void write(char[] cArray) {
        this.RRHIOIHORRHOOIIROICRCOIIHIOORO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(cArray, 0, cArray.length);
    }

    @Override
    public void write(char[] cArray, int n, int n2) {
        this.RRHIOIHORRHOOIIROICRCOIIHIOORO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(cArray, n, n2);
    }

    @Override
    public void write(int n) {
        this.RRHIOIHORRHOOIIROICRCOIIHIOORO.RCORHCHCCORHIOICHIHCOOHHHOOHHH((char)n);
    }

    @Override
    public void write(String string) {
        this.RRHIOIHORRHOOIIROICRCOIIHIOORO.COIRICIRIIORIRCORHOHICHOHHHRHO(string, 0, string.length());
    }

    @Override
    public void write(String string, int n, int n2) {
        this.RRHIOIHORRHOOIIROICRCOIIHIOORO.COIRICIRIIORIRCORHOHICHOHHHRHO(string, n, n2);
    }

    public String OORRHHOCHRICIROCCICOHROIHOHHRH() {
        String string = this.RRHIOIHORRHOOIIROICRCOIIHIOORO.RHOOOIROHOCCRHOCRROHOCICHOOCCC();
        this.RRHIOIHORRHOOIIROICRCOIIHIOORO.RROOICHIOCOIRCHCROOCRRHCOHHRIO();
        return string;
    }

    @Override
    public Appendable java_lang_Appendable_append(char c) {
        return this.java_io_Writer_append(c);
    }

    @Override
    public Appendable java_lang_Appendable_append(CharSequence charSequence, int n, int n2) {
        return this.java_io_Writer_append(charSequence, n, n2);
    }

    @Override
    public Appendable java_lang_Appendable_append(CharSequence charSequence) {
        return this.java_io_Writer_append(charSequence);
    }
}

