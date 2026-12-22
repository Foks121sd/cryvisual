package ru.cryvisual.module;

public enum Category {
    COMBAT("Бой"),
    VISUALS("Визуалы"),
    COSMETICS("Косметика"),
    HUD("Интерфейс"),
    PLAYER("Игрок"),
    MOVEMENT("Движение"),
    WORLD("Мир"),
    PVE("PvE"),
    PERFORMANCE("Оптимизация"),
    SETTINGS("Настройки");

    private final String displayName;
    Category(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
}