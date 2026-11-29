/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.network;

import com.google.protobuf.Duration;
import com.google.protobuf.Timestamp;
import com.lunarclient.apollo.common.ApolloEntity;
import com.lunarclient.apollo.common.cuboid.Cuboid3D;
import com.lunarclient.apollo.common.icon.AdvancedResourceLocationIcon;
import com.lunarclient.apollo.common.icon.ItemStackIcon;
import com.lunarclient.apollo.common.location.ApolloBlockLocation;
import com.lunarclient.apollo.common.location.ApolloLocation;
import com.lunarclient.apollo.common.location.ApolloPlayerLocation;
import com.lunarclient.apollo.common.location.HudPosition;
import com.lunarclient.apollo.common.profile.Profile;
import com.lunarclient.apollo.common.v1.BlockLocation;
import com.lunarclient.apollo.common.v1.Color;
import com.lunarclient.apollo.common.v1.Cuboid2D;
import com.lunarclient.apollo.common.v1.EntityId;
import com.lunarclient.apollo.common.v1.Icon;
import com.lunarclient.apollo.common.v1.ItemStackIcon;
import com.lunarclient.apollo.common.v1.Location;
import com.lunarclient.apollo.common.v1.PlayerLocation;
import com.lunarclient.apollo.common.v1.Profile;
import com.lunarclient.apollo.common.v1.ResourceLocationIcon;
import com.lunarclient.apollo.common.v1.SimpleResourceLocationIcon;
import com.lunarclient.apollo.common.v1.Uuid;
import com.lunarclient.apollo.module.packetenrichment.PlayerInfo;
import com.lunarclient.apollo.module.packetenrichment.raytrace.BlockHitResult;
import com.lunarclient.apollo.module.packetenrichment.raytrace.Direction;
import com.lunarclient.apollo.module.packetenrichment.raytrace.EntityHitResult;
import com.lunarclient.apollo.module.packetenrichment.raytrace.MissResult;
import com.lunarclient.apollo.module.packetenrichment.raytrace.RayTraceResult;
import com.lunarclient.apollo.packetenrichment.v1.BlockHit;
import com.lunarclient.apollo.packetenrichment.v1.EntityHit;
import com.lunarclient.apollo.packetenrichment.v1.Miss;
import com.lunarclient.apollo.packetenrichment.v1.RayTraceResult;
import com.lunarclient.apollo.util.Ranges;
import java.util.UUID;

public final class NetworkTypes {
    public static EntityId toProtobuf(ApolloEntity apolloEntity) {
        return EntityId.newBuilder().setEntityId(apolloEntity.getEntityId()).setEntityUuid(NetworkTypes.toProtobuf(apolloEntity.getEntityUuid())).com_lunarclient_apollo_common_v1_EntityId_build();
    }

    public static ApolloEntity fromProtobuf(EntityId entityId) {
        return new ApolloEntity(entityId.getEntityId(), NetworkTypes.fromProtobuf(entityId.getEntityUuid()));
    }

    public static Uuid toProtobuf(UUID uUID) {
        return Uuid.newBuilder().setHigh64(uUID.getMostSignificantBits()).setLow64(uUID.getLeastSignificantBits()).com_lunarclient_apollo_common_v1_Uuid_build();
    }

    public static UUID fromProtobuf(Uuid uuid) {
        return new UUID(uuid.getHigh64(), uuid.getLow64());
    }

    public static Color toProtobuf(java.awt.Color color) {
        return Color.newBuilder().setColor(color.getRGB()).com_lunarclient_apollo_common_v1_Color_build();
    }

    public static java.awt.Color fromProtobuf(Color color) {
        return new java.awt.Color(color.getColor());
    }

    public static com.lunarclient.apollo.hud.v1.HudPosition toProtobuf(HudPosition hudPosition) {
        return com.lunarclient.apollo.hud.v1.HudPosition.newBuilder().setX(hudPosition.getX()).setY(hudPosition.getY()).com_lunarclient_apollo_hud_v1_HudPosition_build();
    }

    public static HudPosition fromProtobuf(com.lunarclient.apollo.hud.v1.HudPosition hudPosition) {
        return HudPosition.builder().x(hudPosition.getX()).y(hudPosition.getY()).build();
    }

