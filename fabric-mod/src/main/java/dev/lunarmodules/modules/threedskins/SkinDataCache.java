package dev.lunarmodules.modules.threedskins;

import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;
import java.util.function.Function;

/** C_03395. Work is scheduled by the native texture service; polling never blocks. */
public final class SkinDataCache<T> {
    public record TextureKey(String value) { public TextureKey { Objects.requireNonNull(value); } }
    public sealed interface Texture permits Downloaded, NativeImageTexture, Unreadable {}
    public interface DownloadedAccess {
        CompletableFuture<SkinImage> requestContent();
        /** Must submit GPU RGBA8 (0,0,64,64) readback to the game thread. No disk/network fallback. */
        CompletableFuture<SkinImage> submitRgba8Readback(int x, int y, int width, int height);
    }
    public record Downloaded(DownloadedAccess access) implements Texture {}
    public record NativeImageTexture(SkinImage image) implements Texture {}
    public record Unreadable() implements Texture {}
    @FunctionalInterface public interface Textures { Texture get(TextureKey location); }
    private final ConcurrentHashMap<TextureKey, CompletableFuture<T>> pending = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<TextureKey, T> ready = new ConcurrentHashMap<>();
    private final Textures textures;
    private final int version;
    private final Consumer<ExecutionException> errors;
    public SkinDataCache(Textures textures, int version, Consumer<ExecutionException> errors) {
        this.textures = Objects.requireNonNull(textures); this.version = version; this.errors = Objects.requireNonNull(errors);
    }
    public Optional<T> player(TextureKey skin, boolean uploaded, boolean equalsLocalDefault, Function<SkinImage, T> build) {
        return uploaded && !equalsLocalDefault ? get(skin, build) : Optional.empty();
    }
    public Optional<T> get(TextureKey key, Function<SkinImage, T> build) {
        T value = ready.get(key);
        if (value != null) return Optional.of(value);
        CompletableFuture<T> future = pending.get(key);
        if (future != null) return poll(key, future);
        Texture texture = textures.get(key);
        if (texture == null) return Optional.empty();
        if (texture instanceof Downloaded downloaded) {
            future = downloaded.access.requestContent()
                    .exceptionallyCompose(failure -> downloaded.access.submitRgba8Readback(0, 0, 64, 64))
                    .thenApply(build);
            pending.put(key, future);
        } else {
            if (version < 6 || !(texture instanceof NativeImageTexture nativeImage)) return Optional.empty();
            future = CompletableFuture.completedFuture(build.apply(nativeImage.image));
        }
        return poll(key, future);
    }
    private Optional<T> poll(TextureKey key, CompletableFuture<T> future) {
        if (future.isDone()) {
            try {
                T value = future.get();
                pending.remove(key);
                ready.put(key, value);
                return Optional.of(value);
            } catch (ExecutionException failure) {
                errors.accept(failure); // Source leaves failed pending futures for subsequent polls.
            } catch (InterruptedException ignored) {
                // Original swallows this; no blocking wait occurs because isDone was checked.
            }
        }
        return Optional.empty();
    }
    public void clear() { pending.clear(); ready.clear(); }
    public void keepOnly(TextureKey localSkin) {
        CompletableFuture<T> future = pending.get(localSkin);
        pending.clear();
        if (future != null) pending.put(localSkin, future);
        T value = ready.get(localSkin);
        ready.clear();
        if (value != null) ready.put(localSkin, value);
    }
    public void remove(TextureKey skin) { pending.remove(skin); ready.remove(skin); }
    public int pendingCount() { return pending.size(); }
    public int readyCount() { return ready.size(); }
}
