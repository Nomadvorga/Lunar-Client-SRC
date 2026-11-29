/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.RHOOCIRCIOICHIOOOCHOIHRRROIIOC;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.Locale;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private static final String OHCORIRCOORICIRCHHOCRRRRCOOCOI = "https://ffmpeg.lunarclientcdn.com/%s/ffmpeg-%s-%s.zip";
    private static final String RICOICICHHCHCRCICOCCRIOCRICIII = "7.1.1";
    private final com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC HIHORRRIOCCOOIHOIHHCOCIICRHHHC;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        super();
        this.HIHORRRIOCCOOIHOIHHCOCIICRHHHC = cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Path path) {
        Object object;
        block44: {
            HttpURLConnection httpURLConnection;
            Path path2;
            block42: {
                block43: {
                    block39: {
                        block40: {
                            if (this.HIHORRRIOCCOOIHOIHHCOCIICRHHHC != null) {
                                this.HIHORRRIOCCOOIHOIHHCOCIICRHHHC.onStart();
                            }
                            path2 = null;
                            httpURLConnection = null;
                            try {
                                object = this.HORCOOHIORRIIHROOHHHOHHOORCIII();
                                String string = this.OCOHOHHIOOOCORHHHHRRCIIOOROIRC();
                                if ("unknown".equals(object) || "unknown".equals(string)) {
                                    this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Unsupported OS or architecture: " + System.getProperty("os.name") + "/" + System.getProperty("os.arch"), (Exception)null);
                                    return;
                                }
                                String string2 = String.format("https://ffmpeg.lunarclientcdn.com/%s/ffmpeg-%s-%s.zip", "7.1.1", object, string);
                                URL uRL = new URL(string2);
                                httpURLConnection = (HttpURLConnection)uRL.openConnection();
                                httpURLConnection.setRequestMethod("GET");
                                httpURLConnection.setConnectTimeout(15000);
                                httpURLConnection.setReadTimeout(300000);
                                int n = httpURLConnection.getResponseCode();
                                if (n != 200) {
                                    this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Server returned HTTP " + n + " " + httpURLConnection.getResponseMessage() + " for URL: " + string2, (Exception)null);
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                    if (path2 == null) break block39;
                                    break block40;
                                }
                                long l = httpURLConnection.getContentLengthLong();
                                path2 = Files.createTempFile("ffmpeg-download-", ".zip", new FileAttribute[0]);
                                try (BufferedInputStream bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
                                     OutputStream outputStream = Files.newOutputStream(path2, new OpenOption[0]);){
                                    int n2;
                                    byte[] byArray = new byte[8192];
                                    long l2 = 0L;
                                    while ((n2 = ((InputStream)bufferedInputStream).read(byArray)) != -1) {
                                        outputStream.write(byArray, 0, n2);
                                        l2 += (long)n2;
                                        if (this.HIHORRRIOCCOOIHOIHHCOCIICRHHHC == null) continue;
                                        float f = l > 0L ? (float)(l2 * 100L) / (float)l : -1.0f;
                                        this.HIHORRRIOCCOOIHOIHHCOCIICRHHHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(l2, l, f);
                                    }
                                }
                                this.CHCIICCOIIOCHRRIIRCRCIOORRIOOH("Extracting...");
                                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(path2, path);
                                if (!RHOOCIRCIOICHIOOOCHOIHRRROIIOC.isWindows()) {
                                    this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(path);
                                }
                                if (httpURLConnection == null) break block42;
                                break block43;
                            }
                            catch (Exception exception) {
                                this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Error during download/extraction: " + exception.getMessage(), exception);
                                break block44;
                            }
                        }
                        try {
                            Files.deleteIfExists(path2);
                        }
                        catch (IOException iOException) {
                            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(iOException, "FFmpegDownloader");
                        }
                    }
                    if (this.HIHORRRIOCCOOIHOIHHCOCIICRHHHC == null) return;
                    this.HIHORRRIOCCOOIHOIHHCOCIICRHHHC.HOCCCIRICRCIHHHIROIICHCRRHOHRC();
                    return;
                }
                httpURLConnection.disconnect();
            }
            if (path2 != null) {
                try {
                    Files.deleteIfExists(path2);
                }
                catch (IOException iOException) {
                    CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(iOException, "FFmpegDownloader");
                }
            }
            if (this.HIHORRRIOCCOOIHOIHHCOCIICRHHHC != null) {
                this.HIHORRRIOCCOOIHOIHHCOCIICRHHHC.HOCCCIRICRCIHHHIROIICHCRRHOHRC();
            }
            break block44;
            finally {
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                if (path2 != null) {
                    try {
                        Files.deleteIfExists(path2);
                    }
                    catch (IOException iOException) {
                        CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(iOException, "FFmpegDownloader");
                    }
                }
                if (this.HIHORRRIOCCOOIHOIHHCOCIICRHHHC != null) {
                    this.HIHORRRIOCCOOIHOIHHCOCIICRHHHC.HOCCCIRICRCIHHHIROIICHCRRHOHRC();
                }
            }
        }
        object = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RRIOHHCIRIRIHOOIRHRRHHHCORORHC();
        ((OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)object).OHOIIRRIHORHHIIHRROHIRIHCIIORI().ORIOCOCIOCRRRIOICHICHCHIIORHCO().CICCOOIORRIICCIIHCIORORCICHHHR();
    }

    private String HORCOOHIORRIIHROOHHHOHHOORCIII() {
        if (RHOOCIRCIOICHIOOOCHOIHRRROIIOC.isMacos()) {
            return "macos";
        }
        if (RHOOCIRCIOICHIOOOCHOIHRRROIIOC.isWindows()) {
            return "windows";
        }
        if (RHOOCIRCIOICHIOOOCHOIHRRROIIOC.isLinux()) {
            return "linux";
        }
        return "unknown";
    }

    private String OCOHOHHIOOOCORHHHHRRCIIOOROIRC() {
        String string = System.getProperty("os.arch", "generic").toLowerCase(Locale.ENGLISH);
        if (string.contains("amd64") || string.contains("x86_64")) {
            return "x64";
        }
        if (string.contains("aarch64") || string.contains("arm64")) {
            return "arm64";
        }
        if (string.contains("x86")) {
            return "x86";
        }
        return "unknown";
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Path path, Path path2) {
        Files.createDirectories(path2, new FileAttribute[0]);
        try (InputStream inputStream = Files.newInputStream(path, new OpenOption[0]);
             BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
             ZipInputStream zipInputStream = new ZipInputStream(bufferedInputStream);){
            ZipEntry zipEntry;
            while ((zipEntry = zipInputStream.getNextEntry()) != null) {
                Path path3 = path2.resolve(zipEntry.getName());
                if (!path3.normalize().startsWith(path2.normalize())) {
                    throw new IOException("Bad zip entry: " + zipEntry.getName() + " (Path traversal attempt)");
                }
                if (zipEntry.isDirectory()) {
                    Files.createDirectories(path3, new FileAttribute[0]);
                } else {
                    if (path3.getParent() != null) {
                        Files.createDirectories(path3.getParent(), new FileAttribute[0]);
                    }
                    Files.copy(zipInputStream, path3, StandardCopyOption.REPLACE_EXISTING);
                }
                zipInputStream.closeEntry();
            }
        }
    }

    private void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Path path2) {
        String string = "ffmpeg";
        int n = 5;
        try (Stream<Path> stream = Files.walk(path2, n, new FileVisitOption[0]);){
            stream.filter(path -> Files.isRegularFile(path, new LinkOption[0])).forEach(path -> {
                if (!path.getFileName().toString().equals(string)) {
                    return;
                }
                if (!Files.isExecutable(path)) {
                    try {
                        if (!path.toFile().setExecutable(true)) {
                            this.CHCIICCOIIOCHRRIIRCRCIOORRIOOH("Warning: Failed to set executable permission for " + String.valueOf(path) + ". It might already be set or permissions are insufficient.");
                        }
                    }
                    catch (SecurityException securityException) {
                        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Warning: Could not set executable permission for " + String.valueOf(path) + " due to security manager: " + securityException.getMessage(), securityException);
                    }
                }
            });
        }
    }

    private void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, Exception exception) {
        if (this.HIHORRRIOCCOOIHOIHHCOCIICRHHHC != null) {
            this.HIHORRRIOCCOOIHOIHHCOCIICRHHHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, exception);
        } else {
            System.err.println("Error: " + string);
            if (exception != null) {
                CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, "FFmpegDownloader");
            }
        }
    }

    private void CHCIICCOIIOCHRRIIRCRCIOORRIOOH(String string) {
        if (this.HIHORRRIOCCOOIHOIHHCOCIICRHHHC != null) {
            this.HIHORRRIOCCOOIHOIHHCOCIICRHHHC.onMessage(string);
        } else {
            System.out.println("Info: " + string);
        }
    }
}

