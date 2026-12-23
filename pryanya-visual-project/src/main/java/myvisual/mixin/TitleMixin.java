package myvisual.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public class TitleMixin {
    @Inject(method = "render", at = @At("TAIL"))
    private void myvisual$photo(DrawContext c, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        Identifier id = Identifier.of("myvisual", "textures/pryanya.png");
        if (MinecraftClient.getInstance().getResourceManager().getResource(id).isEmpty()) return;
        c.drawTexture(RenderLayer::getGuiTextured, id, 6, 6, 0f, 0f, 96, 96, 96, 96);
    }
}
