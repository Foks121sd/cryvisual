package ru.cryvisual.performance;

import net.minecraft.client.MinecraftClient;

/**
 * Оптимизатор рендера под ноутбучное железо (i5-9300H / GTX 1050 / 8GB RAM).
 * Избегает аллокаций в кадре и адаптирует качество второстепенных эффектов.
 */
public final class RenderOptimizer {
    private float qualityScale = 1.0f;
    private int cachedFps = 60;
    private long lastHudSampleMs = 0L;
    private String cachedCoords = "0 / 0 / 0";
    private int targetFps = 60;

    public void onTick(MinecraftClient client) {
        cachedFps = Math.max(1, client.getCurrentFps());
        if (cachedFps < targetFps * 0.8f) {
            qualityScale = Math.max(0.45f, qualityScale - 0.05f);
        } else {
            qualityScale = Math.min(1.0f, qualityScale + 0.04f);
        }

        long now = System.currentTimeMillis();
        if (now - lastHudSampleMs >= 250L && client.player != null) {
            lastHudSampleMs = now;
            cachedCoords = String.format("%d / %d / %d",
                (int) client.player.getX(),
                (int) client.player.getY(),
                (int) client.player.getZ());
        }
    }

    public float getQualityScale() { return qualityScale; }
    public int getCachedFps() { return cachedFps; }
    public String getCachedCoords() { return cachedCoords; }
    public void setTargetFps(int targetFps) { this.targetFps = targetFps; }
}