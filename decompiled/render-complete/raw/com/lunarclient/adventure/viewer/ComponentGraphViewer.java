/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.lunarclient.adventure.viewer;

import com.lunarclient.adventure.viewer.ComponentCarry;
import com.mxgraph.layout.hierarchical.mxHierarchicalLayout;
import com.mxgraph.model.mxGeometry;
import com.mxgraph.model.mxICell;
import com.mxgraph.swing.mxGraphComponent;
import com.mxgraph.util.mxConstants;
import com.mxgraph.util.mxRectangle;
import com.mxgraph.view.mxStylesheet;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import javax.swing.JFrame;
import lombok.Generated;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import net.kyori.adventure.util.HSVLike;
import org.jetbrains.annotations.NotNull;
import org.jgrapht.Graph;
import org.jgrapht.Graphs;
import org.jgrapht.ext.JGraphXAdapter;
import org.jgrapht.graph.AbstractBaseGraph;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleDirectedGraph;
import org.jgrapht.traverse.DepthFirstIterator;

public class ComponentGraphViewer
extends JFrame {
    private static final Dimension DEFAULT_SIZE = new Dimension(1000, 600);
    private final AtomicInteger idCounter = new AtomicInteger();
    private boolean closed = false;

    public ComponentGraphViewer(@NotNull Component component) {
        super();
        this.addWindowListener(new WindowAdapter(){

            @Override
            public void windowClosing(WindowEvent windowEvent) {
                ComponentGraphViewer.this.closed = true;
            }
        });
        this.setTitle("Component Graph Viewer");
        this.setDefaultCloseOperation(2);
        this.pack();
        this.setVisible(true);
        this.setPreferredSize(DEFAULT_SIZE);
        this.setSize(DEFAULT_SIZE);
        SimpleDirectedGraph<ComponentCarry, DefaultEdge> simpleDirectedGraph = new SimpleDirectedGraph<ComponentCarry, DefaultEdge>(DefaultEdge.class);
        this.populateComponent(simpleDirectedGraph, component);
        this.setGraph(simpleDirectedGraph);
    }

    private ComponentCarry createCarry(Component component) {
        return new ComponentCarry(this.idCounter.getAndIncrement(), component.children(List.of()));
    }

    private ComponentCarry populateComponent(Graph<ComponentCarry, DefaultEdge> graph, Component component) {
        ComponentCarry componentCarry = this.createCarry(component);
        graph.addVertex(componentCarry);
        this.populateComponentChildren(graph, componentCarry, component.children());
        return componentCarry;
    }

    private void populateComponentChildren(Graph<ComponentCarry, DefaultEdge> graph, ComponentCarry componentCarry, List<Component> list) {
        for (Component component : list) {
            ComponentCarry componentCarry2 = this.createCarry(component);
            graph.addVertex(componentCarry2);
            graph.addEdge(componentCarry, componentCarry2);
            this.populateComponentChildren(graph, componentCarry2, component.children());
        }
    }

    public void pauseExecution() {
        try {
            do {
                Thread.sleep(200L);
            } while (!this.closed);
        }
        catch (InterruptedException interruptedException) {}
    }

    private void setGraph(AbstractBaseGraph<ComponentCarry, DefaultEdge> abstractBaseGraph) {
        Object object;
        this.changeGraph(abstractBaseGraph);
        JGraphXAdapter<ComponentCarry, DefaultEdge> jGraphXAdapter = new JGraphXAdapter<ComponentCarry, DefaultEdge>(abstractBaseGraph);
        mxStylesheet mxStylesheet2 = jGraphXAdapter.getStylesheet();
        Map<String, Object> map = mxStylesheet2.getDefaultVertexStyle();
        map.put(mxConstants.STYLE_SHAPE, "rectangle");
        map.put(mxConstants.STYLE_ROUNDED, 0.4);
        map.put(mxConstants.STYLE_STROKEWIDTH, 3);
        map.put(mxConstants.STYLE_FONTCOLOR, "#ffffff");
        map.put(mxConstants.STYLE_FILLCOLOR, "#616161");
        map.put(mxConstants.STYLE_STROKECOLOR, "#999999");
        map.put(mxConstants.STYLE_SPACING, 5);
        map.put(mxConstants.STYLE_ALIGN, "center");
        mxStylesheet2.getCellStyle("VERTEX", map);
        mxStylesheet2.setDefaultVertexStyle(map);
        Map<String, Object> map2 = mxStylesheet2.getDefaultEdgeStyle();
        map2.put(mxConstants.STYLE_ROUNDED, 0.25);
        map2.put(mxConstants.STYLE_STROKEWIDTH, 2);
        map2.put(mxConstants.STYLE_STROKECOLOR, "#ff2e2e");
        map2.put(mxConstants.STYLE_FONTCOLOR, "#000000");
        mxStylesheet2.getCellStyle("EDGE", map2);
        mxStylesheet2.setDefaultEdgeStyle(map2);
        for (Map.Entry<mxICell, ComponentCarry> object22 : jGraphXAdapter.getCellToVertexMap().entrySet()) {
            Object object2;
            object = object22.getKey();
            Component component = object22.getValue().getDelegate();
            if (component.hasStyling() && (object2 = component.color()) != null) {
                HSVLike hSVLike = object2.asHSV();
                HSV hSV = new HSV(hSVLike.h(), hSVLike.s(), hSVLike.v());
                jGraphXAdapter.setCellStyle("VERTEX;strokeColor=" + object2.asHexString() + ";fillColor=" + TextColor.color(hSV).asHexString() + ";labelPadding=10", new Object[]{object});
            }
            object2 = object.getGeometry();
            ((mxRectangle)object2).setWidth(((mxRectangle)object2).getWidth() + 10.0);
            ((mxRectangle)object2).setHeight(((mxRectangle)object2).getHeight() + 10.0);
            object.setGeometry((mxGeometry)object2);
        }
        mxGraphComponent mxGraphComponent2 = new mxGraphComponent(jGraphXAdapter);
        mxGraphComponent2.setConnectable(false);
        mxGraphComponent2.getGraph().setAllowDanglingEdges(false);
        mxGraphComponent2.setSize(DEFAULT_SIZE);
        Container container = this.getContentPane();
        container.add(mxGraphComponent2);
        container.setBounds(10, 10, container.getWidth() - 20, container.getHeight() - 20);
        object = new mxHierarchicalLayout(jGraphXAdapter);
        ((mxHierarchicalLayout)object).execute(jGraphXAdapter.getDefaultParent());
    }

    private void changeGraph(AbstractBaseGraph<ComponentCarry, DefaultEdge> abstractBaseGraph) {
        abstractBaseGraph = (AbstractBaseGraph)abstractBaseGraph.clone();
        DepthFirstIterator depthFirstIterator = new DepthFirstIterator(abstractBaseGraph);
        while (depthFirstIterator.hasNext()) {
            ComponentCarry componentCarry = (ComponentCarry)depthFirstIterator.next();
            VisualComponent visualComponent = new VisualComponent(componentCarry.getId(), componentCarry.getDelegate());
            this.replaceVertex(abstractBaseGraph, componentCarry, visualComponent);
            visualComponent.setName(PlainTextComponentSerializer.plainText().serialize(componentCarry.getDelegate()));
        }
    }

    private <V, E> void replaceVertex(Graph<V, E> graph, V v, V v2) {
        graph.addVertex(v2);
        List<Object> list = Graphs.successorListOf(graph, v);
        for (int i = 0; i < list.size(); ++i) {
            Iterator<String> v3 = list.get(i);
            Object string = "" + i;
            DefaultEdge defaultEdge = new DefaultEdge((String)string){
                final /* synthetic */ String val$finalStr;
                {
                    this.val$finalStr = string;
                    super();
                }

                @Override
                public String toString() {
                    return this.val$finalStr;
                }
            };
            graph.addEdge(v2, v3, defaultEdge);
        }
        List<String> list2 = Graphs.predecessorListOf(graph, v);
        for (Object string : list2) {
            Object object;
            int n = 0;
            List<Object> list3 = Graphs.successorListOf(graph, string);
            for (int i = 0; i < list3.size(); ++i) {
                object = list3.get(i);
                if (!object.equals(v)) continue;
                n += i;
                break;
            }
            final String string2 = "" + n;
            object = new DefaultEdge(){

                @Override
                public String toString() {
                    return string2;
                }
            };
            graph.addEdge(string, v2, object);
        }
        graph.removeVertex(v);
    }

    static {
    }

    private record HSV(float h, float s, float v) implements HSVLike
    {
        private HSV(float f, float f2, float f3) {
            super();
            this.h = f;
            this.s = f2;
            this.v = f3;
        }
    }

    private static class VisualComponent
    extends ComponentCarry {
        private String name = "";

        public VisualComponent(int n, Component component) {
            super(n, component);
        }

        @Override
        public String toString() {
            return this.name;
        }

        @Generated
        public void setName(String string) {
            this.name = string;
        }
    }
}

