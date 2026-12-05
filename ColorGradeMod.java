package pl.colorgrade;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
public class ColorGradeMod implements ClientModInitializer {
    @Override public void onInitializeClient() {
        Config.load();
        KeyBinding open = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.colorgrade.open", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_G, "key.categories.misc"));
        KeyBinding toggle = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.colorgrade.toggle", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_UNKNOWN, "key.categories.misc"));
        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (open.wasPressed()) mc.setScreen(new GradeScreen());
            while (toggle.wasPressed()) { Config.enabled = !Config.enabled; Config.save(); }
        });
    }
}
