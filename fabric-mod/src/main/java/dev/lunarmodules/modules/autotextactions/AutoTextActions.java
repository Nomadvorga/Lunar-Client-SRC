package dev.lunarmodules.modules.autotextactions;

import java.util.*;
import java.util.regex.Pattern;

/** Source actions never send chat. Only matching, notifications and local title rendering. */
public final class AutoTextActions {
    public static final String ID = "AUTO_TEXT_ACTIONS";
    public static final int CHAT_EVENT_PRIORITY = 101;
    public static final class Action {
        public boolean active = true, regex, contains, caseSensitive, hideMessage, showTitleAction;
        public boolean desktopNotification, ingameNotification, playSound;
        public String triggerKey = "", titleText = "";
        public boolean expanded;
        private Pattern pattern;
        private String validated;
        public void validate() {
            if (!regex) validated = null;
            else if (!Objects.equals(validated, triggerKey)) {
                validated = triggerKey;
                try { pattern = Pattern.compile(triggerKey); } catch (Exception ex) { pattern = null; }
            }
        }
        public boolean validRegex() { validate(); return pattern != null; }
        public boolean matches(String message) {
            if (!active || triggerKey == null || triggerKey.trim().isEmpty()) return false;
            if (regex) { validate(); return pattern != null && pattern.matcher(message).find(); }
            String key = triggerKey;
            if (!caseSensitive) { message = message.toLowerCase(Locale.ROOT); key = key.toLowerCase(Locale.ROOT); }
            return contains ? message.contains(key) : message.equals(key);
        }
        public String displayName(Translation t) {
            String text = triggerKey;
            if (text == null || text.trim().isEmpty()) return t.get("newTrigger");
            if (text.length() > 8) text = text.substring(0, 8) + "...";
            String detail = regex ? t.get(validRegex() ? "regexValid" : "regexInvalid")
                : t.get(contains ? "contains" : "literal") + (caseSensitive ? ", " + t.get("caseSensitive") : "");
            return text + " (" + detail + ")";
        }
        public Map<String,Object> save() {
            Map<String,Object> m = new LinkedHashMap<>();
            put(m,"active",active,true);put(m,"triggerKey",triggerKey,"");put(m,"regex",regex,false);
            put(m,"contains",contains,false);put(m,"caseSensitive",caseSensitive,false);
            put(m,"hideMessage",hideMessage,false);put(m,"showTitleAction",showTitleAction,false);
            put(m,"titleText",titleText,"");put(m,"desktopNotification",desktopNotification,false);
            put(m,"ingameNotification",ingameNotification,false);put(m,"playSound",playSound,false);return m;
        }
        public static Action load(Map<String,Object> m) {
            Action a = new Action(); a.active=b(m,"active",true);a.regex=b(m,"regex",false);
            a.contains=b(m,"contains",false);a.caseSensitive=b(m,"caseSensitive",false);
            a.triggerKey=(String)m.getOrDefault("triggerKey","");a.titleText=(String)m.getOrDefault("titleText","");
            a.hideMessage=b(m,"hideMessage",false);a.showTitleAction=b(m,"showTitleAction",false);
            a.desktopNotification=b(m,"desktopNotification",false);a.ingameNotification=b(m,"ingameNotification",false);
            a.playSound=b(m,"playSound",false);return a;
        }
    }
    @FunctionalInterface public interface Translation { String get(String key); }
    public interface Effects {
        void pingSound(String resource);
        void desktopInfo(String title, String originalMessage);
        void ingameInfo(String title, String originalMessage);
        void rebuildOptions();
        void refreshScreen();
    }
    public interface Canvas {
        float textWidth(String text);
        void clearNativeTitle();
        void enableBlend();
        void blendFunction(int sourceRgb, int destinationRgb, int sourceAlpha, int destinationAlpha);
        void push(); void translate(double x, double y, double z); void scale(float x,float y,float z);
        void text(String text,float x,float y,int argb,boolean shadow); void pop(); void disableBlend();
    }
    public static final class Message {
        public final String originalText;
        public boolean cancelled;
        public Message(String originalText) { this.originalText = Objects.requireNonNull(originalText); }
    }
    public boolean enabled;
    private final List<Action> actions = new ArrayList<>();
    private final Set<String> titles = new LinkedHashSet<>();
    private int remaining = -1;
    private final Effects effects;
    public AutoTextActions(Effects effects) { this.effects = Objects.requireNonNull(effects); }
    public List<Action> actions() { return Collections.unmodifiableList(actions); }
    public List<String> queuedTitles() { return List.copyOf(titles); }
    public int remainingTicks() { return remaining; }
    public Action add() { Action a=new Action();a.expanded=true;actions.add(a);refresh();return a; }
    public Action cloneAction(Action source) {
        Action copy=Action.load(source.save()); source.expanded=false;copy.expanded=true;
        actions.add(copy);refresh();return copy;
    }
    public void remove(Action action) { actions.remove(action);refresh(); }
    /** Owner reset clears lists but leaves countdown until next render, which normalizes it. */
    public void reset() { actions.clear();titles.clear();refresh(); }
    private void refresh() { effects.rebuildOptions();effects.refreshScreen(); }
    public void onChat(Message event, boolean notificationsHidden, boolean legacySoundPredicate, Translation translation) {
        if (!enabled || event.cancelled) return;
        for (Action a : actions) if (a.matches(event.originalText)) {
            if (a.hideMessage) event.cancelled=true;
            if (a.playSound) effects.pingSound(pingResource(legacySoundPredicate));
            if (!notificationsHidden && a.desktopNotification) effects.desktopInfo(translation.get("notificationTitle"),event.originalText);
            if (!notificationsHidden && a.ingameNotification) effects.ingameInfo(translation.get("notificationTitle"),event.originalText);
            if (a.showTitleAction && a.titleText != null) {
                String title=a.titleText.trim();if(!title.isEmpty()) titles.add(formatAmpersands(title));
            }
        }
    }
    public static String pingResource(boolean originalVersionPredicate) {
        return originalVersionPredicate ? "minecraft:random.orb" : "minecraft:entity.experience_orb.pickup";
    }
    /** C_00713 uses U+00A7. Terminal rendering of the source is not authoritative for code points. */
    public static String formatAmpersands(String value) {
        return value==null?null:Pattern.compile("(?i)&([0-9A-FK-OR])").matcher(value).replaceAll("\u00a7$1");
    }
    public void tick(boolean playerPresent) {
        if (!enabled || titles.isEmpty()) return;
        if (!playerPresent) titles.clear();else if(remaining>=0) remaining--;
    }
    public void render(Canvas canvas,int width,int height,float partialTicks) {
        if (!enabled) return;
        if (titles.isEmpty()) { remaining=-1;return; }
        String title=titles.iterator().next();
        if (remaining==0) { titles.remove(title);remaining=-1;if(titles.isEmpty())return; }
        if (remaining==-1) { remaining=60;return; }
        if (remaining>0) {
            float interpolated=remaining-partialTicks;int alpha=255;
            if(remaining>50){float elapsed=60.0F-interpolated;alpha=(int)(elapsed*255.0F/10.0F);}
            if(remaining<=10)alpha=(int)(interpolated*255.0F/10.0F);
            alpha=Math.min(255,Math.max(alpha,0));
            if(alpha>8){
                Objects.requireNonNull(canvas,"native font/render service required");
                canvas.clearNativeTitle();canvas.enableBlend();canvas.blendFunction(770,771,1,0);
                canvas.push();canvas.translate(width/2.0,height/2.0,0.0);canvas.scale(4.0F,4.0F,4.0F);
                canvas.text(title,-canvas.textWidth(title)/2.0F,-10.0F,16777215|alpha<<24&0xFF000000,true);
                canvas.pop();canvas.disableBlend();
            }
        }
    }
    public Map<String,Object> save() {
        Map<String,Object> m=new LinkedHashMap<>();if(enabled)m.put("enabled",true);
        m.put("actions",actions.stream().map(Action::save).toList());return m;
    }
    @SuppressWarnings("unchecked") public void load(Map<String,Object> root) {
        actions.clear();enabled=b(root,((Number)root.getOrDefault("version",0)).intValue()==0&&root.containsKey("AUTO_TEXT_ACTIONS_enabled_bl")?"AUTO_TEXT_ACTIONS_enabled_bl":"enabled",false);
        for(Object value:(List<?>)root.getOrDefault("actions",List.of())) {
            Map<String,Object> row=new LinkedHashMap<>((Map<String,Object>)value);
            if (((Number)root.getOrDefault("version",0)).intValue()<=12 && row.containsKey("action")) {
                String old=(String)row.remove("action");
                if(old.equals("hide_msg")||old.equals("hide_and_show_title"))row.put("hideMessage",true);
                if(old.equals("show_title")||old.equals("hide_and_show_title"))row.put("showTitleAction",true);
            }
            actions.add(Action.load(row));
        }
        // Source load does not clear queued titles/countdown and only rebuilds option collection.
        effects.rebuildOptions();
    }
    private static boolean b(Map<String,Object> m,String k,boolean fallback){return m.containsKey(k)?(Boolean)m.get(k):fallback;}
    private static void put(Map<String,Object> m,String k,Object value,Object def){if(!Objects.equals(value,def))m.put(k,value);}
}
