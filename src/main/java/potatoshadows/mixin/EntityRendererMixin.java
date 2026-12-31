package potatoshadows.mixin;

import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import potatoshadows.Config;
import potatoshadows.Shadow;

// Makes mobs darker when they stand in a shadow
@Mixin(EntityRenderer.class)
public class EntityRendererMixin {
    @Inject(method = "getSkyLightLevel(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/core/BlockPos;)I",
            at = @At("RETURN"), cancellable = true)
    private void potatoshadows$shade(Entity entity, BlockPos pos, CallbackInfoReturnable<Integer> cir) {
        int sky = cir.getReturnValueI();
        if (sky > 0 && Shadow.isShaded(entity.level(), pos)) {
            cir.setReturnValue(Math.max(0, sky - Config.darkness));
        }
    }
}