    public static Duration toProtobuf(java.time.Duration duration) {
        return Duration.newBuilder().setSeconds(duration.getSeconds()).setNanos(duration.getNano()).build();
    }

    public static java.time.Duration fromProtobuf(Duration duration) {
        return java.time.Duration.ofSeconds(duration.getSeconds()).withNanos(duration.getNanos());
    }

    public static Timestamp toProtobuf(long l) {
        return Timestamp.newBuilder().setSeconds(l / 1000L).setNanos((int)(l % 1000L * 1000000L)).build();
    }

    public static long fromProtobuf(Timestamp timestamp) {
        return timestamp.getSeconds() * 1000L + (long)(timestamp.getNanos() / 1000000);
    }

    public static com.lunarclient.apollo.packetenrichment.v1.PlayerInfo toProtobuf(PlayerInfo playerInfo) {
        return com.lunarclient.apollo.packetenrichment.v1.PlayerInfo.newBuilder().setPlayerUuid(NetworkTypes.toProtobuf(playerInfo.getPlayerUuid())).setLocation(NetworkTypes.toProtobuf(playerInfo.getLocation())).setSprinting(playerInfo.isSprinting()).setSneaking(playerInfo.isSneaking()).setJumping(playerInfo.isJumping()).setForwardSpeed(playerInfo.getForwardSpeed()).setStrafeSpeed(playerInfo.getStrafeSpeed()).com_lunarclient_apollo_packetenrichment_v1_PlayerInfo_build();
    }

    public static PlayerInfo fromProtobuf(com.lunarclient.apollo.packetenrichment.v1.PlayerInfo playerInfo) {
        return PlayerInfo.builder().playerUuid(NetworkTypes.fromProtobuf(playerInfo.getPlayerUuid())).location(NetworkTypes.fromProtobuf(playerInfo.getLocation())).sneaking(playerInfo.getSneaking()).sprinting(playerInfo.getSprinting()).jumping(playerInfo.getJumping()).forwardSpeed(playerInfo.getForwardSpeed()).strafeSpeed(playerInfo.getStrafeSpeed()).build();
    }

    public static com.lunarclient.apollo.packetenrichment.v1.RayTraceResult toProtobuf(RayTraceResult rayTraceResult) {
        RayTraceResult.Builder builder = com.lunarclient.apollo.packetenrichment.v1.RayTraceResult.newBuilder();
        if (rayTraceResult instanceof BlockHitResult) {
            BlockHitResult blockHitResult = (BlockHitResult)rayTraceResult;
            BlockHit blockHit = BlockHit.newBuilder().setHitLocation(NetworkTypes.toProtobuf(blockHitResult.getHitLocation())).setBlockLocation(NetworkTypes.toProtobuf(blockHitResult.getBlockLocation())).setDirection(NetworkTypes.toProtobuf(blockHitResult.getDirection())).com_lunarclient_apollo_packetenrichment_v1_BlockHit_build();
            builder.setBlock(blockHit);
        } else if (rayTraceResult instanceof EntityHitResult) {
            EntityHitResult entityHitResult = (EntityHitResult)rayTraceResult;
            EntityHit entityHit = EntityHit.newBuilder().setHitLocation(NetworkTypes.toProtobuf(entityHitResult.getHitLocation())).setEntityId(NetworkTypes.toProtobuf(entityHitResult.getEntityId())).com_lunarclient_apollo_packetenrichment_v1_EntityHit_build();
            builder.setEntity(entityHit);
        } else {
            builder.setMiss(Miss.getDefaultInstance());
        }
        return builder.com_lunarclient_apollo_packetenrichment_v1_RayTraceResult_build();
    }

