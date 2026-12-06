package dev.lunarmodules.modules.inventorymod;

import java.lang.reflect.*;
import java.util.*;
import static dev.lunarmodules.modules.inventorymod.InventoryControls.*;

/** C_02063/C_02066 fills, inherited C_02103 tooltip and C_01981 dispatch.
 * Primitive traces test local observations; original/native classes never run. */
public final class InventoryKeyConsumerTest {
    private static int checks;
    private static void check(boolean value,String label){checks++;if(!value)throw new AssertionError(label);}
    private static void eq(Object actual,Object expected,String label){check(Objects.equals(actual,expected),label+": "+actual+" != "+expected);}
    private static void fails(Class<? extends Throwable> type,Runnable action,String label){try{action.run();throw new AssertionError("no failure: "+label);}catch(Throwable error){check(type.isInstance(error),label+": "+error);}}
    private static final class Trace extends ArrayList<String> {
        String throwAt;int throwNth=1;
        void hit(String value){add(value);if(value.equals(throwAt)&&count(this,value)==throwNth)throw new IllegalStateException(value);}
    }
    private static final class Port extends InventoryControlsTest.PrimitivePort {
        final Trace trace;Runnable onWidth;int frontColor,fronts;
        Port(Trace trace){this.trace=trace;}
        @Override public int fontHeight(Font font){trace.hit("height:"+font);return super.fontHeight(font);}
        @Override public float textWidth(Font font,String text){trace.hit("width:"+font+":"+text);if(onWidth!=null)onWidth.run();return super.textWidth(font,text);}
        @Override public float textEnd(Font font,String text,float x,float y,int color){trace.hit("end:"+color);if(color!=536870912){frontColor=color;fronts++;}return super.textEnd(font,text,x,y,color);}
        @Override public void rounded(float x,float y,float w,float h,float radius,int color){trace.hit("rounded:"+color);super.rounded(x,y,w,h,radius,color);}
        @Override public void text(Font font,String text,float x,float y,int color,boolean centered){trace.hit("text:"+font+":"+text);super.text(font,text,x,y,color,centered);}
        @Override public void clearClip(){trace.hit("clearClip");super.clearClip();}
        @Override public void pop(){trace.hit("pop");super.pop();}
    }
    private static final class Labels implements InventoryControls.Labels {
        final Trace trace;String template="Clashes with $0";Runnable onBinding,onClash;
        Labels(Trace trace){this.trace=trace;}
        public String setting(String key){trace.hit("setting:"+key);return key;}
        public String component(String key){trace.hit("component:"+key);if(key.equals("clashesWith")){if(onClash!=null)onClash.run();return template;}if(onBinding!=null)onBinding.run();return key;}
    }
    private static final class Members extends AbstractSet<Input.KeyClash> {
        final Trace trace;final LinkedHashSet<Input.KeyClash> values;Runnable onSize,onEmpty,onIterate;
        Members(Trace trace,Input.KeyClash... members){this.trace=trace;values=new LinkedHashSet<>(List.of(members));}
        public int size(){trace.hit("size");if(onSize!=null)onSize.run();return values.size();}
        public boolean isEmpty(){trace.hit("empty");if(onEmpty!=null)onEmpty.run();return values.isEmpty();}
        public Iterator<Input.KeyClash> iterator(){trace.hit("iterate");if(onIterate!=null)onIterate.run();Iterator<Input.KeyClash> iterator=values.iterator();return new Iterator<>(){public boolean hasNext(){return iterator.hasNext();}public Input.KeyClash next(){trace.hit("next");return iterator.next();}};}
    }
    private static final class Fixture {
        final Trace trace=new Trace();final Port port=new Port(trace);final Labels labels=new Labels(trace);final Context context=new Context(port,labels);
        final Options options=new Options();final Options.Value<Input.Binding> value=options.binding("self",new Input.Binding(Input.Key.KEY_L));
        final InventoryScalarControls.Key key=new InventoryScalarControls.Key(context,value,null);
        Fixture(){key.layout(0,0,150);clear();}
        Members duplicates(){Members members=new Members(trace,new Input.KeyClash("peer",Input.KeySource.MINECRAFT,new Object()),new Input.KeyClash("self",Input.KeySource.LUNAR,value));value.keyClashes(members);clear();return members;}
        void clear(){trace.clear();port.calls.clear();port.draws.clear();port.fronts=0;}
        int paint(){clear();key.paint(-10,-10,false);return port.frontColor;}
    }
    private static Object invoke(Object target,String name,Class<?>[] types,Object... values){try{return target.getClass().getMethod(name,types).invoke(target,values);}catch(InvocationTargetException failure){Throwable error=failure.getCause();if(error instanceof RuntimeException runtime)throw runtime;if(error instanceof Error fatal)throw fatal;throw new AssertionError(error);}catch(ReflectiveOperationException failure){throw new AssertionError("Missing UI consumer "+name,failure);}}
    private static void tooltip(Fixture f,float x,float y){invoke(f.key,"clashTooltip",new Class<?>[]{float.class,float.class},x,y);}
    private static boolean hover(Fixture f,float x,float y){return (boolean)invoke(f.key,"clashTooltipHover",new Class<?>[]{float.class,float.class},x,y);}
    private static long count(List<String> trace,String value){return trace.stream().filter(value::equals).count();}
    private static void before(List<String> trace,String a,String b,String label){check(trace.contains(a)&&trace.contains(b)&&trace.indexOf(a)<trace.indexOf(b),label+": "+trace);}
    public static void main(String[] args){
        String section=args.length==0?"all":args[0];
        if(section.equals("all")||section.equals("membership"))membership();
        if(section.equals("all")||section.equals("fill"))fill();
        if(section.equals("all")||section.equals("tooltip"))tooltip();
        if(section.equals("all")||section.equals("captured"))captured();
        if(section.equals("all")||section.equals("failure"))failure();
        if(section.equals("all")||section.equals("format"))format();
        if(section.equals("all")||section.equals("screen"))screen();
        if(section.equals("all")||section.equals("metadata"))metadata();
        System.out.println("InventoryKeyConsumerTest["+section+"]: "+checks+" checks PASS; source-derived membership/fill/tooltip/captured-set/dispatch/metadata, no native parity claim");
    }
    private static void membership(){
        Fixture f=new Fixture();var peer=f.options.binding("peer",new Input.Binding(Input.Key.KEY_L));
        eq(f.paint(),-4275267,"equal unregistered bindings do not imply duplicate fill");
        Input.KeyClashes registry=new Input.KeyClashes();registry.register(f.value,()->true,()->"Self");registry.refresh();
        eq(f.value.keyClashMembers().size(),1,"registered singleton raw membership");eq(f.paint(),-4275267,"singleton normal fill");
        registry.register(peer,()->true,()->"Peer");registry.refresh();check(f.value.keyClashMembers()==peer.keyClashMembers(),"registry shares original membership identity");eq(f.paint(),-2538942,"registered actual duplicate fill");
        peer.set(new Input.Binding(false,true,false,Input.Key.KEY_L));eq(f.paint(),-4275267,"modifier groups separated");peer.set(new Input.Binding(Input.Key.KEY_L));eq(f.paint(),-2538942,"same modifier group rejoins");
        peer.trackKeyConflicts(false);registry.refresh();eq(f.paint(),-4275267,"opted out peer excluded");peer.trackKeyConflicts(true);peer.hiddenWhen(()->true);registry.refresh();eq(f.paint(),-4275267,"hidden peer excluded by full refresh");peer.hiddenWhen(()->false);registry.refresh();eq(f.paint(),-2538942,"visible tracked peer rejoins");
        f.value.trackKeyConflicts(false);registry.refresh();eq(f.paint(),-4275267,"untracked self retains binding without membership");eq(f.value.get().key(),Input.Key.KEY_L,"untracked key value retained");
        Fixture external=new Fixture();Input.KeyClashes ext=new Input.KeyClashes();ext.register(external.value,()->true,()->"Self");ext.registerExternal(new Input.KeyClash("game",Input.KeySource.MINECRAFT,new Object()),()->new Input.Binding(Input.Key.KEY_L),()->"Game key",()->true,set->{});ext.refresh();eq(external.paint(),-2538942,"external native member creates actual duplicate fill");
        Fixture disabled=new Fixture();Input.KeyClashes gated=new Input.KeyClashes();gated.register(disabled.value,()->false,()->"Self");gated.register(disabled.options.binding("other",new Input.Binding(Input.Key.KEY_L)),()->true,()->"Other");gated.refresh();eq(disabled.paint(),-4275267,"disabled owner gate excludes self");
    }
    private static void fill(){
        Fixture f=new Fixture();Members members=f.duplicates();eq(f.paint(),-2538942,"nonediting duplicate front color");eq(f.port.fronts,1,"one front text draw");eq(count(f.trace,"size"),1L,"fill observes uniqueness once");
        before(f.trace,"height:F07357","component:L","font height before localization");before(f.trace,"component:L","size","localization before uniqueness");before(f.trace,"size","width:F07357:L","uniqueness before first width");before(f.trace,"end:536870912","end:-2538942","shadow before duplicate front");
        check(f.port.draws.contains("text:L:101.0:0.0:-2538942"),"duplicate front geometry unchanged");check(f.port.draws.contains("text:L:102.0:1.0:536870912"),"shadow geometry/color unchanged");
        f.key.press(70,5,0);check(f.key.editing(),"enter editing");members.onSize=()->{throw new IllegalStateException("must short circuit");};eq(f.paint(),-4275267,"editing duplicate normal fill");check(!f.trace.contains("size"),"editing skips uniqueness observation");check(f.port.draws.stream().anyMatch(s->s.startsWith("text:?:")),"editing display retained");
        members.onSize=null;f.key.press(70,5,0);f.labels.onBinding=()->f.value.keyClashes(Set.of());eq(f.paint(),-4275267,"localization can replace membership before uniqueness");
        f.labels.onBinding=null;f.value.keyClashes(members);f.port.onWidth=()->f.value.keyClashes(Set.of());eq(f.paint(),-2538942,"captured fill retained when width mutates membership");eq(f.value.keyClashMembers().size(),0,"width mutation remains published");
    }
    private static void tooltip(){
        Fixture f=new Fixture();f.duplicates();tooltip(f,20,30);String label="Clashes with \u00a7cpeer, ";
        eq(f.trace,List.of("size","empty","empty","iterate","next","size","next","component:clashesWith","width:F13892:"+label,"rounded:-1879048192","text:F13892:"+label),"exact captured membership/format/label/measure/draw order");
        check(f.port.calls.contains("round:28.0:36.0:86.0:14.0:4.0:-1879048192"),"one unwrapped tooltip background geometry");check(f.port.draws.contains("text:"+label+":32.5:39.0:-1"),"original RED prefix, self-exclusion and trailing separator");
        check(f.port.calls.stream().noneMatch(s->s.startsWith("translate")||s.equals("suspend")||s.equals("flush")||s.equals("push")),"clash tooltip has no generic description depth/clip/flush operations");
        f.clear();f.value.keyClashes(Set.of(new Input.KeyClash("self",Input.KeySource.LUNAR,f.value)));tooltip(f,0,0);check(f.port.calls.isEmpty(),"singleton produces no tooltip");
        Members none=f.duplicates();f.value.set(new Input.Binding(Input.Key.KEY_NONE));none.onSize=()->{throw new IllegalStateException("NONE must short circuit");};f.clear();tooltip(f,0,0);check(f.trace.isEmpty(),"NONE stops before membership and labels");
        f.value.set(new Input.Binding(Input.Key.KEY_L));none.onSize=null;f.key.paint(-1,-1,false);f.key.press(70,5,0);f.clear();tooltip(f,2,3);check(f.trace.contains("component:clashesWith"),"editing does not suppress inherited clash tooltip");
        f.clear();f.value.override(new Input.Binding(Input.Key.KEY_NONE));tooltip(f,2,3);check(f.trace.isEmpty(),"effective NONE override suppresses tooltip");f.value.override(null);
        Fixture bounds=new Fixture();check(!hover(bounds,70,5),"button tooltip has zero bounds before first paint");bounds.key.paint(-1,-1,false);check(hover(bounds,69,3)&&hover(bounds,137,13),"strict inner button points hover");for(float[] point:new float[][]{{68,5},{138,5},{70,2},{70,14},{1,5},{145,5}})check(!hover(bounds,point[0],point[1]),"strict button tooltip edge/exclusion "+Arrays.toString(point));
        bounds.key.press(70,5,0);check(!hover(bounds,999,999),"editing row hover does not expand inner tooltip hover");
    }
    private static void captured(){
        Fixture f=new Fixture();Input.KeyClashes registry=new Input.KeyClashes();registry.register(f.value,()->true,()->"Self");registry.labels().put("peer","Before");Members captured=f.duplicates();
        captured.onEmpty=()->{f.value.keyClashes(Set.of());registry.labels().put("peer","After");};tooltip(f,0,0);
        check(f.port.draws.contains("text:Clashes with \u00a7cAfter, :12.5:9.0:-1"),"outer emptiness reentry retains captured set and late registry labels");eq(f.value.keyClashMembers().size(),0,"membership replacement retained");eq(count(f.trace,"size"),2L,"one uniqueness and one formatter separator size read; no reread");eq(count(f.trace,"empty"),2L,"outer empty check and formatter empty check retained");
        Fixture late=new Fixture();Members original=late.duplicates();original.onIterate=()->late.value.keyClashes(Set.of());tooltip(late,0,0);check(late.port.draws.stream().anyMatch(s->s.contains("\u00a7cpeer, ")),"iterator reentry keeps captured membership");eq(late.value.keyClashMembers().size(),0,"iterator mutation retained");
        Fixture labelReentry=new Fixture();labelReentry.duplicates();labelReentry.labels.onClash=()->labelReentry.value.set(new Input.Binding(Input.Key.KEY_NONE));tooltip(labelReentry,0,0);check(!labelReentry.port.draws.isEmpty(),"no invented binding recheck after localization");eq(labelReentry.value.get().key(),Input.Key.KEY_NONE,"label callback mutation retained");
    }
    private static void failure(){
        Fixture f=new Fixture();Members members=f.duplicates();f.trace.throwAt="component:L";fails(IllegalStateException.class,()->f.key.paint(-1,-1,false),"binding label failure");check(!f.trace.contains("size"),"binding label failure precedes uniqueness");eq(f.port.fronts,0,"binding label failure before text draws");
        f.clear();f.trace.throwAt="size";fails(IllegalStateException.class,()->f.key.paint(-1,-1,false),"uniqueness failure");check(!f.trace.contains("width:F07357:L"),"uniqueness failure stops width");eq(f.port.fronts,0,"uniqueness failure stops shadow/front");check(hover(f,70,5),"button geometry survives later fill failure");
        f.clear();f.trace.throwAt="width:F07357:L";fails(IllegalStateException.class,()->f.key.paint(-1,-1,false),"first width failure");check(f.trace.contains("size")&&!f.trace.contains("end:536870912"),"width failure follows uniqueness and stops shadow");
        for(String stage:List.of("size","empty","iterate","next","component:clashesWith","width:F13892:Clashes with \u00a7cpeer, ","rounded:-1879048192","text:F13892:Clashes with \u00a7cpeer, ")){
            Fixture cut=new Fixture();cut.duplicates();cut.trace.throwAt=stage;fails(IllegalStateException.class,()->tooltip(cut,0,0),"tooltip failure at "+stage);eq(cut.trace.get(cut.trace.size()-1),stage,"no later operation/cleanup at "+stage);
        }
        Fixture retained=new Fixture();Members captured=retained.duplicates();captured.onEmpty=()->{retained.value.keyClashes(Set.of());throw new IllegalStateException("empty mutation");};fails(IllegalStateException.class,()->tooltip(retained,0,0),"empty callback failure propagates");eq(retained.value.keyClashMembers().size(),0,"failed empty callback mutation not rolled back");check(retained.port.draws.isEmpty(),"failed empty callback prevents tooltip draw");
        Fixture second=new Fixture();second.duplicates();second.trace.throwAt="empty";second.trace.throwNth=2;fails(IllegalStateException.class,()->tooltip(second,0,0),"formatter second emptiness failure");eq(count(second.trace,"empty"),2L,"both emptiness reads reached");check(!second.trace.contains("iterate"),"formatter emptiness failure precedes iteration");
        Fixture separator=new Fixture();separator.duplicates();separator.trace.throwAt="size";separator.trace.throwNth=2;fails(IllegalStateException.class,()->tooltip(separator,0,0),"separator size failure after next");check(separator.trace.contains("next")&&!separator.trace.contains("component:clashesWith"),"formatter size failure stops localized tooltip lookup");
        Fixture concurrent=new Fixture();Members changing=concurrent.duplicates();int[] reads={0};changing.onSize=()->{if(++reads[0]==2)changing.values.add(new Input.KeyClash("late",Input.KeySource.LUNAR,new Object()));};fails(ConcurrentModificationException.class,()->tooltip(concurrent,0,0),"source live iterator fails on reentrant separator-size mutation");eq(changing.values.size(),3,"failed live iteration retains mutation");check(concurrent.port.draws.isEmpty(),"failed live iteration draws nothing");
        Fixture iteration=new Fixture();Members iter=iteration.duplicates();iter.onIterate=()->{iter.values.add(new Input.KeyClash("third",Input.KeySource.MINECRAFT,new Object()));};tooltip(iteration,0,0);check(iteration.port.draws.stream().anyMatch(s->s.contains("peer, third")),"live iterator observes pre-iteration collection mutation");
        members.onSize=null;
    }
    private static void format(){
        Trace trace=new Trace();Labels labels=new Labels(trace);
        labels.template="[$0]|[$1$s]|[%1$s]";eq(labels.component("clashesWith","\u00a7cA$0\\B"),"[\u00a7cA$0\\B]|[\u00a7cA$0\\B]|[\u00a7cA$0\\B]","literal positional replacement, no regex replacement or String.format");
        labels.template="%0";eq(labels.component("clashesWith","x"),"%0","percent token without a dollar in template skips matcher");
        labels.template="$9 $2147483648 $0 $1";eq(labels.component("clashesWith","x"),"$9 $2147483648 x $1","invalid/missing positional indices remain literal");
        labels.template="$0";Object broken=new Object(){public String toString(){throw new IllegalStateException("argument");}};eq(labels.component("clashesWith",broken),"$0","source catches argument toString exception");eq(labels.component("clashesWith",(Object)null),"$0","null positional argument remains literal");
        Object fatal=new Object(){public String toString(){throw new AssertionError("fatal argument");}};fails(AssertionError.class,()->labels.component("clashesWith",fatal),"formatter does not catch Errors");
        labels.template="${missing}";fails(NullPointerException.class,()->labels.component("clashesWith","x"),"empty original named-variable registry fails");labels.template="%{missing}";eq(labels.component("clashesWith","x"),"%{missing}","no-dollar guard also applies to named percent token");
        labels.template="Clashes with %s";eq(labels.component("clashesWith","x"),"Clashes with %s","no synthetic Java format syntax");labels.template="clashesWith";eq(labels.component("clashesWith","x"),"clashesWith","missing label stays key without synthetic appended argument");
    }
    private static InventorySettingsScreen screen(Fixture f){InventoryMod owner=new InventoryMod(6,()->1000,()->1000);owner.initialize();InventorySettingsScreen screen=owner.settingsScreen(f.context);screen.controls().clear();screen.controls().add(f.key);screen.layout(0,0,220,180);return screen;}
    private static void screen(){
        Fixture f=new Fixture();f.duplicates();InventorySettingsScreen screen=screen(f);f.clear();float mx=f.key.x()+f.key.width()-80,my=f.key.y()+4;screen.paint(mx,my,false);
        before(f.trace,"clearClip","component:clashesWith","top-level dispatch after clip clear even when hovered flag false");check(f.trace.lastIndexOf("pop")<f.trace.indexOf("component:clashesWith"),"screen matrix pop precedes clash tooltip");check(f.port.draws.contains("text:Clashes with \u00a7cpeer, "+":"+(mx+12.5F)+":"+(my+9)+":-1"),"screen absolute pointer tooltip geometry");
        f.clear();screen.paint(f.key.x()+1,my,true);check(!f.trace.contains("component:clashesWith"),"row name hover does not dispatch clash tooltip");
        f.key.enabled(()->false);f.clear();screen.paint(mx,my,true);check(f.trace.contains("component:clashesWith"),"inner button dispatch independent of inherited row enabled gate");f.key.enabled(()->true);
        f.key.layout(f.key.x(),300,f.key.width());f.clear();screen.paint(mx,304,true);check(!f.trace.contains("component:clashesWith"),"offscreen key does not dispatch inherited clash tooltip");
        Fixture nested=new Fixture();nested.duplicates();InventorySettings.Builder builder=new InventorySettings.Builder();Options.Category category=new Options.Category("category");builder.nested(category,b->b.add(nested.value));builder.bake("test");CategoryGroup group=new CategoryGroup(nested.context,category,null,factory(nested.context));InventorySettingsScreen grouped=screen(nested);grouped.controls().clear();grouped.controls().add(group);grouped.layout(0,0,220,180);InventoryScalarControls.Key child=(InventoryScalarControls.Key)group.children().get(0);nested.clear();grouped.paint(child.x()+child.width()-80,child.y()+4,true);check(!nested.trace.contains("component:clashesWith"),"C_02105 keeps absence of nested clash-tooltip dispatch");
        Fixture scroll=new Fixture();scroll.duplicates();InventorySettingsScreen scrolled=screen(scroll);scrolled.controls().add(new Control(scroll.context,new Options.Category("tail"),null){public float height(){return 200;}public boolean half(){return false;}public void paint(float mx,float my,boolean hovered){}});scrolled.layout(0,0,220,80);scrolled.paint(100,40,true);scrolled.scroll().velocity(-40);scroll.clear();scrolled.paint(scroll.key.x()+scroll.key.width()-80,scroll.key.y()+4-8,true);check(scroll.trace.contains("component:clashesWith"),"scroll-adjusted button hover dispatches");check(scroll.port.draws.stream().anyMatch(s->s.startsWith("text:Clashes with \u00a7cpeer, ")&&s.contains(":"+(scroll.key.y()+4-8+9)+":-1")),"scrolled tooltip uses absolute screen y");
    }
    private static void metadata(){
        Fixture f=new Fixture();var value=f.options.enumeration("enum",InventorySearch.Position.BOTTOM_MIDDLE,Enum::name);
        for(Options.UiType type:Options.UiType.values()){
            value.uiType(type);Control control=create(f.context,value,null);check(control instanceof InventoryScalarControls.Enumeration,"enum factory independent of metadata "+type);control.layout(0,0,200);value.set(InventorySearch.Position.BOTTOM_MIDDLE);check(control.press(86,1,0),"full enum left geometry for "+type);eq(value.get(),InventorySearch.Position.TOP_LEFT,"full enum mutation for "+type);eq(value.uiType(),type,"factory retains metadata "+type);
        }
        InventoryMod owner=new InventoryMod(6,()->1000,()->1000);owner.initialize();
        eq(owner.search.theme.uiType(),Options.UiType.DROPDOWN,"concrete Theme metadata");eq(owner.search.theme.icon(),Options.Icon.PI_COLOR_PALETTE_STROKE,"Theme stroke icon");
        eq(owner.search.scale.uiType(),Options.UiType.DROPDOWN,"concrete Scale metadata");eq(owner.search.scale.icon(),Options.Icon.PI_MAXIMIZE_LINE_ARROW_STROKE,"Scale stroke icon");
        for(Options.Value<?> concrete:List.of(owner.search.theme,owner.search.scale,owner.search.position)){Options.UiType type=concrete.uiType();Options.Icon icon=concrete.icon();Control control=create(f.context,concrete,null);check(control instanceof InventoryScalarControls.Enumeration,"actual concrete enum selects full control "+concrete.id());control.layout(0,0,200);eq(concrete.uiType(),type,"concrete metadata retained "+concrete.id());eq(concrete.icon(),icon,"concrete icon retained "+concrete.id());}
        value.uiType(Options.UiType.RADIO);InventoryScalarControls.Enumeration compact=new InventoryScalarControls.Enumeration(f.context,value,null);compact.layout(0,0,100);check(compact.press(41,1,0),"explicit embedded compact geometry remains width-60");
    }
}
