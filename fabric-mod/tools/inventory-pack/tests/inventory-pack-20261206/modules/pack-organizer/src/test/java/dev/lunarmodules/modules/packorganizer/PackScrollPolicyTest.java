package dev.lunarmodules.modules.packorganizer;

import java.util.*;

public final class PackScrollPolicyTest {
    private static int checks;private static long scenarios;
    private static void check(boolean value,String label){checks++;if(!value)throw new AssertionError(label);}
    private static void same(float expected,float actual,String label){check(Float.floatToIntBits(expected)==Float.floatToIntBits(actual),label+" "+expected+" != "+actual);}
    private static final class Mouse implements PackScroll.Primitives {
        boolean[] values;int reads;
        public boolean leftMouseDown(){return values[Math.min(reads++,values.length-1)];}
    }
    /** Independently transcribed C_02115. Only m_09969/73/92_43 and constructor
     * are callable by C_01981; f_05297 has no writer on that path. */
    private static final class Reference {
        float x,y,w,h,offset,content;double speed;boolean clamp,drag,gate;int reads;boolean[] mouse;
        boolean hit(float a,float b){return a>=x&&a<=x+w&&b>y&&b<y+h;}
        boolean button(){return mouse[Math.min(reads++,mouse.length-1)];}
        boolean wheel(int delta){if(delta!=0&&gate&&content>=h){speed+=delta/3.0F;return true;}return false;}
        float begin(boolean firstParent,boolean secondParent){gate=firstParent;if(!secondParent&&speed!=0.0)speed=0.0;double part=Math.round(speed/5.0);speed-=part;if(speed!=0.0)offset=(float)(offset+part);if(clamp){if(offset<-content+h){offset=-content+h;speed=0.0;}if(offset>0.0F){offset=0.0F;speed=0.0;}}return offset;}
        List<String> end(float a,float b,boolean hover){
            clamp=true;boolean overflow=content>h;if(drag&&!button())drag=false;
            float viewport=h,body=content,pct=viewport/body*100.0F,thumb=viewport/100.0F*pct,translated=offset/100.0F*pct;
            if(button()&&drag){float local=b-y,fraction=local/h;offset=-(content*fraction)+thumb/2.0F+fraction;}
            List<String> commands=new ArrayList<>();
            if(overflow){boolean over=a>=x&&a<=x+w&&b>y-translated&&b<y+thumb-translated;
                if(offset<-content+viewport){offset=-content+viewport;speed=0.0;}if(offset>0.0F){offset=0.0F;speed=0.0;}
                commands.add("fill:"+x+":"+y+":"+w+":"+h+":540884285");commands.add("fill:"+x+":"+(y-translated)+":"+w+":"+thumb+":"+(!hover||!over&&(!button()||!drag)?551740130:1625481954));}
            if(!overflow&&offset!=0.0F)offset=0.0F;return commands;
        }
    }
    public static void reference(){
        float[] dimensions={-10,0,0.5f,1,37.25f,80,200,Float.NaN,Float.POSITIVE_INFINITY};double[] speeds={-120,-7.5,-3,-1,0,0.1,2.5,5,9,120,Double.NaN,Double.POSITIVE_INFINITY};Random random=new Random(0x62e9a1c7L);
        for(int scenario=0;scenario<16000;scenario++){
            scenarios++;PackHostFixture f=new PackHostFixture();Mouse m=new Mouse();int[] parentCalls={0};boolean[] parents={true,true};PackScroll s=new PackScroll(f,(x,y)->parents[Math.min(parentCalls[0]++,1)],m,f.offset);Reference r=new Reference();
            float h=dimensions[random.nextInt(dimensions.length)],content=dimensions[random.nextInt(dimensions.length)];s.layout(10,20,4,h);s.contentHeight(content);r.x=10;r.y=20;r.w=4;r.h=h;r.content=content;double speed=speeds[random.nextInt(speeds.length)];s.velocity(speed);r.speed=speed;
            s.scroll(-random.nextInt(400));r.offset=s.scroll();
            if(random.nextBoolean()){s.mouseDown(12,21,2);r.drag=r.hit(12,21);}
            for(int frame=0;frame<4;frame++){
                parents[0]=random.nextBoolean();parents[1]=random.nextBoolean();parentCalls[0]=0;boolean[] buttons={random.nextBoolean(),random.nextBoolean(),random.nextBoolean(),random.nextBoolean()};m.values=buttons;m.reads=0;r.mouse=buttons;r.reads=0;
                float x=random.nextBoolean()?12:50,y=dimensions[random.nextInt(dimensions.length)];boolean hover=random.nextBoolean();f.clear();float before=r.begin(parents[0],parents[1]);s.begin(f,x,y,hover);
                same(before,s.scroll(),"begin offset scenario "+scenario);same(before,f.offset.value(),"shared offset after begin");check(Double.doubleToLongBits(r.speed)==Double.doubleToLongBits(s.velocity()),"begin residual speed");check(parentCalls[0]==2,"independent parent samples");
                List<String> expected=r.end(x,y,hover);s.end(f,x,y,hover);same(r.offset,s.scroll(),"end offset scenario "+scenario);check(Double.doubleToLongBits(r.speed)==Double.doubleToLongBits(s.velocity()),"end speed");check(r.drag==s.dragging()&&r.gate==s.wheelEnabled(),"end drag/gate");check(r.reads==m.reads,"mouse primitive sampling order");check(expected.equals(f.events.stream().filter(e->e.startsWith("fill:")).toList()),"scroll geometry/colors");
                // add/subtract can preserve NaN and infinity; use the actual IEEE result.
                same(before-before,f.offset.value(),"shared offset subtraction");f.offset.subtract(f.offset.value());
                if(Float.isNaN(f.offset.value())){break;}
                int delta=new int[]{-120,0,1,120}[random.nextInt(4)];check(r.wheel(delta)==s.wheel(delta),"wheel gate");check(Double.doubleToLongBits(r.speed)==Double.doubleToLongBits(s.velocity()),"wheel float division widened to double");
            }
        }
    }
    public static void edges(){
        PackHostFixture f=new PackHostFixture();PackScroll s=new PackScroll(f,(x,y)->true,f,f.offset);s.layout(10,20,4,80);s.contentHeight(160);check(s.hit(10,21)&&s.hit(14,21)&&!s.hit(12,20)&&!s.hit(12,100),"scroll inclusive x strict y");check(!s.wheel(-120),"wheel gate starts false");s.begin(f,0,0,false);s.end(f,0,0,false);check(s.wheel(-120),"wheel enabled by parent even hover false");s.begin(f,0,0,false);same(-8,s.scroll(),"inertial rounded step");s.end(f,0,0,false);
        s.velocity(1);s.scroll(-10);s.begin(f,0,0,false);same(-10,s.scroll(),"small residual not discarded");check(s.velocity()==1,"residual remains forever without step");s.end(f,0,0,false);
        s.contentHeight(80);check(s.wheel(1),"equality allows wheel though no overflow");s.contentHeight(10);s.scroll(-100);s.begin(f,0,0,false);same(0,s.scroll(),"clamp lower then upper for short content");s.end(f,0,0,false);
        s.enabled(()->false);check(s.hit(10,21)&&!s.mouseDown(10,21,0),"hit override ignores enabled but input gate preserves it");
        s.enabled(()->true);s.contentHeight(160);s.scroll(-20);s.mouseDown(12,30,2);f.mouse=true;f.clear();s.begin(f,12,60,true);s.end(f,12,60,true);same(-59.5f,s.scroll(),"drag formula includes original fractional addend");check(f.events.contains("fill:10.0:30.0:4.0:40.0:1625481954"),"thumb computed before current drag mutation");
    }
    public static void failure(){
        PackHostFixture f=new PackHostFixture();PackScroll s=new PackScroll(f,(x,y)->true,f,f.offset);s.layout(0,0,4,80);s.scroll(-7);f.fail="push";try{s.begin(f,0,0,true);throw new AssertionError();}catch(IllegalStateException expected){checks++;}same(-7,f.offset.value(),"shared offset added before push failure");
        f.fail="";f.offset.subtract(-7);s.begin(f,0,0,true);f.fail="pop";try{s.end(f,0,0,true);throw new AssertionError();}catch(IllegalStateException expected){checks++;}same(-7,f.offset.value(),"pop failure prevents shared subtract");
    }
    public static void main(String[] args){edges();failure();reference();System.out.println("PackScrollPolicyTest: "+checks+" checks passed; "+scenarios+" source-shaped inert scenarios");}
}
