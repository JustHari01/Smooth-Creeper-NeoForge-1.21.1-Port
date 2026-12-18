package dev.hariporter.smoothcreeper.mixin;

import net.minecraft.world.level.GameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Slice;

@Mixin(GameRules.class)
abstract class MobDecayDefaultMixin {
    @ModifyArg(method="<clinit>",slice=@Slice(from=@At(value="CONSTANT",args="stringValue=mobExplosionDropDecay"),
        to=@At(value="FIELD",target="Lnet/minecraft/world/level/GameRules;RULE_MOB_EXPLOSION_DROP_DECAY:Lnet/minecraft/world/level/GameRules$Key;")),
        at=@At(value="INVOKE",target="Lnet/minecraft/world/level/GameRules$BooleanValue;create(Z)Lnet/minecraft/world/level/GameRules$Type;"),
        index=0,require=1,allow=1)
    private static boolean smoothcreeper$onlyNewUnsetRuleDefault(boolean vanillaDefault){return false;}
}
