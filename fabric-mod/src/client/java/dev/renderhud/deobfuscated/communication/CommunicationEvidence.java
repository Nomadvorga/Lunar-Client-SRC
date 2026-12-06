package dev.renderhud.deobfuscated.communication;

import dev.lunarmodules.modules.audiosubtitles.AudioSubtitles;
import dev.lunarmodules.modules.autotexthotkey.AutoTextHotkey;
import dev.lunarmodules.modules.chat.ChatSettings;
import dev.lunarmodules.modules.killsounds.KillSounds;
import dev.lunarmodules.modules.nickhider.NickHider;
import dev.lunarmodules.modules.screenshot.Screenshot;
import dev.lunarmodules.modules.soundchanger.SoundChanger;
import dev.lunarmodules.core.Anchor;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.deobfuscated.communication.mixin.ChatHudAccess;
import dev.renderhud.deobfuscated.evidence.ModuleEvidence;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.sound.SoundCategory;
import net.minecraft.text.Text;
import net.minecraft.text.HoverEvent;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.random.Random;

import javax.sound.sampled.Clip;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;

/** Opt-in local scenarios. Observations are recorded only after real native work has happened. */
final class CommunicationEvidence {
    private static volatile SoundInstance observedSound;
    private static volatile float firstFactor = Float.NaN;
    private static volatile float liveFactor = Float.NaN;
    private static List<Text> subtitleTexts = List.of();
    private static AudioSubtitles.Layout subtitleLayout;
    private static String renderedTitle;
    private static volatile Path playedKillFile;
    private static volatile Clip playedKillClip;
    private static volatile long completedKillFrames;
    private static Scenes active;

    private CommunicationEvidence() {}
    static void install() {
        if (ModuleEvidence.enabled()) ModuleEvidence.register(plan -> { active = new Scenes(plan); active.contribute(); });
    }
    static void close() {
        if (active != null) try { active.restore(); }
        catch (Exception error) { CommunicationModules.LOG.warn("Restoring communication evidence", error); }
        finally { active = null; }
    }
    static void soundFactor(SoundInstance sound, float factor) {
        if (ModuleEvidence.enabled() && sound == observedSound && Float.isNaN(firstFactor)) firstFactor = factor;
    }
    static void liveVolume(SoundInstance sound, float factor) {
        if (ModuleEvidence.enabled() && sound == observedSound) liveFactor = factor;
    }
    static void subtitleCapture(List<AudioSubtitles.Subtitle> subtitles) {
        if (ModuleEvidence.enabled()) subtitleTexts = subtitles.stream().map(AudioSubtitles.Subtitle::text)
                .filter(AudioSubtitlesBridge.NativeSubtitleText.class::isInstance)
                .map(text -> ((AudioSubtitlesBridge.NativeSubtitleText)text).value()).toList();
    }
    static void subtitleRender(AudioSubtitles.Layout layout) { if (ModuleEvidence.enabled()) subtitleLayout = layout; }
    static void titleRendered(String title) { if (ModuleEvidence.enabled()) renderedTitle = title; }
    static synchronized void killPlayback(Path file, Clip clip) {
        if (ModuleEvidence.enabled()) { completedKillFrames = 0; playedKillFile = file; playedKillClip = clip; }
    }
    static synchronized void killPlaybackStopped(Clip clip, long frames) {
        if (ModuleEvidence.enabled() && clip == playedKillClip) completedKillFrames = Math.max(completedKillFrames, frames);
    }
    static synchronized void killPlaybackFailed(Clip clip) {
        if (ModuleEvidence.enabled() && clip == playedKillClip) { playedKillClip = null; playedKillFile = null; completedKillFrames = 0; }
    }

    private static final class Scenes {
        private final ModuleEvidence.Plan plan;
        private final MinecraftClient client = CommunicationModules.CLIENT;
        private final List<ModuleEvidence.CheckedAction> cleanup = new ArrayList<>();
        private final List<ModuleBridge> modules = List.of(CommunicationModules.audio, CommunicationModules.actions,
                CommunicationModules.hotkeys, CommunicationModules.chat, CommunicationModules.screenshots,
                CommunicationModules.tooltips, CommunicationModules.sounds, CommunicationModules.kills,
                CommunicationModules.quickplay, CommunicationModules.nick, CommunicationModules.radio);
        private Path capturedScreenshot;
        private Path priorScreenshot;
        private long nextSound;
        private Text expectedSubtitle;
        private boolean adjustedLive;
        private int warmup;

