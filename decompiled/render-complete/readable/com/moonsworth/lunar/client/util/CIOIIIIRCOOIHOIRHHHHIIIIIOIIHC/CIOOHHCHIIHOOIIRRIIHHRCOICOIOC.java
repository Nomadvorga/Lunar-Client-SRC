/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableMap$Builder
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 *  com.google.common.primitives.UnsignedBytes
 *  com.mojang.authlib.GameProfile
 *  it.unimi.dsi.fastutil.floats.FloatArrayList
 *  it.unimi.dsi.fastutil.ints.Int2IntArrayMap
 *  it.unimi.dsi.fastutil.ints.Int2IntMap
 *  it.unimi.dsi.fastutil.ints.IntArraySet
 *  it.unimi.dsi.fastutil.ints.IntOpenHashSet
 *  it.unimi.dsi.fastutil.ints.IntSet
 *  it.unimi.dsi.fastutil.longs.LongArraySet
 *  it.unimi.dsi.fastutil.longs.LongOpenHashSet
 *  it.unimi.dsi.fastutil.longs.LongSet
 *  it.unimi.dsi.fastutil.objects.Object2BooleanMap
 *  it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap
 *  it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap
 *  org.apache.commons.lang3.StringEscapeUtils
 *  org.apache.commons.lang3.mutable.MutableObject
 *  org.joml.AxisAngle4f
 *  org.joml.Matrix4f
 *  org.joml.Quaternionf
 *  org.joml.Vector3f
 *  org.joml.Vector4f
 */
