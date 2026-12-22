package ru.cryvisual.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import ru.cryvisual.module.Module;
import ru.cryvisual.module.ModuleManager;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public final class ConfigManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private final Path file = FabricLoader.getInstance().getConfigDir().resolve("cryvisual.json");
    private final ModuleManager manager;

    public ConfigManager(ModuleManager manager) { this.manager = manager; }

    public void save() {
        try {
            Map<String, Boolean> enabledMap = new LinkedHashMap<>();
            for (Module m : manager.getAll()) enabledMap.put(m.getId(), m.isEnabled());
            Files.writeString(file, GSON.toJson(enabledMap), StandardCharsets.UTF_8);
        } catch (IOException ignored) {}
    }

    @SuppressWarnings("unchecked")
    public void load() {
        if (!Files.exists(file)) return;
        try {
            Map<String, Boolean> data = GSON.fromJson(Files.readString(file, StandardCharsets.UTF_8), Map.class);
            if (data == null) return;
            data.forEach((id, on) -> manager.get(id).ifPresent(m -> m.setEnabled(Boolean.TRUE.equals(on))));
        } catch (Exception ignored) {}
    }
}