package potatoshadows.mixin;

import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LevelRenderer.class)
public class LevelRendererMixin {
    // Bigger = longer shadows but slower chunk loading
    private static final int LENGTH = 10;
    // Bigger = darker shadows (1 to 15)
    private static final int DARKNESS = 5;

    @Inject(method = "getLightColor(Lnet/minecraft/client/renderer/LevelRenderer$BrightnessGetter;Lnet/minecraft/world/level/BlockAndTintGetter;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;)I",
            at = @At("RETURN"), cancellable = true)
    private static void potatoshadows$shade(LevelRenderer.BrightnessGetter brightness, BlockAndTintGetter level,
                                            BlockState state, BlockPos pos, CallbackInfoReturnable<Integer> cir) {
        int light = cir.getReturnValueI();
        int sky = (light >> 20) & 15;
        // Skip caves and glowing blocks
        if (sky == 0 || light == 15728880) return;

        BlockPos.MutableBlockPos check = new BlockPos.MutableBlockPos();
        for (int i = 1; i <= LENGTH; i++) {
            // Fixed sun angle: 1 block sideways for every 2 blocks up
            check.set(pos.getX() + i / 2, pos.getY() + i, pos.getZ());
            if (level.getBlockState(check).isSolidRender()) {
                int newSky = Math.max(0, sky - DARKNESS);
                cir.setReturnValue((light & ~(15 << 20)) | (newSky << 20));
                return;
            }
        }
    }
}
