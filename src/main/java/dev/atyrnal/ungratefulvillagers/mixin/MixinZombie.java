package dev.atyrnal.ungratefulvillagers.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.world.Difficulty;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ZombieEntity.class)
public abstract class MixinZombie {
    @ModifyExpressionValue(
            method = {"method_5874", "onKilledOther"},
            remap = false,
            at = @At(value = "INVOKE", target = "Lnet/minecraft/server/world/ServerWorld;getDifficulty()Lnet/minecraft/world/Difficulty;", remap = true)
    )
    private Difficulty ungratefulvillagers$guaranteeInfection(Difficulty original, @Local(argsOnly = true) LivingEntity other) {
        if (original != Difficulty.PEACEFUL && other instanceof VillagerEntity villager && villager.getExperience() > 0) {
            return Difficulty.HARD;
        }
        return original;
    }
}
