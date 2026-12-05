package pl.colorgrade;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.text.Text;
import java.util.function.*;
public class GradeScreen extends Screen {
    private final java.util.List<Slider> sliders = new java.util.ArrayList<>();
    public GradeScreen() { super(Text.literal("Color Saturation")); }
    class Slider extends SliderWidget {
        final String name; final int min, max; final IntSupplier get; final IntConsumer set;
        Slider(int x, int y, String name, int min, int max, IntSupplier get, IntConsumer set) {
            super(x, y, 200, 20, Text.empty(), 0); this.name = name; this.min = min; this.max = max; this.get = get; this.set = set; sync();
        }
        void sync() { value = (get.getAsInt() - min) / (double) (max - min); updateMessage(); }
        @Override protected void updateMessage() { setMessage(Text.literal(name + ": " + get.getAsInt() + "%")); }
        @Override protected void applyValue() { set.accept(min + (int) Math.round(value * (max - min))); Config.touch(); Config.save(); updateMessage(); }
    }
    @Override protected void init() {
        int x = width / 2 - 100, y = height / 4;
        addDrawableChild(ButtonWidget.builder(Text.literal("Enabled: " + Config.enabled), b -> { Config.enabled = !Config.enabled; b.setMessage(Text.literal("Enabled: " + Config.enabled)); Config.save(); }).dimensions(x, y, 200, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Preset: " + Config.PRESETS[Config.preset]), b -> {
            Config.applyPreset((Config.preset + 1) % Config.PRESETS.length); b.setMessage(Text.literal("Preset: " + Config.PRESETS[Config.preset]));
            sliders.forEach(Slider::sync); Config.save(); }).dimensions(x, y + 24, 200, 20).build());
        sliders.clear();
        add(new Slider(x, y + 52, "Saturation", 0, 200, () -> Config.saturation, v -> Config.saturation = v));
        add(new Slider(x, y + 76, "Vibrance", -100, 100, () -> Config.vibrance, v -> Config.vibrance = v));
        add(new Slider(x, y + 100, "Contrast", 0, 200, () -> Config.contrast, v -> Config.contrast = v));
        add(new Slider(x, y + 124, "Brightness", -100, 100, () -> Config.brightness, v -> Config.brightness = v));
        add(new Slider(x, y + 148, "Tint strength", 0, 100, () -> Config.tint, v -> Config.tint = v));
    }
    private void add(Slider s) { sliders.add(s); addDrawableChild(s); }
    @Override public void render(DrawContext ctx, int mx, int my, float d) {
        super.render(ctx, mx, my, d);
        ctx.drawCenteredTextWithShadow(textRenderer, title, width / 2, height / 4 - 18, 0xFFFFFF);
    }
}
