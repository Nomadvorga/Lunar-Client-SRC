package dev.lunarmodules.modules.autotexthotkey;

import java.util.*;
import java.util.function.LongSupplier;

/** Portable policy of p_39.AutoTextHotkey and the C_02690/C_02754 key dispatcher.
 * All effects are supplied by the host. There is no network implementation. */
public final class AutoTextHotkey {
    public static final String ID = "AUTO_TEXT_HOTKEY";
    public static final int MINIMUM = 3, MAXIMUM = 50;
    public record Binding(String value, boolean alt, boolean shift, boolean control) {
        public Binding { Objects.requireNonNull(value); }
        public static Binding none() { return new Binding("KEY_NONE", false, false, false); }
        public boolean modifiersPresent(Keys keys) {
            return (!shift || keys.leftShift()) && (!control || keys.control()) && (!alt || keys.leftAlt());
        }
        /** C_02754.m_12843 is exact, unlike the ordinary key dispatch subset check. */
        public boolean exactlyMatches(String key, int mask) {
            return value.equals(key) && shift == ((mask & 1) != 0)
                && control == ((mask & 2) != 0) && alt == ((mask & 4) != 0);
        }
    }
    public record Keys(boolean keyDown, boolean leftShift, boolean control, boolean leftAlt) {}
    public record Game(boolean playerPresent, boolean usingItem, boolean blocking, boolean screenOpen) {}
    public record ServerPolicy(boolean blockChatMessages, List<String> blockedPrefixes) {
        public ServerPolicy { blockedPrefixes = List.copyOf(blockedPrefixes); }
        public static ServerPolicy unrestricted() { return new ServerPolicy(false, List.of()); }
    }
    public interface Sender { void command(String unmodifiedWithSlash); void chat(String unmodified); }
    public interface BindingRegistry { void register(Entry entry); void unregister(Entry entry); }
    public interface Ui {
        void refresh(List<Entry> entries, boolean preserveScroll, String removedId);
        void resetMinimumRow(String id);
        void blockedPopup(String translationKey);
        void optionError(String optionId,Exception failure);
    }
    public static final class Entry {
        private final int index;
        public String text = "/Command";
        public Binding binding = Binding.none();
        public boolean editing;
        private boolean down;
        private long pressedAt;
        private Entry(int index) { this.index = index; }
        public int index() { return index; }
        public String id() { return index + "hotkey"; }
        public boolean down() { return down; }
        public long pressedAt() { return pressedAt; }
        public void reset() { text = "/Command"; binding = Binding.none(); }
    }
    public enum Activation { GATED, EMPTY, RATE_LIMITED, SERVER_BLOCKED, COMMAND, CHAT }
    public boolean enabled;
    public boolean notifyOnBlockedInput = true;
    private final LongSupplier clock;
    private final BindingRegistry registry;
    private final Ui ui;
    private final List<Entry> entries = new ArrayList<>();
    private final Map<Entry,Integer> repetitions = new IdentityHashMap<>();
    private final Map<Entry,Long> sentAt = new IdentityHashMap<>();
    private int highestIndex = 3;
    private long lastBlocking;

