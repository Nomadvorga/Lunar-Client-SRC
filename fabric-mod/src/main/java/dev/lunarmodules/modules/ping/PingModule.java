package dev.lunarmodules.modules.ping;

import dev.lunarmodules.core.HudColor;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.OptionalInt;
import java.util.UUID;
import java.util.concurrent.Executor;

/** Ping sampling and component construction, without a client or network implementation. */
public final class PingModule {
    public static final String ID = "PING";
    public enum Mode {
        LATEST("latest"), AVERAGE("averaged");
        private final String id;
        Mode(String id) { this.id = id; }
        public String id() { return id; }
    }

    public static final class Settings {
        public boolean enabled = false;
        public int updateIntervalSec = 20; // 1..120
        public Mode pingMode = Mode.LATEST;
        public int averageSamples = 3; // 2..20
        public boolean pingSpikeDetection = false;
        public int mediumSpikeThreshold = 20; // 1..200
        public int largeSpikeThreshold = 50; // 1..200
        public int mediumSpikeColor = -28416;
        public int largeSpikeColor = -65536;
        public boolean pingShowMs = true;
        public boolean showPingPrefix = true;
        public String pingPrefix = "Ping: "; // original edit limit: 10 characters
        public int pingPrefixColor = -1;
        public boolean dynamicPingColor = true;
        public int pingNumberColor = -171;
        public int lowPingNumberColor = -11141291;
        public int mediumPingNumberColor = -171;
        public int highPingNumberColor = -43691;
        public int extremePingNumberColor = -5636096;
        // C_02748 chroma applies when the selected option paints icon bars. Component text
        // calls get(), so it deliberately keeps the stored colors above.
        public HudColor pingNumberColorEffect, lowPingNumberColorEffect, mediumPingNumberColorEffect;
        public HudColor highPingNumberColorEffect, extremePingNumberColorEffect;
    }

    public interface ServerData {
        long pingToServer();
    }
    public interface NetworkProvider {
        ServerData currentServer();
        /** Null if the player is absent. */
        UUID localPlayerId();
        /** Empty if local player/send queue/player-info is absent. */
        OptionalInt playerLatency(UUID id);
    }
    @FunctionalInterface
    public interface PingRequests { void enqueue(ServerData server); }
    @FunctionalInterface
    public interface NetworkProbe { void ping(ServerData server) throws UnknownHostException; }

    /** Host supplies its serial executor and real service; this class never creates a network client. */
    public static final class QueuedPingRequests implements PingRequests {
        private final Executor serialExecutor;
        private final NetworkProbe probe;
        public QueuedPingRequests(Executor serialExecutor, NetworkProbe probe) {
            this.serialExecutor = Objects.requireNonNull(serialExecutor);
            this.probe = Objects.requireNonNull(probe);
        }
        @Override public void enqueue(ServerData server) {
            serialExecutor.execute(() -> {
                try { probe.ping(server); } catch (UnknownHostException ignored) { /* original behavior */ }
            });
        }
    }

    @FunctionalInterface
    public interface ReplayValues {
        int intercept(String moduleId, String key, int liveValue);
        static ReplayValues live() { return (module, key, value) -> value; }
    }
    @FunctionalInterface
    public interface Labels { String milliseconds(); }
    public record Run(String text, int argb) {
        public Run { Objects.requireNonNull(text); }
    }
    public record RichText(List<Run> runs) {
        public RichText { runs = List.copyOf(runs); }
        public String plainText() {
            StringBuilder result = new StringBuilder();
            for (Run run : runs) result.append(run.text());
            return result.toString();
        }
    }
    public record State(int timerCounter, int latest, int average, int spikePercent,
                        long spikeTime, int previousRawPing, List<Integer> pendingSamples) {}

    public final Settings settings;
    public final PingHud hud;
    public final PingNametag nametag;
    private int counter;
    private int latest = -1;
    private int average = -1;
    private int spike = -1;
    private long spikeTime = -1;
    private int previousRaw = -1;
    private final List<Integer> samples = new ArrayList<>();

    public PingModule() { this(new Settings()); }
    public PingModule(Settings settings) {
        this.settings = Objects.requireNonNull(settings);
        hud = new PingHud(this);
        nametag = new PingNametag(this);
    }
    public String getId() { return ID; }
    public State state() { return new State(counter, latest, average, spike, spikeTime, previousRaw, List.copyOf(samples)); }

