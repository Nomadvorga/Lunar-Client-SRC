/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.limb.v1;

import com.google.protobuf.MessageOrBuilder;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.common.v1.UuidOrBuilder;
import com.lunarclient.apollo.limb.v1.ArmorPiece;
import java.util.List;

public interface ResetArmorPiecesMessageOrBuilder
extends MessageOrBuilder {
    public boolean hasPlayerUuid();

    public Uuid getPlayerUuid();

    public UuidOrBuilder getPlayerUuidOrBuilder();

    public List<ArmorPiece> getArmorPiecesList();

    public int getArmorPiecesCount();

    public ArmorPiece getArmorPieces(int var1);

    public List<Integer> getArmorPiecesValueList();

    public int getArmorPiecesValue(int var1);
}