        Scenes(ModuleEvidence.Plan plan) { this.plan = plan; }

        void contribute() {
            scene("communication-chat-history", List.of("chat"), "synthetic-local-chat-native-history",
                    "Locally seeded rich Text enters ChatHud; source timestamp and duplicate stacking transform native history. No transport.",
                    () -> {
                        var bridge = CommunicationModules.chat;
                        var saved = bridge.model.settings.saveOptions();
                        defer(() -> { bridge.model.settings.loadOptions(saved); bridge.changed(); bridge.model.worldChanged(); });
                        bridge.enabled(true); bridge.model.worldChanged();
                        var settings = bridge.model.settings;
                        settings.disableChat = false; settings.chatPingSound = false; settings.profanity = ChatSettings.Profanity.OFF;
                        settings.showSeconds = false; settings.stackMessages = true;
                        settings.stackMessagesTimeBased = false; bridge.changed();
                        settings.chatTimestamps = false;
                        client.inGameHud.getChatHud().addMessage(Text.literal("Communication evidence: duplicate line"));
                        client.inGameHud.getChatHud().addMessage(Text.literal("Communication evidence: duplicate line"));
                        settings.chatTimestamps = true;
                        client.inGameHud.getChatHud().addMessage(Text.literal("Communication evidence: timestamped local line")
                                .styled(style -> style.withColor(0x55ffff).withHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, Text.literal("Local rich text fixture")))));
                        client.setScreen(new ChatScreen(""));
                    }, () -> client.currentScreen instanceof ChatScreen,
                    () -> {
                        check("chat-native-stacked-history", history().stream().anyMatch(t -> t.getString().contains("duplicate line [x2]")),
                                "Native ChatHud contains the portable stacking suffix");
                        check("chat-native-replaced-duplicate", history().stream().filter(t -> t.getString().contains("duplicate line")).count() == 1,
                                "The previous seeded native history entry was replaced");
                        check("chat-native-timestamp", history().stream().anyMatch(t -> t.getString().contains("timestamped local line")
                                        && !t.getString().startsWith("Communication evidence:")), "The source timestamp prefix reached native history");
                        check("chat-native-rich-style", history().stream().filter(t -> t.getString().contains("timestamped local line"))
                                        .flatMap(t -> t.getSiblings().stream()).anyMatch(t -> t.getStyle().getHoverEvent() != null),
                                "The timestamp transformation preserved the actual native hover style");
                    });

            scene("communication-nickname-chat", List.of("nick-hider"), "synthetic-local-identity-native-chat",
                    "The actual session username in seeded native chat is replaced by the configured local alias. Apollo observation is not supplied.",
                    () -> {
                        var bridge = CommunicationModules.nick; var saved = bridge.save(); defer(() -> bridge.load(saved));
                        var chat = CommunicationModules.chat; var chatOptions = chat.model.settings.saveOptions();
                        defer(() -> { chat.model.settings.loadOptions(chatOptions); chat.changed(); });
                        chat.model.settings.disableChat = false; chat.model.settings.chatTimestamps = false;
                        chat.model.settings.stackMessages = false; chat.model.settings.chatPingSound = false;
                        chat.model.settings.profanity = ChatSettings.Profanity.OFF; chat.changed();
                        var settings = (NickHider.Settings)bridge.settings();
                        settings.hideRealName = true; settings.hideName = true; settings.hideOthersNames = false;
                        settings.ownName = "EvidenceSelf"; settings.useRealSkin = false;
                        bridge.changed(); bridge.enabled(true);
                        client.inGameHud.getChatHud().addMessage(Text.literal("Local identity: " + client.getSession().getUsername()));
                        client.setScreen(new ChatScreen(""));
                    }, () -> client.currentScreen instanceof ChatScreen,
                    () -> check("nick-native-chat-alias", history().stream().anyMatch(t -> t.getString().equals("Local identity: EvidenceSelf")),
                            "The native ChatHud mixin applied the recovered own-name alias"));

