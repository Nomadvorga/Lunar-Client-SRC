package dev.lunarmodules.modules.nametag;

import dev.lunarmodules.core.HudColor;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import java.util.function.IntSupplier;
import java.util.regex.Pattern;

public final class NametagTest {
    private static int assertions;
    private static void check(boolean value){assertions++;if(!value)throw new AssertionError("check "+assertions);}
    private static void eq(Object a,Object b){assertions++;if(!Objects.equals(a,b))throw new AssertionError(a+" != "+b);}
    private static void fails(Class<? extends Throwable> type,Runnable action){assertions++;try{action.run();}catch(Throwable e){if(type.isInstance(e))return;throw e;}throw new AssertionError("Expected "+type);}
    private static final class Entity implements Nametag.Entity {
        final boolean player; final UUID id; String name; Nametag.Entity vehicle;
        Entity(boolean player,UUID id,String name){this.player=player;this.id=id;this.name=name;}
        public boolean isNamePlayer(){return player;}public UUID uniqueId(){return id;}public String name(){return name;}public Nametag.Entity vehicle(){return vehicle;}
    }
    private static Entity player(){return new Entity(true,UUID.fromString("00000000-0000-0000-0000-000000000001"),"[A]");}
    private record Span(int from,int to,int rgb){}
    private record Component(String text,Object nativeStyleAndFont,List<Span> spans){}
    /** Test double records the native immutable operation; it is not shipped as a text renderer. */
    private static final class Components implements Nametag.Components<Component>{
        int calls;Pattern lastPattern;Component lastInput;
        public Component replaceColor(Component c,Pattern p,IntSupplier color){
            calls++;lastPattern=p;lastInput=c;var spans=new ArrayList<Span>();var matcher=p.matcher(c.text);
            while(matcher.find())spans.add(new Span(matcher.start(),matcher.end(),color.getAsInt()));
            return new Component(c.text,c.nativeStyleAndFont,List.copyOf(spans));
        }
    }
    private static Component component(String text){return new Component(text,new Object(),List.of());}
    private static Nametag.NameEvent<Component> event(Nametag.Entity e,Component...lines){return new Nametag.NameEvent<>(e,1.25,-2.5,999.75,new ArrayList<>(List.of(lines)),null);}
    private static void defaultsVisibilityAndKeybinds(){
        var m=new Nametag<Component>();var s=m.settings();var p=player();var other=new Entity(false,UUID.fromString("00000000-0000-0000-0000-000000000004"),"mob");
        check(m.isEnabled());eq(s.nametagBackgroundOpacity,1.0f);eq(s.toggleNametagsKeybind,new Nametag.Keybind(0,false,false,false));eq(s.togglePlayerNametagsKeybind,new Nametag.Keybind(0,false,false,false));
        check(s.nametag&&s.toggleNametags);check(!s.nametagShadow&&!s.hideNametagsInF1&&!s.replaceOwnNametagColor);eq(s.ownNametagColor.at(0),-1);
        check(!m.allNamesHidden()&&!m.playerNamesHidden());check(m.shouldRender(p,false));check(m.shouldRender(other,true));
        List<String> messages=new ArrayList<>();check(!m.onToggleAllKeybind(false,null));check(!m.allNamesHidden());
        check(!m.onTogglePlayerKeybind(false,null));check(!m.playerNamesHidden());
        check(m.onTogglePlayerKeybind(true,messages::add));check(!m.shouldRender(p,false));check(m.shouldRender(other,false));check(m.shouldRender(null,false));
        eq(messages,List.of("Player nametags are no longer enabled."));
        m.onToggleAllKeybind(true,messages::add);check(!m.shouldRender(other,false));eq(messages.get(1),"All nametags are no longer enabled.");
        m.onToggleAllKeybind(true,messages::add);m.onTogglePlayerKeybind(true,messages::add);
        eq(messages.subList(2,4),List.of("All nametags are now enabled.","Player nametags are now enabled."));
        s.toggleNametags=false;m.onToggleAllKeybind(true,null);check(m.allNamesHidden());eq(messages.size(),4);
        m.onToggleAllKeybind(true,null);s.hideNametagsInF1=true;check(!m.shouldRender(other,true));check(m.shouldRender(other,false));
        s.nametag=false;check(m.shouldRender(p,false)); // own-nametag setting is consumed by missing native renderer, not the visibility predicate
        m.setEnabled(false);check(m.shouldRender(p,true));m.setEnabled(true);check(!m.shouldRender(p,true));
        s.nametagBackgroundOpacity=0.7f;eq(m.backgroundOpacity(false),0.7f*0.25f);eq(m.backgroundOpacity(true),0.7f);
        s.nametagBackgroundOpacity=0;eq(m.backgroundOpacity(false),0.0f);s.nametagBackgroundOpacity=1;eq(m.backgroundOpacity(false),0.25f);
        m.setEnabled(false);s.nametagBackgroundOpacity=0;eq(m.backgroundOpacity(false),0.25f);eq(m.backgroundOpacity(true),1.0f);
        s.setNametagBackgroundOpacity(0.375f);eq(s.nametagBackgroundOpacity,0.375f);s.setNametagBackgroundOpacity(-1);eq(s.nametagBackgroundOpacity,0.0f);
        s.setNametagBackgroundOpacity(Float.NaN);eq(s.nametagBackgroundOpacity,1.0f);s.setNametagBackgroundOpacity(2);eq(s.nametagBackgroundOpacity,1.0f);
        fails(UnsupportedOperationException.class,m::renderNativeName);
    }
    private static void primaryEventsAndNativeComponents(){
        var backend=new Components();var m=new Nametag<Component>(backend);var p=player();var a=component("pre [A] [A] [a]");var score=component("score");
        var ev=event(p,a,score);m.onNameEvent(ev,p,false);eq(backend.calls,0);check(ev.lines().get(0)==a);
        m.settings().replaceOwnNametagColor=true;int[] samples={0};
        m.settings().ownNametagColor=pos->{eq(pos,0.0f);return 0x11000000|++samples[0];};
        m.onNameEvent(ev,p,false);eq(backend.calls,1);eq(samples[0],2);eq(backend.lastPattern.flags(),Pattern.LITERAL);eq(backend.lastPattern.pattern(),"[A]");
        eq(ev.lines().get(0).spans,List.of(new Span(4,7,1),new Span(8,11,2)));check(ev.lines().get(0).nativeStyleAndFont==a.nativeStyleAndFont);
        check(ev.lines().get(1)==score);eq(ev.x,1.25);eq(ev.y,-2.5);eq(ev.z,999.75);
        // Primary uses UUID equality, so a different entity object with the same UUID qualifies.
        Entity clone=new Entity(true,p.id,"different");var cloneEvent=event(clone,a);m.onNameEvent(cloneEvent,p,false);eq(backend.calls,2);
        var foreign=new Entity(true,UUID.fromString("00000000-0000-0000-0000-000000000002"),"[A]");
        m.onNameEvent(event(foreign,a),p,false);m.onNameEvent(event(new Entity(false,p.id,"[A]"),a),p,false);m.onNameEvent(event(p,a),null,false);eq(backend.calls,2);
        var explicit=new Nametag.NameEvent<>(p,1,2,3,new ArrayList<>(List.of(score,a)),a);m.onNameEvent(explicit,p,false);check(explicit.lines().get(0)==score);eq(backend.lastInput,a);
        var absentMain=new Nametag.NameEvent<>(p,1,2,3,new ArrayList<>(List.of(score,a)),component("external [A]"));m.onNameEvent(absentMain,p,false);eq(absentMain.lines().get(0).text,"external [A]");
        fails(NullPointerException.class,()->m.onNameEvent(event(p),p,false));
        Pattern cached=m.cachedOwnName();p.name="new";var renamed=event(p,component("new [A]"));m.onNameEvent(renamed,p,false);check(cached==m.cachedOwnName());eq(backend.lastPattern.pattern(),"[A]");
        m.onNameCacheResetEvent();eq(m.cachedOwnName(),null);m.onNameEvent(renamed,p,false);eq(backend.lastPattern.pattern(),"new");
        m.setEnabled(false);m.onNameCacheResetEvent();check(m.cachedOwnName()!=null);int before=backend.calls;
        m.onNameEvent(event(p,a),p,true);eq(backend.calls,before);m.setEnabled(true);
        var withoutService=new Nametag<Component>();withoutService.settings().replaceOwnNametagColor=true;
        fails(UnsupportedOperationException.class,()->withoutService.onNameEvent(event(p,a),p,false));
        m.settings().hideNametagsInF1=true;var hidden=event(p,a,score);var originalList=hidden.lines();m.onNameEvent(hidden,p,true);
        check(hidden.cancelled);check(hidden.lines().isEmpty());check(hidden.lines()!=originalList);eq(originalList.size(),2);eq(hidden.x,1.25);
        m.settings().hideNametagsInF1=false;m.onToggleAllKeybind(true,t->{});var all=event(foreign,a);m.onNameEvent(all,p,false);check(all.cancelled);check(all.lines().isEmpty());
    }
    private static void modernVersionAndIdentity(){
        var backend=new Components();var m=new Nametag<Component>(backend);var local=player();var text=component("[A]");
        var direct=new Nametag.ModernNameEvent<>(local,new ArrayList<>(List.of(text)));eq(direct.associatedPlayer(),null);
        m.onModernNameEvent(direct,local,false,16);eq(backend.calls,0);check(!direct.modified());
        var rider=new Entity(false,UUID.fromString("00000000-0000-0000-0000-000000000003"),"passenger");rider.vehicle=local;
        var ev=new Nametag.ModernNameEvent<>(rider,new ArrayList<>(List.of(text,text)));check(ev.associatedPlayer()==local);
        m.onModernNameEvent(ev,local,false,15);eq(backend.calls,0);check(!ev.modified());
        check(!m.settings().replaceOwnNametagColor);m.settings().ownNametagColor=HudColor.constant(0x12345678);
        m.onModernNameEvent(ev,local,false,16);eq(backend.calls,2);check(ev.modified());eq(ev.lines.get(0).spans,List.of(new Span(0,3,0x345678)));
        // Same UUID is insufficient here: original modern handler compares native object identity.
        var sameId=new Entity(true,local.id,"[A]");rider.vehicle=sameId;var clone=new Nametag.ModernNameEvent<>(rider,new ArrayList<>(List.of(text)));
        m.onModernNameEvent(clone,local,false,16);eq(backend.calls,2);check(!clone.modified());
        rider.vehicle=local;var secondRider=new Entity(false,null,"passenger2");secondRider.vehicle=rider;
        check(new Nametag.ModernNameEvent<>(secondRider,new ArrayList<>()).associatedPlayer()==local);
        var noVehicle=new Nametag.ModernNameEvent<>(new Entity(false,null,"alone"),new ArrayList<>());eq(noVehicle.associatedPlayer(),null);
        m.onTogglePlayerKeybind(true,t->{});var hidden=new Nametag.ModernNameEvent<>(rider,new ArrayList<>(List.of(text)));
        m.onModernNameEvent(hidden,local,false,16);check(hidden.cancelled);eq(hidden.lines.size(),1);check(!hidden.modified());
        // Direct-player lookup bypass is kept even when the general visibility predicate would reject it.
        m.onModernNameEvent(direct,local,false,16);check(!direct.cancelled);
        m.setEnabled(false);var disabled=new Nametag.ModernNameEvent<>(rider,new ArrayList<>(List.of(text)));m.onModernNameEvent(disabled,local,true,16);check(!disabled.cancelled);check(!disabled.modified());
    }
    private static void nativeCacheLifecycle(){
        var m=new Nametag<Component>();int[] frees={0};var cache=new NametagRenderCache(1,m,()->frees[0]++);check(cache.active());
        cache.onTick(true,false,true);eq(frees[0],0);cache.onTick(true,false,true);eq(frees[0],0);
        cache.onTick(false,false,true);eq(frees[0],1);m.settings().nametagShadow=true;cache.onTick(false,false,true);eq(frees[0],2);
        m.settings().nametagBackgroundOpacity=0.4f;cache.onTick(false,false,true);eq(frees[0],3);
        cache.onTick(false,true,true);eq(frees[0],4);cache.onTick(false,true,false);eq(frees[0],5);
        m.setEnabled(false);cache.onTick(false,true,false);eq(frees[0],6); // opacity and shadow change, only one free
        m.settings().nametagShadow=false;m.settings().nametagBackgroundOpacity=0.9f;cache.onTick(false,true,false);eq(frees[0],6);
        cache.onResourceReload();cache.onDisable();cache.close();eq(frees[0],8);
        m.setEnabled(true);m.settings().nametagBackgroundOpacity=Float.NaN;cache.onTick(false,true,false);cache.onTick(false,true,false);eq(frees[0],10); // source != treats NaN as changed
        for(int version:new int[]{0,2,6,16,30}){var inactive=new NametagRenderCache(version,m,null);check(!inactive.active());inactive.onTick(true,true,true);inactive.onResourceReload();inactive.onDisable();inactive.close();}
        eq(frees[0],10);fails(NullPointerException.class,()->new NametagRenderCache(1,m,null));
    }
    private static void emoteWorldNameConsumer(){
        var m=new Nametag<Component>();var player=player();var display=component("[A]");List<Component> override=new ArrayList<>(List.of(component("server [A]")));
        final class Renderer implements EmoteNametag.NativeNameRenderer<Component>{
            final List<String> calls=new ArrayList<>();EmoteNametag.Placement placement;Object content;
            public void multiple(List<Component> lines,EmoteNametag.Placement p,Nametag.Entity entity){check(entity==player);calls.add("multiple");placement=p;content=lines;}
            public void single(Component line,EmoteNametag.Placement p,Nametag.Entity entity){check(entity==player);calls.add("single");placement=p;content=line;}
        }
        var backend=new Renderer();var viewer=new EmoteNametag.ViewerPosition(99.9,75.1,-20.1);int[] positions={0};
        java.util.function.Supplier<EmoteNametag.HeadPosition> head=()->{positions[0]++;return new EmoteNametag.HeadPosition(100.25f,80.125f,-20.5f);};
        check(!EmoteNametag.renderLegacy(m,false,player,false,null,null,true,null,null,null));eq(positions[0],0);
        check(EmoteNametag.renderLegacy(m,true,player,false,head,viewer,false,null,display,backend));eq(backend.calls,List.of("single"));check(backend.content==display);
        eq(backend.placement,new EmoteNametag.Placement(0.34999847412109375,5.725001335144043,-0.39999961853027344,-0.3f,false,true));
        check(EmoteNametag.renderLegacy(m,true,player,false,head,viewer,true,Map.of(player.id,override),display,backend));
        eq(backend.calls,List.of("single","multiple"));check(backend.content==override);
        EmoteNametag.renderLegacy(m,true,player,false,head,viewer,true,Map.of(),display,backend);eq(backend.calls.get(2),"single");
        fails(UnsupportedOperationException.class,()->EmoteNametag.renderLegacy(m,true,player,false,head,viewer,false,null,display,null));
        m.settings().hideNametagsInF1=true;int before=positions[0];
        check(!EmoteNametag.renderLegacy(m,true,player,true,null,null,true,null,null,null));eq(positions[0],before);
    }
    private static void evidence()throws Exception{
        for(String row:Files.readAllLines(Path.of("evidence/SHA256SUMS"))){String[]p=row.split("  ",2);eq(HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(Path.of(p[1])))),p[0]);}
        String source=Files.readString(Path.of("reference/source/Nametag2.java"));check(source.contains("Pattern.compile(var3, 16)"));check(source.contains("C_04834.MC_VERSION >= 16"));
        String lookup=Files.readString(Path.of("evidence/C_04472.javap.txt"));check(lookup.contains("9: ifne          40"));check(lookup.contains("40: aconst_null"));
        String census=Files.readString(Path.of("evidence/consumers.tsv"));
        check(census.lines().noneMatch(l->l.startsWith("IMPLEMENTS/EXTENDS\t")&&(l.endsWith("/C_00231")||l.endsWith("/C_00239"))));
    }
    public static void main(String[]args)throws Exception{
        defaultsVisibilityAndKeybinds();primaryEventsAndNativeComponents();modernVersionAndIdentity();nativeCacheLifecycle();emoteWorldNameConsumer();evidence();
        System.out.println("NametagTest: "+assertions+" assertions passed; native typography and passes remain external.");
    }
}
