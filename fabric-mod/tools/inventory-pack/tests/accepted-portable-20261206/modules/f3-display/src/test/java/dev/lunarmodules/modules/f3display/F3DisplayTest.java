package dev.lunarmodules.modules.f3display;

import dev.lunarmodules.core.Anchor;
import java.util.*;
import static dev.lunarmodules.modules.f3display.F3Display.*;
import static dev.lunarmodules.modules.f3display.DebugProvider.*;

public final class F3DisplayTest {
    static int checks;
    static void eq(Object a,Object b){checks++;if(!Objects.equals(a,b))throw new AssertionError(a+" != "+b);}
    static void close(float a,float b){checks++;if(Math.abs(a-b)>.0001)throw new AssertionError(a+" != "+b);}
    static void exact(float a,float b){eq(Float.floatToIntBits(a),Float.floatToIntBits(b));}
    record Text(String value,float x,float y,int color,boolean shadow){}
    record Push(float x,float y,float scale){}
    record PieDraw(float x,float y,int depth){}
    record Histogram(int x,float y,int depth){}
    static class Canvas implements DebugCanvas {
        int depth,pies,histograms;final List<Text> text=new ArrayList<>();final List<String> order=new ArrayList<>();final List<float[]> fills=new ArrayList<>();
        final List<Push> pushes=new ArrayList<>();final List<Integer> textDepths=new ArrayList<>();final List<PieDraw> pieDraws=new ArrayList<>();final List<Histogram> histogramDraws=new ArrayList<>();
        public float textWidth(String s){return s.length()*6;}public float fontHeight(){return 9;}
        public void push(float x,float y,float scale){pushes.add(new Push(x,y,scale));depth++;}public void pop(){depth--;}
        public void fill(float x,float y,float w,float h,int color){fills.add(new float[]{x,y,w,h});order.add("fill");}
        public void text(String s,float x,float y,int color,boolean shadow){text.add(new Text(s,x,y,color,shadow));textDepths.add(depth);order.add("text");}
        public void pie(float x,float y,float r,double[] values,int[] colors,Integer custom){pies++;pieDraws.add(new PieDraw(x,y,depth));close(r,75);}
        public void histogram(int x,float y,int barWidth,int h,int color,int[] values,int maximum){histograms++;histogramDraws.add(new Histogram(x,y,depth));eq(h,50);}
        String all(){return text.stream().map(Text::value).reduce("",String::concat);}
        void clear(){text.clear();order.clear();fills.clear();pushes.clear();textDepths.clear();pieDraws.clear();histogramDraws.clear();}
    }
    static final class FractionalCanvas extends Canvas {
        public float textWidth(String s){return switch(s){case "Minecraft "->40.125f;case "fixture-version"->60.125f;case "Minecraft fixture-version"->100.25f;case "FPS: "->25.125f;case "60"->13.625f;case "FPS: 60"->38.75f;default->s.length()*5.375f+.1875f;};}
        public float fontHeight(){return 9.375f;}
        public float drawText(String s,float x,float y,int color,boolean shadow){throw new AssertionError("F3 uses integer painter calls and measured segment advances");}
    }
    static final class Provider implements DebugProvider {
        int picks;boolean emptyFluid;List<Pie> pie=List.of(new Pie(100,100,"root\u001erender"),new Pie(75,60,"fixture"));
        public Player player(){return new Player(-.001,63.123456,32.999,-1,-17,32,-180,181,"Fixture biome","fixture:world",(12<<20)|(4<<4),48000,.425f);}
        public String minecraftVersion(){return "fixture-version";}public String clientBrand(){return "fixture-brand";}public int fps(){return 60;}
        public Counts entities(){return new Counts(5,20);}public int particles(){return 17;}public String sounds(){return "fixture-sounds";}
        public Distances distances(){return new Distances(12,8);}public Server server(){return new Server(true,true,null);}
        public String postEffect(){return null;}public float gpu(){return 130.4f;}public Heap heap(){return new Heap(128L<<20,32L<<20,256L<<20);}
        public Hardware hardware(){return new Hardware("fixture-java","fixture-cpu",1920,1080,"fixture-device","fixture-renderer","fixture-vendor","fixture-driver");}
        public Target target(boolean fluid,float range,float partial){picks++;close(range,20);close(partial,.5f);return new Target(1,2,3,fluid?"fixture:fluid":"fixture:block",fluid,fluid&&emptyFluid,new LinkedHashMap<>(Map.of("level","3")),List.of("fixture:tag"));}
        public String targetEntity(){return "fixture:entity";}public List<Pie> profiler(){return pie;}
        public List<Row> lunar(LunarCategory c){return List.of(new Row("fixture-"+c+": ","yes"));}
    }
    static Frame frame(long now,boolean debug){return new Frame(800,600,30,debug,false,false,now,.5f);}
    static F3Display module(Child child){F3Display m=new F3Display(30);m.settings.enabled=true;m.add(child);return m;}
    static Child child(String id,Element... elements){Child c=new Child(id);c.elements.addAll(Arrays.asList(elements));return c;}
    public static void main(String[] args){
        eq(decimal(-1.239,2),"-1.23");eq(decimal(-.00001,3),"0.000");eq(decimal(12,5),"12.00000");eq(decimal(-1.9,0),"-1");eq(decimal(.1,3),"0.100");
        eq(facing(-180),"North");eq(axes(-157.5f),"+X -Z");eq(facing(22.5f),"Southwest");close(wrap(181),-179);
        F3Display defaults=new F3Display(30);eq(defaults.settings.enabled,false);defaults.loadChildren(List.of(),false);eq(defaults.children().size(),6);
        float[] ys={0,36,117,0,81,-67.5f};for(int i=0;i<ys.length;i++)close(defaults.children().get(i).y,ys[i]);
        eq(defaults.children().get(3).anchor,Anchor.TOP_RIGHT);eq(defaults.children().get(5).anchor,Anchor.BOTTOM_RIGHT);close(defaults.children().get(5).scale,.5f);
        eq(defaults.children().get(0).display.labelColor,-1504700);eq(defaults.children().get(0).elements,EnumSet.of(Element.MINECRAFT_VERSION,Element.FPS,Element.SERVER_INFO));
        defaults.loadChildren(List.of(),true);eq(defaults.children().size(),0);defaults.reset();eq(defaults.children().size(),6);
        eq(Element.POSITION.allowed(true,false),false);eq(Element.PIE_CHART.allowed(true,true),true);eq(Element.GPU_CHART.allowed(true,false),true);
        Canvas canvas=new Canvas();Provider provider=new Provider();Child fps=child("fixture",Element.FPS);F3Display m=module(fps);
        Layout start=m.render(canvas,provider,frame(1000,true)).get(0);close(start.x(),-42);close(start.width(),42);close(start.height(),9);
        Layout middle=m.render(canvas,provider,frame(1125,true)).get(0);close(middle.x(),-31);
        close(m.render(canvas,provider,frame(1250,true)).get(0).x(),2);close(m.render(canvas,provider,frame(1300,false)).get(0).x(),2);
        close(m.render(canvas,provider,frame(1325,false)).get(0).x(),-31);eq(m.render(canvas,provider,frame(1350,false)),List.of());eq(canvas.depth,0);
        // Bottom-center-left is a RIGHT horizontal anchor in C_04337, despite its name.
        fps.anchor=Anchor.BOTTOM_CENTER_L;Layout bottom=m.render(canvas,provider,frame(1400,true)).get(0);close(bottom.x(),800);eq(bottom.alignment(),Alignment.RIGHT);
        fps.anchor=Anchor.TOP_CENTER;close(m.render(canvas,provider,frame(1650,true)).get(0).x(),379);
        // All child backgrounds precede every foreground, using prior child width for right alignment.
        Child a=child("a",Element.FPS),b=child("b",Element.FPS);a.display.background=true;b.display.background=true;b.anchor=Anchor.TOP_RIGHT;
        F3Display two=new F3Display(30);two.settings.enabled=true;two.settings.enterAnimationDuration=0;two.add(a);two.add(b);canvas.clear();two.render(canvas,provider,frame(2000,true));
        eq(canvas.order.subList(0,2),List.of("fill","fill"));eq(canvas.order.get(2),"text");close(canvas.fills.get(0)[2],44);close(canvas.fills.get(0)[3],9);
        // Snapshot arithmetic and target pick range are source fixtures, with negative chunk masks/shifts.
        Child full=child("all",Element.values());full.showRegionFile=true;full.showTags=true;full.fluidShowTags=true;full.showClientBrand=true;full.showMood=true;
        F3Display all=module(full);all.settings.enterAnimationDuration=0;canvas.clear();provider.picks=0;all.render(canvas,provider,frame(3000,true));String rows=canvas.all();
        eq(rows.contains("XYZ: -0.001  63.12345  32.999"),true);eq(rows.contains("Chunk: -1 -2 2 [31 2 in r.-1.0.mca]"),true);
        eq(rows.contains("Section Relative: 15 15 0"),true);eq(rows.contains("Facing: North -Z (-180.0 / -179.0)"),true);
        eq(rows.contains("Client Light: 12 (12 sky, 4 block)"),true);eq(rows.contains("Day: 2"),true);eq(rows.contains("Mood: 43%"),true);
        eq(rows.contains("GPU: 100%"),true);eq(rows.contains("RAM Usage: 37%96/256 MB"),true);eq(rows.contains("fixture-vendor fixture-driver"),true);
        eq(rows.contains("Target Block: 1 2 3fixture:blocklevel: 3#fixture:tag"),true);eq(provider.picks,2);eq(rows.contains("Server: Integrated Server"),true);eq(rows.contains("Post: "),false);
        eq(canvas.pies>0,true);eq(all.capturesPie(),true);eq(all.capturesPing(),true);eq(all.capturesGpu(),true);
        // Retain last nonempty live profiler results; clear them only after no child prepares.
        provider.pie=List.of();canvas.clear();all.render(canvas,provider,frame(3100,true));eq(canvas.all().contains("root/render"),true);
        full.alwaysShow=false;all.settings.exitAnimationDuration=0;all.render(canvas,provider,frame(3200,false));canvas.clear();all.render(canvas,provider,frame(3300,true));eq(canvas.all().contains("root/render"),false);
        Child restricted=child("restricted",Element.POSITION,Element.GPU_UTILIZATION);F3Display reduced=module(restricted);reduced.settings.enterAnimationDuration=0;
        canvas.clear();reduced.render(canvas,provider,new Frame(800,600,30,true,true,true,4000,.5f));eq(canvas.all().contains("Position: Reduced"),true);eq(canvas.all().contains("XYZ:"),false);
        canvas.clear();reduced.render(canvas,provider,new Frame(800,600,30,true,false,true,4100,.5f));eq(canvas.all().contains("Position: "),false);
        // Selected unavailable charts disappear live and draw a real version message in preview.
        F3Display old=new F3Display(18);old.settings.enabled=true;old.settings.enterAnimationDuration=0;Child ping=child("ping",Element.PING_CHART);ping.display.background=true;old.add(ping);
        canvas.clear();old.render(canvas,provider,new Frame(800,600,18,true,false,false,5000,.5f));eq(canvas.text.size(),0);close(ping.width(),40);close(ping.height(),9);
        canvas.clear();old.render(canvas,provider,new Frame(800,600,18,true,true,false,5100,.5f));eq(canvas.all().contains("versions lower than 1.20.2"),true);close(ping.width(),242);close(ping.height(),52);eq(canvas.fills.size()>=5,true);
        boolean missing=false;Child missingChild=child("missing",Element.FPS);F3Display unsupported=module(missingChild);try{unsupported.render(canvas,new DebugProvider(){},frame(6000,true));}catch(UnsupportedOperationException e){missing=e.getMessage().contains("FPS");}eq(missing,true);eq(canvas.depth,0);
        Child colored=child("colored",Element.FPS);colored.display.labelColorEffect=pos->{close(pos,0);return 0xff123456;};colored.display.valueColorEffect=pos->{close(pos,0);return 0xff654321;};
        F3Display colorModule=module(colored);colorModule.settings.enterAnimationDuration=0;canvas.clear();colorModule.render(canvas,provider,frame(6100,true));eq(canvas.text.get(0).color,0xff123456);eq(canvas.text.get(1).color,0xff654321);
        colored.x=.25f;Layout scaled=colorModule.render(canvas,provider,new Frame(800,600,30,true,false,false,6200,.5f,2,1)).get(0);close(scaled.scale(),.5f);close(scaled.x(),3);
        // First fluid child determines shared empty-state capture for the complete frame.
        provider.emptyFluid=true;Child first=child("first",Element.TARGET_FLUID),second=child("second",Element.TARGET_FLUID);second.showEmpty=true;
        F3Display targets=module(first);targets.settings.enterAnimationDuration=0;targets.add(second);canvas.clear();provider.picks=0;targets.render(canvas,provider,frame(6300,true));eq(provider.picks,1);eq(canvas.all().contains("Target Fluid:"),false);
        first.showEmpty=true;second.showEmpty=false;canvas.clear();targets.render(canvas,provider,frame(6400,true));eq(canvas.text.stream().filter(t->t.value.equals("Target Fluid: ")).count(),2L);
        Canvas broken=new Canvas(){public void text(String s,float x,float y,int color,boolean shadow){throw new IllegalStateException("fixture text failure");}};
        try{colorModule.render(broken,provider,frame(6500,true));throw new AssertionError("expected fixture failure");}catch(IllegalStateException expected){eq(broken.depth,0);}
        fractionalTests();ringTests();System.out.println("F3DisplayTest PASS ("+checks+" assertions)");
    }
    static void fractionalTests(){
        Provider provider=new Provider();
        for(Alignment alignment:Alignment.values()){
            Child c=child("fractional-"+alignment,Element.MINECRAFT_VERSION,Element.FPS);c.autoAlign=false;c.alignment=alignment;c.x=62.49999237060547f;c.y=-3.7f;c.display.background=true;
            F3Display m=module(c);m.settings.enterAnimationDuration=0;FractionalCanvas canvas=new FractionalCanvas();m.render(canvas,provider,frame(7000,true));
            float previousWidth=c.width();exact(previousWidth,100.25f);canvas.clear();Layout l=m.render(canvas,provider,frame(7100,true)).get(0);
            eq(canvas.pushes,List.of(new Push(0,0,l.scale()),new Push(0,0,l.scale())));eq(canvas.depth,0);eq(canvas.textDepths,List.of(1,1,1,1));
            float width=canvas.textWidth("FPS: 60"),x=l.x();if(alignment==Alignment.RIGHT)x+=previousWidth-width;else if(alignment==Alignment.CENTER)x+=(previousWidth-width)/2;
            Text label=canvas.text.get(2),value=canvas.text.get(3);exact(label.x,(int)x);exact(label.y,(int)(l.y()+canvas.fontHeight()));exact(value.x,(int)(x+canvas.textWidth("FPS: ")));
            int left=(int)(x-1),top=(int)(l.y()+canvas.fontHeight()-1);float[] background=canvas.fills.get(1);
            exact(background[0],left);exact(background[1],top);exact(background[2],(int)(left+width+2)-left);exact(background[3],(int)(top+canvas.fontHeight())-top);
            if(alignment==Alignment.RIGHT){exact(label.x,125);eq((int)(l.x()+previousWidth-width),126);}
        }
        // Scale is the only outer transform, including both passes and the chart bridge inputs.
        Child graph=child("fractional-graph",Element.FPS,Element.PING_CHART);graph.x=10.1f;graph.y=-3.7f;graph.scale=1.375f;graph.autoAlign=false;graph.alignment=Alignment.CENTER;graph.display.background=true;
        F3Display m=module(graph);m.settings.enterAnimationDuration=0;m.ping(80);FractionalCanvas canvas=new FractionalCanvas();Frame f=new Frame(800,600,30,true,false,false,7200,.5f,1.25f,0);
        m.render(canvas,provider,f);canvas.clear();Layout l=m.render(canvas,provider,f).get(0);float ty=l.y()+canvas.fontHeight(),gx=l.x()+(242-242)/2f+1,gy=ty+1;
        // Version 30 uses 240 ping samples, so a single bar is one pixel wide.
        eq(canvas.pushes,List.of(new Push(0,0,l.scale()),new Push(0,0,l.scale())));eq(canvas.histogramDraws,List.of(new Histogram((int)(gx+240-1),gy,1)));eq(canvas.depth,0);
        float[] background=canvas.fills.get(1);exact(background[0],(int)(l.x()+1));exact(background[1],(int)(ty+1));exact(background[2],Math.round((l.x()+1)+240)-(int)(l.x()+1));exact(background[3],Math.round((ty+1)+50)-(int)(ty+1));
        // Unavailable-chart centering truncates the center, then truncates the final text X.
        Child unavailable=child("fractional-unavailable",Element.PING_CHART);unavailable.x=10.1f;unavailable.y=-3.7f;
        F3Display old=new F3Display(18);old.settings.enabled=true;old.settings.enterAnimationDuration=0;old.add(unavailable);canvas.clear();
        l=old.render(canvas,provider,new Frame(800,600,18,true,true,false,7300,.5f)).get(0);
        float center=l.x()+1+121,cy=l.y()+1+26;cy-=canvas.fontHeight()/2+1;Text message=canvas.text.get(1);
        exact(message.x,(int)((int)center-canvas.textWidth(message.value)/2));exact(message.y,(int)cy);eq(message.x==(int)center-canvas.textWidth(message.value)/2,false);
        // Pie geometry and legend remain absolute, with the source's own centered expressions.
        for(Alignment alignment:Alignment.values()){
            Child pie=child("fractional-pie-"+alignment,Element.PIE_CHART);pie.x=10.1f;pie.y=-3.7f;pie.autoAlign=false;pie.alignment=alignment;pie.display.background=true;
            m=module(pie);m.settings.enterAnimationDuration=0;canvas.clear();m.render(canvas,provider,frame(7400,true));canvas.clear();l=m.render(canvas,provider,frame(7500,true)).get(0);
            float px=switch(alignment){case LEFT->l.x()+75;case RIGHT->l.x()+150-75;case CENTER->l.x()+150/2f;};eq(canvas.pieDraws,List.of(new PieDraw(px,l.y()+75,1)));
            Text root=canvas.text.get(0);float rx=switch(alignment){case LEFT->l.x();case RIGHT->l.x()+150-canvas.textWidth(root.value);case CENTER->px-canvas.textWidth(root.value)/2;};
            exact(root.x,(int)rx);exact(root.y,(int)(l.y()+150+2));exact(canvas.fills.get(0)[0],(int)(rx-1));
            Text percent=canvas.text.get(1);float percentX=alignment==Alignment.RIGHT?rx-canvas.textWidth(percent.value)-5:rx+canvas.textWidth(root.value)+5;exact(percent.x,(int)percentX);
            eq(canvas.pushes,List.of(new Push(0,0,l.scale()),new Push(0,0,l.scale())));eq(canvas.depth,0);
        }
    }
    static void ringTests(){
        ChartHistory h=new ChartHistory(ChartHistory.Kind.PING,18);eq(h.capacity(),12);for(int i=1;i<=13;i++)h.append(i);eq(h.count(),12);eq(Arrays.toString(h.chronological()),"[2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13]");eq(h.average(),7.5);eq(h.latest(),13);eq(h.maximum(),250);
        h.append(1000);eq(h.maximum(),1000);for(int i=0;i<12;i++)h.append(1);eq(h.maximum(),250);h.clear();eq(h.count(),0);eq(h.average(),0.0);
        ChartHistory fps=new ChartHistory(ChartHistory.Kind.FPS,30);fps.frame(1000);fps.frame(1049);eq(fps.count(),0);fps.frame(1050);eq(fps.latest(),60);fps.append(120);eq(Arrays.toString(fps.grid()),"[30, 60]");fps.append(121);eq(Arrays.toString(fps.grid()),"[60]");
        ChartHistory bw=new ChartHistory(ChartHistory.Kind.BANDWIDTH,30);bw.bandwidth(1000);bw.addBytes(64);bw.bandwidth(1050);eq(bw.count(),0);bw.bandwidth(1064);eq(bw.latest(),996);eq(bw.format(600),"64 B/s");eq(bw.format(2000),"1 MiB/s");eq(ChartHistory.varIntBytes(127),1);eq(ChartHistory.varIntBytes(128),2);eq(ChartHistory.varIntBytes(-1),5);
        ChartHistory ram=new ChartHistory(ChartHistory.Kind.RAM,30);ram.sample(100,512);eq(Arrays.toString(ram.grid()),"[256]");eq(ram.format(1536),"1.5 GB");ram.alignRam(true,8L<<30);eq(ram.maximum(),8192);eq(Arrays.toString(ram.grid()),"[6144]");
    }
}
