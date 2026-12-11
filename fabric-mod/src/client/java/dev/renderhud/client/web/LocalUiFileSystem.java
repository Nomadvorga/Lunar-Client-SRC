package dev.renderhud.client.web;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;

/** Virtual file:/// root, independent of the game's working directory. */
final class LocalUiFileSystem {
    private static final String RESOURCE_PREFIX = "/__webosr_resources/";
    private final Path ui;
    private final Path resources;
    private final Constructor<?> payload;
    private final Consumer<String> log;
    // Original native URL loading can retain the supplied direct pointer after onRequest returns.
    // Keep immutable resource buffers alive for the complete browser/engine lifetime.
    private final Map<Path, ByteBuffer> retained = new HashMap<>();
    private final Map<String, ByteBuffer> imageHeaders = new HashMap<>();

    LocalUiFileSystem(WebOsrRuntime runtime, Path ui, Consumer<String> log) throws IOException {
        this(ui, runtime.root.resolve("resources"), runtime.type("handler.FileSystem$Payload"), log);
    }

    LocalUiFileSystem(Path ui, Path resources, Class<?> payloadType, Consumer<String> log) throws IOException {
        this.ui = ui.toRealPath();
        this.resources = resources.toRealPath();
        this.log = log;
        if (!Files.isRegularFile(this.ui.resolve("index.html"))) throw new IOException("UI root has no index.html");
        try {
            payload = payloadType.getConstructor(ByteBuffer.class, int.class, String.class, int.class);
        } catch (ReflectiveOperationException e) { throw new IllegalStateException("WebOSR Payload API mismatch", e); }
    }

    Object proxy(WebOsrRuntime runtime) {
        return runtime.proxy("handler.FileSystem", (p, method, args) -> {
            String url = (String) args[0], image = imageSourceId(url);
            Path file = image == null ? resolve(url) : null;
            if (method.getName().equals("doesResourceExist")) return image != null || file != null;
            if (!method.getName().equals("onRequest")) throw new UnsupportedOperationException(method.toString());
            if (image != null) {
                ByteBuffer header = imageHeader(image);
                return payload.newInstance(header, header.remaining(), "text/plain", 200);
            }
            if (file == null) return payload.newInstance(null, 0, "application/octet-stream", 404);
            try {
                ByteBuffer bytes = read(file);
                return payload.newInstance(bytes.duplicate(), bytes.capacity(), mime(file), 200);
            } catch (IOException e) {
                log.accept("Cannot read local UI resource: " + e.getMessage());
                return payload.newInstance(null, 0, "application/octet-stream", 500);
            }
        });
    }

    /** Original FileSystem hands WebOSR an IMGSRC-V1 name, rather than an encoded bitmap. */
    synchronized ByteBuffer imageHeader(String id) {
        if (!validImageSourceId(id)) throw new IllegalArgumentException("Invalid image source identifier");
        return imageHeaders.computeIfAbsent(id, name -> {
            byte[] value = ("IMGSRC-V1\n" + name).getBytes(StandardCharsets.UTF_8);
            ByteBuffer bytes = ByteBuffer.allocateDirect(value.length).order(ByteOrder.nativeOrder());
            bytes.put(value).flip(); return bytes;
        }).asReadOnlyBuffer();
    }

    static boolean validImageSourceId(String id) { return id != null && id.matches("[A-Za-z0-9_-]{1,256}"); }

    static String imageSourceId(String url) {
        try {
            URI uri = URI.create(url);
            if (!"file".equalsIgnoreCase(uri.getScheme()) || uri.getAuthority() != null) return null;
            String path = uri.getPath();
            if (path == null || !path.startsWith("/") || !path.endsWith(".imgsrc")) return null;
            String id = path.substring(1, path.length() - ".imgsrc".length());
            return validImageSourceId(id) ? id : null;
        } catch (IllegalArgumentException invalid) { return null; }
    }

    // Two simultaneous native requests must receive duplicates of the same retained allocation.
    // Replacing an allocation can otherwise free a direct pointer still used by the native loader.
    synchronized ByteBuffer read(Path file) throws IOException {
        ByteBuffer bytes = retained.get(file);
        if (bytes == null) {
            byte[] data = Files.readAllBytes(file);
            bytes = ByteBuffer.allocateDirect(data.length).order(ByteOrder.nativeOrder());
            bytes.put(data).flip();
            retained.put(file, bytes);
        }
        return bytes.asReadOnlyBuffer();
    }

    Path resolve(String url) {
        try {
            URI uri = URI.create(url);
            if (!"file".equalsIgnoreCase(uri.getScheme()) || uri.getAuthority() != null) return null;
            String path = uri.getPath();
            if (path == null || !path.startsWith("/") || path.indexOf('\\') >= 0) return null;
            Path root = path.startsWith(RESOURCE_PREFIX) ? resources : ui;
            String relative = path.startsWith(RESOURCE_PREFIX) ? path.substring(RESOURCE_PREFIX.length()) : path.substring(1);
            Path candidate = root.resolve(relative).normalize();
            if (!candidate.startsWith(root) || !Files.isRegularFile(candidate)) return null;
            Path real = candidate.toRealPath();
            return real.startsWith(root) ? real : null;
        } catch (IllegalArgumentException | IOException e) { return null; }
    }

    static String mime(Path file) {
        String name = file.getFileName().toString().toLowerCase(Locale.ROOT);
        int dot = name.lastIndexOf('.');
        return switch (dot < 0 ? "" : name.substring(dot + 1)) {
            case "html", "htm" -> "text/html";
            case "js", "mjs" -> "application/javascript";
            case "css" -> "text/css";
            case "json", "map" -> "application/json";
            case "svg" -> "image/svg+xml";
            case "png" -> "image/png";
            case "jpg", "jpeg" -> "image/jpeg";
            case "gif" -> "image/gif";
            case "webp" -> "image/webp";
            case "ico" -> "image/x-icon";
            case "woff" -> "font/woff";
            case "woff2" -> "font/woff2";
            case "ttf" -> "font/ttf";
            case "otf" -> "font/otf";
            case "mp3" -> "audio/mpeg";
            case "ogg" -> "audio/ogg";
            case "txt", "imgsrc" -> "text/plain";
            default -> "application/octet-stream";
        };
    }
}
