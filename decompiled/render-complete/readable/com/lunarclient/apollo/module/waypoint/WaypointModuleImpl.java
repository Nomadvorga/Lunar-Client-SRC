/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 *  org.spongepowered.configurate.ConfigurationNode
 *  org.spongepowered.configurate.serialize.SerializationException
 *  org.spongepowered.configurate.serialize.TypeSerializer
 */
package com.lunarclient.apollo.module.waypoint;

import com.lunarclient.apollo.common.location.ApolloBlockLocation;
import com.lunarclient.apollo.event.player.ApolloRegisterPlayerEvent;
import com.lunarclient.apollo.module.waypoint.Waypoint;
import com.lunarclient.apollo.module.waypoint.WaypointModule;
import com.lunarclient.apollo.network.NetworkTypes;
import com.lunarclient.apollo.option.config.Serializer;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.player.ApolloPlayer;
import com.lunarclient.apollo.recipients.Recipients;
import com.lunarclient.apollo.waypoint.v1.DisplayWaypointMessage;
import com.lunarclient.apollo.waypoint.v1.RemoveWaypointMessage;
import com.lunarclient.apollo.waypoint.v1.ResetWaypointsMessage;
import java.awt.Color;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import lombok.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.spongepowered.configurate.ConfigurationNode;
import org.spongepowered.configurate.serialize.SerializationException;
import org.spongepowered.configurate.serialize.TypeSerializer;

public final class WaypointModuleImpl
extends WaypointModule
implements Serializer {
    public WaypointModuleImpl() {
        super();
        this.serializer(Waypoint.class, new WaypointSerializer());
        this.handle(ApolloRegisterPlayerEvent.class, this::onPlayerRegister);
    }

    @Override
    public void displayWaypoint(@NonNull Recipients recipients2, @NonNull Waypoint waypoint) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (waypoint == null) {
            throw new NullPointerException("waypoint is marked non-null but is null");
        }
        DisplayWaypointMessage displayWaypointMessage = this.toProtobuf(waypoint);
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(displayWaypointMessage));
    }

    @Override
    public void removeWaypoint(@NonNull Recipients recipients2, @NonNull String string) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (string == null) {
            throw new NullPointerException("waypointName is marked non-null but is null");
        }
        RemoveWaypointMessage removeWaypointMessage = RemoveWaypointMessage.newBuilder().setName(string).com_lunarclient_apollo_waypoint_v1_RemoveWaypointMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(removeWaypointMessage));
    }

    @Override
    public void removeWaypoint(@NonNull Recipients recipients, @NonNull Waypoint waypoint) {
        if (recipients == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (waypoint == null) {
            throw new NullPointerException("waypoint is marked non-null but is null");
        }
        this.removeWaypoint(recipients, waypoint.getName());
    }

    @Override
    public void resetWaypoints(@NonNull Recipients recipients2) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        ResetWaypointsMessage resetWaypointsMessage = ResetWaypointsMessage.getDefaultInstance();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetWaypointsMessage));
    }

    private void onPlayerRegister(ApolloRegisterPlayerEvent apolloRegisterPlayerEvent) {
        ApolloPlayer apolloPlayer = apolloRegisterPlayerEvent.getPlayer();
        List list = (List)this.getOptions().get(apolloPlayer, WaypointModule.DEFAULT_WAYPOINTS);
        if (list != null) {
            for (Waypoint waypoint : list) {
                ((AbstractApolloPlayer)apolloPlayer).sendPacket(this.toProtobuf(waypoint));
            }
        }
    }

    private DisplayWaypointMessage toProtobuf(Waypoint waypoint) {
        return DisplayWaypointMessage.newBuilder().setName(waypoint.getName()).setLocation(NetworkTypes.toProtobuf(waypoint.getLocation())).setColor(NetworkTypes.toProtobuf(waypoint.getColor())).setPreventRemoval(waypoint.isPreventRemoval()).setHidden(waypoint.isHidden()).com_lunarclient_apollo_waypoint_v1_DisplayWaypointMessage_build();
    }

    private static final class WaypointSerializer
    implements TypeSerializer<Waypoint> {
        private WaypointSerializer() {
            super();
        }

        public Waypoint com_lunarclient_apollo_module_waypoint_Waypoint_deserialize(Type type, ConfigurationNode configurationNode) {
            return Waypoint.builder().name(this.virtualNode(configurationNode, "name").getString()).location(ApolloBlockLocation.builder().world(this.virtualNode(configurationNode, "location", "world").getString()).x(this.virtualNode(configurationNode, "location", "x").getInt()).y(this.virtualNode(configurationNode, "location", "y").getInt()).z(this.virtualNode(configurationNode, "location", "z").getInt()).build()).color(Color.decode(this.virtualNode(configurationNode, "color").getString("#FFFFFF"))).preventRemoval(this.virtualNode(configurationNode, "prevent-removal").getBoolean()).hidden(this.virtualNode(configurationNode, "hidden").getBoolean()).build();
        }

        public void serialize(Type type, @Nullable Waypoint waypoint, ConfigurationNode configurationNode) {
            if (waypoint == null) {
                configurationNode.raw(null);
                return;
            }
            configurationNode.node(new Object[]{"name"}).set((Object)waypoint.getName());
            configurationNode.node(new Object[]{"location", "world"}).set((Object)waypoint.getLocation().getWorld());
            configurationNode.node(new Object[]{"location", "x"}).set((Object)waypoint.getLocation().getX());
            configurationNode.node(new Object[]{"location", "y"}).set((Object)waypoint.getLocation().getY());
            configurationNode.node(new Object[]{"location", "z"}).set((Object)waypoint.getLocation().getZ());
            configurationNode.node(new Object[]{"color"}).set((Object)String.format("#%06X", 0xFFFFFF & waypoint.getColor().getRGB()));
            configurationNode.node(new Object[]{"prevent-removal"}).set((Object)waypoint.isPreventRemoval());
            configurationNode.node(new Object[]{"hidden"}).set((Object)waypoint.isHidden());
        }

        private ConfigurationNode virtualNode(ConfigurationNode configurationNode, Object ... objectArray) {
            if (!configurationNode.hasChild(objectArray)) {
                throw new SerializationException("Required field " + Arrays.toString(objectArray) + " not found!");
            }
            return configurationNode.node(objectArray);
        }

        public void serialize(Type type, @Nullable Object object, ConfigurationNode configurationNode) {
            this.serialize(type, (Waypoint)object, configurationNode);
        }

        public Object java_lang_Object_deserialize(Type type, ConfigurationNode configurationNode) {
            return this.com_lunarclient_apollo_module_waypoint_Waypoint_deserialize(type, configurationNode);
        }
    }
}

