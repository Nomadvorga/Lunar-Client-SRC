package dev.renderhud.deobfuscated.communication;

import dev.lunarmodules.modules.radio.Radio;
import dev.renderhud.deobfuscated.evidence.ModuleEvidence;

import javax.sound.sampled.*;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

/** Explicitly selected local/URL stations. This implements the typed model boundary, not STYNGR. */
final class LocalRadioConnection implements Radio.Connection, AutoCloseable {
    record Station(String name, String source) {}
    private final ExecutorService worker = Executors.newSingleThreadExecutor(r -> {
        var thread = new Thread(r, "communication-radio"); thread.setDaemon(true); return thread;
    });
    private final Object pause = new Object();
    private final Runnable selector, next;
    private Consumer<Radio.Track> tracks = track -> {};
    private Consumer<Radio.Controls> controls = control -> {};
    private Consumer<Radio.Progress> progress = value -> {};
    private volatile long generation;
    private volatile SourceDataLine line;
    private volatile InputStream input;
    private volatile boolean playing, opened, muted, closed;
    private volatile float volume = .5f;
    private Radio.Track track;
    private Radio.Progress position = new Radio.Progress(0, 0);
    private String status = "STYNGR unavailable. Select a configured station to start local playback.";
    private long startedStreams;
    private long playedFrames;

    LocalRadioConnection(Runnable selector, Runnable next) { this.selector = selector; this.next = next; }
    public boolean open() { return opened; }
    public void listen(Consumer<Radio.Track> track, Consumer<Radio.Controls> control, Consumer<Radio.Progress> progress) {
        tracks = track; controls = control; this.progress = progress;
    }
    public void fetchState(Consumer<Radio.State> response) {
        response.accept(new Radio.State(track, state(), position));
    }
    private Radio.Controls state() { return new Radio.Controls(muted, volume, opened && playing); }
    public void send(Radio.Request request) {
        if (request instanceof Radio.SetVolume value) { volume = Math.clamp(value.volume(), 0, 1); controls.accept(state()); }
        else if (request instanceof Radio.SetMuted value) { muted = value.muted(); controls.accept(state()); }
        else if (request instanceof Radio.SetPlaying value) {
            synchronized (pause) {
                playing = opened && value.playing();
                var active = line; if (active != null) { if (playing) active.start(); else active.stop(); }
                pause.notifyAll();
            }
            controls.accept(state());
        } else if (request instanceof Radio.OpenSelector) selector.run();
        else if (request instanceof Radio.NextTrack) next.run();
    }
    String status() { return status; }
    long startedStreams() { return startedStreams; }
    long playedFrames() { return playedFrames; }
    boolean paused() { var active = line; return opened && !playing && active != null && !active.isRunning(); }

    void play(Station station) {
        stop();
        if (closed) { status = "Radio audio backend is closed"; return; }
        if (CommunicationModules.smoke()) { status = "Playback suppressed during smoke"; return; }
        if (station.source().isBlank()) { status = "Station source is empty"; return; }
        final URI uri;
        try {
            String source = station.source();
            uri = source.matches("(?i)^https?://.*") || source.startsWith("file:") ? URI.create(source) : Path.of(source).toUri();
            if (!List.of("file", "http", "https").contains(uri.getScheme())) throw new IllegalArgumentException("Use a file path, file URI, HTTP or HTTPS URL");
            if (ModuleEvidence.enabled() && !uri.getScheme().equals("file")) throw new IllegalStateException("External streams are disabled in evidence");
        } catch (RuntimeException error) { status = error.getMessage(); return; }
        status = "Opening " + station.name();
        long token = generation;
        worker.execute(() -> stream(station, uri, token));
    }

