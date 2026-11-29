/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 *  com.google.common.collect.Iterators
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 *  it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap
 *  it.unimi.dsi.fastutil.objects.ReferenceImmutableList
 *  it.unimi.dsi.fastutil.objects.ReferenceList
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import com.google.common.base.Preconditions;
import com.google.common.collect.Iterators;
import com.lunarclient.dfu.serialization.DataResult;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ReferenceImmutableList;
import it.unimi.dsi.fastutil.objects.ReferenceList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import javax.annotation.Nullable;
import lombok.Generated;

public final class HRRHHHIIHHOCIRCHHIHIOIRIIRCRCO {
    public static <T> T make(Supplier<T> supplier) {
        return supplier.get();
    }

    public static <T> T make(T t2, Consumer<? super T> consumer) {
        consumer.accept(t2);
        return t2;
    }

    public static <T> T OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Supplier<T> supplier, Consumer<? super T> consumer) {
        T t2 = supplier.get();
        consumer.accept(t2);
        return t2;
    }

    public static <T> T RHOCOOHORRIHICOCICCCCIROOOOCOR(List<T> list) {
        return list.get(list.size() - 1);
    }

    public static <T> T CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Iterable<T> iterable, @Nullable T t2) {
        Iterator<T> iterator = iterable.iterator();
        T t3 = iterator.next();
        if (t2 != null) {
            T t4 = t3;
            while (t4 != t2) {
                if (!iterator.hasNext()) continue;
                t4 = iterator.next();
            }
            if (iterator.hasNext()) {
                return iterator.next();
            }
        }
        return t3;
    }

    public static <T> T OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Iterable<T> iterable, @Nullable T t2) {
        Iterator<T> iterator = iterable.iterator();
        T t3 = null;
        while (iterator.hasNext()) {
            T t4 = iterator.next();
            if (t4 == t2) {
                if (t3 != null) break;
                t3 = (T)(iterator.hasNext() ? Iterators.getLast(iterator) : t2);
                break;
            }
            t3 = t4;
        }
        return t3;
    }

    public static boolean isNullOrEmpty(String string) {
        return string == null || string.isEmpty();
    }

    public static <T> Optional<T> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Optional<T> optional, Consumer<T> consumer, Runnable runnable) {
        if (optional.isPresent()) {
            consumer.accept(optional.get());
        } else {
            runnable.run();
        }
        return optional;
    }

    public static <T> T firstNonNull(@Nullable T t2, @Nullable T t3) {
        return (T)(t2 != null ? t2 : Preconditions.checkNotNull(t3));
    }

    public static DataResult<int[]> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(IntStream intStream, int n) {
        int[] nArray = intStream.limit(n + 1).toArray();
        if (nArray.length != n) {
            Supplier<String> supplier = () -> "Input is not a list of " + n + " ints";
            return nArray.length >= n ? DataResult.error(supplier, Arrays.copyOf(nArray, n)) : DataResult.error(supplier);
        }
        return DataResult.success(nArray);
    }

    public static DataResult<long[]> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LongStream longStream, int n) {
        long[] lArray = longStream.limit(n + 1).toArray();
        if (lArray.length != n) {
            Supplier<String> supplier = () -> "Input is not a list of " + n + " longs";
            return lArray.length >= n ? DataResult.error(supplier, Arrays.copyOf(lArray, n)) : DataResult.error(supplier);
        }
        return DataResult.success(lArray);
    }

    public static <T> DataResult<List<T>> ICOIIRIRRICCHHCCHRIHCHIROCOOHO(List<T> list, int n) {
        if (list.size() != n) {
            Supplier<String> supplier = () -> "Input is not a list of " + n + " elements";
            return list.size() >= n ? DataResult.error(supplier, list.subList(0, n)) : DataResult.error(supplier);
        }
        return DataResult.success(list);
    }

    public static <T> ToIntFunction<T> IICRIIOHRCCIRHCCRCOCHCOIRORROO(List<T> list) {
        int n = list.size();
        if (n < 8) {
            return list::indexOf;
        }
        Object2IntOpenHashMap object2IntOpenHashMap = new Object2IntOpenHashMap(n);
        object2IntOpenHashMap.defaultReturnValue(-1);
        for (int i = 0; i < n; ++i) {
            object2IntOpenHashMap.put(list.get(i), i);
        }
        return object2IntOpenHashMap;
    }

    public static <T> ToIntFunction<T> OOHIORROICIOOIIORRHRCHIHCRCIHR(List<T> list) {
        int n = list.size();
        if (n < 8) {
            ReferenceImmutableList referenceImmutableList = new ReferenceImmutableList(list);
            return arg_0 -> ((ReferenceList)referenceImmutableList).indexOf(arg_0);
        }
        Reference2IntOpenHashMap reference2IntOpenHashMap = new Reference2IntOpenHashMap(n);
        reference2IntOpenHashMap.defaultReturnValue(-1);
        for (int i = 0; i < n; ++i) {
            reference2IntOpenHashMap.put(list.get(i), i);
        }
        return reference2IntOpenHashMap;
    }

    public static <T> ToIntFunction<T> OOOIOHCCCRHHIIRHHIORRIOIRORICO(T[] TArray) {
        int n = TArray.length;
        if (n < 8) {
            return object -> {
                for (int i = 0; i < n; ++i) {
                    if (TArray[i] != object) continue;
                    return i;
                }
                return -1;
            };
        }
        Object2IntOpenHashMap object2IntOpenHashMap = new Object2IntOpenHashMap(n);
        object2IntOpenHashMap.defaultReturnValue(-1);
        for (int i = 0; i < n; ++i) {
            object2IntOpenHashMap.put(TArray[i], i);
        }
        return object2IntOpenHashMap;
    }

    public static <T> ToIntFunction<T> CRIHCRIRROOHHOHCCHOCIICHHIRRHR(T[] TArray) {
        int n = TArray.length;
        if (n < 8) {
            ReferenceImmutableList referenceImmutableList = new ReferenceImmutableList((Object[])TArray);
            return arg_0 -> ((ReferenceList)referenceImmutableList).indexOf(arg_0);
        }
        Reference2IntOpenHashMap reference2IntOpenHashMap = new Reference2IntOpenHashMap(n);
        reference2IntOpenHashMap.defaultReturnValue(-1);
        for (int i = 0; i < n; ++i) {
            reference2IntOpenHashMap.put(TArray[i], i);
        }
        return reference2IntOpenHashMap;
    }

    @Generated
    private HRRHHHIIHHOCIRCHHIHIOIRIIRCRCO() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

