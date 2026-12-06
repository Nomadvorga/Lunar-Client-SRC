package dev.renderhud.deobfuscated.navigation;

import dev.lunarmodules.modules.minimap.MapSampler;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Heightmap;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.WorldChunk;

/** Loaded client chunks only, sampled on the client thread by the queued map worker. */
final class NativeMapWorld implements MapSampler.World {
    final ClientWorld nativeWorld;
    NativeMapWorld(ClientWorld world) { nativeWorld = world; }
    public int minBuildHeight() { return nativeWorld.getBottomY(); }
    public int maxBuildHeight() { return nativeWorld.getTopYInclusive(); }
    public int dimension() { return NavigationIdentity.dimension(nativeWorld); }
    public MapSampler.Chunk chunk(int x, int z) {
        var chunk = nativeWorld.getChunkManager().getChunk(x, z, ChunkStatus.FULL, false);
        // Return an explicit unloaded observation rather than forcing client chunk creation.
        return new Chunk(x, z, chunk instanceof WorldChunk loaded ? loaded : null);
    }
    private final class Chunk implements MapSampler.Chunk {
        private final int x, z;
        private final WorldChunk chunk;
        Chunk(int x, int z, WorldChunk chunk) { this.x = x; this.z = z; this.chunk = chunk; }
        public int x() { return x; }
        public int z() { return z; }
        public boolean loaded() { return chunk != null && nativeWorld.isChunkLoaded(x, z); }
        public MapSampler.World world() { return NativeMapWorld.this; }
        public int heightmapHeight(int x, int z) { return chunk == null ? minBuildHeight() : chunk.sampleHeightmap(Heightmap.Type.WORLD_SURFACE, x & 15, z & 15); }
        public MapSampler.Block block(int localX, int y, int localZ) {
            var pos = new BlockPos((x << 4) + (localX & 15), y, (z << 4) + (localZ & 15));
            return new Block(chunk == null ? Blocks.AIR.getDefaultState() : chunk.getBlockState(pos), pos);
        }
    }
    private final class Block implements MapSampler.Block {
        private final BlockState state;
        private final BlockPos pos;
        Block(BlockState state, BlockPos pos) { this.state = state; this.pos = pos; }
        public int mapColor(MapSampler.Chunk chunk, int x, int y, int z) {
            return state.getMapColor(nativeWorld, pos).color;
        }
        public boolean fluid() { return !state.getFluidState().isEmpty(); }
        public boolean water() { return state.getFluidState().isIn(FluidTags.WATER); }
        public boolean excludedFromMinimap() { return state.isIn(BlockTags.LEAVES) || state.isOf(Blocks.BARRIER); }
        public boolean air() { return state.isAir(); }
    }
}