            scene("communication-local-title-action", List.of("auto-text-actions"), "synthetic-local-trigger-native-title",
                    "A local seeded trigger is cancelled before ChatHud insertion and the recovered action title is drawn through the HUD dispatcher.",
                    () -> {
                        var bridge = CommunicationModules.actions; var saved = bridge.save();
                        defer(() -> { bridge.model.reset(); bridge.load(saved); });
                        bridge.model.reset(); bridge.enabled(true);
                        var action = bridge.model.add(); action.triggerKey = "communication-evidence-trigger";
                        action.hideMessage = true; action.showTitleAction = true; action.titleText = "Local action matched";
                        renderedTitle = null;
                        client.setScreen(null);
                        client.inGameHud.getChatHud().addMessage(Text.literal(action.triggerKey));
                    }, () -> renderedTitle != null,
                    () -> {
                        check("action-title-native-render", "Local action matched".equals(renderedTitle), "The native canvas drew the source action title");
                        check("action-hide-native-cancel", history().stream().noneMatch(t -> t.getString().equals("communication-evidence-trigger")),
                                "ChatHud never inserted the hidden trigger; no chat sender is used by Auto Text Actions");
                    });

            var sent = new ArrayList<String>();
            scene("communication-hotkey-captured-sender", List.of("auto-text-hotkey"), "synthetic-key-captured-local-sender",
                    "The installed hotkey adapter dispatches a seeded F8 binding into a captured sender, then shows its local receipt. No message is sent.",
                    () -> {
                        var bridge = CommunicationModules.hotkeys; var saved = bridge.save(); defer(() -> bridge.load(saved));
                        bridge.model.resetBindings(); bridge.enabled(true); client.setScreen(null);
                        var entry = bridge.model.entries().getFirst();
                        entry.text = "Local hotkey captured"; entry.binding = new AutoTextHotkey.Binding("KEY_F8", false, false, false);
                        var sender = new AutoTextHotkey.Sender() {
                            public void chat(String message) { sent.add(message); CommunicationHooks.localMessage(Text.literal("Captured hotkey: " + message)); }
                            public void command(String command) { throw new AssertionError("Unexpected command: " + command); }
                        };
                        bridge.key("KEY_F8", true, sender); bridge.key("KEY_F8", false, sender);
                        client.setScreen(new ChatScreen(""));
                    }, () -> client.currentScreen instanceof ChatScreen,
                    () -> check("hotkey-captured-dispatch", sent.equals(List.of("Local hotkey captured")),
                            "The real adapter selected the binding and called only the captured sender"));

            screenshotScenes();
            audioScene(false);
            audioScene(true);
            tooltipScene();
            killSoundScene();
            if (!Files.isRegularFile(CommunicationModules.directory().resolve(dev.lunarmodules.modules.killsounds.KillPatterns.FILE_NAME)))
                plan.blocked("kill-sounds", "original server chat pattern catalog",
                        "kill-sound-chat-patterns.json is absent. Local preview/native vanilla hooks do not establish the missing original server patterns.");
            quickplayScene();

            radioScene();
            plan.blocked("radio", "original STYNGR station provider and original native presentation",
                    "Local typed audio/settings/controls are installed. STYNGR RPC/catalog/auth, remote covers, original Roboto metrics and offscreen marquee are absent; MISMATCH remains.");
            scene("communication-radio-unavailable", List.of("radio"), "external-service-unavailable",
                    "The actual Radio route explains its missing STYNGR service; this scene proves only the unavailable state.",
                    () -> client.setScreen(RadioBridge.unavailable(null)), () -> client.currentScreen instanceof CommunicationScreen,
                    () -> check("radio-explicit-blocker", ((CommunicationScreen)client.currentScreen).notice.contains("STYNGR"),
                            "Original provider is visibly unavailable; local playback is a separate explicit backend"));

