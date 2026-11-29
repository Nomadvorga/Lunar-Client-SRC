/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  io.netty.buffer.ByteBuf
 *  io.netty.buffer.ByteBufAllocator
 *  io.netty.buffer.ByteBufProcessor
 *  io.netty.handler.codec.DecoderException
 *  io.netty.util.ReferenceCounted
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;

import com.google.common.base.Charsets;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.ByteBufProcessor;
import io.netty.handler.codec.DecoderException;
import io.netty.util.ReferenceCounted;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class RRHICHRIRRRCORIIIOICHIOIROCCRO
extends ByteBuf {
    final private ByteBuf IHOCHOCRIRORIRIORRCIOOHHOHCHRC;
    static final private int HHCHRIOOHOHHROIIROHIRRRCRRCOHO = Short.MAX_VALUE;

    public RRHICHRIRRRCORIIIOICHIOIROCCRO(ByteBuf byteBuf) {
        super();
        this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC = byteBuf;
    }

    public String readString() {
        int n = this.readVarInt();
        if (n > Short.MAX_VALUE) {
            throw new DecoderException("String length is longer than maximum allowed (" + n + " > 32767)");
        }
        if (n < 0) {
            throw new DecoderException("String length is less than zero");
        }
        byte[] byArray = new byte[n];
        this.readBytes(byArray);
        return new String(byArray, Charsets.UTF_8);
    }

    public RRHICHRIRRRCORIIIOICHIOIROCCRO OICHCIROIRRCORRCHIRRIHICICCIIO(String string) {
        if (string == null) {
            string = "";
        }
        byte[] byArray = string.getBytes(Charsets.UTF_8);
        this.RCROOCHOCIRIRHCOHOCORRHCRCHIOI(byArray.length);
        this.writeBytes(byArray);
        return this;
    }

    public byte[] readByteArray() {
        int n = this.readVarInt();
        if (n > Math.min(this.readableBytes(), 327670000)) {
            throw new DecoderException("ByteArray with size " + n + " is bigger than allowed, " + this.readableBytes() + " bytes available");
        }
        byte[] byArray = new byte[n];
        this.readBytes(byArray);
        return byArray;
    }

    public RRHICHRIRRRCORIIIOICHIOIROCCRO CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(byte[] byArray) {
        this.RCROOCHOCIRIRHCOHOCORRHCRCHIOI(byArray.length);
        this.writeBytes(byArray);
        return this;
    }

    public List<Integer> IHCCRIIORCOROHHIOHCHROOIOHOHHI() {
        int n = this.readVarInt();
        if (n > Math.min(this.readableBytes(), Short.MAX_VALUE)) {
            throw new DecoderException("VarIntList with size " + n + " is bigger than buffer than allowed");
        }
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (int i = 0; i < n; ++i) {
            arrayList.add(this.readVarInt());
        }
        return arrayList;
    }

    public int[] RRHCICIOHRHOCOCIIOCCIRRHRHCHIO() {
        int n = this.readVarInt();
        if (n > Math.min(this.readableBytes(), Short.MAX_VALUE)) {
            throw new DecoderException("VarIntArray with size " + n + " is bigger than buffer than allowed");
        }
        int[] nArray = new int[n];
        for (int i = 0; i < nArray.length; ++i) {
            nArray[i] = this.readVarInt();
        }
        return nArray;
    }

    public RRHICHRIRRRCORIIIOICHIOIROCCRO HCRCOOIIRICOIRIOORHHHHIICHIRCC(List<Integer> list) {
        this.RCROOCHOCIRIRHCOHOCORRHCRCHIOI(list.size());
        for (int n : list) {
            this.RCROOCHOCIRIRHCOHOCORRHCRCHIOI(n);
        }
        return this;
    }

    public RRHICHRIRRRCORIIIOICHIOIROCCRO OHICCRROROHOORIOHHOIHIHHIRCOHC(int[] nArray) {
        this.RCROOCHOCIRIRHCOHOCORRHCRCHIOI(nArray.length);
        for (int n : nArray) {
            this.RCROOCHOCIRIRHCOHOCORRHCRCHIOI(n);
        }
        return this;
    }

    public long[] HOCROHIIOOCRRCOOCHRHCRHHIHRIOO() {
        int n = this.readVarInt();
        if (n > Math.min(this.readableBytes() / 8, Short.MAX_VALUE)) {
            throw new DecoderException("LongArray with size " + n + " is bigger than allowed");
        }
        long[] lArray = new long[n];
        for (int i = 0; i < lArray.length; ++i) {
            lArray[i] = this.readLong();
        }
        return lArray;
    }

    public RRHICHRIRRRCORIIIOICHIOIROCCRO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(long[] lArray) {
        this.RCROOCHOCIRIRHCOHOCORRHCRCHIOI(lArray.length);
        for (long l : lArray) {
            this.writeLong(l);
        }
        return this;
    }

    public <T extends Enum<T>> T COIRICIRIIORIRCORHOHICHOHHHRHO(Class<T> clazz) {
        return (T)((Enum[])clazz.getEnumConstants())[this.readVarInt()];
    }

    public RRHICHRIRRRCORIIIOICHIOIROCCRO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Enum<?> enum_) {
        this.RCROOCHOCIRIRHCOHOCORRHCRCHIOI(enum_.ordinal());
        return this;
    }

    public int readVarInt() {
        byte by;
        int n = 0;
        int n2 = 0;
        do {
            by = this.readByte();
            n |= (by & 0x7F) << n2++ * 7;
            if (n2 <= 5) continue;
            throw new RuntimeException("VarInt too big");
        } while ((by & 0x80) == 128);
        return n;
    }

    public RRHICHRIRRRCORIIIOICHIOIROCCRO RCROOCHOCIRIRHCOHOCORRHCRCHIOI(int n) {
        while ((n & 0xFFFFFF80) != 0) {
            this.writeByte(n & 0x7F | 0x80);
            n >>>= 7;
        }
        this.writeByte(n);
        return this;
    }

    public static int OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(DataInputStream dataInputStream) {
        byte by;
        int n = 0;
        int n2 = 0;
        do {
            by = dataInputStream.readByte();
            n |= (by & 0x7F) << n2++ * 7;
            if (n2 <= 5) continue;
            throw new RuntimeException("VarInt too big");
        } while ((by & 0x80) == 128);
        return n;
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(DataOutputStream dataOutputStream, int n) {
        while ((n & 0xFFFFFF80) != 0) {
            dataOutputStream.writeByte(n & 0x7F | 0x80);
            n >>>= 7;
        }
        dataOutputStream.writeByte(n);
    }

    public UUID IRRRRHRHOHOHRIRIRRRHCRORICCCCO() {
        return new UUID(this.readLong(), this.readLong());
    }

    public RRHICHRIRRRCORIIIOICHIOIROCCRO RROCCHHCCCHHOOHOIIHHHRRICIROHO(UUID uUID) {
        this.writeLong(uUID.getMostSignificantBits());
        this.writeLong(uUID.getLeastSignificantBits());
        return this;
    }

    public int capacity() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.capacity();
    }

    public ByteBuf capacity(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.capacity(n);
    }

    public int maxCapacity() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.maxCapacity();
    }

    public ByteBufAllocator alloc() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.alloc();
    }

    public ByteOrder order() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.order();
    }

    public ByteBuf order(ByteOrder byteOrder) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.order(byteOrder);
    }

    public ByteBuf unwrap() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.unwrap();
    }

    public boolean isDirect() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.isDirect();
    }

    public int readerIndex() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.readerIndex();
    }

    public ByteBuf readerIndex(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.readerIndex(n);
    }

    public int writerIndex() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.writerIndex();
    }

    public ByteBuf writerIndex(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.writerIndex(n);
    }

    public ByteBuf setIndex(int n, int n2) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.setIndex(n, n2);
    }

    public int readableBytes() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.readableBytes();
    }

    public int writableBytes() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.writableBytes();
    }

    public int maxWritableBytes() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.maxWritableBytes();
    }

    public boolean isReadable() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.isReadable();
    }

    public boolean isReadable(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.isReadable(n);
    }

    public boolean isWritable() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.isWritable();
    }

    public boolean isWritable(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.isWritable(n);
    }

    public ByteBuf clear() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.clear();
    }

    public ByteBuf markReaderIndex() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.markReaderIndex();
    }

    public ByteBuf resetReaderIndex() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.resetReaderIndex();
    }

    public ByteBuf markWriterIndex() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.markWriterIndex();
    }

    public ByteBuf resetWriterIndex() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.resetWriterIndex();
    }

    public ByteBuf discardReadBytes() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.discardReadBytes();
    }

    public ByteBuf discardSomeReadBytes() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.discardSomeReadBytes();
    }

    public ByteBuf ensureWritable(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.ensureWritable(n);
    }

    public int ensureWritable(int n, boolean bl) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.ensureWritable(n, bl);
    }

    public boolean getBoolean(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.getBoolean(n);
    }

    public byte getByte(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.getByte(n);
    }

    public short getUnsignedByte(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.getUnsignedByte(n);
    }

    public short getShort(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.getShort(n);
    }

    public int getUnsignedShort(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.getUnsignedShort(n);
    }

    public int getMedium(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.getMedium(n);
    }

    public int getUnsignedMedium(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.getUnsignedMedium(n);
    }

    public int getInt(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.getInt(n);
    }

    public long getUnsignedInt(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.getUnsignedInt(n);
    }

    public long getLong(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.getLong(n);
    }

    public char getChar(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.getChar(n);
    }

    public float getFloat(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.getFloat(n);
    }

    public double getDouble(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.getDouble(n);
    }

    public ByteBuf getBytes(int n, ByteBuf byteBuf) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.getBytes(n, byteBuf);
    }

    public ByteBuf getBytes(int n, ByteBuf byteBuf, int n2) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.getBytes(n, byteBuf, n2);
    }

    public ByteBuf getBytes(int n, ByteBuf byteBuf, int n2, int n3) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.getBytes(n, byteBuf, n2, n3);
    }

    public ByteBuf getBytes(int n, byte[] byArray) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.getBytes(n, byArray);
    }

    public ByteBuf getBytes(int n, byte[] byArray, int n2, int n3) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.getBytes(n, byArray, n2, n3);
    }

    public ByteBuf getBytes(int n, ByteBuffer byteBuffer) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.getBytes(n, byteBuffer);
    }

    public ByteBuf getBytes(int n, OutputStream outputStream, int n2) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.getBytes(n, outputStream, n2);
    }

    public int getBytes(int n, GatheringByteChannel gatheringByteChannel, int n2) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.getBytes(n, gatheringByteChannel, n2);
    }

    public ByteBuf setBoolean(int n, boolean bl) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.setBoolean(n, bl);
    }

    public ByteBuf setByte(int n, int n2) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.setByte(n, n2);
    }

    public ByteBuf setShort(int n, int n2) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.setShort(n, n2);
    }

    public ByteBuf setMedium(int n, int n2) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.setMedium(n, n2);
    }

    public ByteBuf setInt(int n, int n2) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.setInt(n, n2);
    }

    public ByteBuf setLong(int n, long l) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.setLong(n, l);
    }

    public ByteBuf setChar(int n, int n2) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.setChar(n, n2);
    }

    public ByteBuf setFloat(int n, float f) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.setFloat(n, f);
    }

    public ByteBuf setDouble(int n, double d) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.setDouble(n, d);
    }

    public ByteBuf setBytes(int n, ByteBuf byteBuf) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.setBytes(n, byteBuf);
    }

    public ByteBuf setBytes(int n, ByteBuf byteBuf, int n2) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.setBytes(n, byteBuf, n2);
    }

    public ByteBuf setBytes(int n, ByteBuf byteBuf, int n2, int n3) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.setBytes(n, byteBuf, n2, n3);
    }

    public ByteBuf setBytes(int n, byte[] byArray) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.setBytes(n, byArray);
    }

    public ByteBuf setBytes(int n, byte[] byArray, int n2, int n3) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.setBytes(n, byArray, n2, n3);
    }

    public ByteBuf setBytes(int n, ByteBuffer byteBuffer) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.setBytes(n, byteBuffer);
    }

    public int setBytes(int n, InputStream inputStream, int n2) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.setBytes(n, inputStream, n2);
    }

    public int setBytes(int n, ScatteringByteChannel scatteringByteChannel, int n2) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.setBytes(n, scatteringByteChannel, n2);
    }

    public ByteBuf setZero(int n, int n2) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.setZero(n, n2);
    }

    public boolean readBoolean() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.readBoolean();
    }

    public byte readByte() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.readByte();
    }

    public short readUnsignedByte() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.readUnsignedByte();
    }

    public short readShort() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.readShort();
    }

    public int readUnsignedShort() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.readUnsignedShort();
    }

    public int readMedium() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.readMedium();
    }

    public int readUnsignedMedium() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.readUnsignedMedium();
    }

    public int readInt() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.readInt();
    }

    public long readUnsignedInt() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.readUnsignedInt();
    }

    public long readLong() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.readLong();
    }

    public char readChar() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.readChar();
    }

    public float readFloat() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.readFloat();
    }

    public double readDouble() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.readDouble();
    }

    public ByteBuf readBytes(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.readBytes(n);
    }

    public ByteBuf readSlice(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.readSlice(n);
    }

    public ByteBuf readBytes(ByteBuf byteBuf) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.readBytes(byteBuf);
    }

    public ByteBuf readBytes(ByteBuf byteBuf, int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.readBytes(byteBuf, n);
    }

    public ByteBuf readBytes(ByteBuf byteBuf, int n, int n2) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.readBytes(byteBuf, n, n2);
    }

    public ByteBuf readBytes(byte[] byArray) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.readBytes(byArray);
    }

    public ByteBuf readBytes(byte[] byArray, int n, int n2) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.readBytes(byArray, n, n2);
    }

    public ByteBuf readBytes(ByteBuffer byteBuffer) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.readBytes(byteBuffer);
    }

    public ByteBuf readBytes(OutputStream outputStream, int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.readBytes(outputStream, n);
    }

    public int readBytes(GatheringByteChannel gatheringByteChannel, int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.readBytes(gatheringByteChannel, n);
    }

    public ByteBuf skipBytes(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.skipBytes(n);
    }

    public ByteBuf writeBoolean(boolean bl) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.writeBoolean(bl);
    }

    public ByteBuf writeByte(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.writeByte(n);
    }

    public ByteBuf writeShort(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.writeShort(n);
    }

    public ByteBuf writeMedium(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.writeMedium(n);
    }

    public ByteBuf writeInt(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.writeInt(n);
    }

    public ByteBuf writeLong(long l) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.writeLong(l);
    }

    public ByteBuf writeChar(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.writeChar(n);
    }

    public ByteBuf writeFloat(float f) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.writeFloat(f);
    }

    public ByteBuf writeDouble(double d) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.writeDouble(d);
    }

    public ByteBuf writeBytes(ByteBuf byteBuf) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.writeBytes(byteBuf);
    }

    public ByteBuf writeBytes(ByteBuf byteBuf, int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.writeBytes(byteBuf, n);
    }

    public ByteBuf writeBytes(ByteBuf byteBuf, int n, int n2) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.writeBytes(byteBuf, n, n2);
    }

    public ByteBuf writeBytes(byte[] byArray) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.writeBytes(byArray);
    }

    public ByteBuf writeBytes(byte[] byArray, int n, int n2) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.writeBytes(byArray, n, n2);
    }

    public ByteBuf writeBytes(ByteBuffer byteBuffer) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.writeBytes(byteBuffer);
    }

    public int writeBytes(InputStream inputStream, int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.writeBytes(inputStream, n);
    }

    public int writeBytes(ScatteringByteChannel scatteringByteChannel, int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.writeBytes(scatteringByteChannel, n);
    }

    public ByteBuf writeZero(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.writeZero(n);
    }

    public int indexOf(int n, int n2, byte by) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.indexOf(n, n2, by);
    }

    public int bytesBefore(byte by) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.bytesBefore(by);
    }

    public int bytesBefore(int n, byte by) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.bytesBefore(n, by);
    }

    public int bytesBefore(int n, int n2, byte by) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.bytesBefore(n, n2, by);
    }

    public int forEachByte(ByteBufProcessor byteBufProcessor) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.forEachByte(byteBufProcessor);
    }

    public int forEachByte(int n, int n2, ByteBufProcessor byteBufProcessor) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.forEachByte(n, n2, byteBufProcessor);
    }

    public int forEachByteDesc(ByteBufProcessor byteBufProcessor) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.forEachByteDesc(byteBufProcessor);
    }

    public int forEachByteDesc(int n, int n2, ByteBufProcessor byteBufProcessor) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.forEachByteDesc(n, n2, byteBufProcessor);
    }

    public ByteBuf copy() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.copy();
    }

    public ByteBuf copy(int n, int n2) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.copy(n, n2);
    }

    public ByteBuf slice() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.slice();
    }

    public ByteBuf slice(int n, int n2) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.slice(n, n2);
    }

    public ByteBuf duplicate() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.duplicate();
    }

    public int nioBufferCount() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.nioBufferCount();
    }

    public ByteBuffer nioBuffer() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.nioBuffer();
    }

    public ByteBuffer nioBuffer(int n, int n2) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.nioBuffer(n, n2);
    }

    public ByteBuffer internalNioBuffer(int n, int n2) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.internalNioBuffer(n, n2);
    }

    public ByteBuffer[] nioBuffers() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.nioBuffers();
    }

    public ByteBuffer[] nioBuffers(int n, int n2) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.nioBuffers(n, n2);
    }

    public boolean hasArray() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.hasArray();
    }

    public byte[] array() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.array();
    }

    public int arrayOffset() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.arrayOffset();
    }

    public boolean hasMemoryAddress() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.hasMemoryAddress();
    }

    public long memoryAddress() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.memoryAddress();
    }

    public String toString(Charset charset) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.toString(charset);
    }

    public String toString(int n, int n2, Charset charset) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.toString(n, n2, charset);
    }

    public int hashCode() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.hashCode();
    }

    public boolean equals(Object object) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.equals(object);
    }

    public int compareTo(ByteBuf byteBuf) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.compareTo(byteBuf);
    }

    public String toString() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.toString();
    }

    public ByteBuf io_netty_buffer_ByteBuf_retain(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.retain(n);
    }

    public boolean release() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.release();
    }

    public boolean release(int n) {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.release(n);
    }

    public int refCnt() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.refCnt();
    }

    public ByteBuf io_netty_buffer_ByteBuf_retain() {
        return this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC.retain();
    }

    public ReferenceCounted io_netty_util_ReferenceCounted_retain(int n) {
        return this.io_netty_buffer_ByteBuf_retain(n);
    }

    public ReferenceCounted io_netty_util_ReferenceCounted_retain() {
        return this.io_netty_buffer_ByteBuf_retain();
    }

    public int compareTo(Object object) {
        return this.compareTo((ByteBuf)object);
    }
}

