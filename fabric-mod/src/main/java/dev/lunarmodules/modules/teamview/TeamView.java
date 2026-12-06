package dev.lunarmodules.modules.teamview;

import java.util.*;
import java.util.function.Consumer;

/** Recovered TeamView policy and world-marker painter; no game or network code. */
public final class TeamView {
    public static final String ID = "TEAM_VIEW";
    public static final String DATA_PATH = "hypixel/teamview.json";
    public static final class Settings {
        public boolean apolloTeams = true, teamviewHypixel = true;
        public int hypixelTeamColor = -13893823, hypixelPartyColor = -604620;
    }
    /** styleIdentity is the full native Style value, not just its RGB. */
    public record Text(String content, Integer color, Object styleIdentity, List<Text> children, boolean textNode) {
        public Text { Objects.requireNonNull(content); children = List.copyOf(children); }
        public Text(String content, Integer color, Object styleIdentity, List<Text> children) {
            this(content, color, styleIdentity, children, true);
        }
        public static Text of(String s) { return new Text(s, null, null, List.of()); }
        public Text firstColored() {
            if (color != null) return this;
            for (Text child : children) { Text t = child.firstColored(); if (t != null) return t; }
            return null;
        }
        public Text firstText() {
            if (textNode && !content.isEmpty()) return this;
            for (Text child : children) { Text t = child.firstText(); if (t != null) return t; }
            return null;
        }
        public boolean startsWith(String s) { Text t = firstText(); return t != null && t.content.startsWith(s); }
    }
    public record Vec(double x, double y, double z) {
        public double dot(Vec v) { return x*v.x + y*v.y + z*v.z; }
    }
    public record Player(UUID id, String name, Text displayName, Vec current, Vec previous,
                         boolean self, boolean sneaking, boolean invisibleToPlayer, boolean invisible) {}
    public interface World {
        Player byId(UUID id);
        Player byName(String name);
    }
    public record TabPlayer(UUID id, Text formattedName) {}
    public record Location(String gametype, String mode, String map, String lobbyname) {
        public boolean lobby() { return lobbyname != null; }
    }
    public record TeamInputs(boolean playerPresent, boolean worldPresent, boolean hypixel,
                             Location location, List<String> partyNames, boolean connectionPresent,
                             TabPlayer self, List<TabPlayer> tab, List<Text> formattedSidebar) {}
    public record Remote(UUID id, String dimension, Text label, int color, Vec previous, Vec current,
                         double fraction) {}
    /** C_02537.m_12061/62/63, explicit wall clock rather than replay partial ticks. */
    public static final class RemoteTrack {
        private Vec previous, current;
        private long timestamp, interval;
        public void update(Vec value, long nowMillis) {
            previous = current == null ? value : current; current = value;
            if (timestamp != 0) interval = nowMillis - timestamp;
            timestamp = nowMillis;
        }
        public void clear() { previous = current = null; }
        public double fraction(long nowMillis) { return interval <= 0 ? 1.0 : Math.min(1.0, (double)(nowMillis-timestamp)/interval); }
        public Remote snapshot(UUID id, String dimension, Text label, int color, long nowMillis) {
            return new Remote(id, dimension, label, color, previous, current, fraction(nowMillis));
        }
    }
    public record Frame(boolean rendererPresent, boolean cameraRequiredPredicate, boolean cameraEmpty,
                        boolean modernContext01393, boolean positionColorShaderPredicate, boolean guiShaderPredicate,
                        boolean reconstructGuiSnippet,
                        double cameraX, double cameraY, double cameraZ, double playerPitch, double playerYaw,
                        int thirdPerson, float partialTicks, double playerViewY, double playerViewX,
                        int renderDistanceChunks, boolean hypixel, Remote self, List<Remote> remotes) {}
    /** Null properties inherit native state. Shaders/uniforms are supplied only for the recovered snippet branch. */
    public record Pipeline(String name, String location, String inheritedSnippet, String vertexShader, String fragmentShader,
                           Map<String,String> uniforms, String format, String mode, String depth,
                           String sourceColor, String destColor, String sourceAlpha, String destAlpha,
                           boolean writeDepth, Boolean cull, Boolean writeColor, Boolean writeAlpha,
                           int bufferSize, boolean nativeFlag0, boolean nativeFlag1, boolean nativeFlag2) {}
    /** Native primitives only; m_01248 remains named until its version backend is supplied. */
    public interface Canvas {
        void push(); void pop();
        void translate(double x, double y, double z);
        void scale(float x, float y, float z);
        void rotate(float degrees, float x, float y, float z);
        void selectOverlay(Pipeline pipeline);
        void beginQuads();
        void vertex(double x, double y, double z, float red, float green, float blue, float alpha);
        void drawBatched();
        void nativeState01248();
        Vec normalize(Vec vector);
        float width(String text); float width(Text text);
        void shadow(String text, float x, float y, int argb);
        void shadow(Text text, float x, float y, int argb);
        float text(String text, float x, float y, int argb, boolean shadow);
        float text(Text text, float x, float y, int argb, boolean shadow);
    }
    @FunctionalInterface public interface DataSource { String read(String path) throws Exception; }
    private final Settings settings = new Settings();
    private boolean enabled = true;
    private final Set<String> party = new HashSet<>();
    private final Set<UUID> team = new HashSet<>();
    private final Rules rules = new Rules();
    public Settings settings() { return settings; }
    public boolean enabled() { return enabled; }
    public void setEnabled(boolean value) { enabled = value; reset(); }
    public void reset() { party.clear(); team.clear(); }
    public Set<String> partyNames() { return Set.copyOf(party); }
    public Set<UUID> teamIds() { return Set.copyOf(team); }
    public Rules rules() { return rules; }

