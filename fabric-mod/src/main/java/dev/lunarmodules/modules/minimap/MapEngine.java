package dev.lunarmodules.modules.minimap;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.IntSupplier;
import java.util.function.Supplier;

/** C_03082 compute/update worker, texture ownership, region cache and movement state. */
public final class MapEngine implements AutoCloseable, MapSampler.CachedTiles {
    public static final String TEXTURE = "lunar:minimap-mod-texture";
    public interface Textures {
        void release(String texture); // C_00436.m_01517, before replacement
        void allocate(String texture, boolean blur, boolean mipmap, int width, int height, String format, boolean flag);
        void delete(String texture);
        void bindMainRenderTarget(boolean flag); // C_00488.m_01686
        int maximumTextureSize();
        void upload(String texture, int x, int y, int width, int height, int[] colors);
    }
    @FunctionalInterface public interface Worker { void submit(Runnable task); }
    /** The unbundled Guava cache is an external engine, not a global-LRU substitute.
     * Adapter must configure maximumSize(8192), expireAfterAccess(5, MINUTES),
     * its monotonic ticker, and preserve getIfPresent/put/invalidateAll semantics. */
    public interface TileCache {
        MapSampler.Tile getIfPresent(long key);
        void put(long key, MapSampler.Tile tile);
        void invalidateAll();
        long size();
    }
    @FunctionalInterface public interface CacheFactory {
        TileCache create(long maximumSize, long expireAfterAccess, TimeUnit unit);
    }
    /** Explicit alternative to injected deterministic scheduling. clear/reset do not shut this worker down. */
    public static final class SingleWorker implements Worker, AutoCloseable {
        private final ExecutorService executor = Executors.newSingleThreadExecutor();
        public void submit(Runnable task) { executor.submit(task); }
        public void close() { executor.shutdown(); }
    }
    public record ViewEntity(double previousX, double previousZ, double x, double y, double z, double yaw) {}
    public record Stats(int radiusX, int radiusZ, int textureWidth, int textureHeight, int centerX, int centerZ,
                        int displayedX, int displayedZ, int cachedTiles, int queuedBatches, boolean allocated) {}
    private record Pixel(long position, int[] data) {}
    private static final class Batch {
        final boolean full; final int originX, originZ; final Queue<Pixel> pixels = new ConcurrentLinkedDeque<>();
        Batch(boolean full, int x, int z) { this.full = full; originX = x; originZ = z; }
    }
    private final Textures textures; private final Worker worker; private final Supplier<MapSampler.World> world;
    private final BooleanSupplier paused; private final IntSupplier mcVersion;
    private final Consumer<Throwable> failures;
    private final TileCache cache;
    private final LongPositions visible = new LongPositions(), loadedRegions = new LongPositions(), regionOrder = new LongPositions();
    private final Map<Long, LongPositions> regionMembers = new LinkedHashMap<>();
    private final Queue<Batch> batches = new ConcurrentLinkedDeque<>();
    private RegionCodec.Storage storage;
    private int radiusX = 14, radiusZ = 14, textureWidth, textureHeight, originX, originZ, centerX, centerZ, displayedX, displayedZ;
    private double interpolatedX, interpolatedZ;
    private Integer lastChunkX, lastChunkZ;
    private boolean allocated, texturePresent;

