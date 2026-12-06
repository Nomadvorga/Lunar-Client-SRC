package dev.lunarmodules.modules.screenshot;

import java.util.ArrayList;
import java.util.List;
import static dev.lunarmodules.modules.screenshot.ScreenshotTest.*;

/** Original C_02046/C_04798 operands, topology, batch boundaries and Z policy. */
public final class PopupGeometryTest {
    static final class Canvas implements UploadProgress.Canvas {
        final List<List<PopupGeometry.Vertex>> batches=new ArrayList<>();
        public double sourceZ(){return 17.25;}
        public void triangles(List<PopupGeometry.Vertex> vertices){batches.add(vertices);}
    }
    public static void main(String[] args){
        int before=checks;Canvas canvas=new Canvas();List<String> text=new ArrayList<>();
        UploadProgress.Font font=new UploadProgress.Font(){
            public List<String> wrap(String value,float width){return List.of("one","two");}
            public float width(String value){return value.length()*3.25F;}
            public float draw(String value,float x,float y,int color){text.add(value+"@"+x+","+y);return x+width(value);}
        };
        UploadProgress progress=new UploadProgress("fixture",font,font,()->1000L);progress.setProgress(50);
        progress.render(canvas,7.25F,8.5F);
        eq(25,canvas.batches.size(),"three fills, twelve arcs, eight lines, two bars");
        eq(798,canvas.batches.stream().mapToInt(List::size).sum(),"original six vertices per rectangle/arc segment");
        for(int i=0;i<25;i++){
            boolean arc=i>=3&&i<=10||i>=15&&i<=18;
            eq(arc?60:6,canvas.batches.get(i).size(),"batch topology "+i);
            int color=i<7?-1358954496:i<15?1076176165:i<23?553648127:i==23?1621271202:-11561732;
            for(PopupGeometry.Vertex vertex:canvas.batches.get(i)){
                eq(color,vertex.argb(),"per-vertex source color "+i);
                eq(i<3||i>=23?0.0:17.25,vertex.z(),"literal versus shared Z "+i);
            }
        }
        eq(new PopupGeometry.Vertex(9.75,48.5,0.0,-1358954496),canvas.batches.get(0).get(0),"fill starts x+half,y+height");
        eq(new PopupGeometry.Vertex(9.75,11.0,17.25,-1358954496),canvas.batches.get(3).get(0),"filled arc inner center");
        eq(new PopupGeometry.Vertex(7.25,11.0,17.25,-1358954496),canvas.batches.get(3).get(2),"top-left outer cardinal");
        eq(new PopupGeometry.Vertex(132.25,45.5,17.25,1076176165),canvas.batches.get(7).get(0),"first border inner radius3");
        eq(new PopupGeometry.Vertex(133.25,45.5,17.25,1076176165),canvas.batches.get(7).get(2),"first border outer radius4");
        eq(new PopupGeometry.Vertex(10.25,45.5,0.0,-11561732),canvas.batches.get(24).get(0),"bar bottom-left");
        eq(new PopupGeometry.Vertex(69.75,45.5,0.0,-11561732),canvas.batches.get(24).get(1),"bar filled width59.5");
        check(text.contains("one@13.25,14.5")&&text.contains("two@13.25,22.5"),"font row spacing after background batches");
        check(text.contains("50%@64.875,37.5"),"font-centered source endpoint operands");
        // Lookup quantization is intentionally not Math.sin/cos of the original arbitrary angle.
        double at189=Math.cos(7783/8192.0F*Math.PI);
        eq(at189,PopupGeometry.cosine(-189.0*Math.PI/180.0),"negative-angle truncate/remainder/index reflection");
        eq(Math.cos(4096/8192.0F*Math.PI),PopupGeometry.cosine(Math.PI/2),"source table at quarter cycle");
        eq(-Math.cos(4096/8192.0F*Math.PI),PopupGeometry.sine(0.0),"sine retains source phase lookup error");
        eq(-1.0,PopupGeometry.cosine(Math.PI),"half-cycle sign reflection");
        eq(1.0,PopupGeometry.cosine(Math.PI*2),"cycle remainder");
        fails(UnsupportedOperationException.class,()->progress.render(new UploadProgress.Canvas(){},0,0));
        canvas.batches.clear();progress.setProgress(200);progress.render(canvas,0,0);
        eq(122.0,canvas.batches.get(24).get(1).x(),"clamped100 inner right3+119");
        canvas.batches.clear();progress.setProgress(-10);progress.render(canvas,0,0);
        eq(canvas.batches.get(24).get(0).x(),canvas.batches.get(24).get(1).x(),"clamped0 retains degenerate triangles");
        System.out.println("PopupGeometryTest PASS: "+(checks-before)+" checks; original popup tessellation, colors, quantization and batch geometry.");
    }
}