    public static RayTraceResult fromProtobuf(com.lunarclient.apollo.packetenrichment.v1.RayTraceResult rayTraceResult) {
        if (rayTraceResult.hasBlock()) {
            BlockHit blockHit = rayTraceResult.getBlock();
            return BlockHitResult.builder().hitLocation(NetworkTypes.fromProtobuf(blockHit.getHitLocation())).blockLocation(NetworkTypes.fromProtobuf(blockHit.getBlockLocation())).direction(Direction.values()[blockHit.getDirectionValue() - 1]).build();
        }
        if (rayTraceResult.hasEntity()) {
            EntityHit entityHit = rayTraceResult.getEntity();
            return EntityHitResult.builder().hitLocation(NetworkTypes.fromProtobuf(entityHit.getHitLocation())).entityId(NetworkTypes.fromProtobuf(entityHit.getEntityId())).build();
        }
        return new MissResult();
    }

    public static com.lunarclient.apollo.packetenrichment.v1.Direction toProtobuf(Direction direction) {
        return com.lunarclient.apollo.packetenrichment.v1.Direction.forNumber(direction.ordinal() + 1);
    }

    public static Location toProtobuf(ApolloLocation apolloLocation) {
        return Location.newBuilder().setWorld(apolloLocation.getWorld()).setX(apolloLocation.getX()).setY(apolloLocation.getY()).setZ(apolloLocation.getZ()).com_lunarclient_apollo_common_v1_Location_build();
    }

    public static ApolloLocation fromProtobuf(Location location) {
        return ApolloLocation.builder().world(location.getWorld()).x(location.getX()).y(location.getY()).z(location.getZ()).build();
    }

    public static BlockLocation toProtobuf(ApolloBlockLocation apolloBlockLocation) {
        return BlockLocation.newBuilder().setWorld(apolloBlockLocation.getWorld()).setX(apolloBlockLocation.getX()).setY(apolloBlockLocation.getY()).setZ(apolloBlockLocation.getZ()).com_lunarclient_apollo_common_v1_BlockLocation_build();
    }

    public static ApolloBlockLocation fromProtobuf(BlockLocation blockLocation) {
        return ApolloBlockLocation.builder().world(blockLocation.getWorld()).x(blockLocation.getX()).y(blockLocation.getY()).z(blockLocation.getZ()).build();
    }

    public static PlayerLocation toProtobuf(ApolloPlayerLocation apolloPlayerLocation) {
        return PlayerLocation.newBuilder().setLocation(NetworkTypes.toProtobuf(apolloPlayerLocation.getLocation())).setYaw(apolloPlayerLocation.getYaw()).setPitch(apolloPlayerLocation.getPitch()).com_lunarclient_apollo_common_v1_PlayerLocation_build();
    }

    public static ApolloPlayerLocation fromProtobuf(PlayerLocation playerLocation) {
        return ApolloPlayerLocation.builder().location(NetworkTypes.fromProtobuf(playerLocation.getLocation())).yaw(playerLocation.getYaw()).pitch(playerLocation.getPitch()).build();
    }

    public static Cuboid2D toProtobuf(com.lunarclient.apollo.common.cuboid.Cuboid2D cuboid2D) {
        return Cuboid2D.newBuilder().setMinX(cuboid2D.getMinX()).setMinZ(cuboid2D.getMinZ()).setMaxX(cuboid2D.getMaxX()).setMaxZ(cuboid2D.getMaxZ()).com_lunarclient_apollo_common_v1_Cuboid2D_build();
    }

    public static com.lunarclient.apollo.common.cuboid.Cuboid2D fromProtobuf(Cuboid2D cuboid2D) {
        return com.lunarclient.apollo.common.cuboid.Cuboid2D.builder().minX(cuboid2D.getMinX()).minZ(cuboid2D.getMinZ()).maxX(cuboid2D.getMaxX()).maxZ(cuboid2D.getMaxZ()).build();
    }

    public static com.lunarclient.apollo.common.v1.Cuboid3D toProtobuf(Cuboid3D cuboid3D) {
        return com.lunarclient.apollo.common.v1.Cuboid3D.newBuilder().setMinX(cuboid3D.getMinX()).setMinY(cuboid3D.getMinY()).setMinZ(cuboid3D.getMinZ()).setMaxX(cuboid3D.getMaxX()).setMaxY(cuboid3D.getMaxY()).setMaxZ(cuboid3D.getMaxZ()).com_lunarclient_apollo_common_v1_Cuboid3D_build();
    }

