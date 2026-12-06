package dev.lunarmodules.modules.stopwatch;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.TextAlignment;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/** Source fixtures are cited beside each group; no Lunar/client classes are loaded. */
public final class StopwatchModuleTest {
    private static int checks;
    private static final DurationFormatter FORMAT = DurationFormatter.PORTABLE;
    private static final StopwatchModule.TranslationProvider TR = (key, values) ->
        key + (values.length == 0 ? "" : ":" + values[0]);

    public static void main(String[] args) throws Exception {
        timers(); stopwatches(); keys(); completionAndTitles(); persistence(); rendering(); formats(); geometry();
        System.out.println("StopwatchModuleTest: " + checks + " checks passed");
    }

    private static void timers() {
        // C_03216 constructor, factories m_16847..49 and clocks m_16835..46.
        StopwatchModule module = new StopwatchModule();
        eq(module.settings().enabled, false); eq(module.timers().size(), 0);
        Timer timer = module.addTimer(12);
        eq(timer.id(), "STOPWATCH_TIMER_12"); eq(timer.settings().timerName, "New Timer");
        eq(timer.settings().minutes(), 1); eq(timer.settings().hours(), 0); eq(timer.settings().seconds(), 0);
        eq(timer.configuredDuration(), 60000L); eq(timer.hideWhenStopped(), true);
        eq(timer.settings().startStopTimerKey, StopwatchModule.KeyBind.NONE);
        eq(timer.settings().pauseTimerKey, StopwatchModule.KeyBind.NONE);
        eq(timer.settings().hud.enabled, true); eq(timer.settings().hud.staticBackgroundWidth, false);
        near(timer.settings().hud.x, -10); near(timer.settings().hud.y, 30);
        eq(timer.settings().hud.anchor, Anchor.TOP_RIGHT);
        eq(timer.lines(100, false, Locale.ROOT, FORMAT), null);
        eq(timer.lines(100, true, Locale.ROOT, FORMAT), List.of("0:01:00", "New Timer"));
        timer.start(1000); eq(timer.running(), true); eq(timer.remaining(1001), 59999L);
        eq(timer.lines(1001, true, Locale.ROOT, FORMAT), List.of("0:00:59"));
        timer.pause(2000); eq(timer.paused(), true); eq(timer.remaining(99999), 59000L);
        eq(timer.finished(99999), false);
        timer.togglePause(5000); eq(timer.paused(), false); eq(timer.remaining(5000), 59000L);
        timer.suspend(6000); eq(timer.running(), false); eq(timer.savedRemaining(), 58000L);
        eq(timer.lines(6000, true, Locale.ROOT, FORMAT), List.of("0:00:58", "New Timer"));
        timer.resumeSaved(10000); eq(timer.remaining(10000), 58000L); eq(timer.savedRemaining(), 0L);
        timer.pause(11000); timer.stop(); eq(timer.paused(), true); eq(timer.remaining(12000), 0L);
        timer.start(12000); eq(timer.paused(), false); eq(timer.remaining(12000), 60000L);
        timer.clear(); eq(timer.running(), false); eq(timer.paused(), false); eq(timer.savedRemaining(), 0L);
        timer.settings().minutes(0); eq(timer.configuredDuration(), 1000L);
        timer.start(100); eq(timer.finished(1099), false); eq(timer.finished(1100), true);
        eq(timer.remaining(99999), 0L);
        timer.suspend(99999); timer.resumeSaved(200000); eq(timer.remaining(200000), 1000L);
        timer.settings().hours(99); timer.settings().minutes(99); timer.settings().seconds(-1);
        eq(timer.settings().hours(), 23); eq(timer.settings().minutes(), 59); eq(timer.settings().seconds(), 0);
        timer.settings().hours(0); timer.settings().minutes(0);
        timer.start(-1000); eq(timer.running(), false); // zero end timestamp is the source's stopped sentinel
        timer.start(Long.MAX_VALUE); eq(timer.running(), true); eq(timer.finished(Long.MAX_VALUE), true);
        timer.configure("Server", 0, 0, 0, false, null, null, false, true, false);
        timer.clear(); eq(timer.lines(0, false, Locale.ROOT, FORMAT), List.of("0:00:01"));
        timer.startStopKey(0, false, true); eq(timer.running(), false); // server-owned controls locked
        Timer duplicate = module.addTimer(12); eq(module.timers().size(), 1);
        eq(module.timers().get(timer.id()), timer); eq(duplicate == timer, false);
        eq(module.takeSaveRequests(), 2);
        for (int i = 1; i <= 10; i++) module.addTimer(i + 100);
        Timer tenth = module.timers().get("STOPWATCH_TIMER_110");
        near(tenth.settings().hud.x, -66); near(tenth.settings().hud.y, 30);
    }

