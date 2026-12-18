package dev.hariporter.smoothcreeper.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import dev.hariporter.smoothcreeper.SmoothCreeper;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Slice;

@Mixin(BlockBehaviour.class)
abstract class BlockLootToolMixin {
    @ModifyArg(method="onExplosionHit(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/Explosion;Ljava/util/function/BiConsumer;)V",
        slice=@Slice(from=@At(value="FIELD",target="Lnet/minecraft/world/level/storage/loot/parameters/LootContextParams;TOOL:Lnet/minecraft/world/level/storage/loot/parameters/LootContextParam;"),
            to=@At(value="FIELD",target="Lnet/minecraft/world/level/storage/loot/parameters/LootContextParams;BLOCK_ENTITY:Lnet/minecraft/world/level/storage/loot/parameters/LootContextParam;")),
        at=@At(value="INVOKE",target="Lnet/minecraft/world/level/storage/loot/LootParams$Builder;withParameter(Lnet/minecraft/world/level/storage/loot/parameters/LootContextParam;Ljava/lang/Object;)Lnet/minecraft/world/level/storage/loot/LootParams$Builder;"),
        index=1,require=1,allow=1)
    private Object smoothcreeper$onlyEmptyCreeperTool(Object original,@Local(argsOnly=true) Level level,@Local(argsOnly=true) Explosion blast){
        return level instanceof ServerLevel s&&blast.getDirectSourceEntity() instanceof Creeper&&original instanceof ItemStack stack&&stack.isEmpty()
            ?SmoothCreeper.nativeLootTool(s.registryAccess()):original;
    }
}