    /** C_04508: clear first, lazy load once (including failures), then party-or-scoreboard. */
    public void refresh(TeamInputs input, DataSource data, Consumer<Exception> errors) {
        reset();
        if (!enabled || !settings.teamviewHypixel || !input.playerPresent || !input.worldPresent || !input.hypixel) return;
        if (!rules.loaded) {
            rules.loaded=true;
            try { rules.load(Objects.requireNonNull(data, "TeamView data service").read(DATA_PATH)); }
            catch (Exception e) { Objects.requireNonNull(errors, "error reporter").accept(e); }
        }
        if (rules.blacklisted(input.location)) return;
        if (rules.partySupported(input.location)) {
            if (input.partyNames != null) party.addAll(input.partyNames);
        } else if (input.connectionPresent && input.self != null && input.formattedSidebar != null) {
            for (Text line : input.formattedSidebar)
                if (line.startsWith("Waiting...") || line.startsWith("Starting in ")) return;
            Text selfColor = input.self.formattedName.firstColored();
            if (selfColor == null) return;
            int colored = 0, matching = 0;
            for (TabPlayer player : input.tab) {
                if (player != input.self) {
                    Text color = player.formattedName.firstColored();
                    if (color != null) {
                        colored++;
                        if (Objects.equals(selfColor.styleIdentity, color.styleIdentity)) { matching++; team.add(player.id); }
                    }
                }
            }
            if (colored == matching) team.clear();
        }
    }
    public static boolean visible(Player player) { return !player.self && !player.sneaking && !player.invisibleToPlayer && !player.invisible; }
    /** Public consumer closure used by both Direction HUD layouts; does not apply another enabled gate. */
    public void forEachTeam(World world, Consumer<Player> action) {
        for (UUID id : team) { Player p = world.byId(id); if (p != null && visible(p)) action.accept(p); }
    }
    public void forEachParty(World world, Consumer<Player> action) {
        for (String name : party) { Player p = world.byName(name); if (p != null && visible(p) && !team.contains(p.id)) action.accept(p); }
    }
    public void render(Frame f, World world, Canvas canvas) {
        if (!enabled || !f.rendererPresent || f.cameraRequiredPredicate && f.cameraEmpty) return;
        Objects.requireNonNull(canvas, "TeamView native Canvas"); Objects.requireNonNull(world, "world snapshots");
        float cx=(float)f.cameraX, cy=(float)f.cameraY, cz=(float)f.cameraZ;
        Vec look=look(f.playerPitch, f.playerYaw, f.thirdPerson);
        if (settings.apolloTeams && f.self != null) {
            for (Remote remote : f.remotes) {
                if (remote.dimension == null || f.self.dimension == null || remote.dimension.equals(f.self.dimension)) {
                    Player player=world.byId(remote.id);
                    if (player != null) drawPlayer(f,canvas,remote.label,player,remote.color,look,cx,cy,cz);
                    else drawRemote(f,canvas,remote,look,cx,cy,cz);
                }
            }
        }
        if (settings.teamviewHypixel && f.hypixel) {
            forEachTeam(world,p -> drawPlayer(f,canvas,p.displayName,p,settings.hypixelTeamColor,look,cx,cy,cz));
            forEachParty(world,p -> drawPlayer(f,canvas,p.displayName,p,settings.hypixelPartyColor,look,cx,cy,cz));
        }
    }
    private void drawPlayer(Frame f, Canvas c, Text label, Player p, int color, Vec look, float cx,float cy,float cz) {
        if (p.self) return;
        float x=(float)(p.previous.x+(p.current.x-p.previous.x)*f.partialTicks-cx);
        float y=(float)(p.previous.y+(p.current.y-p.previous.y)*f.partialTicks-cy);
        float z=(float)(p.previous.z+(p.current.z-p.previous.z)*f.partialTicks-cz);
        float distance=(float)Math.sqrt(x*x+y*y+z*z);
        marker(f,c,label,color,x,y+3.0F,z,look,distance,false);
    }
    private void drawRemote(Frame f, Canvas c, Remote r, Vec look,float cx,float cy,float cz) {
        if (r.previous == null || r.current == null) return;
        float x=(float)(r.previous.x+(r.current.x-r.previous.x)*r.fraction-cx);
        float y=(float)(r.previous.y+(r.current.y-r.previous.y)*r.fraction-cy);
        float z=(float)(r.previous.z+(r.current.z-r.previous.z)*r.fraction-cz);
        float distance=(float)Math.sqrt(x*x+y*y+z*z);
        float maximum=f.renderDistanceChunks*16.0F;
        if (distance>maximum) { float ratio=maximum/distance; x*=ratio; y*=ratio; z*=ratio; }
        marker(f,c,r.label,r.color,x,y+3.0F,z,look,distance,true);
    }
    private void marker(Frame f,Canvas c,Text label,int color,float x,float y,float z,Vec look,float distance,boolean remote) {
        c.push();
        try {
            c.translate(x,y,z); c.rotate((float)(-f.playerViewY),0,1,0); c.rotate((float)f.playerViewX,1,0,0);
            float scale=0.016666668F*(1.0F+Math.min(distance,128.0F)*0.15F);
            c.scale(-scale,-scale,scale);
            arrow(f,c,color,6,-12,8);
            if (!f.modernContext01393) c.nativeState01248();
            if (remote) {
                String value="("+(int)distance+"m)";
                Vec direction=c.normalize(new Vec(x,y,z));
                drawText(c,value,0-c.width(value)/2.0F,10.0F);
                if (label!=null && look.dot(direction)>0.99) drawText(c,label,0-c.width(label)/2.0F,20.0F);
            }
        } finally { c.pop(); }
    }
    private static void drawText(Canvas c,String s,float x,float y) {
        c.shadow(s,x,y,2030043135); c.translate(0,0,-0.5);
        try { c.text(s,x,y,2030043135,false); } finally { c.translate(0,0,0.5); }
    }
    private static void drawText(Canvas c,Text s,float x,float y) {
        c.shadow(s,x,y,2030043135); c.translate(0,0,-0.5);
        try { c.text(s,x,y,2030043135,false); } finally { c.translate(0,0,0.5); }
    }
    private static void arrow(Frame f,Canvas c,int color,float half,float y,float height) {
        String shader=f.reconstructGuiSnippet?(f.positionColorShaderPredicate?"core/position_color":f.guiShaderPredicate?"core/rendertype_gui":"core/gui"):null;
        c.selectOverlay(new Pipeline("lunar_overlay",f.positionColorShaderPredicate?"core/position_color":"core/rendertype_gui_overlay",
            "C_00372.f_00789",shader,shader,f.reconstructGuiSnippet?Map.of("ModelViewMat","MATRIX4X4","ProjMat","MATRIX4X4","ColorModulator","VEC4"):null,
            "POSITION_COLOR","QUADS","LEQUAL_DEPTH_TEST","SRC_ALPHA","ONE","ONE","ZERO",false,null,null,null,256,false,false,false));
        float r=(color>>16&255)/255.0F,g=(color>>8&255)/255.0F,b=(color&255)/255.0F;
        c.push();
        try {
            c.scale(0.5F,0.5F,0.5F); c.rotate(45,0,0,1); c.translate(half*2.0F,0,0); c.rotate(90,0,0,-1);
            quad(c,-half,half,y,y+height/2.0F,r,g,b);
            c.rotate(90,0,0,-1); c.translate(half*2.0F+3.0F,height/2.0F+2.0F,0);
            quad(c,-half/2.0F,half-1.0F,y,y+height/2.0F,r,g,b);
        } finally { c.pop(); }
    }
    private static void quad(Canvas c,float left,float right,float top,float bottom,float r,float g,float b) {
        c.beginQuads(); c.vertex(left,top,0,r,g,b,0.75F); c.vertex(left,bottom,0,r,g,b,0.75F);
        c.vertex(right,bottom,0,r,g,b,0.75F); c.vertex(right,top,0,r,g,b,0.75F); c.drawBatched();
    }
    private static final double[] COS=new double[8192];
    static { for(int i=0;i<8192;i++) COS[i]=Math.cos(i/8192.0F*Math.PI); }
    public static double cosine(double a) {
        int i=(int)(a/(Math.PI*2)%1.0*16384.0); if(i<0)i+=16384;
        return i>=8192?-COS[i-8192]:COS[i];
    }
    public static double sine(double a) { return cosine(a-(Math.PI/2)); }
    public static Vec look(double pitch,double yaw,int thirdPerson) {
        double p=(pitch+90.0)*Math.PI/180.0, y=(yaw+90.0)*Math.PI/180.0;
        if(thirdPerson==2)y=(yaw-90.0)*Math.PI/180.0;
        return new Vec(sine(p)*cosine(y),cosine(p),sine(p)*sine(y));
    }
    public static final class Rules {
        private boolean loaded;
        private final List<Rule> party=new ArrayList<>(),blacklist=new ArrayList<>();
        public boolean loaded() { return loaded; }
        public void load(String json) {
            party.clear();blacklist.clear();loaded=true;
            if(json==null)return;
            Object parsed=Json.parse(json); if(!(parsed instanceof Map<?,?> root))return;
            readRules(root.get("partySupport"),party); readRules(root.get("blacklist"),blacklist);
        }
        public boolean partySupported(Location l) {
            if(l.lobby()||l.mode==null)return true;
            return party.stream().anyMatch(r->r.matches(l));
        }
        public boolean blacklisted(Location l) { return !l.lobby()&&blacklist.stream().anyMatch(r->r.matches(l)); }
        private static void readRules(Object array,List<Rule> output) {
            if(array==null)return;
            for(Object o:Json.array(array))if(o instanceof Map<?,?> m)
                output.add(new Rule(selector(m,"gametype"),selector(m,"mode"),selector(m,"map")));
        }
        private static Selector selector(Map<?,?> map,String key) {
            if(map.containsKey(key))return new Selector(new String[]{Json.string(map.get(key))},false);
            if(map.containsKey(key+"Regex"))return new Selector(new String[]{Json.string(map.get(key+"Regex"))},true);
            if(map.containsKey(key+"s")) {
                Object value=map.get(key+"s"); if(!(value instanceof List<?> l))return new Selector(new String[0],false);
                String[] keys=new String[l.size()]; for(int i=0;i<keys.length;i++)if(Json.primitive(l.get(i)))keys[i]=Json.string(l.get(i));
                return new Selector(keys,false);
            }
            return null;
        }
    }
    private record Selector(String[] keys,boolean regex) {
        boolean matches(String s) {
            if(keys.length==0)return true; if(s==null)return false;
            for(String key:keys)if(regex?s.matches(key):s.equals(key))return true; return false;
        }
    }
    private record Rule(Selector type,Selector mode,Selector map) {
        boolean matches(Location l) { return (type==null||type.matches(l.gametype))&&(mode==null||mode.matches(l.mode))&&(map==null||map.matches(l.map)); }
    }
    public Map<String,Object> save() { return Map.of("apolloTeams",settings.apolloTeams,"teamviewHypixel",settings.teamviewHypixel,
        "hypixelTeamColor",settings.hypixelTeamColor,"hypixelPartyColor",settings.hypixelPartyColor); }
    public void load(Map<String,Object> m) {
        if(m.containsKey("apolloTeams"))settings.apolloTeams=Json.bool(m.get("apolloTeams"));
        if(m.containsKey("teamviewHypixel"))settings.teamviewHypixel=Json.bool(m.get("teamviewHypixel"));
        if(m.containsKey("hypixelTeamColor"))settings.hypixelTeamColor=Json.integer(m.get("hypixelTeamColor"));
        if(m.containsKey("hypixelPartyColor"))settings.hypixelPartyColor=Json.integer(m.get("hypixelPartyColor"));
    }
}
