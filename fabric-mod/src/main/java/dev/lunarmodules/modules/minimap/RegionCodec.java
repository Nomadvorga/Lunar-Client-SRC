package dev.lunarmodules.modules.minimap;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.LongConsumer;
import java.util.function.BiConsumer;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

/** C_03095 ordered random-access persistence, including truncation, partial records and late count writes. */
public final class RegionCodec {
    private RegionCodec() {}
    public static String dimensionPath(int dimension, long region) { return dimension + "/" + region + ".dat"; }
    public interface Storage {
        /** File.exists and File.mkdirs semantics, rooted at the caller's minimap directory; "" denotes that root. */
        boolean exists(String relativePath);
        boolean mkdirs(String relativeDirectory);
        Handle open(String relativePath, String mode) throws IOException;
    }
    /** Each method has the corresponding RandomAccessFile semantics, including partial I/O before failure. */
    public interface Handle extends AutoCloseable {
        long length() throws IOException;
        void setLength(long length) throws IOException;
        void seek(long position) throws IOException;
        byte readByte() throws IOException;
        int readInt() throws IOException;
        void readFully(byte[] bytes) throws IOException;
        void writeByte(int value) throws IOException;
        void writeInt(int value) throws IOException;
        void write(byte[] bytes) throws IOException;
        @Override void close() throws IOException;
    }
    /** Thin JDK primitive adapter. Construction performs no I/O; MapEngine.openStorage creates the root. */
    public static final class FileStorage implements Storage {
        private final File root;
        public FileStorage(File root) { this.root = Objects.requireNonNull(root); }
        public static FileStorage forProfile(File profileDirectory) {
            return new FileStorage(new File(Objects.requireNonNull(profileDirectory), "minimap"));
        }
        private File resolve(String path) { return path.isEmpty() ? root : new File(root, path); }
        public boolean exists(String path) { return resolve(path).exists(); }
        public boolean mkdirs(String path) { return resolve(path).mkdirs(); }
        public Handle open(String path, String mode) throws IOException {
            RandomAccessFile file = new RandomAccessFile(resolve(path), mode);
            return new Handle() {
                public long length() throws IOException { return file.length(); }
                public void setLength(long length) throws IOException { file.setLength(length); }
                public void seek(long position) throws IOException { file.seek(position); }
                public byte readByte() throws IOException { return file.readByte(); }
                public int readInt() throws IOException { return file.readInt(); }
                public void readFully(byte[] bytes) throws IOException { file.readFully(bytes); }
                public void writeByte(int value) throws IOException { file.writeByte(value); }
                public void writeInt(int value) throws IOException { file.writeInt(value); }
                public void write(byte[] bytes) throws IOException { file.write(bytes); }
                public void close() throws IOException { file.close(); }
            };
        }
    }
    /** m_15564: open/truncate before touching the loaded set or cache; never buffer a whole region. */
    public static void write(Storage store, int dimension, long region, MapSampler.CachedTiles cache,
                             LongConsumer removeLoadedRegion) throws IOException {
        String path = dimensionPath(dimension, region);
        store.mkdirs(Integer.toString(dimension)); // File.mkdirs result is deliberately ignored.
        try (Handle file = store.open(path, "rw")) {
            file.setLength(0L);
            file.seek(4L);
            int count = 0;
            int rx = MapSampler.unpackX(region), rz = MapSampler.unpackZ(region);
            for (byte x = 0; x < 32; x++) for (byte z = 0; z < 32; z++) {
                long key = MapSampler.pack(rx * 32 + x, rz * 32 + z);
                // Preserve the source's chunk-key removal from the set of region keys.
                removeLoadedRegion.accept(key);
                MapSampler.Tile tile = cache.get(key);
                if (tile == null) continue;
                int[] colors = tile.colors();
                ByteArrayOutputStream compressed = new ByteArrayOutputStream();
                Deflater deflater = new Deflater();
                try (DeflaterOutputStream zipped = new DeflaterOutputStream(compressed, deflater);
                     DataOutputStream pixels = new DataOutputStream(zipped)) {
                    for (int color : colors) pixels.writeInt(color);
                    // These explicit closes, followed by the nested resource closes, occur in the original bytecode.
                    pixels.close();
                    zipped.close();
                    byte[] bytes = compressed.toByteArray();
                    file.writeByte(x);
                    file.writeByte(z);
                    file.writeInt(bytes.length);
                    file.write(bytes);
                    count++;
                }
            }
            file.seek(0L);
            file.writeInt(count);
        }
    }
    public static Map<Long, MapSampler.Tile> read(Storage store, int dimension, long region) throws IOException {
        Map<Long, MapSampler.Tile> result = new LinkedHashMap<>();
        readInto(store, dimension, region, result::put);
        return result;
    }
    public static void readInto(Storage store, int dimension, long region, BiConsumer<Long, MapSampler.Tile> accept) throws IOException {
        int rx = MapSampler.unpackX(region) * 32, rz = MapSampler.unpackZ(region) * 32;
        String path = dimensionPath(dimension, region);
        if (!store.exists(path)) path = region + ".dat";
        if (store.exists(path)) {
            try (Handle file = store.open(path, "rw")) {
                if (file.length() == 0L) return;
                file.seek(0L);
                int count = file.readInt();
                for (int i = 0; i < count; i++) {
                    byte x = file.readByte(), z = file.readByte();
                    int length = file.readInt();
                    byte[] compressed = new byte[length];
                    file.readFully(compressed);
                    int[] colors = new int[256];
                    Inflater inflater = new Inflater();
                    ByteArrayInputStream input = new ByteArrayInputStream(compressed);
                    try (InflaterInputStream zipped = new InflaterInputStream(input, inflater);
                         DataInputStream pixels = new DataInputStream(zipped)) {
                        for (int j = 0; j < 256; j++) colors[j] = pixels.readInt();
                        // Cache commit precedes both stream closes and the next record's first read.
                        accept.accept(MapSampler.pack(rx + x, rz + z), MapSampler.Tile.restored(colors));
                    }
                }
            }
        }
    }
}