            plan.scene("communication-restore", List.of(), "local-state-restoration", "Restore temporary communication options and stop only evidence audio.",
                    () -> { restore(); client.setScreen(null); }, () -> client.currentScreen == null,
                    () -> check("communication-evidence-transport-suppressed", CommunicationModules.networkSuppressed(), "Opt-in evidence cannot send chat or commands"));
        }

        private void screenshotScenes() {
            scene("communication-framebuffer-capture", List.of("screenshot"), "actual-framebuffer-local-png",
                    "The native screenshot interception reads the real framebuffer and writes a new source-composed PNG. Clipboard and remote options are off.",
                    () -> {
                        var bridge = CommunicationModules.screenshots; var saved = bridge.save(); defer(() -> bridge.load(saved));
                        bridge.enabled(true); bridge.model.settings.copyAutomatically = false;
                        bridge.model.settings.copyOption = false; bridge.model.settings.uploadOption = false; bridge.model.settings.tweetOption = false;
                        capturedScreenshot = null; priorScreenshot = bridge.latest(); warmup = 0; client.setScreen(null);
                    }, () -> {
                        if (++warmup == 4) {
                            check("screenshot-native-interception", CommunicationHooks.capture(client.runDirectory, client.getFramebuffer()),
                                    "The registered native capture entry cancelled vanilla capture and invoked Screenshot");
                        }
                        Path path = CommunicationModules.screenshots.latest();
                        if (warmup > 4 && path != null && !path.equals(priorScreenshot) && Files.isRegularFile(path)) capturedScreenshot = path;
                        return capturedScreenshot != null;
                    }, () -> {
                        var image = javax.imageio.ImageIO.read(capturedScreenshot.toFile());
                        check("screenshot-real-png", image != null && image.getWidth() == client.getFramebuffer().viewportWidth
                                        && image.getHeight() == client.getFramebuffer().viewportHeight,
                                "New native framebuffer PNG: " + capturedScreenshot);
                        check("screenshot-native-saved-actions", history().stream().anyMatch(t -> t.getString().contains("Saved screenshot")),
                                "Source saved-chat effects reached native chat; no upload/share/delete action ran");
                    });

            scene("communication-screenshot-unavailable-popup", List.of("screenshot"), "actual-local-capture-native-popup",
                    "The newly created PNG follows the recovered local command route into the explicit unavailable-service modal; no upload occurs.",
                    () -> {
                        if (capturedScreenshot == null) throw new IllegalStateException("The preceding real framebuffer capture failed");
                        var bridge = CommunicationModules.screenshots; var saved = bridge.save(); defer(() -> bridge.load(saved));
                        bridge.enabled(true);
                        check("screenshot-local-command-consumed", CommunicationModules.screenshots.command(Screenshot.COMMAND + " " + capturedScreenshot.getFileName()),
                                "Local screenshot command was handled before network transport");
                    }, () -> client.currentScreen instanceof CommunicationScreen screen && screen.notice.contains("authentication"),
                    () -> check("screenshot-popup-explicit-service-limit", ((CommunicationScreen)client.currentScreen).notice.contains("unavailable"),
                            "Actual native popup displays the external-service boundary"));
        }

        private void audioScene(boolean changer) {
            String id = changer ? "sound-changer" : "audio-subtitles";
            var playbackStarted = new long[1]; var unavailable = new boolean[1];
            scene("communication-" + id + "-native-audio", List.of(id), "actual-native-sound-and-subtitle",
                    changer ? "A real registered chest sound starts at 25%; its existing native source is changed to 60%. No synthetic engine is used."
                            : "A real registered chest sound notifies vanilla subtitles; audible native entries feed the recovered subtitle renderer.",
                    () -> {
                        boolean show = client.options.getShowSubtitles().getValue();
                        defer(() -> client.options.getShowSubtitles().setValue(show));
                        client.options.getShowSubtitles().setValue(true);
                        var savedAudio = CommunicationModules.audio.save(); defer(() -> CommunicationModules.audio.load(savedAudio));
                        PortableSettings.load(CommunicationModules.audio.model.settings, PortableSettings.save(new AudioSubtitles.Settings()));
                        CommunicationModules.audio.enabled(true);
                        float master = client.options.getSoundVolume(SoundCategory.MASTER), blocks = client.options.getSoundVolume(SoundCategory.BLOCKS);
                        defer(() -> { client.options.getSoundVolumeOption(SoundCategory.MASTER).setValue((double)master); client.options.getSoundVolumeOption(SoundCategory.BLOCKS).setValue((double)blocks); });
                        client.options.getSoundVolumeOption(SoundCategory.MASTER).setValue(.7); client.options.getSoundVolumeOption(SoundCategory.BLOCKS).setValue(.7);
                        subtitleTexts = List.of(); subtitleLayout = null; firstFactor = Float.NaN; liveFactor = Float.NaN;
                        var position = client.player.getPos();
                        observedSound = new PositionedSoundInstance(Identifier.of("minecraft:block.chest.open"), SoundCategory.BLOCKS,
                                .5f, 1, Random.create(12142026L), true, 0, SoundInstance.AttenuationType.LINEAR,
                                position.x + 1, position.y + 1, position.z, false);
                        SoundInstance fixture = observedSound;
                        defer(() -> { client.getSoundManager().stop(fixture); observedSound = null; });
                        var set = client.getSoundManager().get(fixture.getId());
                        if (set == null || set.getSubtitle() == null) throw new IllegalStateException("Native chest sound/subtitle resource is missing");
                        expectedSubtitle = set.getSubtitle(); adjustedLive = false; warmup = 0; nextSound = 0;
                        playbackStarted[0] = System.nanoTime();
                        if (changer) {
                            var bridge = CommunicationModules.sounds; bridge.enabled(true); bridge.initialize();
                            var location = SoundChanger.Location.parse(fixture.getId().toString());
                            int option = bridge.model.option(location);
                            defer(() -> { bridge.enabled(true); bridge.volume(location, option); });
                            bridge.volume(location, 25);
                        }
                        client.setScreen(null);
                    }, () -> {
                        if (unavailable[0]) return client.currentScreen instanceof CommunicationScreen;
                        if (++warmup < 4) return false;
                        long now = System.nanoTime();
                        if (nextSound == 0) {
                            client.getSoundManager().play(observedSound); nextSound = now;
                        }
                        if (changer && !adjustedLive && firstFactor == .25f && client.getSoundManager().isPlaying(observedSound)) {
                            CommunicationModules.sounds.volume(SoundChanger.Location.parse(observedSound.getId().toString()), 60); adjustedLive = true;
                            CommunicationHooks.localMessage(Text.literal("Native chest sound: started 25%, current source 60%"));
                        }
                        boolean ready = client.getSoundManager().isPlaying(observedSound) && (changer ? adjustedLive && Math.abs(liveFactor - .6f) < .0001f
                                : subtitleLayout != null && subtitleLayout.drawn() > 0
                                && subtitleTexts.stream().anyMatch(text -> text.equals(expectedSubtitle)));
                        if (!ready && System.nanoTime() - playbackStarted[0] > 8_000_000_000L) {
                            unavailable[0] = true;
                            plan.blocked(id, "native sound playback / required hook observations", "Native playback/subtitle/factor observations were not obtained within eight seconds; audio device, resources and hook application require investigation.");
                            client.setScreen(new CommunicationScreen(null, "Native audio evidence blocked") {
                                protected void init() { begin(); notice = "Native playback observations unavailable; inspect sound device, resources and required hooks."; done(); }
                            });
                            return false;
                        }
                        return ready;
                    }, () -> {
                        if (unavailable[0]) {
                            check(id + "-native-audio-blocker", ((CommunicationScreen)client.currentScreen).notice.contains("unavailable"),
                                    "Missing native playback observations are displayed and block coverage; no successful audio is claimed"); return;
                        }
                        check(id + "-native-playing", client.getSoundManager().isPlaying(observedSound), "Native SoundManager owns a playing source");
                        if (changer) {
                            check("soundchanger-initial-native-factor", firstFactor == .25f, "The real SoundSystem playback volume hook observed the configured 25% factor");
                            check("soundchanger-existing-source-updated", Math.abs(liveFactor - .6f) < .0001f,
                                    "The existing source accepted setVolume through Channel.SourceManager.run");
                        } else check("subtitle-native-capture-and-render", subtitleLayout.drawn() > 0
                                        && subtitleTexts.stream().anyMatch(text -> text.equals(expectedSubtitle)),
                                "The native audible entry and the actual portable HUD render both contain " + expectedSubtitle.getString());
                    });
        }

        private void tooltipScene() {
            var scrolled = new boolean[1];
            scene("communication-long-item-tooltip", List.of("scrollable-tooltips"), "seeded-local-item-native-tooltip",
                    "A real local ItemStack with 70 lore lines is drawn by a native container screen; wheel input removes the first line through the installed tooltip hook.",
                    () -> {
                        var bridge = CommunicationModules.tooltips; var saved = bridge.save(); defer(() -> { bridge.load(saved); bridge.model.resetController(); });
                        bridge.enabled(true); bridge.model.settings().setLineShiftMode(true); bridge.model.settings().tooltipScale = .75f;
                        bridge.model.settings().verticalKeybind = false;
                        bridge.model.settings().horizontalScrollingKey = "KEY_NONE"; bridge.model.settings().scaleScrollingKey = "KEY_NONE";
                        var inventory = new SimpleInventory(27); var item = new ItemStack(Items.BOOK);
                        item.set(DataComponentTypes.CUSTOM_NAME, Text.literal("Communication long tooltip"));
                        var lore = new ArrayList<Text>(); for (int i = 1; i <= 70; i++) lore.add(Text.literal("Local lore " + i + ": native tooltip fixture"));
                        item.set(DataComponentTypes.LORE, new LoreComponent(lore)); inventory.setStack(0, item);
                        var handler = GenericContainerScreenHandler.createGeneric9x3(0, client.player.getInventory(), inventory);
                        client.setScreen(new GenericContainerScreen(handler, client.player.getInventory(), Text.literal("Local tooltip fixture")) {
                            public void render(DrawContext draw, int mouseX, int mouseY, float delta) {
                                super.render(draw, (width - 176) / 2 + 16, (height - 168) / 2 + 26, delta);
                            }
                        });
                        scrolled[0] = false;
                    }, () -> {
                        var model = CommunicationModules.tooltips.model;
                        if (model.rendered() && !scrolled[0]) { CommunicationModules.wheel(-1); scrolled[0] = true; return false; }
                        return scrolled[0] && model.lineOffset() == 1 && model.rendered();
                    }, () -> {
                        check("tooltip-native-lines-and-wheel", CommunicationModules.tooltips.model.lineOffset() == 1,
                                "Native hovered stack identity survived consecutive renders and wheel input advanced its line offset");
                        check("tooltip-native-compositor", CommunicationModules.tooltips.scale() == .75f
                                        && CommunicationModules.tooltips.model.bounds().height() > client.getWindow().getScaledHeight(),
                                "The actual native tooltip compositor consumed source scale and long-item geometry");
                    });
        }

        private void killSoundScene() {
            var fixture = new Path[1]; var playedFrames = new long[1];
            scene("communication-kill-sound-local-preview", List.of("kill-sounds"), "synthetic-pcm-wav-real-local-playback",
                    "A new 0.5-second PCM WAV fixture runs through the real file catalog, Preview button and Java Sound device. No original bundled audio is claimed.",
                    () -> {
                        var bridge = CommunicationModules.kills; var saved = bridge.save();
                        defer(() -> bridge.load(saved));
                        fixture[0] = Files.createTempFile(bridge.model.directory(), "communication-evidence-", ".wav");
                        Path owned = fixture[0]; defer(() -> Files.deleteIfExists(owned));
                        Files.write(owned, pcmFixture());
                        bridge.model.refresh(); var settings = bridge.model.settings(KillSounds.Type.PLAYER_KILL);
                        settings.fileName(owned.getFileName().toString()); settings.volume(100);
                        playedKillFile = null; playedKillClip = null; completedKillFrames = 0;
                        defer(() -> { if (playedKillClip != null) playedKillClip.close(); });
                        client.setScreen(bridge.screen(null));
                        button("Preview").onPress();
                        if (!owned.equals(playedKillFile)) plan.blocked("kill-sounds", "actual local audio playback",
                                "The real Java Sound preview failed; see native Preview notice and decoder/device log. No successful playback is claimed.");
                    }, () -> {
                        if (playedKillClip != null && playedKillClip.isOpen()) playedFrames[0] = Math.max(playedFrames[0], playedKillClip.getLongFramePosition());
                        playedFrames[0] = Math.max(playedFrames[0], completedKillFrames);
                        return client.currentScreen instanceof CommunicationScreen && (playedKillClip == null || playedFrames[0] > 0);
                    },
                    () -> {
                        if (fixture[0].equals(playedKillFile)) check("kill-sound-real-file-playback", playedFrames[0] > 0,
                                "Java Sound played " + playedFrames[0] + " actual device frames from the newly created WAV: " + playedKillFile);
                        else check("kill-sound-device-blocker-visible", ((CommunicationScreen)client.currentScreen).notice.contains("No playable file"),
                                "Decoder/device failure is visible and explicitly blocks playback coverage");
                    });
        }

        private void quickplayScene() {
            scene("communication-quickplay-catalog-route", List.of("quickplay"), "local-catalog-native-menu-no-transport",
                    "The native catalog-load button opens real supplied games when available, otherwise reports the missing recovered catalog. Commands remain suppressed.",
                    () -> {
                        var bridge = CommunicationModules.quickplay; var saved = bridge.save(); defer(() -> bridge.load(saved));
                        client.setScreen(CommunicationModules.quickplay.screen(null)); button("Load once / open game catalog").onPress();
                        var games = CommunicationModules.quickplay.model.games();
                        if (games == null || games.isEmpty()) plan.blocked("quickplay", "recovered game and mode catalog",
                                "hypixel/quickplay.json is absent or invalid; no game data or successful queue command is fabricated.");
                    }, () -> client.currentScreen instanceof CommunicationScreen,
                    () -> {
                        var games = CommunicationModules.quickplay.model.games();
                        check("quickplay-native-catalog-result", games != null && !games.isEmpty()
                                        || !((CommunicationScreen)client.currentScreen).notice.isBlank(),
                                "Actual native catalog action returned a menu or an explicit data blocker");
                    });
        }

        private void radioScene() {
            var fixture = new Path[1]; var before = new long[1]; var unavailable = new boolean[1]; var controlsExercised = new boolean[1];
            scene("communication-radio-local-station", List.of("radio"), "synthetic-pcm-wav-real-radio-station",
                    "An explicitly selected new local WAV exercises the real typed Radio connection, native audio, polling and source HUD painter. No external stream is opened.",
                    () -> {
                        var bridge = CommunicationModules.radio; var saved = bridge.save();
                        int volume = bridge.model.settings.volume; boolean muted = bridge.model.settings.muteRadio;
                        defer(() -> { bridge.local.stop(); bridge.load(saved); bridge.model.setVolume(volume); bridge.model.setMuted(muted); });
                        fixture[0] = Files.createTempFile(Files.createDirectories(CommunicationModules.directory()), "radio-evidence-", ".wav");
                        Path owned = fixture[0]; defer(() -> { bridge.local.stop(); Files.deleteIfExists(owned); });
                        // A 0.5-second PCM segment repeated into a longer valid WAV keeps playback alive through framebuffer settling.
                        byte[] segment = pcmFixture(); int dataSize = (segment.length - 44) * 40;
                        var wav = ByteBuffer.allocate(44 + dataSize).order(ByteOrder.LITTLE_ENDIAN);
                        wav.put(segment, 0, 44); wav.putInt(4, 36 + dataSize); wav.putInt(40, dataSize);
                        for (int i = 0; i < 40; i++) wav.put(segment, 44, segment.length - 44);
                        Files.write(owned, wav.array());
                        bridge.enabled(true); bridge.model.settings.showCoverArt = true; bridge.model.settings.showWhenNothingPlaying = true;
                        bridge.model.hud.x = 12; bridge.model.hud.y = 12; bridge.model.hud.scale = 1; bridge.model.hud.anchor = Anchor.TOP_LEFT;
                        bridge.model.hud.background = true; bridge.model.backgroundSizeChanged(140, 60);
                        bridge.model.setVolume(35); bridge.model.setMuted(false);
                        before[0] = bridge.local.startedStreams();
                        bridge.stations.clear(); bridge.stations.add(new LocalRadioConnection.Station("Local Radio PCM evidence", owned.toString()));
                        client.setScreen(bridge.screen(null)); button("Play selected").onPress();
                        client.setScreen(null);
                    }, () -> {
                        var bridge = CommunicationModules.radio;
                        if (bridge.local.status().startsWith("Playback unavailable:") && !unavailable[0]) {
                            unavailable[0] = true;
                            plan.blocked("radio", "local audio device/decoder", bridge.local.status());
                            client.setScreen(bridge.screen(null));
                        }
                        if (unavailable[0]) return client.currentScreen instanceof CommunicationScreen;
                        boolean playing = bridge.local.startedStreams() > before[0] && bridge.local.playedFrames() > 0 && bridge.model.playing() && bridge.lastRender != null;
                        if (playing && !controlsExercised[0]) {
                            bridge.model.muteKey(); check("radio-source-mute-request", bridge.model.controls().muted(), "Recovered mute callback reached the local backend");
                            bridge.model.playPauseKey(); check("radio-source-pause-request", bridge.local.paused(), "Recovered play/pause callback stopped the native audio line");
                            bridge.model.playPauseKey(); bridge.model.muteKey();
                            bridge.model.settings.skipTrackKeybind = "KEY_F7"; bridge.key("KEY_F7");
                            controlsExercised[0] = true; return false;
                        }
                        return playing && controlsExercised[0] && bridge.local.startedStreams() > before[0] + 1;
                    }, () -> {
                        var bridge = CommunicationModules.radio;
                        if (unavailable[0]) {
                            check("radio-local-audio-blocker-visible", ((CommunicationScreen)client.currentScreen).notice.startsWith("Playback unavailable:"),
                                    "The actual audio device/decoder failure is displayed and recorded as a coverage blocker"); return;
                        }
                        check("radio-real-local-stream", bridge.local.startedStreams() > before[0] + 1 && bridge.local.playedFrames() > 0 && bridge.local.open(),
                                "A real SourceDataLine played the generated local WAV and the native skip binding opened it again");
                        check("radio-source-painter", bridge.lastRender != null && bridge.model.track().title().equals("Local Radio PCM evidence"),
                                "The recovered Radio painter rendered the track supplied by its actual typed audio connection");
                    });
        }

        private void scene(String id, List<String> ids, String provenance, String description,
                           ModuleEvidence.CheckedAction enter, BooleanSupplier ready, ModuleEvidence.CheckedAction verify) {
            plan.scene(id, ids, provenance, description, () -> { prepare(); enter.run(); }, ready, verify);
        }
        private void prepare() throws Exception {
            restore();
            if (!client.isIntegratedServerRunning() || client.player == null) throw new IllegalStateException("Communication evidence requires the harness integrated world");
            if (CommunicationModules.smoke()) throw new IllegalStateException("Communication behavior evidence requires smoke suppression to be off");
            if (CommunicationModules.chat.model.hidden()) {
                CommunicationModules.chat.model.visibilityKey(); defer(CommunicationModules.chat.model::visibilityKey);
            }
            for (var bridge : modules) {
                boolean enabled = bridge.enabled(); defer(() -> bridge.enabled(enabled)); bridge.enabled(false);
            }
            boolean hidden = client.options.hudHidden; defer(() -> client.options.hudHidden = hidden); client.options.hudHidden = false;
        }
        private void defer(ModuleEvidence.CheckedAction action) { cleanup.add(action); }
        private void restore() throws Exception {
            Exception failure = null;
            for (int i = cleanup.size() - 1; i >= 0; i--) try { cleanup.get(i).run(); }
            catch (Exception error) { if (failure == null) failure = error; else failure.addSuppressed(error); }
            cleanup.clear(); if (failure != null) throw failure;
        }
        private List<Text> history() { return ((ChatHudAccess)client.inGameHud.getChatHud()).communication$messages().stream().map(line -> line.content()).toList(); }
        private ButtonWidget button(String prefix) {
            return client.currentScreen.children().stream().filter(ButtonWidget.class::isInstance).map(ButtonWidget.class::cast)
                    .filter(button -> button.getMessage().getString().startsWith(prefix)).findFirst().orElseThrow();
        }
        private void check(String id, boolean value, String detail) { plan.assertThat(id, value, detail); }
    }

    private static byte[] pcmFixture() {
        int samples = 11025, rate = 22050;
        var wave = ByteBuffer.allocate(44 + samples * 2).order(ByteOrder.LITTLE_ENDIAN);
        wave.put(new byte[]{'R','I','F','F'}).putInt(36 + samples * 2).put(new byte[]{'W','A','V','E','f','m','t',' '});
        wave.putInt(16).putShort((short)1).putShort((short)1).putInt(rate).putInt(rate * 2).putShort((short)2).putShort((short)16);
        wave.put(new byte[]{'d','a','t','a'}).putInt(samples * 2);
        for (int i = 0; i < samples; i++) {
            double envelope = Math.min(1, Math.min(i / 220.0, (samples - i) / 220.0));
            wave.putShort((short)(Math.sin(2 * Math.PI * 330 * i / rate) * 4000 * envelope));
        }
        return wave.array();
    }
}