    private static void stopwatches() {
        // C_03217.m_16861 and m_16863..66; calls are intentionally not guarded inside helpers.
        StopwatchModule module = new StopwatchModule();
        RunningStopwatch sw = module.addStopwatch(42);
        eq(sw.id(), "STOPWATCH_42"); eq(sw.settings().stopwatchName, "New Stopwatch");
        eq(sw.settings().resetEveryStart, true); eq(sw.hideWhenStopped(), false);
        near(sw.settings().hud.x, 10); near(sw.settings().hud.y, 30);
        eq(sw.lines(0, false, Locale.ROOT, FORMAT), List.of("0:00:00"));
        eq(sw.lines(0, true, Locale.ROOT, FORMAT), List.of("0:00:00", "New Stopwatch"));
        sw.start(1000); eq(sw.elapsed(2500), 1500L); sw.stop(3000); eq(sw.elapsed(9999), 2000L);
        sw.start(10000); eq(sw.elapsed(11000), 1000L); sw.stop(12000);
        sw.settings().resetEveryStart = false;
        sw.start(20000); eq(sw.elapsed(20500), 2500L); sw.stop(21000); eq(sw.elapsed(90000), 3000L);
        sw.stop(22000); eq(sw.elapsed(90000), 5000L); // repeated stop adds against the same start timestamp
        sw.reset(); eq(sw.elapsed(90000), 0L); sw.stop(100); eq(sw.elapsed(100), 101L);
        sw.reset(); sw.start(1000); eq(sw.elapsed(500), -500L);
        eq(sw.lines(500, false, Locale.ROOT, FORMAT), List.of("0:00:00"));
        sw.configure("hidden", false, null, false, true); sw.stop(2000);
        eq(sw.lines(2000, false, Locale.ROOT, FORMAT), null);
        eq(sw.lines(2000, true, Locale.ROOT, FORMAT), List.of("0:00:01", "hidden"));
        sw.setEnabled(false); eq(sw.elapsed(3000), 0L); eq(sw.running(), false);
        sw.setEnabled(true); sw.start(100); module.setEnabled(false); eq(sw.running(), false);
        eq(sw.elapsed(1000), 0L); eq(sw.settings().hud.enabled, true);
        module.removeStopwatch(sw.id()); eq(sw.removed(), true); eq(module.stopwatches().size(), 0);
    }

    private static void keys() {
        // C_02706/C_02690 dispatch and the helper constructors' callback gates.
        StopwatchModule module = new StopwatchModule(); module.setEnabled(true);
        Timer timer = module.addTimer(1); RunningStopwatch sw = module.addStopwatch(2);
        timer.settings().startStopTimerKey = new StopwatchModule.KeyBind("KEY_U", true, false, false);
        timer.settings().pauseTimerKey = new StopwatchModule.KeyBind("KEY_P", false, false, false);
        sw.settings().stopwatchKeybind = new StopwatchModule.KeyBind("KEY_U", true, false, false);
        State state = new State();
        module.key(key("KEY_U", true, false, false), 100, state); eq(timer.running(), false); eq(sw.running(), false);
        module.key(key("KEY_U", true, true, true), 100, state); eq(timer.running(), false);
        module.key(key("KEY_U", false, true, false), 100, state); eq(timer.running(), false);
        module.key(new StopwatchModule.KeyInput("KEY_U", true, true, true, true, false), 100, state);
        eq(timer.running(), true); eq(sw.running(), true); // extra modifiers are accepted by dispatch
        state.overridden = true;
        module.key(key("KEY_P", true, false, false), 200, state); eq(timer.paused(), false);
        module.key(key("KEY_U", true, true, false), 200, state); eq(sw.running(), true);
        state.overridden = false; state.enabled = false;
        module.key(key("KEY_P", true, false, false), 200, state); eq(timer.paused(), true);
        module.key(key("KEY_U", true, true, false), 200, state); eq(timer.running(), true); eq(sw.running(), true);
        state.enabled = true;
        module.key(key("KEY_U", true, true, false), 300, state); eq(timer.running(), false); eq(sw.running(), false);
        module.key(key("KEY_U", true, true, false), 400, state); eq(timer.running(), true); eq(sw.running(), true);
        module.removeTimer(timer.id()); module.key(key("KEY_U", true, true, false), 500, state);
        eq(timer.running(), true); eq(timer.removed(), true);
    }