package com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.google.common.primitives.UnsignedBytes;
import com.google.gson.JsonElement;
import com.lunarclient.dfu.datafixers.kinds.Applicative;
import com.lunarclient.dfu.datafixers.util.Pair;
import com.lunarclient.dfu.serialization.Codec;
import com.lunarclient.dfu.serialization.DataResult;
import com.lunarclient.dfu.serialization.Decoder;
import com.lunarclient.dfu.serialization.Dynamic;
import com.lunarclient.dfu.serialization.DynamicOps;
import com.lunarclient.dfu.serialization.JavaOps;
import com.lunarclient.dfu.serialization.JsonOps;
import com.lunarclient.dfu.serialization.Lifecycle;
import com.lunarclient.dfu.serialization.MapCodec;
import com.lunarclient.dfu.serialization.MapLike;
import com.lunarclient.dfu.serialization.RecordBuilder;
import com.lunarclient.dfu.serialization.codecs.BaseMapCodec;
import com.lunarclient.dfu.serialization.codecs.RecordCodecBuilder;
import com.mojang.authlib.GameProfile;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.util.HOCOROROOHOOCRHOROHHCIOOHIIIRO;
import com.moonsworth.lunar.client.util.HRRHHHIIHHOCIRCHHIHIOIRIIRCRCO;
import com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR;
import com.moonsworth.lunar.client.util.RORRORIHIIOIOOIRHIHIIIHROCOHHR;
import it.unimi.dsi.fastutil.floats.FloatArrayList;
import it.unimi.dsi.fastutil.ints.Int2IntArrayMap;
import it.unimi.dsi.fastutil.ints.Int2IntMap;
import it.unimi.dsi.fastutil.ints.IntArraySet;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import it.unimi.dsi.fastutil.longs.LongArraySet;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.objects.Object2BooleanMap;
import it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.util.Arrays;
import java.util.Base64;
import java.util.BitSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalLong;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import java.util.stream.Stream;
import org.apache.commons.lang3.StringEscapeUtils;
import org.apache.commons.lang3.mutable.MutableObject;
import org.joml.AxisAngle4f;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    final static public Codec<JsonElement> IIOHROORRCIICRCCCIOHOHHCORCOHC = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonOps.INSTANCE);
    final static public Codec<Object> CRHHOCICIOICHRIRIIIHHCOHRHOHHH = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JavaOps.INSTANCE);
    final static public Codec<Vector3f> IOHROHCRIIRIRROCRORHCRRCRCOHIC = Codec.FLOAT.listOf().comapFlatMap(list2 -> HRRHHHIIHHOCIRCHHIHIOIRIIRCRCO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(list2, 3).map(list -> new Vector3f(((Float)list.get(0)).floatValue(), ((Float)list.get(1)).floatValue(), ((Float)list.get(2)).floatValue())), vector3f -> List.of(Float.valueOf(vector3f.x()), Float.valueOf(vector3f.y()), Float.valueOf(vector3f.z())));
    final static public Codec<Vector4f> CIOOCOCICRIROCRRHIRHOCIROICHCI = Codec.FLOAT.listOf().comapFlatMap(list2 -> HRRHHHIIHHOCIRCHHIHIOIRIIRCRCO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(list2, 4).map(list -> new Vector4f(((Float)list.get(0)).floatValue(), ((Float)list.get(1)).floatValue(), ((Float)list.get(2)).floatValue(), ((Float)list.get(3)).floatValue())), vector4f -> List.of(Float.valueOf(vector4f.x()), Float.valueOf(vector4f.y()), Float.valueOf(vector4f.z()), Float.valueOf(vector4f.w())));
    final static public Codec<Quaternionf> CRRRRRORHCIORCCROCHHHCCRHHOHIC = Codec.FLOAT.listOf().comapFlatMap(list2 -> HRRHHHIIHHOCIRCHHIHIOIRIIRCRCO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(list2, 4).map(list -> new Quaternionf(((Float)list.get(0)).floatValue(), ((Float)list.get(1)).floatValue(), ((Float)list.get(2)).floatValue(), ((Float)list.get(3)).floatValue()).normalize()), quaternionf -> List.of(Float.valueOf(quaternionf.x), Float.valueOf(quaternionf.y), Float.valueOf(quaternionf.z), Float.valueOf(quaternionf.w)));
    final static public Codec<AxisAngle4f> ICCIRIIHOIIOIIOHOCRIIROOOOCIRI = RecordCodecBuilder.create(instance -> instance.group(((MapCodec)Codec.FLOAT.fieldOf("angle")).forGetter(axisAngle4f -> Float.valueOf(axisAngle4f.angle)), ((MapCodec)IOHROHCRIIRIRROCRORHCRRCRCOHIC.fieldOf("axis")).forGetter(axisAngle4f -> new Vector3f(axisAngle4f.x, axisAngle4f.y, axisAngle4f.z))).apply((Applicative<AxisAngle4f, ?>)instance, AxisAngle4f::new));
    final static public Codec<Quaternionf> CORHCCROIHOHCICHHRIHCOHOOOCOOH = Codec.withAlternative(CRRRRRORHCIORCCROCHHHCCRHHOHIC, ICCIRIIHOIIOIIOHOCRIIROOOOCIRI.xmap(Quaternionf::new, AxisAngle4f::new));
    final static public Codec<Matrix4f> IRHHIROOCHOIHRRRCICHIRIOROCCCH = Codec.FLOAT.listOf().comapFlatMap(list2 -> HRRHHHIIHHOCIRCHHIHIOIRIIRCRCO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(list2, 16).map(list -> {
        Matrix4f matrix4f = new Matrix4f();
        for (int i = 0; i < list.size(); ++i) {
            matrix4f.setRowColumn(i >> 2, i & 3, ((Float)list.get(i)).floatValue());
        }
        return matrix4f.determineProperties();
    }), matrix4f -> {
        FloatArrayList floatArrayList = new FloatArrayList(16);
        for (int i = 0; i < 16; ++i) {
            floatArrayList.add(matrix4f.getRowColumn(i >> 2, i & 3));
        }
        return floatArrayList;
    });
    final static public Codec<Integer> OCHCRIICCCHHRHRCIRIHHIOIIOIOHO = Codec.withAlternative(Codec.INT, CIOOCOCICRIROCRRHIRHOCIROICHCI, vector4f -> ROHRORIOICHORHHHCRCIIRRHCCCOIR.CCIHRCIHIIRIRCCRORROORHRRRICCC(vector4f.w(), vector4f.x(), vector4f.y(), vector4f.z()));
    final static public Codec<Integer> IRROCHCIHHRRHRRIHRRIRIRHRHOIHI = Codec.BYTE.flatComapMap(UnsignedBytes::toInt, n -> n > 255 ? DataResult.error(() -> "Unsigned byte was too large: " + n + " > 255") : DataResult.success(n.byteValue()));
    final static public Codec<Integer> OHHRIOICRCCOIOHHIOHHHICOCHCRRC = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(0, Integer.MAX_VALUE, (Integer n) -> "Value must be non-negative: " + n);
    final static public Codec<Integer> OORCCCCOORHHIRHROOHHIRRORHOIHC = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(1, Integer.MAX_VALUE, (Integer n) -> "Value must be positive: " + n);
    final static public Codec<Float> IORHCCCOOOORHIRRIIIOCCCIHCCCHR = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(0.0f, Float.MAX_VALUE, (Float f) -> "Value must be positive: " + f);
    final static public Codec<Pattern> HHCIRCOCHROICHRHHRCCIIRCROOORH = Codec.STRING.comapFlatMap(string -> {
        try {
            return DataResult.success(Pattern.compile(string));
        }
        catch (PatternSyntaxException patternSyntaxException) {
            return DataResult.error(() -> "Invalid regex pattern '" + string + "': " + patternSyntaxException.getMessage());
        }
    }, Pattern::pattern);
    final static public Codec<Instant> RHIHOCRCRCRHHHRHCCROOCHRHRCCOH = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(DateTimeFormatter.ISO_INSTANT).xmap(Instant::from, Function.identity());
    final static public Codec<byte[]> OOOIOIOCOICCHIIRCOIORCOHCIHHRI = Codec.STRING.comapFlatMap(string -> {
        try {
            return DataResult.success(Base64.getDecoder().decode((String)string));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return DataResult.error(() -> "Malformed base64 string");
        }
    }, byArray -> Base64.getEncoder().encodeToString((byte[])byArray));
    final static public Codec<String> CHOOORCRIHHOHHHIIOHHICRCCHIHII = Codec.STRING.comapFlatMap(string -> DataResult.success(StringEscapeUtils.unescapeJava((String)string)), StringEscapeUtils::escapeJava);
    final static public Codec<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> OCHCIRCICIICIOOHCHHOOHRIOCICHR = Codec.STRING.comapFlatMap(string -> string.startsWith("#") ? CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ORIIHCHCIOIIRICRRRCCHRHHRIHOIO(string.substring(1)).map(hHHIHHHCCHIORIOORIHOICHOORCOOR -> new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((HHHIHHHCCHIORIOORIHOICHOORCOOR)hHHIHHHCCHIORIOORIHOICHOORCOOR, true)) : CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ORIIHCHCIOIIRICRRRCCHRHHRIHOIO(string).map(hHHIHHHCCHIORIOORIHOICHOORCOOR -> new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((HHHIHHHCCHIORIOORIHOICHOORCOOR)hHHIHHHCCHIORIOORIHOICHOORCOOR, false)), OOCOIOIHCHOOHHROIHHRIRHIOCCOHO::IHHRICRHCCRIHCROOROIIHCOHHORCR);
    final static public Codec<BitSet> HRCCOHCCOCHOHIRRRRRRRRORRHHRHH;
    final static public Codec<IntSet> CCOOCOORRICCHCCHHHRIHIOCRIOHII;
    final static public Codec<LongSet> HORRIIIHRROCRIOOOHRIROIOOHRIHH;
    final static public Codec<Integer> HCCOROHCOIRIOIHHHRHRHORCHOHIHR;
    final static public Codec<Int2IntMap> RIORCCRIIOORIRHIOCORHRHICROHRR;
    final static public Codec<String> CRIHRIOCHRCOCHIRCOIRORCHHOHICR;
    final static public Codec<UUID> HOOHOHCOHCRIORIIHOCHRHIIOCIIIC;
    final static public Codec<Set<UUID>> IOICHCHCRRIOROIRCHCCRCIHORHIHC;
    final static public Codec<Set<UUID>> HCIOIOROHICICIRHOIRRCIHRCIOORH;
    final static public Codec<UUID> HOHOICICROROOIRICRCRHHOHHOIOCO;
    final static public Codec<UUID> RORICCIHHHOHHRCHIIIIIRORIHHHCC;
    final static public Codec<UUID> IHCOIHCIOORCOHCCICOCHHCCCHRRHR;
    final static public Codec<String> ORHHCOCOCOOOCHOHCIIRRIROROORRR;
    final static public Codec<Integer> HIROIOIRHHHOOIRHCCOCHOHRCICCHR;
    final static public Codec<String> HRRIIOOCORHCRHROORIORHHRHCRICI;
    final static public MapCodec<GameProfile> CICRORRHICOOIOHCCIHCOHROCCOHCR;
    final static public Function<Optional<Long>, OptionalLong> OIOOCOCHOORIIHCROIHIHIOHRORCHO;
    final static public Function<OptionalLong, Optional<Long>> ORIIROORCOHOOHCCHRCOCRROROHHRC;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public static Codec<Byte> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(byte by, byte by2) {
        Function<Byte, DataResult<Byte>> function = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.checkRange(by, by2);
        return Codec.BYTE.flatXmap(function, function);
    }

    public static Codec<Long> CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(long l, long l2) {
        Function<Long, DataResult<Long>> function = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.checkRange(l, l2);
        return Codec.LONG.flatXmap(function, function);
    }

    public static Codec<Short> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(short s2, short s3) {
        Function<Short, DataResult<Short>> function = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.checkRange(s2, s3);
        return Codec.SHORT.flatXmap(function, function);
    }

    public static <T> Codec<T> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(DynamicOps<T> dynamicOps) {
        return Codec.PASSTHROUGH.xmap(dynamic -> dynamic.convert(dynamicOps).getValue(), object -> new Dynamic<Object>(dynamicOps, object));
    }

    public static <A> Codec.ResultFunction<A> OCCCRIOCCCOCOHHROCOICRIIHCICIC(final A a) {
        return new Codec.ResultFunction<A>(){

            @Override
            public <T> DataResult<Pair<A, T>> apply(DynamicOps<T> dynamicOps, T t2, DataResult<Pair<A, T>> dataResult) {
                MutableObject mutableObject = new MutableObject();
                Objects.requireNonNull(mutableObject);
                Optional optional = dataResult.resultOrPartial(arg_0 -> ((MutableObject)mutableObject).setValue(arg_0));
                return optional.isPresent() ? dataResult : DataResult.error(() -> "(" + (String)mutableObject.getValue() + " -> using default)", Pair.of(a, t2));
            }

            @Override
            public <T> DataResult<T> coApply(DynamicOps<T> dynamicOps, A a2, DataResult<T> dataResult) {
                return dataResult;
            }

            public String toString() {
                return "OrElsePartial[" + String.valueOf(a) + "]";
            }
        };
    }

    public static <E> Codec<E> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ToIntFunction<E> toIntFunction, IntFunction<E> intFunction, int n2) {
        return Codec.INT.flatXmap(n -> Optional.ofNullable(intFunction.apply((int)n)).map(DataResult::success).orElseGet(() -> DataResult.error(() -> "Unknown element id: " + n)), object -> {
            int n2 = toIntFunction.applyAsInt(object);
            return n2 == n2 ? DataResult.error(() -> "Element with unknown id: " + String.valueOf(object)) : DataResult.success(n2);
        });
    }

    public static <E> Codec<E> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(final Codec<E> codec, final Codec<E> codec2) {
        return new Codec<E>(){

            @Override
            public <T> DataResult<T> encode(E e, DynamicOps<T> dynamicOps, T t2) {
                return dynamicOps.compressMaps() ? codec2.encode(e, dynamicOps, t2) : codec.encode(e, dynamicOps, t2);
            }

            @Override
            public <T> DataResult<Pair<E, T>> decode(DynamicOps<T> dynamicOps, T t2) {
                return dynamicOps.compressMaps() ? codec2.decode(dynamicOps, t2) : codec.decode(dynamicOps, t2);
            }

            public String toString() {
                return String.valueOf(codec) + " orCompressed " + String.valueOf(codec2);
            }
        };
    }

    public static <E> MapCodec<E> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(final MapCodec<E> mapCodec, final MapCodec<E> mapCodec2) {
        return new MapCodec<E>(){

            @Override
            public <T> RecordBuilder<T> encode(E e, DynamicOps<T> dynamicOps, RecordBuilder<T> recordBuilder) {
                return dynamicOps.compressMaps() ? mapCodec2.encode(e, dynamicOps, recordBuilder) : mapCodec.encode(e, dynamicOps, recordBuilder);
            }

            @Override
            public <T> DataResult<E> decode(DynamicOps<T> dynamicOps, MapLike<T> mapLike) {
                return dynamicOps.compressMaps() ? mapCodec2.decode(dynamicOps, mapLike) : mapCodec.decode(dynamicOps, mapLike);
            }

            @Override
            public <T> Stream<T> keys(DynamicOps<T> dynamicOps) {
                return mapCodec2.keys(dynamicOps);
            }

            public String toString() {
                return String.valueOf(mapCodec) + " orCompressed " + String.valueOf(mapCodec2);
            }
        };
    }

    public static <E> Codec<E> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Codec<E> codec, final Function<E, Lifecycle> function, final Function<E, Lifecycle> function2) {
        return codec.mapResult(new Codec.ResultFunction<E>(){

            @Override
            public <T> DataResult<Pair<E, T>> apply(DynamicOps<T> dynamicOps, T t2, DataResult<Pair<E, T>> dataResult) {
                return dataResult.result().map(pair -> dataResult.setLifecycle((Lifecycle)function.apply(pair.getFirst()))).orElse(dataResult);
            }

            @Override
            public <T> DataResult<T> coApply(DynamicOps<T> dynamicOps, E e, DataResult<T> dataResult) {
                return dataResult.setLifecycle((Lifecycle)function2.apply(e));
            }

            public String toString() {
                return "WithLifecycle[" + String.valueOf(function) + " " + String.valueOf(function2) + "]";
            }
        });
    }

    public static <E> Codec<E> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Codec<E> codec, Function<E, Lifecycle> function) {
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(codec, function, function);
    }

    public static <K, V> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<K, V> OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Codec<K> codec, Codec<V> codec2) {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<K, V>(codec, codec2);
    }

    public static Codec<Integer> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, int n2, Function<Integer, String> function) {
        return Codec.INT.validate(n3 -> n3.compareTo(n) >= 0 && n3.compareTo(n2) <= 0 ? DataResult.success(n3) : DataResult.error(() -> (String)function.apply((Integer)n3)));
    }

    public static Codec<Float> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(float f, float f2, Function<Float, String> function) {
        return Codec.FLOAT.validate(f3 -> f3.compareTo(Float.valueOf(f)) > 0 && f3.compareTo(Float.valueOf(f2)) <= 0 ? DataResult.success(f3) : DataResult.error(() -> (String)function.apply((Float)f3)));
    }

    public static <T> Codec<List<T>> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Codec<List<T>> codec) {
        return codec.validate(list -> list.isEmpty() ? DataResult.error(() -> "List must have contents") : DataResult.success(list));
    }

    public static <E, L extends Collection<E>, T> Function<L, DataResult<L>> ROHRORIOICHORHHHCRCIIRRHCCCOIR(Function<E, T> function) {
        return collection -> {
            Iterator iterator = collection.iterator();
            if (iterator.hasNext()) {
                Object r = function.apply(iterator.next());
                while (iterator.hasNext()) {
                    Object e = iterator.next();
                    Object r2 = function.apply(e);
                    if (r2 == r) continue;
                    return DataResult.error(() -> "Mixed type list: element " + String.valueOf(e) + " had type " + String.valueOf(r2) + ", but list is of type " + String.valueOf(r));
                }
            }
            return DataResult.success(collection, Lifecycle.stable());
        };
    }

    public static <A> Codec<A> OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(final Codec<A> codec) {
        return Codec.of(codec, new Decoder<A>(){

            @Override
            public <T> DataResult<Pair<A, T>> decode(DynamicOps<T> dynamicOps, T t2) {
                try {
                    return codec.decode(dynamicOps, t2);
                }
                catch (Exception exception) {
                    return DataResult.error(() -> "Caught exception decoding " + String.valueOf(t2) + ": " + exception.getMessage());
                }
            }
        });
    }

    public static Codec<TemporalAccessor> HRIIORRRCCIIHRRIOHOHHIHROCIOHI(DateTimeFormatter dateTimeFormatter) {
        Function<String, DataResult> function = string -> {
            try {
                return DataResult.success(dateTimeFormatter.parse((CharSequence)string));
            }
            catch (Exception exception) {
                Objects.requireNonNull(exception);
                return DataResult.error(exception::getMessage);
            }
        };
        Objects.requireNonNull(dateTimeFormatter);
        return Codec.STRING.comapFlatMap(function, dateTimeFormatter::format);
    }

    public static MapCodec<OptionalLong> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(MapCodec<Optional<Long>> mapCodec) {
        return mapCodec.xmap(OIOOCOCHOORIIHCROIHIHIOHRORCHO, ORIIROORCOHOOHCCHRCOCRROROHHRC);
    }

    public static <K, V> Codec<Map<K, V>> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Codec<Map<K, V>> codec, int n) {
        return codec.validate(map -> map.size() > n ? DataResult.error(() -> "Map is too long: " + map.size() + ", expected range [0-" + n + "]") : DataResult.success(map));
    }

    public static <T> Codec<Object2BooleanMap<T>> CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Codec<T> codec) {
        return Codec.unboundedMap(codec, Codec.BOOL).xmap(Object2BooleanOpenHashMap::new, Object2ObjectOpenHashMap::new);
    }

    public static <A> Codec<Optional<A>> CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(final Codec<A> codec) {
        return new Codec<Optional<A>>(){

            @Override
            public <T> DataResult<Pair<Optional<A>, T>> decode(DynamicOps<T> dynamicOps, T t2) {
                return _6.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(dynamicOps, t2) ? DataResult.success(Pair.of(Optional.empty(), t2)) : codec.decode(dynamicOps, t2).map((? super R pair) -> pair.mapFirst(Optional::of));
            }

            public <T> DataResult<T> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Optional<A> optional, DynamicOps<T> dynamicOps, T t2) {
                return optional.isEmpty() ? DataResult.success(dynamicOps.emptyMap()) : codec.encode(optional.get(), dynamicOps, t2);
            }

            private static <T> boolean OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(DynamicOps<T> dynamicOps, T t2) {
                Optional<MapLike<T>> optional = dynamicOps.getMap(t2).result();
                return optional.isPresent() && optional.get().entries().findAny().isEmpty();
            }

            @Override
            public DataResult encode(Object object, DynamicOps dynamicOps, Object object2) {
                return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Optional)object, dynamicOps, object2);
            }
        };
    }

    public static DataResult<HHHIHHHCCHIORIOORIHOICHOORCOOR> ORIIHCHCIOIIRICRRRCCHRHHRIHOIO(String string) {
        try {
            return DataResult.success(HHHIHHHCCHIORIOORIHOICHOORCOOR.create(string));
        }
        catch (Exception exception) {
            return DataResult.error(() -> "Not a valid resource location: " + string + " " + exception.getMessage());
        }
    }

    public static <T> Codec<Set<T>> ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Codec<T> codec) {
        return Codec.list(codec).xmap(Sets::newHashSet, Lists::newArrayList);
    }

    public static <T> Codec<Set<T>> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Codec<T> codec, int n, int n2) {
        return Codec.list(codec, n, n2).xmap(Sets::newHashSet, Lists::newArrayList);
    }

    public static <E extends Enum<E>> Codec<E> ROOHICICCOOOCHOHCCRCCIRHCHOHCI(Supplier<E[]> supplier) {
        Enum[] enumArray = (Enum[])supplier.get();
        if (enumArray.length == 0) {
            throw new IllegalArgumentException("Empty enum");
        }
        Class<?> clazz = enumArray[0].getClass();
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Enum[])enumArray, Enum::name, (T string) -> Enum.valueOf(clazz, string), Enum::ordinal);
    }

    public static <E extends Enum<E>> Codec<E> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(E[] EArray, Function<E, String> function, Function<String, E> function2, ToIntFunction<E> toIntFunction) {
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Codec.stringResolver(function, function2), CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(toIntFunction, (int n) -> n >= 0 && n < EArray.length ? EArray[n] : null, -1));
    }

    public static <N extends Number> Function<N, DataResult<N>> checkRange(N n, N n2) {
        return number3 -> {
            if (((Comparable)((Object)number3)).compareTo(n) >= 0 && ((Comparable)((Object)number3)).compareTo(n2) <= 0) {
                return DataResult.success(number3);
            }
            return DataResult.error(() -> "Value " + String.valueOf(number3) + " outside of range [" + String.valueOf(n) + ":" + String.valueOf(n2) + "]");
        };
    }

    private static IntSet HRHHIHCRCCIORIOOIIHROOIIRHIOHH(int ... nArray) {
        IntArraySet intArraySet = nArray.length <= 4 ? new IntArraySet(nArray.length) : new IntOpenHashSet(nArray.length);
        for (int n : nArray) {
            if (intArraySet.add(n)) continue;
            throw new IllegalArgumentException("Duplicate element: " + n);
        }
        return intArraySet;
    }

    private static LongSet OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(long ... lArray) {
        LongArraySet longArraySet = lArray.length <= 4 ? new LongArraySet(lArray.length) : new LongOpenHashSet(lArray.length);
        for (long l : lArray) {
            if (longArraySet.add(l)) continue;
            throw new IllegalArgumentException("Duplicate element: " + l);
        }
        return longArraySet;
    }

    static {
        OIOOCOCHOORIIHCROIHIHIOHRORCHO = optional -> optional.map(OptionalLong::of).orElseGet(OptionalLong::empty);
        ORIIROORCOHOOHCCHRCOCRROROHHRC = optionalLong -> optionalLong.isPresent() ? Optional.of(optionalLong.getAsLong()) : Optional.empty();
        HRCCOHCCOCHOHIRRRRRRRRORRHHRHH = Codec.LONG_STREAM.xmap(longStream -> BitSet.valueOf(longStream.toArray()), bitSet -> Arrays.stream(bitSet.toLongArray()));
        CCOOCOORRICCHCCHHHRIHIOCRIOHII = Codec.INT_STREAM.xmap(intStream -> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(intStream.toArray()), intSet -> Arrays.stream(intSet.toIntArray()));
        HORRIIIHRROCRIOOOHRIROIOOHRIHH = Codec.LONG_STREAM.xmap(longStream -> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(longStream.toArray()), longSet -> Arrays.stream(longSet.toLongArray()));
        HCCOROHCOIRIOIHHHRHRHORCHOHIHR = Codec.STRING.comapFlatMap(string -> {
            try {
                return DataResult.success(Integer.decode(string), Lifecycle.stable());
            }
            catch (IllegalArgumentException illegalArgumentException) {
                return DataResult.error(() -> "Invalid Integer " + string + ": " + illegalArgumentException.getMessage());
            }
        }, n -> "" + n);
        RIORCCRIIOORIRHIOCORHRHICROHRR = Codec.unboundedMap(HCCOROHCOIRIOIHHHRHRHORCHOHIHR, Codec.INT).xmap(Int2IntArrayMap::new, Int2IntArrayMap::new);
        CRIHRIOCHRCOCHIRCOIRORCHHOHICR = Codec.string(0, 16).validate(string -> HOCOROROOHOOCRHOROHHCIOOHIIIRO.OCCIOIROROCRRHIOHHCCOHHOICOORR(string) ? DataResult.success(string) : DataResult.error(() -> "Player name contained disallowed characters: '" + string + "'"));
        HOOHOHCOHCRIORIIHOCHRHIIOCIIIC = Codec.INT_STREAM.comapFlatMap(intStream -> HRRHHHIIHHOCIRCHHIHIOIRIIRCRCO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(intStream, 4).map(RORRORIHIIOIOOIRHIHIIIHROCOHHR::RCORHCHCCORHIOICHIHCOOHHHOOHHH), uUID -> Arrays.stream(RORRORIHIIOIOOIRHIHIIIHROCOHHR.IICRIIOHRCCIRHCCRCOCHCOIRORROO(uUID)));
        IOICHCHCRRIOROIRCHCCRCIHORHIHC = Codec.list(HOOHOHCOHCRIORIIHOCHRHIIOCIIIC).xmap(Sets::newHashSet, Lists::newArrayList);
        HCIOIOROHICICIRHOIRRCIHRCIOORH = Codec.list(HOOHOHCOHCRIORIIHOCHRHIIOCIIIC).xmap(Sets::newLinkedHashSet, Lists::newArrayList);
        HOHOICICROROOIRICRCRHHOHHOIOCO = Codec.STRING.comapFlatMap(string -> {
            try {
                return DataResult.success(UUID.fromString(string), Lifecycle.stable());
            }
            catch (IllegalArgumentException illegalArgumentException) {
                return DataResult.error(() -> "Invalid UUID " + string + ": " + illegalArgumentException.getMessage());
            }
        }, UUID::toString);
        RORICCIHHHOHHRCHIIIIIRORIHHHCC = Codec.withAlternative(Codec.STRING.comapFlatMap(string -> {
            try {
                return DataResult.success(RORRORIHIIOIOOIRHIHIIIHROCOHHR.ROCROHHOIHHCCOHCOIIOCHHOOHRIHC(string), Lifecycle.stable());
            }
            catch (IllegalArgumentException illegalArgumentException) {
                return DataResult.error(() -> "Invalid UUID " + string + ": " + illegalArgumentException.getMessage());
            }
        }, RORRORIHIIOIOOIRHIHIIIHROCOHHR::RHOCOOHORRIHICOCICCCCIROOOOCOR), HOOHOHCOHCRIORIIHOCHRHIIOCIIIC);
        IHCOIHCIOORCOHCCICOCHHCCCHRRHR = Codec.withAlternative(HOOHOHCOHCRIORIIHOCHRHIIOCIIIC, HOHOICICROROOIRICRCRHHOHHOIOCO);
        CICRORRHICOOIOHCCIHCOHROCCOHCR = RecordCodecBuilder.mapCodec(instance -> instance.group(((MapCodec)RORICCIHHHOHHRCHIIIIIRORIHHHCC.fieldOf("id")).forGetter(GameProfile::getId), ((MapCodec)CRIHRIOCHRCOCHIRCOIRORCHHOHICR.fieldOf("name")).forGetter(GameProfile::getName)).apply((Applicative<GameProfile, ?>)instance, GameProfile::new));
        ORHHCOCOCOOOCHOHCIIRRIROROORRR = Codec.STRING.validate(string -> string.isEmpty() ? DataResult.error(() -> "Expected non-empty string") : DataResult.success(string));
        HIROIOIRHHHOOIRHCCOCHOHRCICCHR = Codec.STRING.comapFlatMap(string -> {
            int[] nArray = string.codePoints().toArray();
            return nArray.length != 1 ? DataResult.error(() -> "Expected one codepoint, got: " + string) : DataResult.success(nArray[0]);
        }, Character::toString);
        HRRIIOOCORHCRHROORIORHHRHCRICI = Codec.STRING.validate(string -> !HHHIHHHCCHIORIOORIHOICHOORCOOR.isValidPath(string) ? DataResult.error(() -> "Invalid string to use as a resource path element: " + string) : DataResult.success(string));
    }

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<K, V>
    extends Record
    implements Codec<Map<K, V>>,
    BaseMapCodec<K, V> {
        private final Codec<K> IOCRHRIRCRRIRIOOROOHHOHRIHORCC;
        private final Codec<V> ICORHRCCCIRCCHHHROIOCHHIOIHOII;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Codec<K> codec, Codec<V> codec2) {
            super();
            this.IOCRHRIRCRRIRIOOROOHHOHRIHORCC = codec;
            this.ICORHRCCCIRCCHHHROIOCHHIOIHOII = codec2;
        }

        @Override
        public <T> DataResult<Map<K, V>> decode(DynamicOps<T> dynamicOps, MapLike<T> mapLike) {
            ImmutableMap.Builder builder = ImmutableMap.builder();
            for (Pair<T, T> pair : mapLike.entries().toList()) {
                Object object;
                DataResult dataResult;
                DataResult dataResult2 = this.keyCodec().parse(dynamicOps, pair.getFirst());
                DataResult<Pair> dataResult3 = dataResult2.apply2stable(Pair::of, dataResult = this.elementCodec().parse(dynamicOps, pair.getSecond()));
                Optional<DataResult.Error<Pair>> optional = dataResult3.error();
                if (optional.isPresent()) {
                    object = optional.get().message();
                    return DataResult.error(() -> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(dataResult2, (String)object));
                }
                if (dataResult3.result().isEmpty()) {
                    return DataResult.error(() -> "Empty or invalid map contents are not allowed");
                }
                object = dataResult3.result().get();
                builder.put(((Pair)object).getFirst(), ((Pair)object).getSecond());
            }
            return DataResult.success(builder.build());
        }

        @Override
        public <T> DataResult<Pair<Map<K, V>, T>> decode(DynamicOps<T> dynamicOps, T t2) {
            return dynamicOps.getMap(t2).setLifecycle(Lifecycle.stable()).flatMap((? super R mapLike) -> this.decode(dynamicOps, (Object)mapLike)).map((? super R map) -> Pair.of(map, t2));
        }

        @Override
        public <T> DataResult<T> encode(Map<K, V> map, DynamicOps<T> dynamicOps, T t2) {
            return this.encode(map, dynamicOps, dynamicOps.mapBuilder()).build(t2);
        }

        @Override
        public String toString() {
            return "StrictUnboundedMapCodec[" + String.valueOf(this.IOCRHRIRCRRIRIOOROOHHOHRIHORCC) + " -> " + String.valueOf(this.ICORHRCCCIRCCHHHROIOCHHIOIHOII) + "]";
        }

        @Override
        public Codec<K> keyCodec() {
            return this.IOCRHRIRCRRIRIOOROOHHOHRIHORCC;
        }

        @Override
        public Codec<V> elementCodec() {
            return this.ICORHRCCCIRCCHHHROIOCHHIOIHOII;
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "keyCodec;elementCodec", "IOCRHRIRCRRIRIOOROOHHOHRIHORCC", "ICORHRCCCIRCCHHHROIOCHHIOIHOII"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "keyCodec;elementCodec", "IOCRHRIRCRRIRIOOROOHHOHRIHORCC", "ICORHRCCCIRCCHHHROIOCHHIOIHOII"}, this, object);
        }

        @Override
        public DataResult encode(Object object, DynamicOps dynamicOps, Object object2) {
            return this.encode((Map)object, dynamicOps, object2);
        }

        private static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(DataResult dataResult, String string) {
            if (dataResult.result().isPresent()) {
                return "Map entry '" + String.valueOf(dataResult.result().get()) + "' : " + string;
            }
            return string;
        }
    }

    public static final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends Record {
        private final HHHIHHHCCHIORIOORIHOICHOORCOOR HCHCRRHRIHRHCRICORRCOOICHIOHCO;
        private final boolean ORRCCCORHORRIRCOHOHIOHIRRHIRRC;

        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, boolean bl) {
            super();
            this.HCHCRRHRIHRHCRICORRCOOICHIOHCO = hHHIHHHCCHIORIOORIHOICHOORCOOR;
            this.ORRCCCORHORRIRCOHOHIOHIRRHIRRC = bl;
        }

        @Override
        public String toString() {
            return this.IHHRICRHCCRIHCROOROIIHCOHHORCR();
        }

        public String IHHRICRHCCRIHCROOROIIHCOHHORCR() {
            return this.ORRCCCORHORRIRCOHOHIOHIRRHIRRC ? "#" + String.valueOf(this.HCHCRRHRIHRHCRICORRCOOICHIOHCO) : this.HCHCRRHRIHRHCRICORRCOOICHIOHCO.toString();
        }

        public HHHIHHHCCHIORIOORIHOICHOORCOOR HRRIHHIHORHOHIHCIOHOCRHRCHRIOO() {
            return this.HCHCRRHRIHRHCRICORRCOOICHIOHCO;
        }

        public boolean ROIROORIHIRHIOHIOROOCCRHHCHOOO() {
            return this.ORRCCCORHORRIRCOHOHIOHIRRHIRRC;
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "id;tag", "HCHCRRHRIHRHCRICORRCOOICHIOHCO", "ORRCCCORHORRIRCOHOHIOHIRRHIRRC"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "id;tag", "HCHCRRHRIHRHCRICORRCOOICHIOHCO", "ORRCCCORHORRIRCOHOHIOHIRRHIRRC"}, this, object);
        }
    }
}

