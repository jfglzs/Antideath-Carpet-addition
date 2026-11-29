package io.github.jfglzs.aca.mixin.rule.mapItemLeakFix;

//? if >=26.1 {
import io.github.jfglzs.aca.AcaSetting;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.Map;

import carpet.patches.EntityPlayerMPFake;

@Mixin(MapItemSavedData.class)
public class MapItemSavedData_Mixin {
    @Shadow
    @Final
    private List<MapItemSavedData.HoldingPlayer> carriedBy;
    @Shadow
    @Final
    private Map<Player, MapItemSavedData.HoldingPlayer> carriedByPlayers;

    @Unique private int aca$age = 1;

    @Inject(
            method = "tickCarriedBy",
            at = @At(value = "HEAD"),
            cancellable = true
    )
    public void tickCarriedBy(Player player, ItemStack itemStack, ItemFrame placedInFrame, CallbackInfo ci) {
        if (AcaSetting.mapItemLeakFix && player instanceof EntityPlayerMPFake) {
            ci.cancel();
        }
    }

    @Inject(
            method = "tickCarriedBy",
            at = @At(value = "HEAD")
    )
    private void put(Player player, ItemStack stack, ItemFrame frame, CallbackInfo ci) {
        if (! AcaSetting.mapItemLeakFix)
            return;

        if (this.aca$age % 20000 == 0) {
            this.carriedBy.clear();
            this.carriedByPlayers.clear();
        }
        ++ this.aca$age;
    }
}
//?} else {
//@org.spongepowered.asm.mixin.Mixin(io.github.jfglzs.aca.utils.DummyClass.class)
//public class MapItemSavedData_Mixin {
//}
//?}