    private static void completionAndTitles() {
        // Stopwatch2.m_16814 + constructor tick lambda: effects, trim/dedup, 60..0 ticks, queue-only clear.
        StopwatchModule module = new StopwatchModule(); module.setEnabled(true);
        Timer a = module.addTimer(1), b = module.addTimer(2), c = module.addTimer(3);
        for (Timer timer : List.of(a,b,c)) { timer.settings().minutes(0); timer.start(100); }
        a.settings().showTitleAction = true; a.settings().titleText = "  Alpha  ";
        a.settings().loopOnEnd = true; a.settings().playSound = true;
        a.settings().desktopNotification = true; a.settings().ingameNotification = true;
        b.settings().showTitleAction = true; b.settings().titleText = "Alpha";
        c.settings().showTitleAction = true; c.settings().titleText = "Beta";
        eq(module.tick(input(1099, true, false), TR, true), List.of());
        List<StopwatchModule.Effect> effects = module.tick(input(1100, true, false), TR, true);
        eq(effects.stream().map(StopwatchModule.Effect::kind).toList(), List.of(StopwatchModule.EffectKind.SOUND,
            StopwatchModule.EffectKind.DESKTOP_NOTIFICATION, StopwatchModule.EffectKind.INGAME_NOTIFICATION));
        eq(effects.get(1).title(), "notificationTitle");
        eq(effects.get(1).description(), "notificationDescription:New Timer");
        eq(effects.get(0).soundId(true), "minecraft:random.orb");
        eq(effects.get(0).soundId(false), "minecraft:entity.experience_orb.pickup");
        eq(a.remaining(1100), 1000L); eq(a.running(), true); eq(b.running(), false);
        eq(module.titleState().ampersandText(), "Alpha"); eq(module.titleState().remainingTicks(), 60);
        eq(module.queuedTitles(), List.of("Beta")); a.stop();
        for (int i = 0; i < 60; i++) module.tick(input(1101, true, false), TR, true);
        eq(module.titleState().remainingTicks(), 0); eq(module.titleState().ampersandText(), "Alpha");
        module.tick(input(1101, true, false), TR, true);
        eq(module.titleState().ampersandText(), "Beta"); eq(module.titleState().remainingTicks(), 60);
        module.tick(input(1101, false, false), TR, true);
        eq(module.titleState().remainingTicks(), 59); // player disappearance doesn't clear an empty pending queue
        a.start(2000); eq(module.tick(input(3000, false, false), TR, false).size(), 1);
        eq(module.titleState(), null); eq(module.queuedTitles(), List.of());
        a.stop(); a.settings().showTitleAction = true; a.settings().titleText = "   "; a.start(4000);
        module.tick(input(5000, true, false), TR, false); eq(module.titleState(), null); a.stop();
    }

