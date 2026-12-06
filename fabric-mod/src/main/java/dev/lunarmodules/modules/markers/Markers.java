package dev.lunarmodules.modules.markers;

import java.util.*;
import java.util.function.LongSupplier;
import java.util.regex.Pattern;
import dev.lunarmodules.modules.markers.MarkerMappings.C_03235;
import dev.lunarmodules.modules.markers.MarkerMappings.C_03265;

/** Markers plus C_03230/C_03269/C_03271..73; all side effects use required typed ports. */
public final class Markers {
    public static final String ID="MARKERS";
    public final Settings settings=new Settings();
    public final MarkerMappings mappings;
    private final LongSupplier gameTime,wallTime;
    private final List<Marker> markers=new ArrayList<>();
    private final List<Long> cooldown=new ArrayList<>();
    private final Set<Team> activeTeams=new HashSet<>();
    private long keyDown=-1;private int cooldownChatId;private boolean addingChat;
    public enum Visibility { NEVER,HOVER,ALWAYS; public String id(){return name().toLowerCase(Locale.ROOT);} }
    public enum OwnerDisplay { HEAD,NAME; public String id(){return name().toLowerCase(Locale.ROOT);} }
    public enum DescriptionDisplay { ICON,TEXT; public String id(){return name().toLowerCase(Locale.ROOT);} }
    public enum Type { ITEM,ENTITY,PLAYER,BLOCK }
    public enum Flag { NORMAL,DANGER,INFO,INTEREST;
        public String resource(){return "lunar:markers/"+name().toLowerCase(Locale.ROOT)+".png";}
        public String displayName(){String s=name().toLowerCase(Locale.ROOT);return Character.toUpperCase(s.charAt(0))+s.substring(1);}
    }
    public enum Team {
        HYPIXEL_PARTY("hypixelParty"),LUNAR_FRIENDS("lunarFriends"),APOLLO("apolloTeams"),SCOREBOARD("scoreboardTeams"),NAME_COLOR("colorTeams");
        public final String id;Team(String id){this.id=id;}
    }
    public static final class Settings {
        public static final int MIN_VISIBLE_DURATION=5,MAX_VISIBLE_DURATION=120;
        public static final float MIN_SCALE=.5f,MAX_SCALE=2f,MIN_VOLUME=0f,MAX_VOLUME=1f;
        public boolean enabled=true,middleClickRemove=true,chatNotify,lunarNotify,teamMembers=true;
        public boolean apolloTeams=true,scoreboardTeams,colorTeams,hypixelParty=true,lunarFriends;
        public String markerKeybind="KEY_NONE",clearMarkersKeybind="KEY_NONE";
        public float dingVolumeSelf=.5f,dingVolumeOthers=.5f,scale=1f;
        public int visibleDuration=20;
        public boolean animateMarker=true,background,compactMode,textShadow=true;
        public Visibility showOwner=Visibility.ALWAYS,showDescription=Visibility.HOVER,showCoordinates=Visibility.NEVER,showDistance=Visibility.HOVER;
        public OwnerDisplay ownerDisplay=OwnerDisplay.HEAD;
        public DescriptionDisplay descriptionDisplay=DescriptionDisplay.ICON;
        public String ownerSuffix="'s Marker";
        public int markerColor=-1095835140,dangerMarkerColor=-1090567680,infoMarkerColor=-13328661,interestMarkerColor=-22016,backgroundColor=1073741824;
        public boolean ownerSuffixHidden(){return compactMode||showOwner==Visibility.NEVER;}
        public boolean displayModesHidden(){return compactMode;}
        public boolean backgroundColorHidden(){return !background;}
    }
    public record Vec3(double x,double y,double z) {
        public double distance(Vec3 b){double dx=x-b.x,dy=y-b.y,dz=z-b.z;return Math.sqrt(dx*dx+dy*dy+dz*dz);}
    }
    /** Component graph retains native-rich inputs; no flattening before font measurement. */
    public sealed interface Text permits Literal,Legacy,NativeText,Joined,DefaultColor {}
    public record Literal(String value,Integer rgb) implements Text { public Literal(String value){this(value,null);} }
    public static final Text EMPTY=new Literal("");
    public record Legacy(String value) implements Text {}
    public non-sealed interface NativeText extends Text {}
    public record Joined(List<Text> children) implements Text { public Joined {children=List.copyOf(children);} }
    public record DefaultColor(Text child,int rgb) implements Text {}
    public static Text join(Text... values){return new Joined(Arrays.asList(values));}
    public static Literal gray(String value){return new Literal(value,0xaaaaaa);}
    public record Description(Type type,C_03265 typeKey,Flag flag) {}
    public record Source(Set<Team> teams,int gameVersion,int dimension,String currentInternalServer) {}
    /** Captures protobuf payload fields; original outer protobuf transport stays an explicit port. */
    public record WireMarker(String source,List<String> description,float x,float y,float z) {}
    public record Broadcast(List<UUID> receivers,WireMarker marker) {public Broadcast{receivers=List.copyOf(receivers);}}
    public interface Translation {String translate(String key);}
    public interface TeamIdentity {}
    public interface NameStyle {}
    public record Peer(UUID id,String name,boolean npc,boolean onLunar,boolean friend,String apolloTeam,TeamIdentity scoreboardTeam,NameStyle firstColoredStyle) {}
    public record Session(UUID self,String name,Vec3 position,int blockX,int blockY,int blockZ,int version,int dimension,
                          boolean worldPresent,boolean packetListenerPresent,boolean hypixel,String internalServer,
                          List<Peer> peers,Set<String> hypixelParty,String selfApolloTeam,TeamIdentity selfScoreboardTeam,NameStyle selfFirstColoredStyle) {}
    public interface Effects {
        void sound(String id,double x,double y,double z,float volume,float pitch);
        void removeChat(int lunarId);int cooldownChat(String translationKey);void chat(Text component);
        void notification(String title,String plainContent);boolean websocketPresent();void broadcast(Broadcast request);void openMarkerMenu();
    }
    public interface Labels {
        String itemDisplayName(MarkerMappings.Item item);
        Text entityTranslation(String type);String translate(String key);
        /** World player found but hidden must produce Optional.empty; absent world player falls through. */
        PlayerName playerName(UUID id);PacketName packetPlayerName(UUID id);
        /** Exact LegacyComponentSerializer.legacySection().deserialize + C_00148.getTextContent. */
        String legacyContent(String encoded);
        /** C_00148.getTextContent for native Adventure graphs, including native translations. */
        String nativeContent(NativeText value);
    }
    public record PlayerName(boolean found,boolean canSeeName,Text displayName) {}
    public record PacketName(boolean found,Text displayName) {}
    public static final class Marker {
        public final UUID owner;public final String ownerName;public final int version;
        public final long created;public final Vec3 pos;public final Description description;
        public long age;MarkerRenderer renderer;
        MarkerMappings.Item item;MarkerMappings.C_03237.C_03238 entity;Player player;Text label;
        public Marker(UUID owner,String ownerName,int version,long created,Vec3 pos,Description description){this.owner=owner;this.ownerName=ownerName;this.version=version;this.created=created;this.pos=pos;this.description=description;}
        public MarkerRenderer renderer(Markers module){if(renderer==null)renderer=new MarkerRenderer(module,this,module.wallTime);return renderer;}
    }
    public record Player(UUID id,Text name,boolean wearingHat) {}
    public Markers(int version,MarkerMappings.Registry registry,LongSupplier gameTime,LongSupplier wallTime){mappings=new MarkerMappings(version,registry);this.gameTime=Objects.requireNonNull(gameTime);this.wallTime=Objects.requireNonNull(wallTime);}
    public List<Marker> markers(){return Collections.unmodifiableList(markers);}
    public List<Long> cooldownTimes(){return List.copyOf(cooldown);}
    public boolean addingChat(){return addingChat;}
    public long heldSince(){return keyDown;}
    public Set<Team> activeTeams(){return Collections.unmodifiableSet(activeTeams);}
    /** Owner constructor's WebOSR flags payload, in enum declaration order. */
    public static List<Map<String,String>> wheelFlags(){return Arrays.stream(Flag.values()).map(flag->{Map<String,String> value=new LinkedHashMap<>();value.put("id",flag.name());value.put("icon",flag.resource().substring("lunar:".length()));value.put("name",flag.displayName());return Collections.unmodifiableMap(value);}).toList();}
    /** C_04371 update precedes C_04370 overlay drawing; dispatcher gates remain caller inputs. */
    public void updateProjection(MarkerRenderer.Frame frame){for(Marker marker:markers)marker.renderer(this).update(frame);}
    public void render(MarkerRenderer.Painter painter,MarkerRenderer.Frame frame,Labels labels,MarkerRenderer.Assets assets){for(Marker marker:markers)marker.renderer(this).render(painter,frame,labels,assets);}
    /** Source callbacks, not constructor defaults, populate the lazy sharing set. */
    public void setSharing(Team team,boolean value){
        switch(team){case APOLLO->settings.apolloTeams=value;case SCOREBOARD->settings.scoreboardTeams=value;case NAME_COLOR->settings.colorTeams=value;case HYPIXEL_PARTY->settings.hypixelParty=value;case LUNAR_FRIENDS->settings.lunarFriends=value;}
        boolean child=team==Team.APOLLO||team==Team.SCOREBOARD||team==Team.NAME_COLOR;
        if(value&&(!child||settings.teamMembers))activeTeams.add(team);else activeTeams.remove(team);
    }
    public void setTeamMembers(boolean enabled){settings.teamMembers=enabled;setSharing(Team.APOLLO,settings.apolloTeams);setSharing(Team.SCOREBOARD,settings.scoreboardTeams);setSharing(Team.NAME_COLOR,settings.colorTeams);}
    public void markerKeyPressed(){keyDown=gameTime.getAsLong();}
    public void markerKeyReleased(boolean trigger,Session s,MarkerRaycast.World world,Effects effects,Translation tr){keyDown=-1;if(trigger)place(Flag.NORMAL,s,world,effects,tr);}
    public void clearKeyPressed(){markers.clear();}
    public void onWorldChange(){markers.clear();}
    public void tick(Effects effects){
        long now=gameTime.getAsLong();cooldown.removeIf(t->now-t>=5000L);
        long markerNow=gameTime.getAsLong();
        long duration=java.util.concurrent.TimeUnit.SECONDS.toMillis(settings.visibleDuration);
        for(Iterator<Marker> it=markers.iterator();it.hasNext();){Marker m=it.next();long age=markerNow-m.created;if(age>=duration)it.remove();else m.age=age;}
        if(keyDown!=-1&&now-keyDown>200L){keyDown=-1;Objects.requireNonNull(effects,"marker menu service").openMarkerMenu();}
    }
    public void middleMouseReleased(UUID self){if(self!=null&&settings.middleClickRemove){for(Iterator<Marker> it=markers.iterator();it.hasNext();){Marker m=it.next();if(m.owner.equals(self)&&m.renderer(this).hovered()){it.remove();return;}}}}
    public boolean place(Flag flag,Session s,MarkerRaycast.World world,Effects effects,Translation tr){
        if(!settings.enabled)return false;
        if(cooldown.size()>3){if(s!=null){if(cooldownChatId!=0)effects.removeChat(cooldownChatId);cooldownChatId=effects.cooldownChat("markerCooldown");}return false;}
        if(s==null)return false;
        Optional<MarkerRaycast.Selection> selection=MarkerRaycast.select(world,s.version,mappings);
        if(selection.isEmpty())return false;
        var hit=selection.get();Marker marker=new Marker(s.self,s.name,s.version,gameTime.getAsLong(),hit.position(),new Description(hit.type(),hit.key(),flag));
        markers.add(marker);added(marker,s,effects,tr);prune(marker);broadcast(marker,s,effects);cooldown.add(gameTime.getAsLong());return true;
    }
    private void prune(Marker added){
        for(Iterator<Marker> it=markers.iterator();it.hasNext();){Marker m=it.next();if(m==added)continue;
            if(m.owner.equals(added.owner)){double dx=m.pos.x-added.pos.x,dy=m.pos.y-added.pos.y,dz=m.pos.z-added.pos.z;if(dx*dx+dy*dy+dz*dz<=1.8225000000000002){it.remove();continue;}}
            if(markers.size()>12&&((m.renderer!=null&&!m.renderer.visible())||m.age>=java.util.concurrent.TimeUnit.SECONDS.toMillis(settings.visibleDuration)))it.remove();
        }
        while(markers.size()>12)markers.remove(0);
    }
    public List<UUID> receivers(Session s){
        if(activeTeams.isEmpty()||s==null||!s.packetListenerPresent)return List.of();
        List<UUID> out=new ArrayList<>();
        for(Peer p:s.peers){if(p.id==null||p.id.equals(s.self)||p.npc||!p.onLunar)continue;for(Team t:activeTeams)if(matches(t,p,s)){out.add(p.id);break;}}
        return out;
    }
    private boolean matches(Team team,Peer peer,Session s){return switch(team){
        case HYPIXEL_PARTY->s.hypixelParty!=null&&s.hypixelParty.contains(peer.name);
        case LUNAR_FRIENDS->peer.friend;
        case APOLLO->peer.apolloTeam!=null&&s.selfApolloTeam!=null&&Objects.equals(peer.apolloTeam,s.selfApolloTeam);
        case SCOREBOARD->s.worldPresent&&s.selfScoreboardTeam!=null&&peer.scoreboardTeam!=null&&Objects.equals(s.selfScoreboardTeam,peer.scoreboardTeam);
        case NAME_COLOR->s.packetListenerPresent&&s.selfFirstColoredStyle!=null&&peer.firstColoredStyle!=null&&Objects.equals(s.selfFirstColoredStyle,peer.firstColoredStyle);
    };}
    public boolean accepts(Source source,UUID owner,Session s){
        if(activeTeams.isEmpty()||s==null||source.dimension!=s.dimension||!s.packetListenerPresent)return false;
        Peer p=s.peers.stream().filter(peer->Objects.equals(peer.id,owner)).findFirst().orElse(null);if(p==null||p.id==null)return false;
        if(s.hypixel&&!Objects.equals(s.internalServer,source.currentInternalServer))return false;
        for(Team t:source.teams)if(matches(t,p,s))return true;return false;
    }
    public Source source(Session s){return new Source(activeTeams,s.version,s.dimension,s.hypixel?s.internalServer:null);}
    public WireMarker wire(Marker marker,Source source){return new WireMarker(MarkerJson.source(source),List.of(MarkerJson.description(marker.description)),(float)marker.pos.x,(float)marker.pos.y,(float)marker.pos.z);}
    private void broadcast(Marker marker,Session s,Effects effects){List<UUID> peers=receivers(s);if(!peers.isEmpty()){Broadcast request=new Broadcast(peers,wire(marker,source(s)));if(Objects.requireNonNull(effects,"BroadcastNewMarkerRequest transport").websocketPresent())effects.broadcast(request);}}
    public boolean receive(UUID owner,WireMarker packet,Session s,Effects effects,Translation tr){
        if(!settings.enabled||s==null||!s.worldPresent)return false;
        float dx=packet.x-s.blockX,dy=packet.y-s.blockY,dz=packet.z-s.blockZ;
        float square=dx*dx+dy*dy+dz*dz;if(square>1048576f)return false;
        Source source=MarkerJson.parseSource(packet.source);if(!accepts(source,owner,s))return false;
        Peer peer=s.peers.stream().filter(p->owner.equals(p.id)).findFirst().orElseThrow();
        Marker marker=new Marker(owner,peer.name,source.gameVersion,gameTime.getAsLong(),new Vec3(packet.x,packet.y,packet.z),MarkerJson.parseDescription(packet.description.get(0)));
        markers.add(marker);added(marker,s,effects,tr);prune(marker);return true;
    }
    private void added(Marker marker,Session s,Effects effects,Translation tr){
        if(!settings.enabled||s==null)return;
        boolean self=Objects.equals(marker.owner,s.self);float own=settings.dingVolumeSelf,other=settings.dingVolumeOthers;
        if(self&&own>0||!self&&other>0){
            double dx=marker.pos.x-s.position.x,dy=marker.pos.y-s.position.y,dz=marker.pos.z-s.position.z;
            double distance=Math.sqrt(dx*dx+dy*dy+dz*dz);
            effects.sound(s.version<=1?"random.successful_hit":"entity.experience_orb.pickup",s.position.x+dx/distance*Math.PI,s.position.y+dy/distance*Math.PI,s.position.z+dz/distance*Math.PI,self?own:other,marker.description.flag==Flag.DANGER?.5f:2f);
        }
        // The original computes this component even when both notification options are off.
        Labels labels=effects instanceof LabelEffects le?le.labels():null;
        if(labels==null)throw new UnsupportedOperationException("C_03230.m_17007 native registry/component/player-name labels required by Markers.m_16948");
        Text owner=self?new Literal(tr.translate("you"),0x55ff55):gray(marker.ownerName);
        Text flag=switch(marker.description.flag){case DANGER->new Literal(tr.translate("dangerFlag")+" ",0xff5555);case INFO->new Literal(tr.translate("infoFlag")+" ",0x55ffff);case INTEREST->new Literal(tr.translate("interestFlag")+" ",0xffaa00);default->new Literal("");};
        Text message=join(owner,gray(" %s ".formatted(tr.translate("marked"))),new DefaultColor(label(marker,labels),0x55ff55),new Literal(" "),flag,gray("%.1f %s".formatted(marker.pos.distance(s.position),tr.translate("blocksAway"))),new Literal(" (%.1f %.1f %.1f)".formatted(marker.pos.x,marker.pos.y,marker.pos.z),0x555555));
        if(settings.chatNotify){addingChat=true;effects.chat(message);addingChat=false;}
        if(settings.lunarNotify)effects.notification("Markers",STRIP_FORMATTING.matcher(content(message,labels)).replaceAll(""));
    }
    private static final Pattern STRIP_FORMATTING=Pattern.compile("(?i)\u00a7[0-9A-FK-OR]");
    private static String content(Text text,Labels labels){
        if(text instanceof Literal literal)return literal.value;
        if(text instanceof Legacy legacy)return labels.legacyContent(legacy.value);
        if(text instanceof DefaultColor color)return content(color.child,labels);
        if(text instanceof Joined joined){StringBuilder out=new StringBuilder();for(Text child:joined.children)out.append(content(child,labels));return out.toString();}
        return labels.nativeContent((NativeText)text);
    }
    public interface LabelEffects extends Effects {Labels labels();}
    public Player player(Marker marker){
        if(marker.player==null&&marker.description.typeKey!=null&&marker.description.type==Type.PLAYER){C_03265 key=marker.description.typeKey;Text name=null;boolean hat=false;if(!key.state().isEmpty()){String[] s=key.state().value().split(":");name=new Legacy(s[0]);hat=Boolean.parseBoolean(s[1]);}marker.player=new Player(UUID.fromString(key.value()),name,hat);}return marker.player;
    }
    public MarkerMappings.Item item(Marker marker){if(marker.item==null&&marker.description.typeKey!=null&&(marker.description.type==Type.ITEM||marker.description.type==Type.BLOCK))marker.item=mappings.item(marker.description.typeKey,marker.version).orElse(null);return marker.item;}
    public MarkerMappings.C_03237.C_03238 entity(Marker marker,Labels labels){if(marker.entity==null&&marker.description.type==Type.ENTITY){var fallback=new MarkerMappings.C_03237.C_03238("unknown",labels.translate("unknownEntity"));
        marker.entity=marker.description.typeKey==null?fallback:mappings.entity(marker.description.typeKey,marker.version).orElse(fallback);}return marker.entity;}
    public Text label(Marker m,Labels labels){
        if(m.label!=null)return m.label;
        if(m.description.type==null){m.label=new Literal("Unknown");return m.label;}
        switch(m.description.type){
            case ITEM,BLOCK->{var item=item(m);m.label=new Literal(item==null?labels.translate(m.description.type==Type.ITEM?"unknownItem":"unknownBlock"):labels.itemDisplayName(item));}
            case ENTITY->{var entity=entity(m,labels);Text unknown=new Literal(labels.translate("unknownEntity"));if("unknown".equals(entity.typeString()))m.label=unknown;else{m.label=labels.entityTranslation(entity.typeString());if(m.label==null||m.label==EMPTY)m.label=unknown;if(entity.customDisplayName()!=null)m.label=join(m.label,gray(" ("),new DefaultColor(new Legacy(entity.customDisplayName()),0xffffff),gray(")"));}}
            case PLAYER->{Player player=player(m);Text resolved=new Literal(labels.translate("unknownPlayer"));if(player!=null){PlayerName world=labels.playerName(player.id);if(world!=null&&world.found){if(world.canSeeName)resolved=Objects.requireNonNull(world.displayName,"C_03230.m_17008 Optional.of(world display name)");}else{PacketName packet=labels.packetPlayerName(player.id);resolved=Objects.requireNonNull(packet==null||!packet.found?player.name:packet.displayName,"C_03230.m_17008 Optional.of(packet/stored display name)");}}m.label=resolved;}
        }
        if(m.label==null)m.label=new Literal("Unknown");return m.label;
    }
}
