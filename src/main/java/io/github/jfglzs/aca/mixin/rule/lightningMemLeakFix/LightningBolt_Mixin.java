package io.github.jfglzs.aca.mixin.rule.lightningMemLeakFix;

//? if >= 26.1 {
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import io.github.jfglzs.aca.AcaSetting;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;
import java.util.function.Predicate;

@Mixin(LightningBolt.class)
public class LightningBolt_Mixin {
    @WrapOperation(
            method = "tick",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/Level;getEntities(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;"
            )
    )
    public List<Entity> isAlive(Level instance, @Nullable Entity entity, AABB area, Predicate<? super Entity> predicate,
                                Operation<List<Entity>> original) {
        return original.call(instance, entity, area, predicate.and(e -> ! AcaSetting.lightningMemLeakFix || ! (e instanceof LightningBolt)));
    }
}
//?} else {
//@org.spongepowered.asm.mixin.Mixin(io.github.jfglzs.aca.utils.DummyClass.class)
//public class LightningBolt_Mixin {}
//?}
