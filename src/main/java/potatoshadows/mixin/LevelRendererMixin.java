package potatoshadows.mixin;

import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import potatoshadows.Config;
import potatoshadows.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LevelRenderer.class)
public class LevelRendererMixin {
    @Inject(method = "getLightColor(Lnet/minecraft/client/renderer/LevelRenderer$BrightnessGetter;Lnet/minecraft/world/level/BlockAndTintGetter;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;)I",
            at = @At("RETURN"), cancellable = true)
    private static void potatoshadows$shade(LevelRenderer.BrightnessGetter brightness, BlockAndTintGetter level,
                                            BlockState state, BlockPos pos, CallbackInfoReturnable<Integer> cir) {
        int light = cir.getReturnValueI();
        int sky = (light >> 20) & 15;
        // Skip caves and glowing blocks
        if (sky == 0 || light == 15728880) return;

        if (Shadow.isShaded(level, pos)) {
            int newSky = Math.max(0, sky - Config.darkness);
            cir.setReturnValue((light & ~(15 << 20)) | (newSky << 20));
        }
    }
}
