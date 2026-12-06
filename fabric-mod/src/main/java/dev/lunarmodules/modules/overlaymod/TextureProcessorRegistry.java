package dev.lunarmodules.modules.overlaymod;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Supplier;

/** C_02834/C_02836: registration, reverse dispatch, bootstrap updates and Sodium invalidation. */
public final class TextureProcessorRegistry implements AutoCloseable {
    @FunctionalInterface public interface Processor { void process(TextureImage image); }
    @FunctionalInterface public interface Updater { void update(Set<String> names); }
    private final Map<String,List<Processor>> processors = new ConcurrentHashMap<>();
    private final Set<String> bootstrap = new LinkedHashSet<>();
    private final int version;
    private Updater updater;
    private volatile boolean chunksDirty;

    public TextureProcessorRegistry(int version) { this.version = version; }
    /** Call on the game thread (C_04828.m_26225); bootstrap is replayed only on first installation. */
    public void install(Updater updater) {
        if (updater == null) return;
        boolean first = this.updater == null;
        this.updater = updater;
        if (first) { updater.update(Set.copyOf(bootstrap)); bootstrap.clear(); }
    }
    public Set<String> bufferedNames() { return Set.copyOf(bootstrap); }
    public Set<String> names() { return Set.copyOf(processors.keySet()); }
    public boolean contains(String registeredName) {
        List<Processor> entries = processors.get(registeredName);
        return entries != null && !entries.isEmpty();
    }
    public void register(String name, Processor processor, boolean update) {
        name = OverlayMod.normalize(name, version);
        List<Processor> entries = processors.computeIfAbsent(name, key -> new CopyOnWriteArrayList<>());
        if (!entries.contains(processor)) { entries.add(processor); if (update) request(Set.of(name)); }
    }
    public void unregister(Processor processor, boolean update) {
        Set<String> affected = new HashSet<>();
        processors.entrySet().removeIf(entry -> {
            if (entry.getValue().remove(processor) && update) affected.add(entry.getKey());
            return entry.getValue().isEmpty();
        });
        request(affected);
    }
    public void unregister(String name, Processor processor, boolean update) {
        name = OverlayMod.normalize(name, version);
        List<Processor> entries = processors.get(name);
        if (entries == null) return;
        boolean removed = entries.remove(processor);
        if (entries.isEmpty()) processors.remove(name);
        if (removed && update) request(Set.of(name));
    }
    public void remove(String name, boolean update) {
        name = OverlayMod.normalize(name, version);
        List<Processor> removed = processors.remove(name);
        if (removed != null) { boolean hadEntries = !removed.isEmpty(); removed.clear(); if (hadEntries && update) request(Set.of(name)); }
    }
    public boolean process(String registeredName, Supplier<TextureImage> supplier) {
        List<Processor> entries = processors.get(registeredName);
        if (entries == null || entries.isEmpty()) return false;
        TextureImage image = supplier.get();
        for (int i = entries.size() - 1; i >= 0; i--) entries.get(i).process(image);
        return true;
    }
    public void updateProcessors(Set<? extends Processor> selected) {
        Set<String> names = new HashSet<>();
        processors.forEach((name, entries) -> { for (Processor entry : entries) if (selected.contains(entry)) { names.add(name); break; } });
        request(names);
    }
    public void updateAll() { request(processors.keySet()); }
    public void request(Set<String> names) {
        if (names.isEmpty()) return;
        if (updater == null) bootstrap.addAll(names); else updater.update(Set.copyOf(names));
        chunksDirty = true;
    }
    /** C_04582: only the Sodium listener consumes the dirty flag, even if the renderer is absent. */
    public void renderBoundary(boolean sodiumPresent, boolean clientPresent, boolean levelRendererPresent, Runnable reloadChunks) {
        if (sodiumPresent && chunksDirty) {
            chunksDirty = false;
            if (clientPresent && levelRendererPresent) reloadChunks.run();
        }
    }
    @Override public void close() {
        Set<String> names = names(); processors.clear(); request(names);
    }
}
