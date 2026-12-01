package lunardeobf;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Fetches a JDK into the tool's jdks directory: Temurin from Adoptium, and for Java 8, which
 * Adoptium does not build for every platform (Apple silicon, for one), Zulu from Azul. A class compares best when it is
 * rebuilt by a javac of the generation that built it, and a machine set up for current Java
 * usually has no JDK as old as the classes of the JAR.
 */
final class JdkDownload {
    private static final Pattern PACKAGE = Pattern.compile(
            "\"package\"\\s*:\\s*\\{[^}]*?\"checksum\"\\s*:\\s*\"([0-9a-f]{64})\"[^}]*?\"link\"\\s*:\\s*\"([^\"]+)\"", Pattern.DOTALL);

    private static final Pattern ZULU = Pattern.compile(
            "\"download_url\"\\s*:\\s*\"([^\"]+)\".*?\"sha256_hash\"\\s*:\\s*\"([0-9a-f]{64})\"", Pattern.DOTALL);

    private JdkDownload() {
    }

    /** Downloads and unpacks the latest build of {@code feature}. Null when that is not possible here. */
    static Jdk fetch(int feature, Path directory, Consumer<String> log) {
        String osName = System.getProperty("os.name", "").toLowerCase();
        String os = osName.contains("mac") ? "mac" : osName.contains("win") ? "windows" : osName.contains("linux") ? "linux" : null;
        String archName = System.getProperty("os.arch", "").toLowerCase();
        String arch = archName.equals("aarch64") || archName.equals("arm64") ? "aarch64"
                : archName.equals("amd64") || archName.equals("x86_64") ? "x64" : null;
        if (os == null || arch == null) {
            log.accept("  no JDK download is known for " + osName + " on " + archName);
            return null;
        }
        try {
            HttpClient client = HttpClient.newBuilder().followRedirects(HttpClient.Redirect.NORMAL)
                    .connectTimeout(Duration.ofSeconds(15)).build();
            String query = feature == 8
                    ? "https://api.azul.com/metadata/v1/zulu/packages/?java_version=8&os=" + (os.equals("mac") ? "macos" : os)
                            + "&arch=" + arch + "&archive_type=" + (os.equals("windows") ? "zip" : "tar.gz")
                            + "&java_package_type=jdk&javafx_bundled=false&latest=true&release_status=ga"
                            + "&availability_types=CA&page_size=1&include_fields=sha256_hash"
                    : "https://api.adoptium.net/v3/assets/latest/" + feature + "/hotspot?architecture=" + arch
                            + "&image_type=jdk&os=" + os + "&vendor=eclipse";
            String publisher = feature == 8 ? "Azul" : "Adoptium";
            HttpResponse<String> listing = client.send(HttpRequest.newBuilder(URI.create(query))
                    .timeout(Duration.ofSeconds(60)).build(), HttpResponse.BodyHandlers.ofString());
            Matcher found = (feature == 8 ? ZULU : PACKAGE).matcher(listing.body());
            if (listing.statusCode() != 200 || !found.find()) {
                log.accept("  " + publisher + " lists no JDK " + feature + " for " + os + " " + arch + " (HTTP " + listing.statusCode() + ")");
                return null;
            }
            String link = found.group(feature == 8 ? 1 : 2);
            String checksum = found.group(feature == 8 ? 2 : 1);
            Files.createDirectories(directory);
            Path archive = directory.resolve(link.substring(link.lastIndexOf('/') + 1).replace("%2B", "+"));
            Deps.fetch(client, link, archive, Duration.ofMinutes(30));
            if (!Pipeline.sha256(archive).equals(checksum)) {
                Files.deleteIfExists(archive);
                log.accept("  the downloaded JDK does not have the checksum " + publisher + " publishes; not used");
                return null;
            }
            // bsdtar, which macOS and Windows ship, also reads the .zip Windows builds come in.
            Process tar = new ProcessBuilder("tar", "-xf", archive.toString()).directory(directory.toFile())
                    .redirectErrorStream(true).redirectOutput(ProcessBuilder.Redirect.DISCARD).start();
            boolean unpacked = tar.waitFor(10, TimeUnit.MINUTES) && tar.exitValue() == 0;
            Files.deleteIfExists(archive);
            if (!unpacked) {
                tar.destroyForcibly();
                log.accept("  could not unpack " + archive.getFileName() + " with tar");
                return null;
            }
            for (Jdk jdk : Jdk.discover(java.util.List.of(), directory)) {
                if (jdk.feature == feature && jdk.home.startsWith(directory.toRealPath())) {
                    return jdk;
                }
            }
            log.accept("  the unpacked archive holds no JDK " + feature);
            return null;
        } catch (IOException | RuntimeException e) {
            log.accept("  could not download JDK " + feature + ": " + e.getMessage());
            return null;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return null;
        }
    }
}