    private static void persistence() {
        // Stopwatch2.m_16816..17, C_04285, C_04309.load, C_02712 defaults and C_02774 v16 migration.
        StopwatchModule module = new StopwatchModule(); module.setEnabled(true);
        Timer timer = module.addTimer(7); RunningStopwatch sw = module.addStopwatch(8);
        timer.settings().timerName = "Tea"; timer.settings().hud.textColor = 0xff123456;
        timer.settings().pauseTimerKey = new StopwatchModule.KeyBind("KEY_P", false, true, false);
        sw.settings().resetEveryStart = false;
        timer.configure("Tea", 0, 1, 2, true, "s.S", "Done", true, true, false);
        timer.start(100); timer.pause(200); sw.start(100);
        Timer ephemeral = module.createTimer("SERVER_TIMER", true, false); module.add(ephemeral);
        Map<String, Object> saved = module.save();
        eq(saved.get("timers"), List.of("STOPWATCH_TIMER_7"));
        eq(saved.get("stopwatches"), List.of("STOPWATCH_8")); eq(saved.containsKey("SERVER_TIMER"), false);
        String printed = saved.toString(); eq(printed.contains("pausedAt"), false); eq(printed.contains("startTime"), false);
        StopwatchModule loaded = new StopwatchModule(); loaded.load(saved);
        Timer lt = loaded.timers().get(timer.id()); RunningStopwatch ls = loaded.stopwatches().get(sw.id());
        eq(lt.settings().timerName, "Tea"); eq(lt.settings().minutes(), 1); eq(lt.settings().seconds(), 2);
        eq(lt.settings().hud.textColor, 0xff123456); eq(lt.settings().pauseTimerKey, timer.settings().pauseTimerKey);
        eq(lt.running(), false); eq(lt.paused(), false); eq(lt.hideWhenStopped(), true); eq(lt.serverOverride(), false);
        eq(ls.running(), false); eq(ls.elapsed(9999), 0L); eq(ls.settings().resetEveryStart, false);
        eq(loaded.save(), saved);
        final int[] resets = {0}; loaded.onReset(() -> resets[0]++);
        loaded.load(Map.of("version",26, "enabled",true, "timers",List.of("T","T"), "stopwatches",List.of("S")));
        eq(resets[0], 1); eq(lt.removed(), true); eq(ls.removed(), true); eq(loaded.timers().size(), 1);
        lt = loaded.timers().get("T"); eq(lt.settings().minutes(), 0); eq(lt.configuredDuration(), 1000L);
        near(lt.settings().hud.x, 0); near(lt.settings().hud.y, 0); eq(lt.settings().hud.anchor, Anchor.TOP_RIGHT);
        StopwatchModule legacy = new StopwatchModule();
        Map<String, Object> old = new LinkedHashMap<>(); old.put("version",15); old.put("enabled",true);
        old.put("options", Map.of("resetEveryStart",false)); old.put("x",12f); old.put("y",34f);
        legacy.load(old); eq(legacy.migrated(), true); eq(old.containsKey("stopwatches"), false);
        RunningStopwatch migrated = legacy.stopwatches().get("MIGRATED_STOPWATCH");
        eq(migrated.settings().stopwatchName, "Stopwatch");
        eq(migrated.settings().timeDisplayOption, TimeDisplay.STOPWATCH);
        eq(migrated.settings().stopwatchKeybind.value(), "KEY_U"); near(migrated.settings().hud.x, 12);
        eq(migrated.settings().resetEveryStart, false);
        StopwatchModule noOptions = new StopwatchModule(); noOptions.load(Map.of("version",15));
        eq(noOptions.stopwatches().get("MIGRATED_STOPWATCH").settings().stopwatchName, "New Stopwatch");
        unsupported(() -> noOptions.load(Map.of("version",14)));
        unsupported(() -> noOptions.load(Map.of("version",26,"stopwatches",List.of("C"),"C",
            Map.of("options",Map.of("textColor",Map.of("chroma",true))))));
        loaded.reset(); eq(resets[0], 2); eq(loaded.timers().size(),0); eq(loaded.stopwatches().size(),0);
        eq(loaded.titleState(),null); eq(loaded.takeSaveRequests(), 1);
        StopwatchModule factory = new StopwatchModule();
        Timer disabled = factory.createTimer("DISABLED_FACTORY", false, true); factory.add(disabled);
        @SuppressWarnings("unchecked") Map<String,Object> factoryChild=(Map<String,Object>)factory.save().get(disabled.id());
        eq(factoryChild.containsKey("enabled"),false); // C_04293 default is captured from the constructor
        disabled.setEnabled(true);
        @SuppressWarnings("unchecked") Map<String,Object> changedChild=(Map<String,Object>)factory.save().get(disabled.id());
        eq(changedChild.get("enabled"),true);
        // Range codecs reject out-of-range imports; direct numeric setters clamp instead.
        StopwatchModule ranges = new StopwatchModule();
        ranges.load(Map.of("version",26,"timers",List.of("R"),"R",Map.of("options",
            Map.of("hours",24,"minutes",60,"seconds",-1,"scale",9,"backgroundWidth",121,
                "backgroundHeight",9,"borderThickness",4))));
        Timer ranged = ranges.timers().get("R");
        eq(ranged.settings().hours(),0); eq(ranged.settings().minutes(),1); eq(ranged.settings().seconds(),0);
        near(ranged.settings().hud.scale,1); eq(ranged.settings().hud.backgroundWidth,56);
        eq(ranged.settings().hud.backgroundHeight,18); near(ranged.settings().hud.borderThickness,0.5f);
        ranges.load(Map.of("version",26,"timers",List.of("R")));
        eq(ranges.timers().get("R").settings().minutes(),0); // absent restores declared default
    }