    public static Cuboid3D fromProtobuf(com.lunarclient.apollo.common.v1.Cuboid3D cuboid3D) {
        return Cuboid3D.builder().minX(cuboid3D.getMinX()).minY(cuboid3D.getMinY()).minZ(cuboid3D.getMinZ()).maxX(cuboid3D.getMaxX()).maxY(cuboid3D.getMaxY()).maxZ(cuboid3D.getMaxZ()).build();
    }

    public static Icon toProtobuf(com.lunarclient.apollo.common.icon.Icon icon) {
        Icon.Builder builder = Icon.newBuilder();
        if (icon instanceof com.lunarclient.apollo.common.icon.ItemStackIcon) {
            builder.setItemStack(NetworkTypes.toProtobuf((com.lunarclient.apollo.common.icon.ItemStackIcon)icon));
        } else if (icon instanceof com.lunarclient.apollo.common.icon.ResourceLocationIcon) {
            builder.setResourceLocation(NetworkTypes.toProtobuf((com.lunarclient.apollo.common.icon.ResourceLocationIcon)icon));
        } else if (icon instanceof com.lunarclient.apollo.common.icon.SimpleResourceLocationIcon) {
            builder.setSimpleResourceLocation(NetworkTypes.toProtobuf((com.lunarclient.apollo.common.icon.SimpleResourceLocationIcon)icon));
        } else if (icon instanceof AdvancedResourceLocationIcon) {
            builder.setAdvancedResourceLocation(NetworkTypes.toProtobuf((AdvancedResourceLocationIcon)icon));
        } else {
            throw new IllegalArgumentException("Unknown icon type: " + icon.getClass().getName());
        }
        return builder.com_lunarclient_apollo_common_v1_Icon_build();
    }

    public static com.lunarclient.apollo.common.icon.Icon fromProtobuf(Icon icon) {
        if (icon.hasItemStack()) {
            return NetworkTypes.fromProtobuf(icon.getItemStack());
        }
        if (icon.hasResourceLocation()) {
            return NetworkTypes.fromProtobuf(icon.getResourceLocation());
        }
        if (icon.hasSimpleResourceLocation()) {
            return NetworkTypes.fromProtobuf(icon.getSimpleResourceLocation());
        }
        if (icon.hasAdvancedResourceLocation()) {
            return NetworkTypes.fromProtobuf(icon.getAdvancedResourceLocation());
        }
        throw new IllegalArgumentException("Unknown icon proto type");
    }

    public static ItemStackIcon toProtobuf(com.lunarclient.apollo.common.icon.ItemStackIcon itemStackIcon) {
        ItemStackIcon.Builder builder = ItemStackIcon.newBuilder().setItemId(itemStackIcon.getItemId()).setCustomModelData(itemStackIcon.getCustomModelData());
        if (itemStackIcon.getItemName() != null) {
            builder.setItemName(itemStackIcon.getItemName());
        }
        if (itemStackIcon.getProfile() != null) {
            builder.setProfile(NetworkTypes.toProtobuf(itemStackIcon.getProfile()));
        }
        return builder.com_lunarclient_apollo_common_v1_ItemStackIcon_build();
    }

    public static com.lunarclient.apollo.common.icon.ItemStackIcon fromProtobuf(ItemStackIcon itemStackIcon) {
        ItemStackIcon.ItemStackIconBuilder itemStackIconBuilder = com.lunarclient.apollo.common.icon.ItemStackIcon.builder().itemName(itemStackIcon.getItemName()).itemId(itemStackIcon.getItemId()).customModelData(itemStackIcon.getCustomModelData());
        if (itemStackIcon.hasProfile()) {
            itemStackIconBuilder.profile(NetworkTypes.fromProtobuf(itemStackIcon.getProfile()));
        }
        return itemStackIconBuilder.build();
    }

    public static com.lunarclient.apollo.common.v1.Profile toProtobuf(Profile profile) {
        Profile.Builder builder = com.lunarclient.apollo.common.v1.Profile.newBuilder().setTexture(profile.getTexture()).setSignature(profile.getSignature());
        if (profile.getId() != null) {
            builder.setId(NetworkTypes.toProtobuf(profile.getId()));
        }
        return builder.com_lunarclient_apollo_common_v1_Profile_build();
    }

