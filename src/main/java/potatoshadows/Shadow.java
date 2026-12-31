package potatoshadows;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;

public class Shadow {
    // Is something between this position and the sun?
    public static boolean isShaded(BlockGetter level, BlockPos pos) {
        if (!Config.enabled || Config.night) return false;
        BlockPos.MutableBlockPos check = new BlockPos.MutableBlockPos();
        // Half-block steps so thin parts are not skipped
        for (int i = 1; i <= Config.length * 2; i++) {
            double t = i * 0.5;
            check.set((int) Math.floor(pos.getX() + 0.5 + t * Config.sunX),
                      (int) Math.floor(pos.getY() + 0.5 + t * Config.sunY), pos.getZ());
            if (check.equals(pos)) continue;
            BlockState block = level.getBlockState(check);
            if (block.isSolidRender() || block.getBlock() instanceof LeavesBlock) return true;
        }
        return false;
    }
}