    private static void rendering() {
        // C_04338 iterable layout differs from scalar baseline; C_03194.m_16476 title geometry.
        StopwatchModule module = new StopwatchModule(); Timer timer = module.addTimer(1);
        RunningStopwatch sw = module.addStopwatch(2); RecordingCanvas canvas = new RecordingCanvas(); State state = new State();
        eq(module.render(canvas,input(0,true,false),state,320,240),List.of());
        var preview = module.render(canvas,input(0,true,true),state,320,240);
        eq(preview.size(),2); eq(preview.get(0).layout().rows().size(),2);
        var tl = preview.get(0).layout(); near(tl.placement().width(),62); near(tl.placement().height(),18);
        near(tl.placement().x(),308); near(tl.placement().y(),32);
        near(module.render(canvas,input(0,true,true),state,320,240).get(0).layout().placement().x(),246);
        near(tl.rows().get(0).y(),0); near(tl.rows().get(1).y(),10);
        module.setEnabled(true); canvas.draws.clear();
        var live = module.render(canvas,input(0,true,false),state,320,240);
        eq(live.size(),1); eq(live.get(0).id(),sw.id()); // stopped countdown hidden; stopped stopwatch visible
        timer.start(0); canvas.draws.clear();
        live = module.render(canvas,input(0,true,false),state,320,240);
        eq(live.size(),2); eq(live.get(0).layout().rows().size(),1); near(live.get(0).layout().rows().get(0).y(),5);
        near(live.get(0).layout().placement().x(),246); near(live.get(0).layout().placement().width(),50);
        near(module.render(canvas,input(0,true,false),state,320,240).get(0).layout().placement().x(),258);
        timer.settings().hud.staticBackgroundHeight = false;
        near(module.render(canvas,input(0,true,true),state,320,240).get(0).layout().placement().height(),18);
        timer.stop(); near(module.render(canvas,input(0,true,true),state,320,240).get(0).layout().placement().height(),28);
        sw.settings().hud.background = false; canvas.draws.clear();
        module.render(canvas,input(0,true,false),state,320,240);
        eq(canvas.draws.stream().map(Draw::text).toList(),List.of("[","0:00:00","]"));
        timer.settings().minutes(0); timer.settings().showTitleAction=true; timer.settings().titleText="Hello";
        timer.start(0); module.tick(input(1000,true,false),TR,true);
        var ti = new StopwatchModule.TitleRenderInput(0,false,1,null);
        eq(module.renderTitle(canvas,s -> s,ti,320,240),false); // first frame at 60 has zero alpha
        canvas.draws.clear();
        eq(module.renderTitle(canvas,s -> s,new StopwatchModule.TitleRenderInput(0.5f,false,1,null),320,240),true);
        near(canvas.lastScale,4); near(canvas.lastX,40); near(canvas.lastY,30);
        Draw draw=canvas.draws.get(0); near(draw.x(),-15); near(draw.y(),-8.75f); eq(draw.color()>>>24,12);
        module.tick(input(1001,true,false),TR,true); canvas.draws.clear();
        module.renderTitle(canvas,s -> s,ti,320,240); eq(canvas.draws.get(0).color()>>>24,25);
        module.renderTitle(canvas,s -> s,new StopwatchModule.TitleRenderInput(0,true,1.5f,0xff00ff00),320,240);
        near(canvas.lastScale,6); eq(canvas.draws.get(canvas.draws.size()-1).color()&0xffffff,0x00ff00);
        module.renderTitle(canvas,new StopwatchModule.TitleTextProvider() {
            public String fromAmpersand(String text) { return text; }
            public int rootColor(String text) { return 0xff0000; }
        },ti,320,240);
        eq(canvas.draws.get(canvas.draws.size()-1).color()&0xffffff,0xff0000);
        for (int i=0;i<49;i++) module.tick(input(1001,true,false),TR,true);
        eq(module.titleState().remainingTicks(),10); canvas.draws.clear();
        module.renderTitle(canvas,s -> s,ti,320,240); eq(canvas.draws.get(0).color()>>>24,255);
        for (int i=0;i<9;i++) module.tick(input(1001,true,false),TR,true);
        canvas.draws.clear(); module.renderTitle(canvas,s -> s,ti,320,240);
        eq(canvas.draws.get(0).color()>>>24,25);
        module.tick(input(1001,true,false),TR,true); eq(module.renderTitle(canvas,s -> s,ti,320,240),false);
        eq(canvas.pushes,canvas.pops);
    }

