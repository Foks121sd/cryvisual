package ru.cryvisual.gui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import ru.cryvisual.config.ConfigManager;
import ru.cryvisual.module.Category;
import ru.cryvisual.module.Module;
import ru.cryvisual.module.ModuleManager;
import java.util.List;

public final class CryClickGuiScreen extends Screen {
    private final ModuleManager modules;
    private final ConfigManager config;
    private Category selected = Category.VISUALS;

    public CryClickGuiScreen(ModuleManager modules, ConfigManager config) {
        super(Text.literal("CRYVISUAL"));
        this.modules = modules;
        this.config = config;
    }

    @Override
    protected void init() {
        clearChildren();
        int left = width / 2 - 250;
        int top = height / 2 - 140;

        int cy = top + 34;
        for (Category c : Category.values()) {
            Category ref = c;
            addDrawableChild(ButtonWidget.builder(Text.literal(c.getDisplayName()), b -> {
                selected = ref;
                init();
            }).dimensions(left + 10, cy, 112, 20).build());
            cy += 23;
        }

        List<Module> list = modules.getByCategory(selected);
        int mx = left + 136, my = top + 34;
        for (Module m : list) {
            String label = m.getName() + " [" + (m.isEnabled() ? "ВКЛ" : "ВЫКЛ") + "]";
            addDrawableChild(ButtonWidget.builder(Text.literal(label), b -> {
                m.toggle();
                config.save();
                init();
            }).dimensions(mx, my, 350, 22).build());
            my += 26;
        }
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        int left = width / 2 - 250, top = height / 2 - 140;
        ctx.fill(0, 0, width, height, 0x88040508);
        ctx.fill(left, top, left + 500, top + 280, 0xEE0D0F15);
        ctx.fill(left, top, left + 500, top + 2, 0xFF7C5CFF);
        ctx.drawTextWithShadow(textRenderer, "CRYVISUAL 1.0.0 — " + selected.getDisplayName(), left + 14, top + 12, 0xFFFFFFFF);
        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() { return false; }
}