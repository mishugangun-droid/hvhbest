package dev.external.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class ExternalScreen extends Screen {
    private static final int PANEL_WIDTH = 300;
    private static final int ROW_HEIGHT = 28;

    public ExternalScreen() {
        super(Component.literal("EXTERNAL 2.1"));
    }

    @Override
    protected void init() {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = Math.max(24, (this.height - 330) / 2);

        int y = top + 58;
        for (ClientModule module : ModuleManager.all()) {
            addRenderableWidget(Button.builder(
                    moduleButtonText(module),
                    button -> {
                        module.toggle();
                        button.setMessage(moduleButtonText(module));
                    }
            ).bounds(left + 18, y, PANEL_WIDTH - 36, ROW_HEIGHT).build());
            y += ROW_HEIGHT + 5;
        }

        addRenderableWidget(Button.builder(
                Component.literal("PANIC MODE"),
                button -> ExternalClient.panic(Minecraft.getInstance())
        ).bounds(left + 18, Math.min(y + 5, this.height - 42), PANEL_WIDTH - 36, 24).build());
    }

    private static Component moduleButtonText(ClientModule module) {
        return Component.literal((module.isEnabled() ? "§a[ON] " : "§7[OFF] ") + module.name());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        this.renderBackground(graphics, mouseX, mouseY, delta);
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = Math.max(24, (this.height - 330) / 2);

        graphics.fill(left, top, left + PANEL_WIDTH, Math.min(top + 390, this.height - 12), 0xF0141418);
        graphics.fill(left, top, left + PANEL_WIDTH, top + 2, 0xFFD0BCFF);
        graphics.drawCenteredString(this.font, "EXTERNAL 2.1", this.width / 2, top + 16, 0xFFFFFFFF);
        graphics.drawCenteredString(this.font, "FABRIC 1.21.11  •  JAVA 25", this.width / 2, top + 34, 0xFFBDBDBD);
        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