    private static void formats() throws Exception {
        // C_04822 built-in format tuples and the helper's negative clamp/exception boundary.
        String[] expected={"12:34:56","12:34","12:34:56.789","12:34:56:789","12 : 34 : 56","12 : 34",
            "12 : 34 : 56 . 789","12 : 34 : 56 : 789","12h 34m","12h 34m 56s","12h 34m 56s 789ms",
            "45296.789s","45296789ms"};
        for(int i=0;i<expected.length;i++) eq(TimeDisplay.values()[i].format(45296789,Locale.ROOT),expected[i]);
        eq(TimeDisplay.DEFAULT.format(86400000,Locale.ROOT),"0:00:00");
        StopwatchModule module=new StopwatchModule(); Timer timer=module.addTimer(1);
        timer.settings().useCustomFormat=true;
        eq(timer.format(90061007,Locale.ROOT,FORMAT),"25:01:01"); // duration H doesn't wrap at 24
        timer.settings().customFormat="s.S"; eq(timer.format(1007,Locale.ROOT,FORMAT),"1.007");
        timer.settings().customFormat="'left 'm'm 's's'";
        eq(timer.format(61000,Locale.ROOT,FORMAT),"left 1m 1s");
        timer.settings().customFormat="'unterminated";
        eq(timer.format(0,Locale.ROOT,FORMAT),"Format Error");
        timer.settings().customFormat="[s]";
        unsupported(() -> timer.format(0,Locale.ROOT,FORMAT));
        timer.settings().customFormat="'['s']'"; eq(timer.format(1000,Locale.ROOT,FORMAT),"[1]");
        RunningStopwatch sw=module.addStopwatch(2); sw.settings().useCustomFormat=true;
        eq(sw.format(-10,Locale.ROOT,(time,pattern)->"duration="+time),"duration=0");
        eq(sw.format(0,Locale.ROOT,(time,pattern)->{throw new Exception("bad");}),"Format Error");
        eq(sw.format(0,Locale.ROOT,(time,pattern)->{throw new UnsupportedOperationException("formatter error");}),"Format Error");
        String longPattern="x".repeat(300);
        sw.configure("long",true,longPattern,false,false); eq(sw.settings().customFormat.length(),300);
        eq(sw.format(0,Locale.ROOT,FORMAT),longPattern);
        sw.configure("long",true,"",false,false); eq(sw.settings().customFormat,longPattern);
    }

