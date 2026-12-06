package dev.lunarmodules.modules.inventorymod;

import java.lang.ref.SoftReference;
import java.math.BigDecimal;
import java.text.*;
import java.util.*;
import java.util.concurrent.ExecutionException;
import java.util.function.LongSupplier;
import java.util.regex.Pattern;

/** C_04238's token rewrite/tree reducer, including its left-associative power and loose grammar. */
public final class Calculator {
    private static final Cache DEFAULT_CACHE=new LocalCache(System::nanoTime);
    private static final Map<String,Double> MULTIPLIERS=Map.of("k",1000.0,"m",1000000.0,"b",1.0E9,"t",1.0E12,"s",64.0,"e",160.0);
    private static final Pattern SKIP=Pattern.compile("[ _,]"),DIGIT=Pattern.compile("[0-9.]"),ALLOWED=Pattern.compile("[\\(\\)0-9 _.,kmbtseKMBTSE+\\-*/x^%]");
    private static final DecimalFormat scientific=(DecimalFormat)DecimalFormat.getInstance(Locale.ROOT).clone(),display=new DecimalFormat("#,##0.#");
    static {scientific.applyPattern("#.#####E0");}
    /** Supply the target's actual Guava LoadingCache::get for native library
     * semantics; only ExecutionException is translated by C_04238.m_23941. */
    @FunctionalInterface public interface Cache {Double get(String text) throws ExecutionException;}
    private record Cached(SoftReference<Double> value,long access){}
    /** Bounded JDK fallback; not a Guava concurrency/GC/failure-equivalence claim. */
    private static final class LocalCache implements Cache {
        private final LongSupplier nanos;private final Map<String,Cached> entries=new HashMap<>();
        LocalCache(LongSupplier nanos){this.nanos=Objects.requireNonNull(nanos);}
        public synchronized Double get(String text){Objects.requireNonNull(text);long now=nanos.getAsLong();Cached c=entries.get(text);Double v=c==null?null:c.value().get();if(v==null||now-c.access()>=300_000_000_000L)v=uncached(text);entries.put(text,new Cached(new SoftReference<>(v),now));return v;}
    }
    private final Cache cache;
    /** Isolated fallback with an explicit test/application clock. */
    public Calculator(LongSupplier nanos){this(new LocalCache(nanos));}
    public Calculator(Cache cache){this.cache=Objects.requireNonNull(cache);}
    public Calculator(){this(DEFAULT_CACHE);}
    public double evaluate(String text){try{return cache.get(text);}catch(ExecutionException failure){return Double.NaN;}}
    public Optional<Double> validated(String text){if(!ALLOWED.matcher(text).replaceAll("").isEmpty())return Optional.empty();double v=evaluate(text);return Double.isNaN(v)?Optional.empty():Optional.of(v);}
    public String formatted(String text,boolean suppressIdentical){double n=evaluate(text);if(Double.isNaN(n)||Double.isInfinite(n))return null;String result=display.format(BigDecimal.valueOf(n));return result.length()>30||suppressIdentical&&result.equals(text)?null:result;}
    public String formatNumber(double n){if(Math.abs(n-0.0)<1.0E-8||Math.abs(n)>=1.0E12)return scientific.format(n);if(Math.abs(n%1.0-0.0)<1.0E-8){char point=DecimalFormatSymbols.getInstance().getDecimalSeparator();return String.format("%,f",n).split("\\"+point)[0];}return String.format("%,f",n).replaceAll("0+$","");}
    public record ChatResult(String prefix,String value,int prefixColor,int valueColor){}
    public ChatResult chat(String input){input=input.replaceAll(" ","");boolean equal=input.endsWith("=");if(equal)input=input.substring(0,input.length()-1);var n=validated(input);return n.isEmpty()?null:new ChatResult(equal?" ":" = ",formatNumber(n.get()),0xAAAAAA,0x55FF55);}
    private enum Kind{NUMBER,GROUP,OPERATION}
    private record Token(String value,Kind kind,Double number){Token(String value,Kind kind){this(value,kind,kind==Kind.NUMBER?Double.parseDouble(value):Double.NaN);}Token(double number){this("",Kind.NUMBER,number);}}
    public static double uncached(String input){try{var chars=new LinkedList<String>();for(String c:input.toLowerCase(Locale.ROOT).split(""))if(!SKIP.matcher(c).matches())chars.add(c);return tree(tokens(chars)).value();}catch(Exception failure){return Double.NaN;}}
    private static Queue<Token> tokens(Queue<String> input){var output=new LinkedList<Token>();Token previous=null;
        while(!input.isEmpty()){String c=input.remove();if(MULTIPLIERS.containsKey(c)){
            Token last=output.removeLast();var group=new ArrayList<Token>();group.add(last);if(last.kind()==Kind.GROUP&&last.value().equals(")")){int depth=1;while(depth>0&&!output.isEmpty()){Token t=output.removeLast();group.add(t);if(t.kind()==Kind.GROUP&&t.value().equals(")"))depth++;if(t.kind()==Kind.GROUP&&t.value().equals("("))depth--;}}
            Collections.reverse(group);if(output.peekLast()!=null&&output.peekLast().kind()==Kind.GROUP&&output.peekLast().value().equals(")"))output.add(new Token("*",Kind.OPERATION));
            output.add(new Token("(",Kind.GROUP));output.addAll(group);output.add(new Token("*",Kind.OPERATION));output.add(new Token(MULTIPLIERS.get(c)));previous=new Token(")",Kind.GROUP);output.add(previous);
        }else if(!DIGIT.matcher(c).matches()){
            if(c.equals("(")||c.equals(")")){if(previous!=null&&(previous.value().equals(")")||previous.kind()==Kind.NUMBER)&&c.equals("("))output.add(new Token("*",Kind.OPERATION));previous=new Token(c,Kind.GROUP);output.add(previous);}
            else{previous=new Token(c,Kind.OPERATION);output.add(previous);}
        }else{var number=new StringBuilder(c);while(!input.isEmpty()&&DIGIT.matcher(input.peek()).matches())number.append(input.remove());if(previous!=null&&previous.value().equals(")"))output.add(new Token("*",Kind.OPERATION));previous=new Token(number.toString(),Kind.NUMBER);output.add(previous);}}
        return output;
    }
    private interface Node{double value();}
    private record NumberNode(double value)implements Node{}
    private static final class Operation implements Node{
        Token token;Node left,right;boolean resolved;
        public double value(){String op=token.value();if(left==null){if(!op.equals("+")&&!op.equals("-"))return Double.NaN;left=new NumberNode(0.0);}double a=left.value(),b=right.value();return switch(op){case "+"->a+b;case "-"->a-b;case "*","x"->a*b;case "/"->a/b;case "%"->a%b;case "^"->Math.pow(a,b);default->Double.NaN;};}
        int priority(){return switch(token.value()){case "+","-"->1;case "*","x","/","%"->2;case "^"->3;default->0;};}
    }
    private static Node tree(Queue<Token> tokens){if(tokens.isEmpty())return new NumberNode(Double.NaN);var nodes=new ArrayList<Node>();while(!tokens.isEmpty())nodes.add(next(tokens));boolean found=true;
        while(nodes.size()>1&&found){int at=-1,priority=-1;for(int i=0;i<nodes.size();i++)if(nodes.get(i) instanceof Operation op){int p=op.priority();if(i==0||nodes.get(i-1) instanceof Operation left&&!left.resolved)p=4;if(p>priority&&!op.resolved){at=i;priority=p;}}
            found=at!=-1;if(found){Operation op=(Operation)nodes.get(at);if(at<=nodes.size()-2){op.right=nodes.get(at+1);nodes.remove(at+1);}if(at>=1){op.left=nodes.get(at-1);if(op.left instanceof Operation left&&!left.resolved)op.left=null;else nodes.remove(at-1);}op.resolved=true;}}
        return nodes.get(0);
    }
    private static Node next(Queue<Token> tokens){Token t=tokens.remove();return switch(t.kind()){
        case OPERATION->{var op=new Operation();op.token=t;yield op;}
        case NUMBER->new NumberNode(t.number());
        case GROUP->{var nested=new LinkedList<Token>();int depth=1;while(depth>0){Token c=tokens.remove();if(c.value().equals(")")&&--depth==0)continue;if(c.value().equals("("))depth++;nested.add(c);}yield tree(nested);}
    };}
}