    private void stream(Station station, URI uri, long token) {
        // Superseded queued work must not open a file, URL or audio device.
        if (token != generation) return;
        SourceDataLine output = null;
        try (InputStream raw = open(uri); var buffered = new BufferedInputStream(raw)) {
            synchronized (pause) {
                if (token != generation) return;
                input = buffered;
            }
            try (var encoded = AudioSystem.getAudioInputStream(buffered)) {
                var original = encoded.getFormat();
                float rate = original.getSampleRate();
                int channels = original.getChannels();
                if (!(rate > 0) || channels < 1 || channels > 8) throw new UnsupportedAudioFileException("Unknown sample rate or unsupported channel count");
                var pcm = new AudioFormat(AudioFormat.Encoding.PCM_SIGNED, rate, 16, channels, channels * 2, rate, false);
                try (var decoded = AudioSystem.getAudioInputStream(pcm, encoded)) {
                    if (token != generation) return;
                    output = AudioSystem.getSourceDataLine(pcm); output.open(pcm);
                    synchronized (pause) {
                        if (token != generation) return;
                        line = output; playing = true; opened = true; output.start();
                    }
                    float duration = encoded.getFrameLength() > 0 && original.getFrameRate() > 0
                            ? encoded.getFrameLength() / original.getFrameRate() : 0;
                    publish(token, () -> {
                        track = new Radio.Track(station.name(), List.of("Configured JDK audio backend"), "", -1);
                        position = new Radio.Progress(duration, 0); startedStreams++;
                        status = "Playing " + station.name() + " (JDK audio; STYNGR unavailable)";
                        tracks.accept(track); controls.accept(state()); progress.accept(position);
                    });
                    byte[] bytes = new byte[8192 - 8192 % pcm.getFrameSize()];
                    long update = 0;
                    for (int count; token == generation && (count = decoded.read(bytes)) != -1;) {
                        synchronized (pause) { while (token == generation && !playing) pause.wait(); }
                        if (token != generation) break;
                        float gain = muted ? 0 : volume;
                        for (int i = 0; i + 1 < count; i += 2) {
                            short sample = (short)((bytes[i] & 255) | bytes[i + 1] << 8);
                            int scaled = (int)(sample * gain); bytes[i] = (byte)scaled; bytes[i + 1] = (byte)(scaled >> 8);
                        }
                        for (int offset = 0; token == generation && offset < count;) {
                            int written = output.write(bytes, offset, count - offset);
                            if (written <= 0) break; offset += written;
                        }
                        long now = System.nanoTime();
                        if (now > update) {
                            long frames = output.getLongFramePosition();
                            float elapsed = frames / pcm.getFrameRate();
                            publish(token, () -> { playedFrames = frames; position = new Radio.Progress(duration, elapsed); progress.accept(position); });
                            update = now + 200_000_000L;
                        }
                    }
                    if (token == generation) output.drain();
                }
            }
            publish(token, () -> {
                opened = false; playing = false; track = null; status = "Station ended; select Play to start again";
                tracks.accept(null); controls.accept(state());
            });
        } catch (Exception failure) {
            publish(token, () -> {
                opened = false; playing = false; track = null;
                status = "Playback unavailable: " + failure.getClass().getSimpleName() + ": " + failure.getMessage();
                CommunicationModules.LOG.warn("Local Radio playback failed", failure);
                tracks.accept(null); controls.accept(state()); CommunicationModules.message(status);
            });
        } finally {
            if (output != null) { output.stop(); output.close(); }
            synchronized (pause) { if (token == generation) { line = null; input = null; } }
        }
    }

    private static InputStream open(URI uri) throws Exception {
        if (uri.getScheme().equals("file")) return Files.newInputStream(Path.of(uri));
        var connection = uri.toURL().openConnection(); connection.setConnectTimeout(10_000); connection.setReadTimeout(10_000);
        return connection.getInputStream();
    }
    private void publish(long token, Runnable task) {
        CommunicationModules.CLIENT.execute(() -> { if (token == generation) task.run(); });
    }
    void stop() {
        SourceDataLine active; InputStream stream;
        synchronized (pause) {
            generation++; opened = false; playing = false;
            active = line; line = null; stream = input; input = null;
            pause.notifyAll();
        }
        if (active != null) { active.stop(); active.close(); }
        if (stream != null) try { stream.close(); } catch (java.io.IOException ignored) {}
        track = null; position = new Radio.Progress(0, 0); playedFrames = 0; status = "Stopped; STYNGR unavailable";
        tracks.accept(null); controls.accept(state()); progress.accept(position);
    }
    public void close() { closed = true; stop(); worker.shutdownNow(); }
}