    private static void geometry() {
        // C_03216/C_03217 constructors use independent map sizes, ten rows, then wrap at 100.
        StopwatchModule indexed = new StopwatchModule();
        int[][] fixtures={{0,-10,10,30},{1,-10,10,48},{9,-10,10,192},
            {10,-66,66,30},{99,-514,514,192},{100,-10,10,30}};
        for(int index=0;index<=100;index++) {
            Timer timer=indexed.addTimer(index); RunningStopwatch sw=indexed.addStopwatch(index);
            for(int[] f:fixtures) if(index==f[0]) {
                near(timer.settings().hud.x,f[1]); near(sw.settings().hud.x,f[2]);
                near(timer.settings().hud.y,f[3]); near(sw.settings().hud.y,f[3]);
                for(var h:List.of(timer.settings().hud,sw.settings().hud)) {
                    eq(h.anchor,Anchor.TOP_RIGHT); near(h.scale,1); eq(h.textAlignment,TextAlignment.CENTER);
                    eq(h.backgroundWidth,56); eq(h.backgroundHeight,18);
                    eq(h.staticBackgroundWidth,false); eq(h.staticBackgroundHeight,true);
                    eq(h.backgroundSizeRevision(),0L);
                }
            }
        }
        eq(StopwatchModule.CHILD_SIZE.minWidth(),44); eq(StopwatchModule.CHILD_SIZE.maxWidth(),120);
        eq(StopwatchModule.CHILD_SIZE.minHeight(),10); eq(StopwatchModule.CHILD_SIZE.maxHeight(),22);
        StopwatchModule module=new StopwatchModule(); module.setEnabled(true);
        Timer timer=module.addTimer(1); RunningStopwatch sw=module.addStopwatch(2); timer.start(0);
        RecordingCanvas c=new RecordingCanvas(); State state=new State();
        var first=module.render(c,input(0,true,false),state,320,240);
        near(first.get(0).layout().placement().x(),308); near(first.get(1).layout().placement().x(),328);
        for(var child:first) {
            near(child.layout().placement().y(),32); near(child.layout().placement().width(),50);
            near(child.layout().rows().get(0).x(),4); near(child.layout().rows().get(0).y(),5);
        }
        var settled=module.render(c,input(0,true,false),state,320,240);
        near(settled.get(0).layout().placement().x(),258); near(settled.get(1).layout().placement().x(),278);
        // Offset is divided by scale before drawing; the two-pixel edge scales with the HUD.
        timer.settings().hud.scale=2; sw.settings().hud.scale=2;
        var scaled=module.render(c,input(0,true,false),state,320,240);
        near(scaled.get(0).layout().placement().x(),103); near(scaled.get(1).layout().placement().x(),113);
        near(scaled.get(0).layout().placement().screenX(),206);
        near(scaled.get(1).layout().placement().screenX(),226);
        near(scaled.get(0).layout().placement().screenY(),34);
        near(c.lastX,0); near(c.lastY,0); near(c.lastScale,2);
        eq(c.draws.get(c.draws.size()-2),new Draw("0:01:00",107,22,-1));
        eq(c.draws.get(c.draws.size()-1),new Draw("0:00:00",117,22,-1));
        timer.stop(); var preview=module.render(c,input(0,true,true),state,320,240);
        var layout=preview.get(0).layout(); near(layout.placement().width(),62);
        near(layout.placement().height(),18); near(layout.rows().get(0).x(),10);
        near(layout.rows().get(1).x(),4); near(layout.rows().get(0).y(),0); near(layout.rows().get(1).y(),10);
        // Static 18-high backgrounds do not expand to fit the 20-high two-row text block.
        timer.settings().hud.staticBackgroundHeight=false; timer.settings().hud.border=true;
        timer.settings().hud.borderThickness=0.75f; c.rects.clear();
        layout=module.render(c,input(0,true,true),state,320,240).get(0).layout();
        near(layout.placement().height(),28); near(layout.rows().get(0).y(),5); near(layout.rows().get(1).y(),15);
        eq(c.rects.subList(0,5),List.of(new Rect(91,17,62,28),new Rect(89.5f,15.5f,65,1.5f),
            new Rect(89.5f,45,65,1.5f),new Rect(89.5f,17,1.5f,28),new Rect(153,17,1.5f,28)));
        timer.settings().hud.setBackgroundSize(100,22);
        layout=module.render(c,input(0,true,true),state,320,240).get(0).layout();
        near(layout.placement().x(),53); near(layout.placement().width(),62);
        near(module.render(c,input(0,true,true),state,320,240).get(0).layout().placement().x(),91);
        timer.settings().hud.background=false; timer.settings().hud.border=false; c.draws.clear();
        layout=module.render(c,input(0,true,true),state,320,240).get(0).layout();
        near(layout.placement().width(),66); near(layout.placement().height(),20);
        near(layout.rows().get(0).x(),6); near(layout.rows().get(1).x(),0);
        near(layout.rows().get(0).y(),1); near(layout.rows().get(1).y(),11);
        eq(c.draws.subList(0,3),List.of(new Draw("[",97,18,-1),new Draw("0:01:00",103,18,-1),new Draw("]",145,18,-1)));
        // Both child types publish loaded option dimensions, even with a forced dynamic width.
        StopwatchModule loaded=new StopwatchModule();
        loaded.load(Map.of("version",26,"enabled",true,"timers",List.of("T"),"stopwatches",List.of("S"),
            "T",Map.of("options",Map.of("backgroundWidth",100,"backgroundHeight",22)),
            "S",Map.of("options",Map.of("backgroundWidth",100,"backgroundHeight",22))));
        var loadedFrames=loaded.render(c,input(0,true,true),state,320,240);
        for(var child:loadedFrames) { near(child.layout().placement().x(),218); near(child.layout().placement().y(),2); }
        loadedFrames=loaded.render(c,input(0,true,true),state,320,240);
        near(loadedFrames.get(0).layout().placement().x(),256); near(loadedFrames.get(1).layout().placement().x(),232);
        // Preserve absolute CENTER arithmetic, including its float rounding before a quantizing font.
        StopwatchModule fractional=new StopwatchModule(); fractional.setEnabled(true);
        RunningStopwatch watch=fractional.addStopwatch(1); var q=watch.settings().hud;
        q.anchor=Anchor.TOP_LEFT; q.x=0.1f; q.y=0.25f; c.draws.clear();
        var fractionalLayout=fractional.render(c,input(0,true,false),state,320,240).get(0).layout();
        float sourceX=fractionalLayout.placement().x()+fractionalLayout.placement().width()/2f-42f/2f;
        eq(Float.floatToIntBits(c.draws.get(0).x()),Float.floatToIntBits(sourceX));
        eq(Float.floatToIntBits(sourceX)==Float.floatToIntBits(fractionalLayout.placement().x()+fractionalLayout.rows().get(0).x()),false);
        q.background=false; c.draws.clear(); c.quantizeAdvance=true;
        fractionalLayout=fractional.render(c,input(0,true,false),state,320,240).get(0).layout();
        sourceX=fractionalLayout.placement().x()+fractionalLayout.placement().width()/2f-54f/2f;
        eq(c.draws,List.of(new Draw("[",sourceX,3.25f,-1),new Draw("0:00:00",8,3.25f,-1),new Draw("]",50,3.25f,-1)));
        eq(c.pushes,c.pops);
    }