    public AutoTextHotkey(LongSupplier clock, BindingRegistry registry, Ui ui) {
        this.clock = Objects.requireNonNull(clock); this.registry = Objects.requireNonNull(registry);
        this.ui = Objects.requireNonNull(ui); resetBindings();
    }
    public List<Entry> entries() { return Collections.unmodifiableList(entries); }
    public long lastBlocking() { return lastBlocking; }
    public boolean rewindSupported() { return false; }
    private Entry create(int index) { Entry e = new Entry(index); registry.register(e); return e; }
    private void removeAllBindings() { for (Entry e : entries) registry.unregister(e); entries.clear(); }
    /** Owner m_15199 does not call the superclass and does not reset notifyOnBlockedInput. */
    public void resetBindings() {
        List<Entry> fresh = new ArrayList<>();
        for (int i = 1; i <= 3; i++) fresh.add(create(i));
        removeAllBindings(); entries.addAll(fresh); ui.refresh(entries(), false, null); renumber();
    }
    public boolean add() {
        if (highestIndex >= 50) return false;
        entries.add(create(++highestIndex)); ui.refresh(entries(), true, null); return true;
    }
    public void selectEditor(String exceptId) {
        for (Entry e : entries) if (!e.id().equalsIgnoreCase(exceptId) && e.editing) e.editing = false;
    }
    public void remove(String id) {
        selectEditor("");
        for (Entry e : List.copyOf(entries)) if (e.id().equalsIgnoreCase(id)) {
            if (entries.size() <= 3) { e.reset(); ui.resetMinimumRow(id); }
            else { entries.remove(e); registry.unregister(e); }
            break;
        }
        renumber(); ui.refresh(entries(), true, id);
    }
    private void renumber() {
        List<Entry> result = new ArrayList<>();
        for (int i = 0; i < entries.size(); i++) {
            Entry old = entries.get(i); registry.unregister(old);
            Entry replacement = create(i + 1);
            replacement.text = old.text; replacement.binding = old.binding;
            result.add(replacement);
        }
        entries.clear(); entries.addAll(result); highestIndex = result.size();
    }
    /** C_04508 cadence is supplied by caller; this is not a background timer. */
    public void tick(Game game) {
        if (enabled && game.playerPresent() && game.blocking()) lastBlocking = clock.getAsLong();
    }
    /** Ordinary keyboard/mouse DOWN events can repeat. Cancellation is not consulted by C_02690. */
    public List<Activation> keyEvent(String key, boolean eventDown, Keys keys, Game game,
                                      ServerPolicy policy, Sender sender) {
        List<Activation> result = new ArrayList<>();
        if (!enabled || game.screenOpen()) return result;
        for (Entry e : entries) if (e.binding.value().equals(key)) {
            boolean modifiers = e.binding.modifiersPresent(keys);
            if (keys.keyDown() && modifiers && eventDown) {
                e.pressedAt = clock.getAsLong(); e.down = true;
                result.add(activate(e, game, policy, sender));
            } else if (e.down && modifiers && !eventDown) {
                e.down = false; // no BooleanConsumers are installed by this module
                clock.getAsLong();
            }
        }
        return result;
    }
    public Activation activate(Entry entry, Game game, ServerPolicy policy, Sender sender) {
        if (!enabled || !entries.contains(entry) || !game.playerPresent() || game.usingItem()
            || game.blocking() || clock.getAsLong() - lastBlocking < 100L) return Activation.GATED;
        String text = entry.text;
        if (text.isBlank() || text.isEmpty() || text.equalsIgnoreCase("/Command")) return Activation.EMPTY;
        if (sentAt.containsKey(entry) && clock.getAsLong() - sentAt.get(entry) < 1000L) {
            int count = repetitions.getOrDefault(entry, 0) + 1; repetitions.put(entry, count);
            if (count > 2) return Activation.RATE_LIMITED;
        } else repetitions.remove(entry);
        sentAt.put(entry, clock.getAsLong());
        // Intentionally default-locale lowercasing, exactly as the source (not Locale.ROOT).
        if (policy.blockedPrefixes().stream().anyMatch(p -> text.toLowerCase().startsWith(p.toLowerCase()))) {
            blocked(); return Activation.SERVER_BLOCKED;
        }
        if (text.startsWith("/")) {
            Objects.requireNonNull(sender, "bridge$sendCommand is required").command(text); return Activation.COMMAND;
        }
        if (policy.blockChatMessages()) { blocked(); return Activation.SERVER_BLOCKED; }
        Objects.requireNonNull(sender, "bridge$sendChatMessage is required").chat(text); return Activation.CHAT;
    }
    private void blocked() { if (notifyOnBlockedInput) ui.blockedPopup("hotkeyBlockedByServerPopup"); }
    /** Source settings-screen restoration: max(size-13,0), optionally min(index-7). */
    public static int scrollRestoreIndex(int widgetCount, Integer removedWidgetIndex) {
        int index = Math.max(widgetCount - 13, 0);
        return removedWidgetIndex == null ? index : Math.min(index, Math.max(removedWidgetIndex - 7, 0));
    }
    public Map<String,Object> save() {
        Map<String,Object> options = new LinkedHashMap<>();
        if (!notifyOnBlockedInput) options.put("notifyOnBlockedInput", false);
        for (Entry e : entries) {
            Map<String,Object> row = new LinkedHashMap<>();
            if (!e.text.equals("/Command")) row.put("value", e.text);
            if (!e.binding.equals(Binding.none())) {
                Map<String,Object> b = new LinkedHashMap<>(); b.put("value", e.binding.value());
                if (e.binding.alt()) b.put("alt", true);
                if (e.binding.shift()) b.put("shift", true);
                if (e.binding.control()) b.put("control", true);
                row.put(e.id(), b);
            }
            if (!row.isEmpty()) options.put(e.id(), row);
        }
        Map<String,Object> root = new LinkedHashMap<>(); if(enabled) root.put("enabled", true);
        if (!options.isEmpty()) root.put("options", options); return root;
    }
    /** Current-schema option tree. Legacy ID discovery is retained before base-schema migration. */
    public void load(Map<String,Object> root) {
        Map<String,Object> options = object(root.get("options"));
        List<Integer> indices = new ArrayList<>();
        for (String key : options.keySet()) if (key.endsWith("hotkey") || key.endsWith("_hk_hk")) {
            int i = Integer.parseInt(key.substring(0, key.length() - 6));
            indices.add(i); highestIndex = Math.max(highestIndex, i);
        }
        while (indices.size() < 3) indices.add(++highestIndex);
        indices.sort(Integer::compare);
        List<Entry> fresh = new ArrayList<>(); for (int i : indices) fresh.add(create(i));
        removeAllBindings(); entries.addAll(fresh); ui.refresh(entries(), false, null);
        int version=((Number)root.getOrDefault("version",0)).intValue();
        options=migrate(options,version);
        notifyOnBlockedInput = bool(options, "notifyOnBlockedInput", true);
        enabled = bool(root,version==0&&root.containsKey("textHotKey_enabled_bl")?"textHotKey_enabled_bl":"enabled",false);
        for (Entry e : entries) {
            Object raw = options.get(e.id());
            if (raw instanceof String text) e.text = text;
            else {
                Map<String,Object> row = object(raw);
                if (row.get("value")!=null)try{e.text=(String)row.get("value");}
                catch(ClassCastException failure){ui.optionError(e.id(),failure);}
                try{
                    Map<String,Object> b=object(row.get(e.id()));
                    if(!b.isEmpty())e.binding=new Binding(Objects.requireNonNull((String)b.get("value")),
                        bool(b,"alt",false),bool(b,"shift",false),bool(b,"control",false));
                }catch(ClassCastException|NullPointerException failure){ui.optionError(e.id(),failure);}
            }
        }
        renumber();
    }
    /** C_02784 version 0 rename runs after ID discovery; C_02783 is migration index 23.
     * Only IDs actually built above participate in the first migration. */
    private Map<String,Object> migrate(Map<String,Object> input,int version) {
        Map<String,Object> options=new LinkedHashMap<>(input);
        if(version==0) for(Entry e:entries) {
            String id=e.id(),legacy=e.index()+"_hk_hk";
            if(options.get(legacy) instanceof Map<?,?>) {
                Map<String,Object> row=new LinkedHashMap<>(object(options.remove(legacy)));
                // Resource reverse-list order is _hk_hk_kblc then _hk_hk.
                String old=row.containsKey(legacy+"_kblc")?legacy+"_kblc":legacy;
                if(row.get(old)!=null){rename(row,old,id);rename(row,old+"_shift",id+"Shift");
                    rename(row,old+"_alt",id+"Alt");rename(row,old+"_control",id+"Control");
                    old+="_kblc";rename(row,old+"_shift",id+"Shift");
                    rename(row,old+"_alt",id+"Alt");rename(row,old+"_control",id+"Control");}
                options.put(id,row);
            }
        }
        // C_02721's nested binding is serialization metadata, not a getChildren() option.
        // C_02783's explicit loop (0..49) is therefore the only row binding/text migration.
        if(version<=23) for(int index=0;index<50;index++) {
            String id=index+"hotkey";
            if(options.get(id) instanceof Map<?,?>) {
                Map<String,Object> row=new LinkedHashMap<>(object(options.get(id)));
                migrateBinding(row,id);if(!row.containsKey("value"))rename(row,"text","value");
                options.put(id,row);
            }
        }
        return options;
    }
    private static void migrateBinding(Map<String,Object> row,String id) {
        Map<String,Object> source=row;
        if(row.get(id) instanceof Map<?,?>)source=new LinkedHashMap<>(object(row.get(id)));
        Map<String,Object> b=new LinkedHashMap<>();
        move(source,id,b,"value");move(source,id+"Shift",b,"shift");
        move(source,id+"Alt",b,"alt");move(source,id+"Control",b,"control");
        if(!b.isEmpty()){source.put(id,b);if(source!=row)row.put(id,source);}
    }
    private static void rename(Map<String,Object> m,String old,String key){if(m.get(old)!=null)m.put(key,m.remove(old));}
    private static void move(Map<String,Object> from,String old,Map<String,Object> to,String key){if(from.get(old)!=null)to.put(key,from.remove(old));}
    public List<Activation> mouseEvent(int button,boolean down,Keys keys,Game game,ServerPolicy policy,Sender sender) {
        return button<0?List.of():keyEvent("KEY_MOUSE"+(button+1),down,keys,game,policy,sender);
    }
    @SuppressWarnings("unchecked") private static Map<String,Object> object(Object value) {
        return value == null ? Map.of() : (Map<String,Object>)value;
    }
    private static boolean bool(Map<String,Object> map, String key, boolean fallback) {
        return map.containsKey(key) ? (Boolean)map.get(key) : fallback;
    }
    public void close() { removeAllBindings(); }
}
