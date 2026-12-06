package dev.lunarmodules.modules.inventorymod;

import java.util.ArrayList;
import java.util.List;

/** C_04899/C_04901 spatial depth tracker, including its asymmetric fourth subdivision. */
public final class DepthTree {
    private record Node(Rect rect,float value){}
    private static final class Tree {
        private final Node root;
        private List<Node> nodes;
        private float maximum;
        private Tree[] children;

        Tree(int x,int y,int width,int height,float initial){
            maximum=initial;
            root=new Node(Rect.sized(x,y,width,height),initial);
        }
        float query(Rect area){
            if(!root.rect.intersects(area))return Float.MIN_VALUE;
            if(area.contains(root.rect))return maximum;
            float value=root.value;
            if(nodes!=null)for(Node node:nodes)if(node.rect.intersects(area))value=Math.max(value,node.value);
            if(children!=null)for(Tree child:children)value=Math.max(value,child.query(area));
            return value;
        }
        void add(Node node){
            maximum=Math.max(maximum,node.value);
            if(children==null){
                if(nodes==null)nodes=new ArrayList<>(5);
                nodes.add(node);
                if(nodes.size()>5&&(root.rect.width()>5||root.rect.height()>5))split();
            }else distribute(node);
        }
        private void split(){
            int w=(int)Math.ceil(root.rect.width()/2.0),h=(int)Math.ceil(root.rect.height()/2.0);
            int rw=root.rect.width()-w,bh=root.rect.height()-h;
            children=new Tree[]{
                new Tree(root.rect.left(),root.rect.top(),w,h,root.value),
                new Tree(root.rect.left()+w,root.rect.top(),rw,h,root.value),
                new Tree(root.rect.left(),root.rect.top()+h,w,bh,root.value),
                new Tree(root.rect.left()+rw,root.rect.top()+bh,rw,bh,root.value)
            };
            List<Node> previous=nodes;nodes=null;
            for(Node node:previous)distribute(node);
        }
        private void distribute(Node node){
            boolean[] hit=new boolean[4];int count=0;
            for(int i=0;i<4;i++)if(hit[i]=children[i].root.rect.intersects(node.rect))count++;
            if(count>=2){if(nodes==null)nodes=new ArrayList<>();nodes.add(node);}
            else for(int i=0;i<4;i++)if(hit[i])children[i].add(node);
        }
    }

    private final Tree tree;
    private final List<Node> outside=new ArrayList<>();
    private final float initial;
    private float maximum;
    public DepthTree(int scaledWidth,int scaledHeight,float initial){
        this.initial=maximum=initial;tree=new Tree(0,0,scaledWidth,scaledHeight,initial);
    }
    /** C_04901 constructor fallback when the resolution object is absent. */
    public static DepthTree withoutResolution(float initial){return new DepthTree(1920,1080,initial);}
    public void add(Rect rect,float value){
        Node node=new Node(rect,value);
        if(tree.root.rect.intersects(rect))tree.add(node);
        if(!tree.root.rect.contains(rect))outside.add(node);
        maximum=Math.max(maximum,value);
    }
    public float query(Rect rect){
        float value=Math.max(initial,tree.query(rect));
        if(!tree.root.rect.contains(rect))for(Node node:outside)if(node.rect.intersects(rect))value=Math.max(value,node.value);
        return value;
    }
    public float max(){return maximum;}
}
