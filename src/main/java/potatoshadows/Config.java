package potatoshadows;

import java.io.*;
import java.nio.file.*;
import java.util.Properties;
import net.fabricmc.loader.api.FabricLoader;

public class Config {
    public static volatile boolean enabled = true, moving = true;
    public static volatile int length = 10, darkness = 5;
    // Sun direction used while chunks are built
    public static volatile double sunX = 0.45, sunY = 0.89;
    public static volatile boolean night = false;

    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("potatoshadows.properties");

    static { load(); }

    private static void load() {
        Properties p = new Properties();
        try (InputStream in = Files.newInputStream(FILE)) {
            p.load(in);
            enabled = Boolean.parseBoolean(p.getProperty("enabled", "true"));
            moving = Boolean.parseBoolean(p.getProperty("moving", "true"));
            length = Math.max(6, Math.min(14, Integer.parseInt(p.getProperty("length", "10"))));
            darkness = Math.max(3, Math.min(9, Integer.parseInt(p.getProperty("darkness", "5"))));
        } catch (IOException | NumberFormatException ignored) {
        }
    }

    public static void save() {
        Properties p = new Properties();
        p.setProperty("enabled", "" + enabled);
        p.setProperty("moving", "" + moving);
        p.setProperty("length", "" + length);
        p.setProperty("darkness", "" + darkness);
        try (OutputStream out = Files.newOutputStream(FILE)) {
            p.store(out, null);
        } catch (IOException ignored) {
        }
    }
}
