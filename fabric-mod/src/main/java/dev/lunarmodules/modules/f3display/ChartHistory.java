package dev.lunarmodules.modules.f3display;

import java.util.*;

/** The original ring-buffer and chart scales; all clocks and counters are caller supplied. */
public final class ChartHistory {
    public enum Kind { PING, RAM, FPS, GPU, BANDWIDTH }
    public final Kind kind;
    private final int[] values;
    private int index=-1,maximum,minimum;
    private long sum,lastSample,bytes;
    private int frames;
    private boolean wrapped;
    public ChartHistory(Kind kind,int version) {
        this.kind=kind;values=new int[kind==Kind.PING&&version<19?12:240];
        minimum=switch(kind){case PING->250;case RAM->256;case FPS->60;case GPU->100;case BANDWIDTH->2000;};
    }
    public void clear(){index=-1;wrapped=false;maximum=0;sum=0;}
    public void append(int value) {
        index++;if(index>=values.length){index=0;wrapped=true;}
        if(wrapped){int old=values[index];sum-=old;if(old==maximum&&value<maximum){maximum=0;for(int i=0;i<values.length;i++)if(i!=index&&values[i]>maximum)maximum=values[i];}}
        values[index]=value;sum+=value;if(value>maximum)maximum=value;
    }
    public int count(){return wrapped?values.length:index+1;}
    public int capacity(){return values.length;}
    public int latest(){return index<0?0:values[index];}
    public double average(){return count()==0?0:(double)sum/count();}
    public int maximum(){return Math.max(maximum,minimum);}
    public int[] chronological(){int n=count(),j=n;int[] out=new int[n];for(int i=index;i>=0;i--)out[--j]=values[i];if(wrapped)for(int i=values.length-1;i>index;i--)out[--j]=values[i];return out;}
    public void resetFrameClock(){lastSample=0;frames=0;}
    public void frame(long now) {
        if(kind!=Kind.FPS)throw new IllegalStateException("FPS history required");
        if(lastSample==0)lastSample=now;frames++;long elapsed=now-lastSample;
        if(elapsed>=50){append((int)(frames*(1000f/(float)elapsed)));frames=0;lastSample=now;}
    }
    public void sample(long now,int value) {
        if(now-lastSample>=100){lastSample=now;append(value);}
    }
    public void alignRam(boolean align,long maxBytes){minimum=align?Math.toIntExact(maxBytes/1048576L):256;}
    public void addBytes(int value){bytes+=value;}
    public void bandwidth(long now) {
        if(lastSample==0)lastSample=now;
        else if(now-lastSample>50){long elapsed=now-lastSample;double perSecond=bytes*(1000.0/elapsed);bytes=0;lastSample=now;append((int)(Math.log(perSecond)*1.44269504089*100));}
    }
    public static int varIntBytes(int value){for(int i=1;i<5;i++)if((value&(-1<<i*7))==0)return i;return 5;}
    public String format(int value){return switch(kind) {
        case PING->value+"ms";case GPU->value+"%";case FPS->value+" FPS";
        case RAM->value<1024?value+" MB":((int)(value/1024.0*10)/10.0)+" GB";
        case BANDWIDTH->bandwidthFormat(value);
    };}
    private static String bandwidthFormat(int value) {
        return switch(value){case 600->"64 B/s";case 1000->"1 KiB/s";case 1400->"16 KiB/s";case 2000->"1 MiB/s";default->{
            int n=(int)Math.pow(2,value/100.0);
            if(n<1024)yield n+" B/s";
            if((n>>10)<1024)yield (int)(n/1024.0*10)/10.0+" KiB/s";
            if((n>>20)<1024)yield (int)(n/1048576.0*10)/10.0+" MiB/s";
            yield (int)(n/1.073741824E9*10)/10.0+" GiB/s";
        }};
    }
    public int[] grid(){int m=maximum();return switch(kind) {
        case GPU->m>=120?new int[]{100}:new int[]{25,50};
        case BANDWIDTH->m>=2300?new int[]{2000}:new int[]{600,1000,1400};
        case PING->m>4000?new int[]{m/2}:m>2000?new int[]{1000}:m>1300?new int[]{500,1000}:m>600?new int[]{500}:new int[]{100};
        case FPS->m>1100?new int[]{1000}:m>600?new int[]{500}:m>300?new int[]{240}:m>240?new int[]{120}:m>120?new int[]{60}:m>90?new int[]{30,60}:m>45?new int[]{30}:m>30?new int[]{15}:m>15?new int[]{10}:null;
        case RAM->{int gb=m/1024;if(gb==0){if(m>=800)yield new int[]{512};if(m>=512)yield new int[]{256};}
            int v=gb>=16?gb/2:gb>=12?8:gb>=8?6:gb>=6?4:gb>=4?2:gb>=2?1:0;yield v==0?null:new int[]{v*1024};}
    };}
}