    private static StopwatchModule.Input input(long now, boolean player, boolean editor) {
        return new StopwatchModule.Input(now,player,editor,Locale.ROOT);
    }
    private static StopwatchModule.KeyInput key(String key, boolean down, boolean shift, boolean screen) {
        return new StopwatchModule.KeyInput(key,down,shift,false,false,screen);
    }
    private static final class State implements StopwatchModule.ChildStateProvider {
        boolean enabled=true, overridden=false;
        public boolean effectiveEnabled(String id) {return enabled;}
        public boolean overridePresent(String id) {return overridden;}
    }
    private static void eq(Object actual,Object expected) {
        checks++; if(!Objects.equals(actual,expected)) throw new AssertionError(actual+" != "+expected);
    }
    private static void near(float actual,float expected) {
        checks++; if(Math.abs(actual-expected)>0.0001f) throw new AssertionError(actual+" != "+expected);
    }
    private static void unsupported(Runnable action) {
        checks++; try {action.run();} catch(UnsupportedOperationException expected) {return;}
        throw new AssertionError("Expected explicit unsupported boundary");
    }
    private record Draw(String text,float x,float y,int color) {}
    private record Rect(float x,float y,float width,float height) {}
    private static final class RecordingCanvas implements HudCanvas {
        final List<Draw> draws=new ArrayList<>(); int pushes,pops; float lastX,lastY,lastScale;
        final List<Rect> rects=new ArrayList<>();
        boolean quantizeAdvance;
        public float textWidth(String text) {return text.replaceAll("§[0-9a-f]","").length()*6f;}
        public float fontHeight() {return 9f;}
        public void push(float x,float y,float scale) {pushes++;lastX=x;lastY=y;lastScale=scale;}
        public void pop() {pops++;}
        public void fill(float x,float y,float w,float h,int color) {rects.add(new Rect(x,y,w,h));}
        public float drawText(String text,float x,float y,int color,boolean shadow) {
            float end=HudCanvas.super.drawText(text,x,y,color,shadow);
            return quantizeAdvance ? (float)Math.floor(end) : end;
        }
        public void text(String text,float x,float y,int color,boolean shadow) {draws.add(new Draw(text,x,y,color));}
    }
}
