package ru.cryvisual;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.cryvisual.config.ConfigManager;
import ru.cryvisual.gui.CryClickGuiScreen;
import ru.cryvisual.hud.CryHudRenderer;
import ru.cryvisual.module.ModuleManager;
import ru.cryvisual.performance.RenderOptimizer;

public final class CryVisualClient implements ClientModInitializer {
    public static final String MOD_ID = "cryvisual";
    public static final Logger LOGGER = LoggerFactory.getLogger("CRYVISUAL");

    private static KeyBinding openGuiKey;
    private static ModuleManager moduleManager;
    private static ConfigManager configManager;
    private static RenderOptimizer optimizer;

    @Override
    public void onInitializeClient() {
        LOGGER.info("Инициализация CRYVISUAL 1.0.0 для Minecraft 1.21.11...");

        optimizer = new RenderOptimizer();
        moduleManager = new ModuleManager();
        moduleManager.registerDefaults();

        configManager = new ConfigManager(moduleManager);
        configManager.load();

        // Регистрация клавиши RIGHT SHIFT (API 1.21.9+: KeyBinding.Category вместо строки)
        KeyBinding.Category cryCategory = KeyBinding.Category.create(Identifier.of(MOD_ID, "general"));
        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.cryvisual.open_gui",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_RIGHT_SHIFT,
            cryCategory
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            optimizer.onTick(client);
            while (openGuiKey.wasPressed()) {
                if (client.player != null) {
                    client.setScreen(new CryClickGuiScreen(moduleManager, configManager));
                }
            }
        });

        // Безопасная отрисовка HUD (оптимизировано с троттлингом обновлений текста)
        HudRenderCallback.EVENT.register((drawContext, tickCounter) ->
            CryHudRenderer.render(drawContext, moduleManager, optimizer));

        Runtime.getRuntime().addShutdownHook(new Thread(configManager::save));
        LOGGER.info("CRYVISUAL успешно загружен. Зарегистрировано модулей: {}", moduleManager.getAll().size());
    }

    public static ModuleManager modules() { return moduleManager; }
    public static RenderOptimizer optimizer() { return optimizer; }
}