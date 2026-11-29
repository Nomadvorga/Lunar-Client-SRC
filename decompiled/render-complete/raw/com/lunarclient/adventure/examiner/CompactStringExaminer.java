/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.adventure.examiner;

import com.lunarclient.adventure.utils.AdventureUtils;
import java.util.Collection;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;
import net.kyori.examination.string.StringExaminer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.TestOnly;

@TestOnly
public class CompactStringExaminer
extends StringExaminer {
    protected static final Collector<CharSequence, ?, String> COMMA_CURLY = Collectors.joining(", ", "{", "}");
    protected static final Collector<CharSequence, ?, String> COMMA_SQUARE = Collectors.joining(", ", "[", "]");
    private final boolean showEmptyCollections;

    public CompactStringExaminer() {
        this(AdventureUtils.DEFAULT_ESCAPER, true);
    }

    public CompactStringExaminer(@NotNull Function<String, String> function, boolean bl) {
        super(function);
        this.showEmptyCollections = bl;
    }

    protected Collector<CharSequence, ?, String> getCommaCurly() {
        return COMMA_CURLY;
    }

    protected Collector<CharSequence, ?, String> getCommaSquare() {
        return COMMA_SQUARE;
    }

    protected void increaseDepth() {
    }

    protected void decreaseDepth() {
    }

    protected int bracketSize() {
        return 2;
    }

    protected String modifyField(String string) {
        return string;
    }

    protected String modifyValue(String string) {
        return string;
    }

    @Override
    @NotNull
    protected String examinable(@NotNull String string, @NotNull Stream<Map.Entry<String, String>> stream) {
        this.increaseDepth();
        String string2 = stream.filter(entry -> this.shouldIncludeValue((String)entry.getValue())).map(entry -> this.modifyField((String)entry.getKey()) + "=" + this.modifyValue((String)entry.getValue())).collect(this.getCommaCurly());
        this.decreaseDepth();
        if (!this.showEmptyCollections && string2.length() <= this.bracketSize()) {
            return "";
        }
        return this.prettifyName(string) + string2;
    }

    @Override
    @NotNull
    protected <K, V> String map(@NotNull Map<K, V> map, @NotNull Stream<Map.Entry<String, String>> stream) {
        this.increaseDepth();
        String string = stream.filter(entry -> this.shouldIncludeValue((String)entry.getValue())).map(entry -> this.modifyField((String)entry.getKey()) + "=" + this.modifyValue((String)entry.getValue())).collect(this.getCommaCurly());
        this.decreaseDepth();
        if (!this.showEmptyCollections && string.length() <= this.bracketSize()) {
            return "";
        }
        return string;
    }

    @Override
    @NotNull
    protected <E> String array(E @NotNull [] EArray, @NotNull Stream<String> stream) {
        this.increaseDepth();
        String string = stream.filter(this::shouldIncludeValue).collect(this.getCommaSquare());
        this.decreaseDepth();
        if (!this.showEmptyCollections && string.length() <= this.bracketSize()) {
            return "";
        }
        return string;
    }

    @Override
    @NotNull
    protected <E> String collection(@NotNull Collection<E> collection, @NotNull Stream<String> stream) {
        this.increaseDepth();
        String string = stream.filter(this::shouldIncludeValue).collect(this.getCommaSquare());
        this.decreaseDepth();
        if (!this.showEmptyCollections && string.length() <= this.bracketSize()) {
            return "";
        }
        return string;
    }

    @Override
    @NotNull
    protected <T> String stream(@NotNull Stream<T> stream) {
        this.increaseDepth();
        String string = stream.map(this::examine).collect(this.getCommaSquare());
        this.decreaseDepth();
        if (!this.showEmptyCollections && string.length() <= this.bracketSize()) {
            return "";
        }
        return string;
    }

    @Override
    @NotNull
    protected String stream(@NotNull DoubleStream doubleStream) {
        this.increaseDepth();
        String string = doubleStream.mapToObj(this::examine).collect(this.getCommaSquare());
        this.decreaseDepth();
        if (!this.showEmptyCollections && string.length() <= this.bracketSize()) {
            return "";
        }
        return string;
    }

    @Override
    @NotNull
    protected String stream(@NotNull IntStream intStream) {
        this.increaseDepth();
        String string = intStream.mapToObj(this::examine).collect(this.getCommaSquare());
        this.decreaseDepth();
        if (!this.showEmptyCollections && string.length() <= this.bracketSize()) {
            return "";
        }
        return string;
    }

    @Override
    @NotNull
    protected String stream(@NotNull LongStream longStream) {
        this.increaseDepth();
        String string = longStream.mapToObj(this::examine).collect(this.getCommaSquare());
        this.decreaseDepth();
        if (!this.showEmptyCollections && string.length() <= this.bracketSize()) {
            return "";
        }
        return string;
    }

    private boolean shouldIncludeValue(String string) {
        return !string.isEmpty() && !string.equals("not_set") && !string.equals("null");
    }

    private String prettifyName(String string) {
        if (string.endsWith("Impl")) {
            return string.substring(0, string.length() - 4);
        }
        return string;
    }

    static {
    }
}

