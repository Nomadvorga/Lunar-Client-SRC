package lunardeobf;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.Base64;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Fetches the file behind a Git LFS pointer straight from the repository's LFS server, without git-lfs. */
final class Lfs {
    private static final Pattern OID = Pattern.compile("oid sha256:([0-9a-f]{64})");
    private static final Pattern SIZE = Pattern.compile("size (\\d+)");
    private static final Pattern HREF = Pattern.compile("\"href\"\\s*:\\s*\"([^\"]+)\"");

    private Lfs() {
    }

    static boolean isPointer(Path file) {
        try {
            return Files.isRegularFile(file) && Files.size(file) < 1024
                    && Files.readString(file, StandardCharsets.ISO_8859_1).startsWith("version https://git-lfs");
        } catch (IOException e) {
            return false;
        }
    }

    /** Downloads the object {@code pointer} names into {@code target} and checks its SHA-256. */
    static void fetch(Path pointer, Path target) throws IOException {
        String text = Files.readString(pointer, StandardCharsets.ISO_8859_1);
        Matcher oid = OID.matcher(text);
        Matcher size = SIZE.matcher(text);
        if (!oid.find() || !size.find()) {
            throw new IOException(pointer + " is not a readable Git LFS pointer.");
        }
        String remote = remoteUrl(pointer.toAbsolutePath().getParent());
        if (remote == null || !remote.startsWith("http")) {
            throw new IOException("The repository has no https remote to download from.");
        }
        String base = remote.endsWith(".git") ? remote : remote + ".git";
        HttpClient client = HttpClient.newBuilder().followRedirects(HttpClient.Redirect.NORMAL)
                .connectTimeout(Duration.ofSeconds(15)).build();
        HttpRequest.Builder batch = HttpRequest.newBuilder(URI.create(base + "/info/lfs/objects/batch"))
                .timeout(Duration.ofSeconds(60))
                .header("Accept", "application/vnd.git-lfs+json")
                .header("Content-Type", "application/vnd.git-lfs+json")
                .POST(HttpRequest.BodyPublishers.ofString("{\"operation\":\"download\",\"transfers\":[\"basic\"],"
                        + "\"objects\":[{\"oid\":\"" + oid.group(1) + "\",\"size\":" + size.group(1) + "}]}"));
        String token = System.getenv("GH_TOKEN") != null ? System.getenv("GH_TOKEN") : System.getenv("GITHUB_TOKEN");
        if (token != null && !token.isBlank()) {
            batch.header("Authorization", "Basic " + Base64.getEncoder()
                    .encodeToString(("x-access-token:" + token.trim()).getBytes(StandardCharsets.UTF_8)));
        }
        try {
            HttpResponse<String> reply = client.send(batch.build(), HttpResponse.BodyHandlers.ofString());
            Matcher href = HREF.matcher(reply.body());
            if (reply.statusCode() != 200 || !href.find()) {
                throw new IOException("The LFS server answered HTTP " + reply.statusCode()
                        + (reply.statusCode() == 401 || reply.statusCode() == 404
                                ? " (a private repository needs GH_TOKEN or `git lfs pull`)" : ""));
            }
            Files.createDirectories(target.toAbsolutePath().getParent());
            Path temp = target.resolveSibling(target.getFileName() + ".part");
            HttpResponse<Path> file = client.send(HttpRequest.newBuilder(URI.create(href.group(1)))
                    .timeout(Duration.ofMinutes(30)).build(), HttpResponse.BodyHandlers.ofFile(temp));
            if (file.statusCode() != 200 || !Pipeline.sha256(temp).equals(oid.group(1))) {
                Files.deleteIfExists(temp);
                throw new IOException(file.statusCode() != 200 ? "HTTP " + file.statusCode() + " for the LFS object"
                        : "the downloaded file does not have the SHA-256 the pointer names");
            }
            Files.move(temp, target, StandardCopyOption.REPLACE_EXISTING);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IOException("interrupted");
        }
    }

    private static String remoteUrl(Path dir) {
        try {
            Process git = new ProcessBuilder("git", "-C", dir.toString(), "remote", "get-url", "origin")
                    .redirectError(ProcessBuilder.Redirect.DISCARD).start();
            String url = new String(git.getInputStream().readAllBytes(), StandardCharsets.UTF_8).trim();
            return git.waitFor(10, TimeUnit.SECONDS) && git.exitValue() == 0 && !url.isEmpty() ? url : null;
        } catch (IOException e) {
            return null;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return null;
        }
    }
}
