package potatoshadows;

import java.util.function.Supplier;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ConfigScreen extends Screen {
    public ConfigScreen() {
        super(Component.literal("Potato Shadows"));
    }

    @Override
    protected void init() {
        row(0, () -> "Shadows: " + onOff(Config.enabled), () -> Config.enabled = !Config.enabled);
        row(1, () -> "Moving sun: " + onOff(Config.moving), () -> Config.moving = !Config.moving);
        row(2, () -> "Length: " + Config.length, () -> Config.length = Config.length >= 14 ? 6 : Config.length + 4);
        row(3, () -> "Darkness: " + Config.darkness, () -> Config.darkness = Config.darkness >= 9 ? 3 : Config.darkness + 2);
        addRenderableWidget(Button.builder(Component.literal("Done"), b -> onClose())
                .bounds(width / 2 - 100, height / 4 + 110, 200, 20).build());
    }

    private void row(int n, Supplier<String> label, Runnable change) {
        addRenderableWidget(Button.builder(Component.literal(label.get()), b -> {
            change.run();
            b.setMessage(Component.literal(label.get()));
        }).bounds(width / 2 - 100, height / 4 + n * 24, 200, 20).build());
    }

    private static String onOff(boolean value) {
        return value ? "ON" : "OFF";
    }

    @Override
    public void onClose() {
        Config.save();
        if (minecraft.level != null) minecraft.levelRenderer.allChanged();
        super.onClose();
    }
}
