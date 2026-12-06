package dev.lunarmodules.modules.minimap;

/** C_03096 terrain/fluid sampler and C_03097 packed coordinates. */
public final class MapSampler {
    private MapSampler() {}
    public interface Block {
        int mapColor(Chunk chunk, int x, int y, int z);
        boolean fluid(); boolean water(); boolean excludedFromMinimap(); boolean air();
    }
    public interface Chunk {
        int x(); int z(); boolean loaded(); World world();
        int heightmapHeight(int x, int z);
        Block block(int x, int y, int z);
    }
    public interface World {
        int minBuildHeight(); int maxBuildHeight(); int dimension(); Chunk chunk(int x, int z);
    }
    public interface CachedTiles { Tile get(long position); }
    public record Column(int floorHeight, int fluidDepth, Block fluid) {}
    public static final class Tile {
        private int[] colors = new int[256];
        private boolean built;
        public int[] colors() { return colors; }
        public boolean built() { return built; }
        public void invalidate() { built = false; }
        public static Tile restored(int[] colors) {
            if (colors.length != 256) throw new IllegalArgumentException("Expected 256 pixels");
            Tile tile = new Tile(); tile.colors = colors; tile.built = true; return tile;
        }
        public void build(CachedTiles tiles, World currentWorld, Chunk chunk, long position, boolean nether, int mcVersion) {
            if (chunk == null) return;
            for (int z = 0; z < 16; z++) {
                Chunk north; Tile previous;
                if (z == 0) {
                    int cx = unpackX(position), cz = unpackZ(position) - 1;
                    north = currentWorld == null ? chunk : currentWorld.chunk(cx, cz);
                    previous = tiles.get(pack(cx, cz));
                } else { north = chunk; previous = this; }
                for (int x = 0; x < 16; x++) {
                    Column column = sample(chunk, nether, x, z);
                    Column before = previous == null ? column : sample(north, nether, x, z - 1 & 15);
                    int color = chunk.block(x, column.floorHeight(), z).mapColor(chunk, x, column.floorHeight(), z);
                    int brightness = column.floorHeight() == before.floorHeight() ? 220 : column.floorHeight() > before.floorHeight() ? 255 : 180;
                    colors[z * 16 + x] = shade(color, brightness, mcVersion);
                    if (column.fluid() != null) {
                        int fluidColor = column.fluid().mapColor(chunk, x, column.floorHeight() + 1, z);
                        float depth = Math.min(1.0f, column.fluidDepth() / 30.0f);
                        fluidColor = shade(fluidColor, (int)(255.0f * (.6f + .4f * (1.0f - depth))), mcVersion);
                        colors[z * 16 + x] = column.fluid().water()
                                ? mix(fluidColor, colors[z * 16 + x], Math.min(1.0f, .5f + .4f * depth)) : fluidColor;
                    }
                }
            }
            built = true;
        }
    }
    public static Column sample(Chunk chunk, boolean nether, int x, int z) {
        if (chunk == null) return new Column(0, 0, null);
        int min = chunk.world().minBuildHeight();
        int y = nether ? netherSurface(chunk, x, z) : Math.min(chunk.heightmapHeight(x & 15, z & 15), chunk.world().maxBuildHeight());
        int depth = 0; Block fluid = null; boolean skip;
        do {
            Block block = chunk.block(x & 15, y, z & 15);
            int color = block.mapColor(chunk, x & 15, y, z & 15);
            if (color == 0 || color == -16777216) skip = true;
            else if (block.fluid()) { skip = true; depth++; if (fluid == null) fluid = block; }
            else skip = block.excludedFromMinimap();
        } while (skip && y-- >= min);
        return new Column(y, depth, fluid);
    }
    public static int netherSurface(Chunk chunk, int x, int z) {
        int min = chunk.world().minBuildHeight(), max = chunk.world().maxBuildHeight();
        boolean air = chunk.block(x & 15, max, z & 15).air(), found = !air;
        for (int y = max - 1; y >= min; y--) {
            boolean nextAir = chunk.block(x & 15, y, z & 15).air();
            if (!nextAir && air && found) return y;
            air = nextAir;
            if (!found && !nextAir) found = true;
        }
        return min;
    }
    public static int shade(int color, int brightness, int mcVersion) {
        int r = (color >> 16 & 255) * brightness / 255;
        int g = (color >> 8 & 255) * brightness / 255;
        int b = (color & 255) * brightness / 255;
        return mcVersion >= 6 ? 0xff000000 | r << 16 | g << 8 | b : 0xff000000 | b << 16 | g << 8 | r;
    }
    public static int mix(int first, int second, float weight) {
        float other = 1.0f - weight;
        int r = (int)((first >> 16 & 255) * weight + (second >> 16 & 255) * other);
        int g = (int)((first >> 8 & 255) * weight + (second >> 8 & 255) * other);
        int b = (int)((first & 255) * weight + (second & 255) * other);
        return 0xff000000 | r << 16 | g << 8 | b;
    }
    public static long pack(int x, int z) { return x & 0xffffffffL | (z & 0xffffffffL) << 32; }
    public static int unpackX(long key) { return (int)(key & 0xffffffffL); }
    public static int unpackZ(long key) { return (int)(key >>> 32 & 0xffffffffL); }
    public static long region(int chunkX, int chunkZ) { return pack(chunkX >> 5, chunkZ >> 5); }
}
