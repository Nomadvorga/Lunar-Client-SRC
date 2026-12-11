package dev.renderhud.deobfuscated.navigation;

import dev.lunarmodules.modules.directionhud.DirectionHud;
import net.minecraft.client.MinecraftClient;

import java.util.List;

/** Supplies the original compass categories from their live owners; no second waypoint store. */
public final class CompassMarkers {
    private CompassMarkers() {}
    public static DirectionHud.MarkerSnapshot snapshot() {
        var client = MinecraftClient.getInstance();
        if (client.player == null || client.world == null || NavigationModules.waypoints == null)
            return new DirectionHud.MarkerSnapshot(false, List.of(), null, List.of(), false, List.of(), false, List.of());
        var waypoints = NavigationModules.waypoints;
        var context = waypoints.context(client);
        var points = waypoints.manager.waypoints.stream().map(point -> new DirectionHud.Waypoint(
                point.location.x(), point.location.z(), point.effectiveConfig().color.at(0, context.colors()),
                point.visible, waypoints.owner.shouldRender(point, context))).toList();
        // A scoreboard team is native game membership; Lunar friends/party membership is not inferred.
        var team = client.player.getScoreboardTeam();
        var teammates = team == null ? List.<DirectionHud.Teammate>of() : client.world.getPlayers().stream()
                .filter(player -> player != client.player && player.getScoreboardTeam() == team)
                .filter(player -> !player.isSpectator() && !player.isInvisibleTo(client.player))
                .map(player -> new DirectionHud.Teammate(player.getUuidAsString(), team.getName(), false,
                        new DirectionHud.Entity(player.getX(), player.getZ(), player.getYaw()), null,
                        player.getSkinTextures().texture().toString(), team.getColor().getColorValue() == null
                        ? 0xffffffff : 0xff000000 | team.getColor().getColorValue())).toList();
        var markers = NavigationModules.markers;
        var external = markers.owner.markers().stream().map(marker -> new DirectionHud.ExternalMarker(
                marker.pos.x(), marker.pos.z(), marker.description.flag().resource(), switch (marker.description.flag()) {
                    case NORMAL -> markers.owner.settings.markerColor;
                    case DANGER -> markers.owner.settings.dangerMarkerColor;
                    case INFO -> markers.owner.settings.infoMarkerColor;
                    case INTEREST -> markers.owner.settings.interestMarkerColor;
                })).toList();
        return new DirectionHud.MarkerSnapshot(waypoints.enabled() && waypoints.owner.visible, points,
                team == null ? null : team.getName(), teammates, false, List.of(), markers.enabled(), external);
    }
}
