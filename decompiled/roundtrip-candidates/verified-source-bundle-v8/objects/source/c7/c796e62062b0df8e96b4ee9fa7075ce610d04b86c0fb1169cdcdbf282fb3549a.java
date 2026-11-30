/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL30
 *  org.lwjgl.opengl.GL44
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.IdentityHashMap;
import java.util.concurrent.ArrayBlockingQueue;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL44;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    private static final int CHRCCIIHRHRRIIIIOHICCHHCHCHOIC = 4;
    private static final int CIHCRRORHCOICHOHOCRROOORHRICIO = 5;
    private int[] HOCROCICHHHHROOCCIHRHRHRRRHCCR = new int[0];
    private Object[] CORIHCORHORIHCCOHRRORCICHIICCH = new Object[0];
    private int width = -1;
    private int height = -1;
    private int OIHHCICIIORCROORORHOOORRIRHOHO = 0;
    private ByteBuffer[] IHHRCROHICIROCIIICORICHORCCROI = new ByteBuffer[0];
    private final boolean[] IICHIRICICIRRCOCRIIHRHCHCCRIOH = new boolean[5];
    private final boolean[] HIICOIICHORICORCRRIIOCRCHIHRCO = new boolean[5];
    private final int[] OCIHCCIRROHCHOORIHHIIIIRHRRRCH = new int[5];
    private int ICOHOCICCCOORIOIHOIHIRHRHICRHH = 0;
    private int OIROHOCHOHHIHCOOIRHRCIRIHOORIH = 0;
    private final ArrayBlockingQueue<ByteBuffer> IIHCOICROICRCHOCRCIROIHHIHCCCH = new ArrayBlockingQueue(5);
    private final IdentityHashMap<ByteBuffer, Integer> CHCOIIRCHCORROOHOCCICHCCIOHOOI = new IdentityHashMap();
    private final boolean OHRHHIOCICRIRCROCRRHCOIOOCRRHO;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
        boolean bl = this.OHRHHIOCICRIRCROCRRHCOIOOCRRHO = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCRCOHOIRHIIRIIIOOOHIIHOCIICRI().OHRRICRIICRHOHORRHRRRCCOHHROIH() || com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCRCOHOIRHIIRIIIOOOHIIHOCIICRI().IRCCOOCOOCCCHIHOIHIIRIHOHCHCII();
        while (this.IIHCOICROICRCHOCRCIROIHHIHCCCH.remainingCapacity() > 0) {
            this.IIHCOICROICRCHOCRCIROIHHIHCCCH.add(BufferUtils.createByteBuffer((int)0));
        }
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ByteBuffer byteBuffer) {
        Integer n = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(byteBuffer);
        if (n != null) {
            this.IICHIRICICIRRCOCRIIHRHCHCCRIOH[n.intValue()] = false;
            return;
        }
        this.IIHCOICROICRCHOCRCIROIHHIHCCCH.put(byteBuffer);
    }

    @Override
    public boolean isFull() {
        return this.IIHCOICROICRCHOCRCIROIHHIHCCCH.remainingCapacity() == 0;
    }

    @Override
    public boolean ICOIIRIRRICCHHCCHRIHCHIROCOOHO(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().ICHORIOHHRRRHHHICOIRHCIOHHIIHH().ORIIHCRRCCHORRIHCIRIRHRCIOHCOH().IHOOHCOIRHIIORHRHIHIHIOIRHROHI();
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = iCOIIRIRRICCHHCCHRIHCHIROCOOHO.ROICCCHOHHRHOROCHROOOHRHHOIIOC().OCRIRHOHOCHRIOHHCRHHCOOORCIRIO();
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COIRICIRIIORIRCORHOHICHOHHHRHO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIHIRIRHRHCRRHOIIRRRRCIRHRHH();
        this.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getWidth(), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getHeight());
        int n = this.ORHCIOORRHCOHOOICCRIRHHIRRCOCC();
        if (n < 0) {
            return false;
        }
        GL15.glBindBuffer((int)35051, (int)this.HOCROCICHHHHROOCCIHRHRHRRRHCCR[n]);
        int n2 = GL11.glGetInteger((int)32873);
        GL11.glBindTexture((int)3553, (int)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.bridge$getFramebufferTexture());
        GL11.glGetTexImage((int)3553, (int)0, (int)32993, (int)33639, (long)0L);
        if (this.CORIHCORHORIHCCOHRRORCICHIICCH[n] != null) {
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3.ROHRORIOICHORHHHCRCIIRRHCCCOIR(this.CORIHCORHORIHCCOHRRORCICHIICCH[n]);
        }
        this.CORIHCORHORIHCCOHRRORCICHIICCH[n] = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(37143, 0);
        GL15.glBindBuffer((int)35051, (int)0);
        GL11.glBindTexture((int)3553, (int)n2);
        this.HIICOIICHORICORCRRIIOCRCHIHRCO[n] = true;
        this.enqueue(n);
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public ByteBuffer CIOHHHRCICHRIRHICRHIOROOROOIOR() {
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        if (this.OIROHOCHOHHIHCOOIRHRCIRIHOORIH == 0) {
            return null;
        }
        int n = this.peek();
        Object object = this.CORIHCORHORIHCCOHRRORCICHIICCH[n];
        long l = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIHIRIRHRHCRRHOIIRRRRCIRHRHH().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(object, 0, 0L);
        if (l == 37147L || l == 37149L) {
            return null;
        }
        ByteBuffer byteBuffer3 = byteBuffer2 = this.IHHRCROHICIROCIIICORICHORCCROI != null && this.IHHRCROHICIROCIIICORICHORCCROI[n] != null ? this.IHHRCROHICIROCIIICORICHORCCROI[n] : null;
        if (byteBuffer2 != null) {
            ByteBuffer byteBuffer4 = byteBuffer2.duplicate();
            byteBuffer4.clear().limit(this.OIHHCICIIORCROORORHOOORRIRHOHO);
            byteBuffer4 = byteBuffer4.slice();
            this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(byteBuffer4, n);
            this.IICHIRICICIRRCOCRIIHRHCHCCRIOH[n] = true;
            byteBuffer = byteBuffer4;
        } else {
            GL15.glBindBuffer((int)35051, (int)this.HOCROCICHHHHROOCCIHRHRHRRRHCCR[n]);
            try {
                ByteBuffer byteBuffer5 = this.IIHCOICROICRCHOCRCIROIHHIHCCCH.take();
                if (byteBuffer5.capacity() < this.OIHHCICIIORCROORORHOOORRIRHOHO) {
                    byteBuffer5 = BufferUtils.createByteBuffer((int)this.OIHHCICIIORCROORORHOOORRIRHOHO);
                }
                byteBuffer5.clear();
                GL15.glGetBufferSubData((int)35051, (long)0L, (ByteBuffer)byteBuffer5);
                byteBuffer5.limit(this.OIHHCICIIORCROORORHOOORRIRHOHO);
                byteBuffer = byteBuffer5;
            }
            catch (InterruptedException interruptedException) {
                Thread.currentThread().interrupt();
                ByteBuffer byteBuffer6 = null;
                return byteBuffer6;
            }
            finally {
                GL15.glBindBuffer((int)35051, (int)0);
            }
        }
        this.OIRHICCCOIRCRCRRCOIROIOOHRHHRC();
        this.HIICOIICHORICORCRRIIOCRCHIHRCO[n] = false;
        return byteBuffer;
    }

    private void ORRHOCCIOCCOHRHRRCRHRCROROCIOI(int n, int n2) {
        int n3;
        int n4 = n * n2 * 4;
        if (n == this.width && n2 == this.height && this.HOCROCICHHHHROOCCIHRHRHRRRHCCR.length == 5) {
            return;
        }
        if (this.HOCROCICHHHHROOCCIHRHRHRRRHCCR.length > 0) {
            for (Object object : this.CORIHCORHORIHCCOHRRORCICHIICCH) {
                if (object == null) continue;
                com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIHIRIRHRHCRRHOIIRRRRCIRHRHH().ROHRORIOICHORHHHCRCIIRRHCCCOIR(object);
            }
            IntBuffer intBuffer = BufferUtils.createIntBuffer((int)this.HOCROCICHHHHROOCCIHRHRHRRRHCCR.length);
            for (int n5 : this.HOCROCICHHHHROOCCIHRHRHRRRHCCR) {
                intBuffer.put(n5);
            }
            intBuffer.flip();
            GL15.glDeleteBuffers((IntBuffer)intBuffer);
        }
        this.width = n;
        this.height = n2;
        this.OIHHCICIIORCROORORHOOORRIRHOHO = n4;
        this.HOCROCICHHHHROOCCIHRHRHRRRHCCR = new int[5];
        this.CORIHCORHORIHCCOHRRORCICHIICCH = new Object[5];
        this.IHHRCROHICIROCIIICORICHORCCROI = new ByteBuffer[5];
        for (n3 = 0; n3 < 5; ++n3) {
            this.IICHIRICICIRRCOCRIIHRHCHCCRIOH[n3] = false;
            this.HIICOIICHORICORCRRIIOCRCHIHRCO[n3] = false;
        }
        this.ICOHOCICCCOORIOIHOIHIRHRHICRHH = 0;
        this.OIROHOCHOHHIHCOOIRHRCIRIHOORIH = 0;
        for (n3 = 0; n3 < 5; ++n3) {
            this.HOCROCICHHHHROOCCIHRHRHRRRHCCR[n3] = GL15.glGenBuffers();
            GL15.glBindBuffer((int)35051, (int)this.HOCROCICHHHHROOCCIHRHRHRRRHCCR[n3]);
            if (this.OHRHHIOCICRIRCROCRRHCOIOOCRRHO) {
                int n6 = 65;
                GL44.glBufferStorage((int)35051, (long)this.OIHHCICIIORCROORORHOOORRIRHOHO, (int)n6);
                this.IHHRCROHICIROCIIICORICHORCCROI[n3] = GL30.glMapBufferRange((int)35051, (long)0L, (long)this.OIHHCICIIORCROORORHOOORRIRHOHO, (int)n6, null);
                if (this.IHHRCROHICIROCIIICORICHORCCROI[n3] != null) continue;
                GL15.glBufferData((int)35051, (long)this.OIHHCICIIORCROORORHOOORRIRHOHO, (int)35041);
                continue;
            }
            GL15.glBufferData((int)35051, (long)this.OIHHCICIIORCROORORHOOORRIRHOHO, (int)35041);
        }
        GL15.glBindBuffer((int)35051, (int)0);
        GL11.glPixelStorei((int)3333, (int)1);
        GL11.glPixelStorei((int)3317, (int)1);
    }

    @Override
    public void close() {
        for (int i = 0; i < 5; ++i) {
            if (this.CORIHCORHORIHCCOHRRORCICHIICCH.length > i && this.CORIHCORHORIHCCOHRRORCICHIICCH[i] != null) {
                com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIHIRIRHRHCRRHOIIRRRRCIRHRHH().ROHRORIOICHORHHHCRCIIRRHCCCOIR(this.CORIHCORHORIHCCOHRRORCICHIICCH[i]);
                this.CORIHCORHORIHCCOHRRORCICHIICCH[i] = null;
            }
            if (this.HOCROCICHHHHROOCCIHRHRHRRRHCCR.length > i && this.HOCROCICHHHHROOCCIHRHRHRRRHCCR[i] != 0) {
                GL15.glDeleteBuffers((int)this.HOCROCICHHHHROOCCIHRHRHRRRHCCR[i]);
                this.HOCROCICHHHHROOCCIHRHRHRRRHCCR[i] = 0;
            }
            this.IICHIRICICIRRCOCRIIHRHCHCCRIOH[i] = false;
            this.HIICOIICHORICORCRRIIOCRCHIHRCO[i] = false;
        }
        this.width = -1;
        this.height = -1;
        this.OIHHCICIIORCROORORHOOORRIRHOHO = 0;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(ByteBuffer byteBuffer, int n) {
        IdentityHashMap<ByteBuffer, Integer> identityHashMap = this.CHCOIIRCHCORROOHOCCICHCCIOHOOI;
        synchronized (identityHashMap) {
            this.CHCOIIRCHCORROOHOCCICHCCIOHOOI.put(byteBuffer, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private Integer OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ByteBuffer byteBuffer) {
        IdentityHashMap<ByteBuffer, Integer> identityHashMap = this.CHCOIIRCHCORROOHOCCICHCCIOHOOI;
        synchronized (identityHashMap) {
            return this.CHCOIIRCHCORROOHOCCICHCCIOHOOI.remove(byteBuffer);
        }
    }

    private int ORHCIOORRHCOHOOICCRIRHHIRRCOCC() {
        for (int i = 0; i < 5; ++i) {
            if (this.IICHIRICICIRRCOCRIIHRHCHCCRIOH[i] || this.HIICOIICHORICORCRRIIOCRCHIHRCO[i]) continue;
            return i;
        }
        return -1;
    }

    private void enqueue(int n) {
        int n2 = (this.ICOHOCICCCOORIOIHOIHIRHRHICRHH + this.OIROHOCHOHHIHCOOIRHRCIRIHOORIH) % 5;
        this.OCIHCCIRROHCHOORIHHIIIIRHRRRCH[n2] = n;
        if (this.OIROHOCHOHHIHCOOIRHRCIRIHOORIH < 5) {
            ++this.OIROHOCHOHHIHCOOIRHRCIRIHOORIH;
        } else {
            this.ICOHOCICCCOORIOIHOIHIRHRHICRHH = (this.ICOHOCICCCOORIOIHOIHIRHRHICRHH + 1) % 5;
        }
    }

    private int peek() {
        if (this.OIROHOCHOHHIHCOOIRHRCIRIHOORIH == 0) {
            return 0;
        }
        return this.OCIHCCIRROHCHOORIHHIIIIRHRRRCH[this.ICOHOCICCCOORIOIHOIHIRHRHICRHH];
    }

    private void OIRHICCCOIRCRCRRCOIROIOOHRHHRC() {
        if (this.OIROHOCHOHHIHCOOIRHRCIRIHOORIH > 0) {
            this.ICOHOCICCCOORIOIHOIHIRHRHICRHH = (this.ICOHOCICCCOORIOIHOIHIRHRHICRHH + 1) % 5;
            --this.OIROHOCHOHHIHCOOIRHRCIRIHOORIH;
        }
    }
}