    public MapEngine(Textures textures, Worker worker, Supplier<MapSampler.World> world, BooleanSupplier paused,
                     IntSupplier mcVersion, CacheFactory cacheFactory, Consumer<Throwable> failures) {
        this.textures = Objects.requireNonNull(textures, "Missing texture bridge C_00436");
        this.worker = Objects.requireNonNull(worker); this.world = Objects.requireNonNull(world);
        this.paused = Objects.requireNonNull(paused); this.mcVersion = Objects.requireNonNull(mcVersion);
        this.cache = Objects.requireNonNull(Objects.requireNonNull(cacheFactory,
                "Missing external Guava CacheBuilder adapter").create(8192L, 5L, TimeUnit.MINUTES), "CacheBuilder adapter returned null");
        this.failures = Objects.requireNonNull(failures);
    }
    /** m_15561 assigns the profile/minimap root before mkdirs, and ignores mkdirs' boolean result. */
    public void openStorage(RegionCodec.Storage storage) {
        this.storage = Objects.requireNonNull(storage);
        storage.mkdirs("");
    }
    public boolean storageOpen() { return storage != null; }
    public MapSampler.World currentWorld(){return world.get();}
    @Override public MapSampler.Tile get(long position) { return cache.getIfPresent(position); }
    public void put(long position, MapSampler.Tile tile) { cache.put(position, tile); }
    private void clearCache() { cache.invalidateAll(); }
    public Stats stats() { return new Stats(radiusX, radiusZ, textureWidth, textureHeight, centerX, centerZ,
            displayedX, displayedZ, (int)cache.size(), batches.size(), allocated); }
    public List<Long> visibleChunks() { return List.copyOf(visible.values()); }
    public void setup() {
        allocate((radiusX - 1) * 16, (radiusZ - 1) * 16);
        if (world.get() != null) move(centerX, centerZ, true);
    }
    public void clear() {
        clearCache(); regionMembers.clear(); regionOrder.clear(); loadedRegions.clear(); visible.clear(); batches.clear();
        if (texturePresent) { textures.delete(TEXTURE); texturePresent = false; }
        lastChunkX = lastChunkZ = null; allocated = false;
    }
    /** Original reset retains last player chunk and the allocated texture. */
    public void reset() {
        batches.clear(); visible.clear(); clearCache(); regionMembers.clear(); regionOrder.clear(); loadedRegions.clear(); worker.submit(this::computeFull);
    }
    public void resize(int x, int z) {
        if ((x != radiusX || z != radiusZ) && !paused.getAsBoolean()) {
            radiusX = x; radiusZ = z; allocate((x - 1) * 16, (z - 1) * 16); batches.clear(); move(centerX, centerZ, true);
        }
    }
    private void allocate(int width, int height) {
        allocated = false; textureWidth = width; textureHeight = height;
        if (texturePresent) textures.release(TEXTURE);
        textures.allocate(TEXTURE, false, false, width, height, "RGBA8", false); texturePresent = true; allocated = true;
    }
    public void interpolate(ViewEntity entity, float partialTicks) {
        if (entity != null) {
            float amount = paused.getAsBoolean() ? 1.0f : partialTicks;
            interpolatedX = interpolate(entity.previousX(), entity.x(), amount);
            interpolatedZ = interpolate(entity.previousZ(), entity.z(), amount);
        }
    }
    public double offsetX() { return interpolatedX - displayedX; }
    public double offsetZ() { return interpolatedZ - displayedZ; }
    public void updatePlayerChunk(ViewEntity entity) {
        if (entity == null) return;
        int x = floor(interpolatedX), z = floor(interpolatedZ);
        if (lastChunkX == null || lastChunkX != x >> 4 || lastChunkZ != z >> 4) {
            batches.clear(); move(x, z, false); lastChunkX = x >> 4; lastChunkZ = z >> 4;
        }
    }
    public void move(int x, int z, boolean force) {
        if (!force && (centerX & -16) == (x & -16) && (centerZ & -16) == (z & -16)) return;
        centerX = x & -16; centerZ = z & -16;
        originX = centerX - (radiusX - 1) / 2 * 16; originZ = centerZ - (radiusZ - 1) / 2 * 16;
        int halfX = radiusX / 2, halfZ = radiusZ / 2;
        MapSampler.World w = world.get();
        if (w != null) for (long key : visible.values()) {
            int dx = MapSampler.unpackX(key) - (centerX >> 4), dz = MapSampler.unpackZ(key) - (centerZ >> 4);
            // Preserve source relative-coordinate lookup, rather than silently correcting it to absolute chunks.
            if (dx <= -halfX || dx >= halfX || dz <= -halfZ || dz >= halfZ) unloaded(w.chunk(dx, dz));
        }
        visible.clear(); int cx = centerX >> 4, cz = centerZ >> 4;
        for (int dx = -halfX + 1; dx < halfX; dx++) for (int dz = -halfZ + 1; dz < halfZ; dz++) visible.add(MapSampler.pack(cx + dx, cz + dz));
        worker.submit(this::computeFull);
    }
    public void changed(MapSampler.Chunk chunk) {
        Objects.requireNonNull(chunk, "Original chunk update requires a nonnull chunk");
        long key = MapSampler.pack(chunk.x(), chunk.z());
        if (!visible.contains(key)) return;
        MapSampler.Tile tile = get(key); if (tile != null) tile.invalidate();
        worker.submit(() -> {
            Batch batch = new Batch(false, originX, originZ); compute(chunk, key, batch);
            if (!batch.pixels.isEmpty()) batches.add(batch);
        });
    }
    public void unloaded(MapSampler.Chunk chunk) {
        if (storage == null) return;
        Objects.requireNonNull(chunk, "Original chunk unload requires a nonnull chunk");
        long region = MapSampler.region(chunk.x(), chunk.z()); LongPositions members = regionMembers.get(region);
        if (members == null) return;
        members.remove(MapSampler.pack(chunk.x(), chunk.z()));
        if (members.isEmpty()) {
            regionMembers.remove(region); regionOrder.remove(region); loadedRegions.remove(region);
            try { saveRegion(chunk.world().dimension(), region); } catch (IOException e) { throw new RuntimeException(e); }
        }
    }
    private void compute(MapSampler.Chunk chunk, long key, Batch batch) {
        try {
            if (storage != null) {
                long region = MapSampler.region(MapSampler.unpackX(key), MapSampler.unpackZ(key));
                if (!loadedRegions.contains(region) && chunk != null) {
                    loadedRegions.add(region);
                    RegionCodec.readInto(storage, chunk.world().dimension(), region, this::put);
                    if (chunk.loaded()) {
                        if (!regionMembers.containsKey(region)) { regionMembers.put(region, new LongPositions()); regionOrder.add(region); }
                        regionMembers.get(region).add(key);
                    }
                }
            }
            MapSampler.Tile tile = get(key);
            if (tile != null) { if (chunk != null && !chunk.loaded()) { unloaded(chunk); return; } }
            else {
                if (chunk == null || !chunk.loaded()) return;
                tile = new MapSampler.Tile(); put(key, tile);
                MapSampler.World w = world.get();
                if (w != null) changed(w.chunk(MapSampler.unpackX(key), MapSampler.unpackZ(key) - 1));
            }
            if (!tile.built()) {
                MapSampler.World w = world.get(); tile.build(this, w, chunk, key, w != null && w.dimension() == -1, mcVersion.getAsInt());
            }
            batch.pixels.add(new Pixel(key, tile.colors()));
        } catch (Throwable error) { failures.accept(error); }
    }
    private void computeFull() {
        Batch batch = new Batch(true, originX, originZ);
        for (long key : visible.values()) {
            MapSampler.World w = world.get();
            if (w != null) compute(w.chunk(MapSampler.unpackX(key), MapSampler.unpackZ(key)), key, batch);
        }
        if (!batch.pixels.isEmpty()) batches.add(batch); else { displayedX = centerX; displayedZ = centerZ; }
    }
    public void flush() {
        if (textureWidth <= 0 || textureHeight <= 0 || !allocated || paused.getAsBoolean()) return;
        Batch batch = batches.peek();
        if (batch == null) return;
        do {
            if (batch.full) textures.bindMainRenderTarget(false);
            while (!batch.pixels.isEmpty() && !paused.getAsBoolean()) {
                Pixel pixel = batch.pixels.remove(); if (!visible.contains(pixel.position())) continue;
                int x = (MapSampler.unpackX(pixel.position()) << 4) - batch.originX;
                int z = (MapSampler.unpackZ(pixel.position()) << 4) - batch.originZ;
                if (x >= 0 && x <= textureWidth - 16 && z >= 0 && z <= textureHeight - 16) {
                    if (16 > textures.maximumTextureSize()) throw new IllegalStateException("glTexSubImage2D: Texture dimensions exceed maximum allowed size!");
                    textures.upload(TEXTURE, x, z, 16, 16, pixel.data());
                }
            }
            if (!batch.pixels.isEmpty()) return;
            if (batch.full) { displayedX = centerX; displayedZ = centerZ; }
            batches.poll(); batch = batches.peek();
        } while (batch != null && !batch.full);
    }
    public boolean project(double x, double z, BiConsumer<Float, Float> action) {
        int extentX = textureWidth / 2 + 16, extentZ = textureHeight / 2 + 16;
        float relativeX = (float)(x - interpolatedX), relativeZ = (float)(z - interpolatedZ);
        float cx = (float)(x - displayedX), cz = (float)(z - displayedZ);
        if (!(cx < -extentX) && !(cz < -extentZ) && !(cx > extentX) && !(cz > extentZ)) { action.accept(relativeX, relativeZ); return true; }
        return false;
    }
    public int floorHeight(MapSampler.Chunk chunk, int x, int fallback, int z) {
        if (chunk == null) return fallback;
        MapSampler.Tile tile = get(MapSampler.pack(x >> 4, z >> 4));
        if (tile == null || !tile.built()) return fallback;
        MapSampler.World w = world.get(); return MapSampler.sample(chunk, w != null && w.dimension() == -1, x, z).floorHeight();
    }
    private void saveRegion(int dimension, long region) throws IOException {
        RegionCodec.write(storage, dimension, region, this, loadedRegions::remove);
    }
    public void save(int dimension) throws IOException {
        if (storage != null) for (long region : regionOrder.values()) {
            // C_03095.m_15562's forEach lambda wraps write failures before the owner's IOException handler.
            try { saveRegion(dimension, region); } catch (IOException e) { throw new RuntimeException(e); }
        }
    }
    public void closeStorage(int dimension) throws IOException { save(dimension); storage = null; }
    public void close() { clear(); } // Worker lifetime remains explicitly owned by caller.
    public static int floor(double value) { int i = (int)value; return value < i ? i - 1 : i; }
    public static double interpolate(double previous,double current,float amount){return amount>=1?current:amount<=0?previous:previous+(current-previous)*amount;}
}
