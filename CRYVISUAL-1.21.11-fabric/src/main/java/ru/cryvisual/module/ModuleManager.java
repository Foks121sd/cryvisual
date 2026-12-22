package ru.cryvisual.module;

import java.util.*;

public final class ModuleManager {
    private final Map<String, Module> byId = new LinkedHashMap<>();

    public void register(Module m) { byId.put(m.getId(), m); }
    public Collection<Module> getAll() { return byId.values(); }
    public Optional<Module> get(String id) { return Optional.ofNullable(byId.get(id)); }
    public boolean isEnabled(String id) {
        Module m = byId.get(id);
        return m != null && m.isEnabled();
    }

    public List<Module> getByCategory(Category category) {
        List<Module> list = new ArrayList<>();
        for (Module m : byId.values()) {
            if (m.getCategory() == category) list.add(m);
        }
        return list;
    }

    public void registerDefaults() {
        // Combat (только легитимные инструменты, без читов)
        register(new Module("targetHud", "Target HUD", "Карточка информации о цели под прицелом", Category.COMBAT, true));
        register(new Module("crosshair", "Кастомный прицел", "Векторное перекрестие с динамическим откликом", Category.COMBAT, true));
        register(new Module("cpsCounter", "Счётчик CPS", "Подсчёт кликов в секунду", Category.COMBAT, true));
        register(new Module("comboCounter", "Счётчик комбо", "Серия успешных попаданий", Category.COMBAT, true));
        register(new Module("totemCounter", "Счётчик тотемов", "Количество тотемов в инвентаре", Category.COMBAT, true));

        // Visuals & Cosmetics
        register(new Module("playerEsp", "ESP игроков", "Градиентные угловые рамки с HP и дистанцией", Category.VISUALS, true));
        register(new Module("chinaHat", "China Hat", "Конический головной убор с градиентом", Category.VISUALS, true));
        register(new Module("fullbright", "Fullbright", "Мягкое высветление тёмных зон", Category.VISUALS, true));
        register(new Module("cosAura", "Аура персонажа", "Локальное энергетическое кольцо вокруг игрока", Category.COSMETICS, true));
        register(new Module("cosWings", "Крылья", "Голографические декоративные крылья", Category.COSMETICS, true));
        register(new Module("cosTrails", "Следы (Trails)", "Кольцевой буфер затухающего шлейфа", Category.COSMETICS, true));

        // HUD & Performance (под i5-9300H / GTX 1050 / 8GB RAM)
        register(new Module("hudWatermark", "Логотип CRYVISUAL", "Водяной знак с FPS и временем", Category.HUD, true));
        register(new Module("hudCoords", "Координаты", "XYZ, биом и сторона света", Category.HUD, true));
        register(new Module("perfParticlePool", "Пул частиц (Zero-GC)", "Повторное использование объектов без утечек", Category.PERFORMANCE, true));
        register(new Module("perfAutoScale", "Адаптивное качество", "Снижение второстепенных эффектов при падении FPS", Category.PERFORMANCE, true));
        register(new Module("perfHudThrottle", "Кэш HUD", "Троттлинг перерисовки текстовых метрик", Category.PERFORMANCE, true));
    }
}