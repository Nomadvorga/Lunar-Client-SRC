/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.common.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.Color;
import com.lunarclient.apollo.common.v1.ColorOrBuilder;
import com.lunarclient.apollo.common.v1.Component;
import java.util.List;

@Deprecated
public interface ComponentOrBuilder
extends MessageOrBuilder {
    public String getContent();

    public ByteString getContentBytes();

    public boolean hasColor();

    public Color getColor();

    public ColorOrBuilder getColorOrBuilder();

    public List<Component.TextDecorator> getDecoratorsList();

    public int getDecoratorsCount();

    public Component.TextDecorator getDecorators(int var1);

    public List<Integer> getDecoratorsValueList();

    public int getDecoratorsValue(int var1);

    public List<Component> getChildrenList();

    public Component getChildren(int var1);

    public int getChildrenCount();

    public List<? extends ComponentOrBuilder> getChildrenOrBuilderList();

    public ComponentOrBuilder getChildrenOrBuilder(int var1);
}

