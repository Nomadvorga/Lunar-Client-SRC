package dev.lunarmodules.modules.teamview;

import java.util.*;
import static dev.lunarmodules.modules.teamview.TeamView.*;

/** Synthetic snapshots only. Expected operands come from TeamView m_14964..73 and its helpers. */
public final class TeamViewTest {
    private static int checks;
    private static final UUID SELF=UUID.fromString("00000000-0000-4000-8000-000000000001");
    private static final UUID TEAM=UUID.fromString("00000000-0000-4000-8000-000000000002");
    private static final UUID OTHER=UUID.fromString("00000000-0000-4000-8000-000000000003");
    private static void check(boolean condition,String message){checks++;if(!condition)throw new AssertionError(message);}
    private static void eq(Object actual,Object expected,String message){check(Objects.equals(actual,expected),message+": "+actual+" != "+expected);}
    private static void exact(double actual,double expected,String message){check(Double.doubleToLongBits(actual)==Double.doubleToLongBits(expected),message+": "+actual+" != "+expected);}
    private static void fails(Class<? extends Throwable> type,Runnable action){try{action.run();throw new AssertionError("Expected "+type);}catch(Throwable t){check(type.isInstance(t),"failure type "+t);}}
    private static Text colored(String text,String style){return new Text(text,0x123456,style,List.of());}
    private static Player player(UUID id,String name,boolean self,Vec pos){return new Player(id,name,Text.of(name),pos,pos,self,false,false,false);}
    private static TeamInputs input(Location l,TabPlayer self,List<TabPlayer> tab,List<Text> sidebar,List<String> party){return new TeamInputs(true,true,true,l,party,true,self,tab,sidebar);}
    private static Frame frame(List<Remote> remotes,Remote self,boolean modern){return new Frame(true,false,false,modern,true,true,true,0,0,0,0,0,0,0.5F,30,40,2,false,self,remotes);}
    private static Remote remote(UUID id,String dimension,Vec pos){return new Remote(id,dimension,Text.of("Remote"),0xAB123456,pos,pos,1);}
    private static final class WorldData implements World {
        final Map<UUID,Player> players=new LinkedHashMap<>();
        public Player byId(UUID id){return players.get(id);}
        public Player byName(String name){return players.values().stream().filter(p->p.name().equals(name)).findFirst().orElse(null);}
    }
    private record Op(String name,List<Double> n,Object payload) {}
    private static final class Recording implements Canvas {
        final List<Op> ops=new ArrayList<>();int depth;boolean failVertex,failNormalize;Vec direction;
        void op(String name,Object payload,double... values){List<Double> v=new ArrayList<>();for(double x:values)v.add(x);ops.add(new Op(name,List.copyOf(v),payload));}
        public void push(){depth++;op("push",null);}
        public void pop(){depth--;op("pop",null);}
        public void translate(double x,double y,double z){op("translate",null,x,y,z);}
        public void scale(float x,float y,float z){op("scale",null,x,y,z);}
        public void rotate(float d,float x,float y,float z){op("rotate",null,d,x,y,z);}
        public void selectOverlay(Pipeline p){op("pipeline",p);}
        public void beginQuads(){op("begin",null);}
        public void vertex(double x,double y,double z,float r,float g,float b,float a){if(failVertex)throw new UnsupportedOperationException("native vertex unavailable");op("vertex",null,x,y,z,r,g,b,a);}
        public void drawBatched(){op("batch",null);}
        public void nativeState01248(){op("state01248",null);}
        public Vec normalize(Vec v){op("normalize",v);if(failNormalize)throw new UnsupportedOperationException("native Vec3.normalize unavailable");if(direction!=null)return direction;double n=Math.sqrt(v.x()*v.x()+v.y()*v.y()+v.z()*v.z());return new Vec(v.x()/n,v.y()/n,v.z()/n);}
        public float width(String s){op("width",s);return 13.5F;}
        public float width(Text s){op("width",s);return 21.25F;}
        public void shadow(String s,float x,float y,int color){op("shadow",s,x,y,color);}
        public void shadow(Text s,float x,float y,int color){op("shadow",s,x,y,color);}
        public float text(String s,float x,float y,int color,boolean shadow){op("text",s,x,y,color,shadow?1:0);return x+13.5F;}
        public float text(Text s,float x,float y,int color,boolean shadow){op("text",s,x,y,color,shadow?1:0);return x+21.25F;}
        List<Op> named(String name){return ops.stream().filter(o->o.name.equals(name)).toList();}
    }
    private static void defaultsAndRules(){
        TeamView module=new TeamView();check(module.enabled(),"enabled default");check(module.settings().apolloTeams,"Apollo default");check(module.settings().teamviewHypixel,"Hypixel default");eq(module.settings().hypixelTeamColor,-13893823,"team color");eq(module.settings().hypixelPartyColor,-604620,"party color");
        TeamView copy=new TeamView();copy.load(module.save());eq(copy.save(),module.save(),"settings round trip");
        Rules r=new Rules();r.load("{\"partySupport\":[17,{\"gametype\":\"BEDWARS\",\"gametypeRegex\":\".*\",\"modes\":[\"duo\",false,null],\"mapRegex\":\"Map.*\"}],\"blacklist\":[{\"mode\":\"blocked\"}]}");
        check(r.loaded(),"loaded flag");check(r.partySupported(new Location("X","anything",null,"lobby")),"lobby party");check(!r.blacklisted(new Location("X","blocked",null,"lobby")),"lobby bypass blacklist");check(r.partySupported(new Location("X",null,null,null)),"null mode party");
        check(r.partySupported(new Location("BEDWARS","duo","MapA",null)),"all selectors");check(r.partySupported(new Location("BEDWARS","false","MapA",null)),"primitive array string conversion");check(!r.partySupported(new Location("bedwars","duo","MapA",null)),"exact key wins over regex and case-sensitive");check(!r.partySupported(new Location("BEDWARS","duo",null,null)),"null map fails selector");check(r.blacklisted(new Location("X","blocked",null,null)),"blacklist match");
        r.load("{\"partySupport\":[{\"modes\":{},\"maps\":[]}]}");check(r.partySupported(new Location("X","any",null,null)),"non-array selector is empty/wildcard");
        r.load("[]");check(r.loaded(),"nonobject load still loaded");check(!r.partySupported(new Location("X","mode",null,null)),"nonobject no rules");
        fails(IllegalArgumentException.class,()->r.load("{"));check(r.loaded(),"malformed load flag set first");
        r.load("{\"partySupport\":[{\"modeRegex\":\"[\"}]}");fails(java.util.regex.PatternSyntaxException.class,()->r.partySupported(new Location("X","mode",null,null)));
        r.load("{\"partySupport\":[{\"modeRegex\":\"d.*\"}]}");check(r.partySupported(new Location("X","duo",null,null)),"regex full match");check(!r.partySupported(new Location("X","a duo",null,null)),"regex not find");
        Text nested=new Text("",null,null,List.of(new Text("translation.key",null,null,List.of(),false),Text.of("Waiting...")));
        check(nested.startsWith("Waiting..."),"first nonempty TEXT node");check(!new Text("Wait",null,null,List.of(Text.of("ing..."))).startsWith("Waiting..."),"prefix never spans siblings");
        eq(new Text("",null,null,List.of(colored("","style"))).firstColored().styleIdentity(),"style","empty colored node counts");
    }
    private static void selection(){
        TeamView m=new TeamView();int[] reads={0},errors={0};TabPlayer self=new TabPlayer(SELF,colored("self","red-bold"));TabPlayer friend=new TabPlayer(TEAM,colored("friend","red-bold"));TabPlayer enemy=new TabPlayer(OTHER,colored("enemy","red"));Location game=new Location("GAME","mode","map",null);
        TeamInputs in=input(game,self,List.of(self,friend,enemy),List.of(Text.of("Playing")),List.of("party"));
        m.refresh(in,path->{eq(path,DATA_PATH,"data path");reads[0]++;return "{}";},e->errors[0]++);
        eq(reads[0],1,"lazy read once");eq(m.teamIds(),Set.of(TEAM),"complete Style equality, not RGB equality");eq(m.partyNames(),Set.of(),"scoreboard branch excludes party");
        m.refresh(in,path->{throw new AssertionError("must not reread");},e->{throw new AssertionError(e);});eq(m.teamIds(),Set.of(TEAM),"refresh retained policy");
        m.refresh(input(game,self,List.of(self,friend),List.of(),List.of()),null,e->{throw new AssertionError(e);});check(m.teamIds().isEmpty(),"all colored players matching clears team");
        m.refresh(input(game,self,List.of(self,friend,enemy),List.of(Text.of("Starting in 3")),List.of()),null,e->{throw new AssertionError(e);});check(m.teamIds().isEmpty(),"starting gate");
        m.refresh(input(game,self,List.of(self,friend,enemy),List.of(Text.of("Waiting...")),List.of()),null,e->{throw new AssertionError(e);});check(m.teamIds().isEmpty(),"waiting gate");
        m.rules().load("{\"partySupport\":[{\"mode\":\"mode\"}]}");m.refresh(in,null,e->{throw new AssertionError(e);});eq(m.partyNames(),Set.of("party"),"partySupport selection");check(m.teamIds().isEmpty(),"party and team exclusive");
        m.rules().load("{\"blacklist\":[{}]}");m.refresh(in,null,e->{throw new AssertionError(e);});check(m.partyNames().isEmpty()&&m.teamIds().isEmpty(),"blacklist after clear");
        m.rules().load("{}");m.refresh(in,null,e->{throw new AssertionError(e);});m.settings().teamviewHypixel=false;m.refresh(in,null,e->{throw new AssertionError(e);});check(m.teamIds().isEmpty(),"disabled option clears");
        m.settings().teamviewHypixel=true;m.refresh(in,null,e->{throw new AssertionError(e);});m.setEnabled(false);check(m.teamIds().isEmpty(),"module toggle clears");
        TeamView failed=new TeamView();failed.refresh(in,path->{reads[0]++;throw new java.io.IOException("fixture");},e->errors[0]++);check(failed.rules().loaded(),"I/O failure loaded before read");failed.refresh(in,path->{throw new AssertionError("no retry");},e->errors[0]++);eq(errors[0],1,"one reported failure");
        WorldData world=new WorldData();world.players.put(TEAM,player(TEAM,"party",false,new Vec(0,0,1)));m.setEnabled(true);m.rules().load("{\"partySupport\":[{}]}");m.refresh(in,null,e->{throw new AssertionError(e);});List<Player> seen=new ArrayList<>();m.forEachParty(world,seen::add);eq(seen.size(),1,"party provider consumer");
        Player p=world.players.get(TEAM);check(visible(p),"ordinary entity visible");check(!visible(new Player(p.id(),p.name(),p.displayName(),p.current(),p.previous(),true,false,false,false)),"self excluded");check(!visible(new Player(p.id(),p.name(),p.displayName(),p.current(),p.previous(),false,true,false,false)),"sneaking excluded");check(!visible(new Player(p.id(),p.name(),p.displayName(),p.current(),p.previous(),false,false,true,false)),"invisible-to-self excluded");check(!visible(new Player(p.id(),p.name(),p.displayName(),p.current(),p.previous(),false,false,false,true)),"invisible excluded");
    }
    private static void render(){
        TeamView m=new TeamView();WorldData world=new WorldData();Remote self=remote(SELF,"one",new Vec(0,0,0));Remote target=remote(TEAM,"one",new Vec(0,0,100));Recording c=new Recording();m.render(frame(List.of(target),self,false),world,c);
        eq(c.depth,0,"matrix balance");eq(c.named("vertex").size(),8,"two quads");eq(c.named("batch").size(),2,"BATCHED passes");eq(c.named("translate").get(0).n,List.of(0.0,3.0,32.0),"clamp first then add Y=3");
        eq(c.named("rotate").get(0).n,List.of(-30.0,0.0,1.0,0.0),"negative camera viewY");eq(c.named("rotate").get(1).n,List.of(40.0,1.0,0.0,0.0),"camera viewX second");
        float scale=0.016666668F*(1.0F+100.0F*0.15F);exact(c.named("scale").get(0).n.get(0),-scale,"scale uses unclamped distance");
        Pipeline pipe=(Pipeline)c.named("pipeline").get(0).payload;eq(pipe.name(),"lunar_overlay","render type");eq(pipe.location(),"core/position_color","pipeline resource location");eq(pipe.vertexShader(),"core/position_color","vertex shader");eq(pipe.fragmentShader(),pipe.vertexShader(),"fragment shader");eq(pipe.depth(),"LEQUAL_DEPTH_TEST","depth test");check(!pipe.writeDepth(),"depth writes disabled");eq(pipe.cull(),null,"cull inherits native builder");eq(pipe.format(),"POSITION_COLOR","vertex format");eq(pipe.mode(),"QUADS","quad mode");eq(pipe.sourceColor(),"SRC_ALPHA","blend source color");eq(pipe.destColor(),"ONE","additive destination color");eq(pipe.sourceAlpha(),"ONE","source alpha");eq(pipe.destAlpha(),"ZERO","destination alpha");eq(pipe.uniforms().get("ColorModulator"),"VEC4","inherited uniform");eq(pipe.bufferSize(),256,"buffer size");
        List<Op> vertices=c.named("vertex");double[][] geometry={{-6,-12},{-6,-8},{6,-8},{6,-12},{-3,-12},{-3,-8},{5,-8},{5,-12}};
        for(int i=0;i<8;i++){exact(vertices.get(i).n.get(0),geometry[i][0],"vertex X "+i);exact(vertices.get(i).n.get(1),geometry[i][1],"vertex Y "+i);exact(vertices.get(i).n.get(6),0.75F,"source alpha ignored "+i);}
        exact(vertices.get(0).n.get(3),0x12/255.0F,"red float");exact(vertices.get(0).n.get(4),0x34/255.0F,"green float");exact(vertices.get(0).n.get(5),0x56/255.0F,"blue float");
        eq(c.named("state01248").size(),1,"legacy native-state command");eq(c.named("text").size(),2,"distance and facing name");eq(c.named("text").get(0).payload,"(100m)","unclamped distance label");eq(c.named("text").get(0).n,List.of(-6.75,10.0,2030043135.0,0.0),"fractional width and distance baseline");eq(c.named("text").get(1).n,List.of(-10.625,20.0,2030043135.0,0.0),"fractional name centering");
        List<String> names=c.ops.stream().map(Op::name).toList();int shadow=names.indexOf("shadow");eq(names.subList(shadow,shadow+4),List.of("shadow","translate","text","translate"),"separate shadow pass order");eq(c.ops.get(shadow+1).n,List.of(0.0,0.0,-0.5),"text z offset");eq(c.ops.get(shadow+3).n,List.of(0.0,0.0,0.5),"text z restore");
        eq(names.subList(0,12),List.of("push","translate","rotate","rotate","scale","pipeline","push","scale","rotate","translate","rotate","begin"),"billboard and arrow command order");eq(c.named("translate").get(1).n,List.of(12.0,0.0,0.0),"first arrow transform");eq(c.named("translate").get(2).n,List.of(15.0,6.0,0.0),"second arrow transform");
        Recording threshold=new Recording();threshold.direction=new Vec(0,0,0.99);m.render(frame(List.of(target),self,true),world,threshold);eq(threshold.named("text").size(),1,"dot equal 0.99 excluded");eq(threshold.named("state01248").size(),0,"modern context omits legacy native state");
        Recording over=new Recording();over.direction=new Vec(0,0,Math.nextUp(0.99));m.render(frame(List.of(target),self,true),world,over);eq(over.named("text").size(),2,"dot strictly greater includes name");
        Recording mismatch=new Recording();m.render(frame(List.of(remote(TEAM,"two",new Vec(0,0,10))),self,true),world,mismatch);check(mismatch.ops.isEmpty(),"Apollo dimension mismatch");
        Recording missing=new Recording();m.render(frame(List.of(new Remote(TEAM,null,null,0,null,new Vec(1,2,3),0.5)),self,true),world,missing);check(missing.ops.isEmpty(),"missing endpoint suppresses remote");
        world.players.put(TEAM,new Player(TEAM,"hidden",Text.of("hidden"),new Vec(10,20,30),new Vec(2,4,6),false,true,true,true));Recording local=new Recording();m.render(frame(List.of(target),self,true),world,local);eq(local.named("translate").get(0).n,List.of(6.0,15.0,18.0),"entity interpolation plus Y=3");check(local.named("text").isEmpty(),"present Apollo ignores visibility filter and has no labels");
        world.players.put(TEAM,player(TEAM,"self",true,new Vec(1,2,3)));Recording own=new Recording();m.render(frame(List.of(target),self,true),world,own);check(own.ops.isEmpty(),"present self suppressed");world.players.clear();
        Recording capped=new Recording();m.render(frame(List.of(remote(TEAM,null,new Vec(0,0,256))),self,true),world,capped);float cap=0.016666668F*(1.0F+128.0F*0.15F);exact(capped.named("scale").get(0).n.get(2),cap,"distance scale capped at 128");
        Frame gated=new Frame(true,true,true,false,false,false,true,0,0,0,0,0,0,0,0,0,2,false,self,List.of(target));m.render(gated,world,null);checks++;
        m.setEnabled(false);m.render(frame(List.of(target),self,true),null,null);checks++;m.setEnabled(true);fails(NullPointerException.class,()->m.render(frame(List.of(target),self,true),world,null));
        Recording unavailable=new Recording();unavailable.failVertex=true;fails(UnsupportedOperationException.class,()->m.render(frame(List.of(target),self,true),world,unavailable));eq(unavailable.depth,0,"failed native draw restores matrices");
        Recording nativeVector=new Recording();nativeVector.failNormalize=true;fails(UnsupportedOperationException.class,()->m.render(frame(List.of(target),self,true),world,nativeVector));eq(nativeVector.depth,0,"unavailable normalize restores matrix");
        Recording oldShader=new Recording();Frame old=new Frame(true,false,false,true,false,false,true,0,0,0,0,0,0,0,0,0,2,false,self,List.of(target));m.render(old,world,oldShader);Pipeline oldPipe=(Pipeline)oldShader.named("pipeline").get(0).payload;eq(oldPipe.location(),"core/rendertype_gui_overlay","old pipeline ID");eq(oldPipe.vertexShader(),"core/gui","explicit second shader predicate");
        Recording nativeShader=new Recording();Frame nativeFrame=new Frame(true,false,false,true,true,true,false,0,0,0,0,0,0,0,0,0,2,false,self,List.of(target));m.render(nativeFrame,world,nativeShader);Pipeline inherited=(Pipeline)nativeShader.named("pipeline").get(0).payload;eq(inherited.inheritedSnippet(),"C_00372.f_00789","native snippet identity");eq(inherited.vertexShader(),null,"native snippet supplies shaders");eq(inherited.uniforms(),null,"native snippet supplies uniform layout");check(!inherited.writeDepth(),"overlay override still disables depth writes");
        world.players.put(TEAM,player(TEAM,"precision",false,new Vec(16777218.0,0,0)));Recording precision=new Recording();Frame camera=new Frame(true,false,false,true,true,true,true,16777217.0,0,0,0,0,0,0.5F,0,0,2,false,self,List.of(target));m.render(camera,world,precision);eq(precision.named("translate").get(0).n,List.of(2.0,3.0,0.0),"camera doubles narrow to float before relative interpolation");
    }
    private static void tracksAndMath(){
        RemoteTrack track=new RemoteTrack();exact(track.fraction(500),1,"initial progress");track.update(new Vec(0,0,0),1000);track.update(new Vec(10,20,30),2000);exact(track.fraction(2250),0.25,"wall-clock progress");exact(track.fraction(4000),1,"upper clamp");exact(track.fraction(1500),-0.5,"no lower clamp");track.clear();Remote cleared=track.snapshot(TEAM,null,null,0,2500);eq(cleared.previous(),null,"clear previous");eq(cleared.current(),null,"clear current");exact(cleared.fraction(),0.5,"clear retains timestamps");
        exact(cosine(0),1,"cos zero");exact(cosine(Math.PI),-1,"cos pi");exact(sine(Math.PI/2),1,"sin pi/2");exact(cosine(-Math.PI),-1,"negative lookup wrap");
        double angle=0.123456;int index=(int)(angle/(Math.PI*2)*16384);exact(cosine(angle),Math.cos(index/8192.0F*Math.PI),"lookup quantization");check(cosine(angle)!=Math.cos(angle),"no direct-trig replacement");
        Vec front=look(0,0,0),reverse=look(0,0,2);exact(front.z(),1,"front direction");exact(reverse.z(),-1,"rear camera changes yaw only");exact(reverse.y(),front.y(),"rear camera retains pitch");
    }
    public static void main(String[] args){defaultsAndRules();selection();render();tracksAndMath();System.out.println("TeamViewTest PASS "+checks+" checks");}
}
