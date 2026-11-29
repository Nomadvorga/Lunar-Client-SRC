import java.lang.reflect.*;
import java.nio.file.*;
import java.util.*;

/** Read-only access to the UNCHANGED RecoveredClassVerifier parser. Never target-loads.
 * Independently predicts all canonical facts, transforming only exact typed CP Fieldrefs
 * and field declaration-key prefixes. String literals and every other fact stay exact. */
public final class OracleBridge {
    static SortedMap<String,String> facts(byte[] bytes) throws Exception {
        Class<?> parser=Class.forName("RecoveredClassVerifier$Parser");
        Constructor<?> constructor=parser.getDeclaredConstructor(byte[].class); constructor.setAccessible(true);
        Method parse=parser.getDeclaredMethod("parse"); parse.setAccessible(true);
        Object snapshot;
        try { snapshot=parse.invoke(constructor.newInstance((Object)bytes)); }
        catch(InvocationTargetException e) { throw new IllegalArgumentException("unchanged oracle rejected class",e.getCause()); }
        Method facts=snapshot.getClass().getDeclaredMethod("facts"); facts.setAccessible(true);
        @SuppressWarnings("unchecked") SortedMap<String,String> result=(SortedMap<String,String>)facts.invoke(snapshot);
        return new TreeMap<>(result);
    }
    static Object typed(Object v,Map<RestoreCapturedFieldNames.Key,RestoreCapturedFieldNames.Rule> rules) {
        if(!(v instanceof List<?> list))return v;
        // Canonical CP Fieldref = [9,[7,[1,owner]],[12,[1,name],[1,descriptor]]].
        if(list.size()==3&&Objects.equals(list.get(0),9L)) {
            List<?> owner=node(list.get(1),7,2), nt=node(list.get(2),12,3);
            String o=utf(owner.get(1)), n=utf(nt.get(1)), d=utf(nt.get(2));
            var r=rules.get(new RestoreCapturedFieldNames.Key(o,n,d));
            if(r!=null)return List.of(9L,owner,List.of(12L,List.of(1L,r.to()),nt.get(2)));
        }
        List<Object> out=new ArrayList<>(); for(Object x:list)out.add(typed(x,rules)); return out;
    }
    static List<?> node(Object v,int tag,int size) {
        if(!(v instanceof List<?> l)||l.size()!=size||!Objects.equals(l.get(0),(long)tag))throw new IllegalArgumentException("oracle canonical typed shape");
        return l;
    }
    static String utf(Object v) { return (String)node(v,1,2).get(1); }
    static SortedMap<String,String> expected(String owner,SortedMap<String,String> before,Map<RestoreCapturedFieldNames.Key,RestoreCapturedFieldNames.Rule> rules) {
        SortedMap<String,String> out=new TreeMap<>();
        for(var e:before.entrySet()) {
            String key=e.getKey();
            for(var r:rules.values())if(r.from().owner().equals(owner)) {
                String prefix="field/"+RestoreCapturedFieldNames.json(List.of(r.from().name(),r.from().desc()))+"/";
                if(key.startsWith(prefix)) { key="field/"+RestoreCapturedFieldNames.json(List.of(r.to(),r.from().desc()))+"/"+key.substring(prefix.length()); break; }
            }
            Object parsed=new Json(e.getValue()).read();
            Object transformed=typed(parsed,rules);
            if(e.getKey().equals("class/bootstrap-methods")) {
                List<String> bootstraps=new ArrayList<>();
                for(Object item:(List<?>)parsed)bootstraps.add(RestoreCapturedFieldNames.json(typed(new Json((String)item).read(),rules)));
                Collections.sort(bootstraps); transformed=bootstraps;
            }
            String value=RestoreCapturedFieldNames.json(transformed);
            RestoreCapturedFieldNames.check(out.put(key,value)==null,"oracle predicted declaration collision");
        }
        return out;
    }
    static List<Object> differences(SortedMap<String,String> a,SortedMap<String,String> b) {
        Set<String> keys=new TreeSet<>(a.keySet()); keys.addAll(b.keySet()); List<Object> out=new ArrayList<>();
        for(String key:keys)if(!Objects.equals(a.get(key),b.get(key)))out.add(RestoreCapturedFieldNames.map("fact",key,"left",a.get(key),"right",b.get(key)));
        return out;
    }
    static Map<String,Object> authorized(String owner,byte[] before,byte[] after,Map<RestoreCapturedFieldNames.Key,RestoreCapturedFieldNames.Rule> rules) throws Exception {
        var a=facts(before); var b=facts(after); var expected=expected(owner,a,rules);
        // Re-parse both representations to avoid superficial JSON escape differences.
        var canonical=new TreeMap<String,String>();
        b.forEach((k,v)->canonical.put(k,RestoreCapturedFieldNames.json(new Json(v).read())));
        var unexpected=differences(expected,canonical);
        RestoreCapturedFieldNames.check(unexpected.isEmpty(),"unchanged oracle found unauthorized facts: "+RestoreCapturedFieldNames.json(unexpected));
        return RestoreCapturedFieldNames.map("owner",owner,"beforeFactCount",a.size(),"afterFactCount",b.size(),
            "expectedFacts",expected.size(),"allActualDifferences",differences(a,b),"unauthorizedDifferences",unexpected,
            "onlyAuthorizedFieldIdentityDifferences",true,"unchangedRecoveredClassVerifierParser",true);
    }
    static final class Json {
        final String s; int p;
        Json(String s) { this.s=s; }
        Object read() { Object v=value(); white(); if(p!=s.length())throw new IllegalArgumentException("JSON trailing bytes"); return v; }
        void white() { while(p<s.length()&&Character.isWhitespace(s.charAt(p)))p++; }
        Object value() {
            white(); char c=s.charAt(p);
            if(c=='{') { p++; Map<String,Object> m=new LinkedHashMap<>(); white(); if(s.charAt(p)=='}') { p++; return m; } while(true) { white(); String key=string(); white(); if(s.charAt(p++)!=':')throw new IllegalArgumentException("JSON object colon"); m.put(key,value()); white(); char sep=s.charAt(p++); if(sep=='}')return m; if(sep!=',')throw new IllegalArgumentException("JSON object"); } }
            if(c=='[') { p++; List<Object> a=new ArrayList<>(); white(); if(s.charAt(p)==']') { p++; return a; } while(true) { a.add(value()); white(); char sep=s.charAt(p++); if(sep==']')return a; if(sep!=',')throw new IllegalArgumentException("JSON array"); } }
            if(c=='"')return string();
            if(s.startsWith("null",p)) { p+=4; return null; }
            if(s.startsWith("true",p)) { p+=4; return true; }
            if(s.startsWith("false",p)) { p+=5; return false; }
            int start=p; if(c=='-')p++; while(p<s.length()&&Character.isDigit(s.charAt(p)))p++;
            if(start==p)throw new IllegalArgumentException("JSON scalar"); return Long.parseLong(s.substring(start,p));
        }
        String string() {
            p++; StringBuilder b=new StringBuilder();
            while(true) { char c=s.charAt(p++); if(c=='"')return b.toString(); if(c!='\\') { b.append(c); continue; }
                char e=s.charAt(p++); switch(e) { case '"','\\','/' -> b.append(e); case 'b' -> b.append('\b'); case 'f' -> b.append('\f'); case 'n' -> b.append('\n'); case 'r' -> b.append('\r'); case 't' -> b.append('\t'); case 'u' -> { b.append((char)Integer.parseInt(s.substring(p,p+4),16)); p+=4; } default -> throw new IllegalArgumentException("JSON escape"); }
            }
        }
    }
}
