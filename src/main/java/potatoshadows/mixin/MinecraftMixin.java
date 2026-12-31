package potatoshadows.mixin;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.core.SectionPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import potatoshadows.Config;
import potatoshadows.ConfigScreen;

@Mixin(Minecraft.class)
public class MinecraftMixin {
    @Unique private int potatoshadows$step = -1;

    @Inject(method = "tick", at = @At("TAIL"))
    private void potatoshadows$tick(CallbackInfo ci) {
        Minecraft mc = (Minecraft) (Object) this;
        if (mc.level == null || mc.player == null) return;

        // O opens the menu (GLFW key code 79)
        if (mc.screen == null && InputConstants.isKeyDown(mc.getWindow(), 79)) {
            mc.setScreen(new ConfigScreen());
        }

        // The sun moves in steps of 500 ticks (about 25 seconds) to avoid lag
        int step = Config.moving ? (int) (mc.level.getDayTime() % 24000L / 500L) : -2;
        if (step == potatoshadows$step) return;
        potatoshadows$step = step;

        if (step == -2) {
            Config.sunX = 0.45;
            Config.sunY = 0.89;
            Config.night = false;
        } else {
            double angle = Math.PI * (step + 0.5) / 24.0;
            Config.night = step >= 24;
            Config.sunX = Math.cos(angle);
            Config.sunY = Math.max(0.35, Math.sin(angle));
        }

        // Only rebuild chunks near the player
        int x = SectionPos.blockToSectionCoord(mc.player.getBlockX());
        int y = SectionPos.blockToSectionCoord(mc.player.getBlockY());
        int z = SectionPos.blockToSectionCoord(mc.player.getBlockZ());
        mc.levelRenderer.setSectionRangeDirty(x - 4, y - 2, z - 4, x + 4, y + 2, z + 4);
    }
}
