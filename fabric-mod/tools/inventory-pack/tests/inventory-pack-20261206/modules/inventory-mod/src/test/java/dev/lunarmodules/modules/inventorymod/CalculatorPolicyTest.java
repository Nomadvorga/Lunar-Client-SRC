package dev.lunarmodules.modules.inventorymod;

import java.lang.ref.SoftReference;
import java.lang.reflect.Field;
import java.util.*;
import java.util.concurrent.ExecutionException;

/** C_04238's class-lifetime format/cache selection and cache-get boundary.
 * Does not certify the JDK fallback as a Guava implementation. */
public final class CalculatorPolicyTest {
    private static int checks;
    private static void eq(Object actual,Object expected,String label){checks++;if(!Objects.equals(actual,expected))throw new AssertionError(label+": "+actual+" != "+expected);}
    private static void sameFailure(Throwable expected,Runnable action){checks++;try{action.run();}catch(Throwable actual){if(actual==expected)return;throw new AssertionError("Wrong exception identity",actual);}throw new AssertionError("Expected failure");}
    private static Object field(Object target,String name)throws Exception{Field field=target.getClass().getDeclaredField(name);field.setAccessible(true);return field.get(target);}
    private static void lifetime()throws Exception{
        InventoryMod beforeFirstUse=new InventoryMod(30);
        eq(field(beforeFirstUse.search,"calculator"),null,"constructing Search does not initialize calculator utility");
        Calculator first=new Calculator();eq(first.formatted("1234+1",false),"1,235","initial display locale");
        Locale.setDefault(Locale.GERMANY);
        Calculator later=new Calculator();eq(later.formatted("1234+1",false),"1,235","later facade retains class-init display format");
        eq(first.formatted("1234+1",false),"1,235","old facade retains display format");
        eq(later.formatNumber(1234),"1.234","formatNumber integer branch observes current locale");
        eq(later.formatNumber(1.25),"1,25","formatNumber fractional branch observes current locale");
        eq(later.formatNumber(1E12),"1E12","scientific formatter retains ROOT locale");
        eq(field(first,"cache")==field(later,"cache"),true,"default facades share class-lifetime cache");
        Calculator clocked=new Calculator(()->0L);eq(field(first,"cache")==field(clocked,"cache"),false,"explicit clock opts into isolated fallback");
        Locale.setDefault(Locale.US);
    }
    private static void overlay(){
        List<String> inputs=new ArrayList<>();Calculator cache=new Calculator((Calculator.Cache)text->{inputs.add(text);return 42D;});
        InventoryMod mod=new InventoryMod(30);mod.search.setCalculator(cache);mod.search.setQuery("1+1");
        InventorySearch.Canvas canvas=new InventorySearch.Canvas(){
            public void push(){}public void pop(){}public void scale(float x,float y){}public void coordinateScale(double x,double y){}
            public void clip(int x,int y,int w,int h,double scale){}public void flush(){}public void clipState(Rect clip,double x,double y){}
            public void fill(int x,int y,int w,int h,int color){}
            public void panelMask(int x,int y,int w,int h,boolean first,boolean second,double scale){}
            public void panelMask(int x,int y,int w,int h,boolean first,boolean second,double scaleX,double scaleY){}
            public void resetPanelMask(){}public int textWidth(String text){return text.length()*6;}public void text(String text,int x,int y,boolean shadow,float scale){}
        };
        InventorySearch.Layout layout=mod.search.render(canvas,null,800,600,2,"Search",List.of(),List.of());
        eq(inputs,List.of("1+1"),"overlay routes actual query through injected cache");eq(layout.result()," = 42","overlay uses injected result");
        eq(layout.query(),"","calculator result hides displayed query as before");
    }
    private static void cacheBoundary(){
        List<String> inputs=new ArrayList<>();Calculator scripted=new Calculator((Calculator.Cache)text->{inputs.add(text);return 42D;});
        eq(scripted.evaluate(" 2X3 "),42D,"backend controls cached value");eq(scripted.evaluate(" 2X3 "),42D,"every evaluation dispatches cache get");
        eq(inputs,List.of(" 2X3 "," 2X3 "),"cache key identity/whitespace preserved");
        Calculator checked=new Calculator((Calculator.Cache)text->{throw new ExecutionException(new IllegalStateException("loader"));});
        eq(Double.isNaN(checked.evaluate("1+1")),true,"checked loading failure becomes NaN");
        eq(checked.validated("1+1"),Optional.empty(),"validation omits checked loading failure");
        eq(checked.formatted("1+1",false),null,"display omits checked loading failure");eq(checked.chat("1+1="),null,"chat omits checked loading failure");
        RuntimeException runtime=new IllegalArgumentException("unchecked");Calculator unchecked=new Calculator((Calculator.Cache)text->{throw runtime;});
        sameFailure(runtime,()->unchecked.evaluate("1+1"));sameFailure(runtime,()->unchecked.formatted("1+1",false));
        Error error=new AssertionError("loader error");Calculator fatal=new Calculator((Calculator.Cache)text->{throw error;});sameFailure(error,()->fatal.evaluate("1+1"));
        Calculator noValue=new Calculator((Calculator.Cache)text->null);checks++;try{noValue.evaluate("1+1");throw new AssertionError("Expected unboxing failure");}catch(NullPointerException expected){}
        List<String> validated=new ArrayList<>();Calculator filter=new Calculator((Calculator.Cache)text->{validated.add(text);return 6D;});
        eq(filter.validated("2X3"),Optional.empty(),"validation rejects uppercase X before cache");eq(validated,List.of(),"rejected key never reaches cache");
        eq(filter.formatted("2X3",false),"6","display uses cache without validation");eq(validated,List.of("2X3"),"display preserves key case");
    }
    @SuppressWarnings("unchecked") private static void fallback()throws Exception{
        long[] now={0L};List<Long> reads=new ArrayList<>();Calculator local=new Calculator(()->{reads.add(now[0]);return now[0];});
        eq(local.evaluate("2+2"),4D,"fallback loads expression");
        Object backend=field(local,"cache");Map<String,Object> entries=(Map<String,Object>)field(backend,"entries");Object first=entries.get("2+2");
        now[0]=299_999_999_999L;eq(local.evaluate("2+2"),4D,"fallback access before expiration");
        Object refreshed=entries.get("2+2");eq(first==refreshed,false,"fallback access refreshes timestamp record");
        Field value=refreshed.getClass().getDeclaredField("value");value.setAccessible(true);SoftReference<Double> reference=(SoftReference<Double>)value.get(refreshed);
        reference.clear();now[0]++;eq(local.evaluate("2+2"),4D,"fallback reloads cleared soft value");
        now[0]+=300_000_000_000L;eq(local.evaluate("2+2"),4D,"fallback reloads at idle threshold");
        int before=reads.size();checks++;try{local.evaluate(null);throw new AssertionError("Expected null cache key rejection");}catch(NullPointerException expected){}
        eq(reads.size(),before,"null fallback key fails before clock observation");
        eq(Double.isNaN(local.evaluate("(")),true,"parser failure still caches NaN");
    }
    public static void main(String[] args)throws Exception{
        Locale previous=Locale.getDefault();Locale.setDefault(Locale.US);
        try{lifetime();cacheBoundary();fallback();overlay();}finally{Locale.setDefault(previous);}
        System.out.println("CalculatorPolicyTest: "+checks+" checks PASS; class-lifetime formats/shared default cache, exact checked-failure boundary and bounded JDK fallback");
    }
}
