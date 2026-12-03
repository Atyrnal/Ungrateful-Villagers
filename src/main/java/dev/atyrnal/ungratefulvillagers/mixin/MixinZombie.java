package dev.atyrnal.ungratefulvillagers.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.npc.Villager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Zombie.class)
public abstract class MixinZombie {
    @ModifyExpressionValue(
            method = "killedEntity",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerLevel;getDifficulty()Lnet/minecraft/world/Difficulty;")
    )
    private Difficulty ungratefulvillagers$guaranteeInfection(Difficulty original, @Local(argsOnly = true) LivingEntity entity) {
        if (original != Difficulty.PEACEFUL && entity instanceof Villager villager && villager.getVillagerXp() > 0) {
            return Difficulty.HARD; //Pretend the difficulty is hard for this check if the villager has been traded with
        }
        return original;
    }
}
