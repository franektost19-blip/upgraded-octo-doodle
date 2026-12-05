package pl.colorgrade.mixin;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.DefaultFramebufferSet;
import net.minecraft.client.gl.PostEffectProcessor;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.util.ObjectAllocator;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.colorgrade.Config;
@Mixin(GameRenderer.class)
public class GameRendererMixin {
    @Shadow @Final private MinecraftClient client;
    @Shadow @Final private ObjectAllocator pool;
    @Unique private static final Identifier GRADE = Identifier.of("colorgrade", "grade");
    @Inject(method = "renderWorld", at = @At("TAIL"))
    private void colorgrade$apply(RenderTickCounter tick, CallbackInfo ci) {
        if (!Config.enabled) return;
        PostEffectProcessor p = client.getShaderLoader().loadPostEffect(GRADE, DefaultFramebufferSet.MAIN_ONLY);
        if (p == null) return;
        p.setUniforms("Sat", Config.saturation / 100f);
        p.setUniforms("Vib", Config.vibrance / 100f);
        p.setUniforms("Con", Config.contrast / 100f);
        p.setUniforms("Bri", Config.brightness / 200f);
        p.setUniforms("TintStr", Config.tint / 100f);
        p.render(client.getFramebuffer(), pool);
    }
}