    /** C_04595; the interval counts dispatched timer events, preserving its extra increment. */
    public void onTimerEvent(NetworkProvider network, PingRequests requests, ReplayValues replay, long systemTime) {
        if ((latest != -1 || counter != 0) && counter < (latest == 0 ? 1 : settings.updateIntervalSec)) {
            counter++;
        } else {
            counter = 0;
            sample(network, requests, replay, systemTime);
        }
    }

    private void sample(NetworkProvider network, PingRequests requests, ReplayValues replay, long now) {
        ServerData server = network.currentServer();
        if (server == null) return;
        requests.enqueue(server);
        // Read the current cached value immediately; do not wait for the queued probe.
        int value = replay.intercept(ID, "ping", (int) server.pingToServer());
        if (value <= 0) {
            UUID local = network.localPlayerId();
            if (local != null) {
                OptionalInt info = network.playerLatency(local);
                if (info.isPresent() && info.getAsInt() > 0) value = info.getAsInt();
            }
        }
        if (value >= 0) acceptSample(value, now);
    }

    private void acceptSample(int value, long now) {
        compare(latest, value, now);
        latest = value;
        samples.add(value);
        int size = samples.size();
        if (size >= settings.averageSamples) {
            int sum = 0;
            for (int sample : samples) sum += sample; // Java int overflow matches IADD.
            samples.clear();
            average = sum / size;
        }
    }

    /** C_04508: compare raw server values, without adding to the average batch. */
    public void onTick(NetworkProvider network, long systemTime) {
        ServerData server = network.currentServer();
        if (server != null) {
            int current = (int) server.pingToServer();
            compare(previousRaw, current, systemTime);
            previousRaw = current;
        }
    }

    private void compare(int previous, int current, long now) {
        if (spikeTime != -1L && now - spikeTime >= 5000L) {
            spike = -1;
            spikeTime = -1L;
        }
        if (previous != -1 && current != -1) {
            float difference = current - previous; // subtraction precedes conversion to float
            int percent = previous <= 0 ? 0 : (int) (difference / previous * 100.0F);
            if (Math.abs(percent) >= settings.mediumSpikeThreshold) {
                spike = percent;
                spikeTime = now;
                latest = current;
            }
        }
    }

    public int displayedPing() { return settings.pingMode == Mode.AVERAGE && average != -1 ? average : latest; }

    public int numberColor(int value) {
        if (value < 0 || !settings.dynamicPingColor) return settings.pingNumberColor;
        if (value < 65) return settings.lowPingNumberColor;
        if (value < 120) return settings.mediumPingNumberColor;
        return value < 250 ? settings.highPingNumberColor : settings.extremePingNumberColor;
    }

    HudColor numberColorEffect(int value) {
        if (value < 0 || !settings.dynamicPingColor) return settings.pingNumberColorEffect;
        if (value < 65) return settings.lowPingNumberColorEffect;
        if (value < 120) return settings.mediumPingNumberColorEffect;
        return value < 250 ? settings.highPingNumberColorEffect : settings.extremePingNumberColorEffect;
    }

    /** Static original bytecode explicitly calls String.valueOf(Object) for the mixed branch. */
    public RichText format(int value, boolean showSpike, Integer overrideColor, Labels labels) {
        List<Run> runs = new ArrayList<>();
        Object number = value < 0 ? "..." : Integer.valueOf(value);
        String text = String.valueOf(number) + (settings.pingShowMs ? labels.milliseconds() : "");
        runs.add(new Run(text, opaque(overrideColor != null ? overrideColor : numberColor(value))));
        if (showSpike && spike != -1 && settings.pingSpikeDetection) {
            int color = Math.abs(spike) >= settings.largeSpikeThreshold ? settings.largeSpikeColor : settings.mediumSpikeColor;
            runs.add(new Run(" (" + (spike > 0 ? "+" : "") + spike + "%)", opaque(color)));
        }
        return new RichText(runs);
    }

    static int opaque(int color) { return color | 0xff000000; } // Adventure TextColor drops alpha.

    /** C_04380 and m_14963 reset, intentionally retaining previousRaw. */
    public void clear() {
        counter = 0;
        latest = average = spike = -1;
        spikeTime = -1;
        samples.clear();
    }
    public void onDisconnect() { clear(); }
    public void onEnabledChanged(boolean enabled) { settings.enabled = enabled; clear(); }
}