    public static Profile fromProtobuf(com.lunarclient.apollo.common.v1.Profile profile) {
        Profile.ProfileBuilder profileBuilder = Profile.builder().texture(profile.getTexture()).signature(profile.getSignature());
        if (profile.hasId()) {
            profileBuilder.id(NetworkTypes.fromProtobuf(profile.getId()));
        }
        return profileBuilder.build();
    }

    public static ResourceLocationIcon toProtobuf(com.lunarclient.apollo.common.icon.ResourceLocationIcon resourceLocationIcon) {
        return ResourceLocationIcon.newBuilder().setResourceLocation(resourceLocationIcon.getResourceLocation()).com_lunarclient_apollo_common_v1_ResourceLocationIcon_build();
    }

    public static com.lunarclient.apollo.common.icon.ResourceLocationIcon fromProtobuf(ResourceLocationIcon resourceLocationIcon) {
        return com.lunarclient.apollo.common.icon.ResourceLocationIcon.builder().resourceLocation(resourceLocationIcon.getResourceLocation()).build();
    }

    public static SimpleResourceLocationIcon toProtobuf(com.lunarclient.apollo.common.icon.SimpleResourceLocationIcon simpleResourceLocationIcon) {
        return SimpleResourceLocationIcon.newBuilder().setResourceLocation(simpleResourceLocationIcon.getResourceLocation()).setSize(Ranges.checkPositive(simpleResourceLocationIcon.getSize(), "SimpleResourceLocationIcon#size")).com_lunarclient_apollo_common_v1_SimpleResourceLocationIcon_build();
    }

    public static com.lunarclient.apollo.common.icon.SimpleResourceLocationIcon fromProtobuf(SimpleResourceLocationIcon simpleResourceLocationIcon) {
        return com.lunarclient.apollo.common.icon.SimpleResourceLocationIcon.builder().resourceLocation(simpleResourceLocationIcon.getResourceLocation()).size(simpleResourceLocationIcon.getSize()).build();
    }

    public static com.lunarclient.apollo.common.v1.AdvancedResourceLocationIcon toProtobuf(AdvancedResourceLocationIcon advancedResourceLocationIcon) {
        return com.lunarclient.apollo.common.v1.AdvancedResourceLocationIcon.newBuilder().setResourceLocation(advancedResourceLocationIcon.getResourceLocation()).setWidth(Ranges.checkPositive(advancedResourceLocationIcon.getWidth(), "AdvancedResourceLocationIcon#width")).setHeight(Ranges.checkPositive(advancedResourceLocationIcon.getHeight(), "AdvancedResourceLocationIcon#height")).setMinU(Ranges.checkRange(advancedResourceLocationIcon.getMinU(), 0.0f, 1.0f, "AdvancedResourceLocationIcon#minU")).setMaxU(Ranges.checkRange(advancedResourceLocationIcon.getMaxU(), 0.0f, 1.0f, "AdvancedResourceLocationIcon#maxU")).setMinV(Ranges.checkRange(advancedResourceLocationIcon.getMinV(), 0.0f, 1.0f, "AdvancedResourceLocationIcon#minV")).setMaxV(Ranges.checkRange(advancedResourceLocationIcon.getMaxV(), 0.0f, 1.0f, "AdvancedResourceLocationIcon#maxV")).com_lunarclient_apollo_common_v1_AdvancedResourceLocationIcon_build();
    }

    public static AdvancedResourceLocationIcon fromProtobuf(com.lunarclient.apollo.common.v1.AdvancedResourceLocationIcon advancedResourceLocationIcon) {
        return AdvancedResourceLocationIcon.builder().resourceLocation(advancedResourceLocationIcon.getResourceLocation()).width(advancedResourceLocationIcon.getWidth()).height(advancedResourceLocationIcon.getHeight()).minU(advancedResourceLocationIcon.getMinU()).maxU(advancedResourceLocationIcon.getMaxU()).minV(advancedResourceLocationIcon.getMinV()).maxV(advancedResourceLocationIcon.getMaxV()).build();
    }

    private NetworkTypes() {
        super();
    }
}

