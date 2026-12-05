package pl.colorgrade;
import com.google.gson.*;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.*;
public class Config {
    public static boolean enabled = true;
    public static int saturation = 100, vibrance = 0, contrast = 100, brightness = 0, tint = 0;
    public static final String[] PRESETS = {"Custom", "Vivid", "Cinematic", "Mono"};
    public static int preset = 0;
    static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("colorgrade.json");
    public static void applyPreset(int p) {
        preset = p;
        switch (p) {
            case 1 -> set(150, 30, 110, 0, 0);
            case 2 -> set(90, 0, 120, -5, 15);
            case 3 -> set(0, 0, 115, 0, 0);
        }
    }
    static void set(int s, int v, int c, int b, int t) { saturation = s; vibrance = v; contrast = c; brightness = b; tint = t; }
    public static void touch() { preset = 0; }
    public static void save() {
        try { JsonObject o = new JsonObject();
            o.addProperty("enabled", enabled); o.addProperty("saturation", saturation); o.addProperty("vibrance", vibrance);
            o.addProperty("contrast", contrast); o.addProperty("brightness", brightness); o.addProperty("tint", tint);
            Files.writeString(FILE, new GsonBuilder().setPrettyPrinting().create().toJson(o)); } catch (Exception ignored) {}
    }
    public static void load() {
        try { if (!Files.exists(FILE)) return; JsonObject o = JsonParser.parseString(Files.readString(FILE)).getAsJsonObject();
            enabled = o.get("enabled").getAsBoolean(); saturation = o.get("saturation").getAsInt(); vibrance = o.get("vibrance").getAsInt();
            contrast = o.get("contrast").getAsInt(); brightness = o.get("brightness").getAsInt(); tint = o.get("tint").getAsInt(); } catch (Exception ignored) {}
    }
}
