package dev.renderhud.deobfuscated.visual.mixin;

import dev.lunarmodules.modules.mobsize.MobSizeModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import java.util.Optional;
import java.util.UUID;

@Mixin(PlayerEntity.class)
abstract class PlayerEntityMixin implements MobSizeModule.ClientPlayerEntity {
    public boolean self() { return (Object) this == MinecraftClient.getInstance().player; }
    public boolean dummySelf() { return false; }
    public boolean dummyMannequin() { return false; }
    public String name() { return ((PlayerEntity) (Object) this).getGameProfile().getName(); }
    public UUID uniqueId() { return ((PlayerEntity) (Object) this).getUuid(); }
    public Optional<String> teamName() {
        var team = ((PlayerEntity) (Object) this).getScoreboardTeam();
        return team == null ? Optional.empty() : Optional.of(team.getName());
    }
}
