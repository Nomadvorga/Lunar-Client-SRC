package dev.renderhud.cosmetics.particle;

import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.List;
import dev.renderhud.cosmetics.particle.ParticleRuntime.Color;
import dev.renderhud.cosmetics.particle.ParticleScheme.Component;

final class ParticleTint {
    private record Stop(float at,String path) { }
    static Color sample(Component c,String path,ParticleExpression.Context context) {
        JsonElement value=c.raw(path);
        if(value==null)return new Color(1,1,1,1);
        if(value.isJsonObject()) {
            JsonElement gradient=c.raw(path+"/gradient");List<Stop> stops=new ArrayList<>();
            if(gradient!=null&&gradient.isJsonObject()) { for(String key:gradient.getAsJsonObject().keySet())stops.add(new Stop(Float.parseFloat(key),path+"/gradient/"+key));stops.sort((a,b)->a.at>b.at?1:-1); }
            else if(gradient!=null&&gradient.isJsonArray()) { int n=gradient.getAsJsonArray().size();for(int i=0;i<n;i++)stops.add(new Stop((float)i/(n-1),path+"/gradient/"+i)); }
            if(stops.isEmpty())return new Color(1,1,1,1);if(stops.size()==1)return sample(c,stops.get(0).path,context);
            double d=c.eval(path+"/interpolant",0,context);d=d<0?0:d>1?1:d;Stop before=stops.get(0);
            if(d<before.at)return sample(c,before.path,context);
            for(int i=1;i<stops.size();i++) { Stop next=stops.get(i);if(next.at>d) { Color a=sample(c,before.path,context),b=sample(c,next.path,context);float f=(float)(d-before.at)/(next.at-before.at);return new Color(ParticleMath.lerp(a.red(),b.red(),f),ParticleMath.lerp(a.green(),b.green(),f),ParticleMath.lerp(a.blue(),b.blue(),f),ParticleMath.lerp(a.alpha(),b.alpha(),f)); }before=next; }
            return sample(c,before.path,context);
        }
        if(value.isJsonArray()&&(value.getAsJsonArray().size()==3||value.getAsJsonArray().size()==4))return new Color((float)c.eval(path+"/0",1,context),(float)c.eval(path+"/1",1,context),(float)c.eval(path+"/2",1,context),(float)c.eval(path+"/3",1,context));
        if(value.isJsonPrimitive()) {
            String text=value.getAsString();if(text.startsWith("#")&&(text.length()==7||text.length()==9))try { int n=Integer.parseInt(text.substring(1),16);return new Color((n>>16&255)/255f,(n>>8&255)/255f,(n&255)/255f,text.length()==9?(n>>24&255):1); }catch(NumberFormatException ignored) { }
        }
        return new Color(1,1,1,1);
    }
}
