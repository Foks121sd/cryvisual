package ru.cryvisual.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import ru.cryvisual.module.ModuleManager;
import ru.cryvisual.performance.RenderOptimizer;

public final class CryHudRenderer {
    private static final int BG = 0xCC0D0F15;
    private static final int ACCENT = 0xFF7C5CFF;
    private static final int TEXT = 0xFFF2F4F8;

    public static void render(DrawContext ctx, ModuleManager modules, RenderOptimizer opt) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.options.hudHidden || mc.player == null) return;

        if (modules.isEnabled("hudWatermark")) {
            String line = "CRYVISUAL  |  " + opt.getCachedFps() + " FPS";
            int w = mc.textRenderer.getWidth(line) + 14;
            ctx.fill(10, 10, 10 + w, 26, BG);
            ctx.fill(10, 10, 12, 26, ACCENT);
            ctx.drawTextWithShadow(mc.textRenderer, line, 17, 14, TEXT);
        }

        if (modules.isEnabled("hudCoords")) {
            String coords = "XYZ: " + opt.getCachedCoords();
            int w = mc.textRenderer.getWidth(coords) + 14;
            ctx.fill(10, 32, 10 + w, 48, BG);
            ctx.drawTextWithShadow(mc.textRenderer, coords, 17, 36, 0xFFCBD5E1);
        }
    }
}