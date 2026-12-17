package com.bossclient;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class BossTitleScreen extends Screen {
    private static final Identifier LOGO = Identifier.of(BossClient.MOD_ID, "textures/gui/logo.png");
    private static final int LOGO_SIZE = 80;

    private int logoY;
    private int titleY;

    public BossTitleScreen() {
        super(Text.literal("Boss Client"));
    }

    @Override
    protected void init() {
        logoY = Math.max(6, this.height / 2 - 110);
        titleY = logoY + LOGO_SIZE + 8;

        int w = 200, h = 20;
        int x = this.width / 2 - w / 2;
        int y = titleY + 30;

        addDrawableChild(new BossButton(x, y, w, h, Text.translatable("menu.singleplayer"),
                b -> this.client.setScreen(new SelectWorldScreen(this))));
        addDrawableChild(new BossButton(x, y + 24, w, h, Text.translatable("menu.multiplayer"),
                b -> this.client.setScreen(new MultiplayerScreen(this))));
        addDrawableChild(new BossButton(x, y + 48, w, h, Text.translatable("menu.options"),
                b -> this.client.setScreen(new OptionsScreen(this, this.client.options))));
        addDrawableChild(new BossButton(x, y + 72, w, h, Text.translatable("menu.quit"),
                b -> this.client.scheduleStop()));
    }

    @Override
    public void renderBackground(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.fillGradient(0, 0, this.width, this.height, 0xFF000000, 0xFF2E0000);
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.render(ctx, mouseX, mouseY, delta);

        // logo
        ctx.drawTexture(LOGO, this.width / 2 - LOGO_SIZE / 2, logoY, 0f, 0f,
                LOGO_SIZE, LOGO_SIZE, LOGO_SIZE, LOGO_SIZE);

        // napis Boss Client (powiekszony)
        var m = ctx.getMatrices();
        m.push();
        m.translate(this.width / 2f, titleY, 0);
        m.scale(2f, 2f, 1f);
        ctx.drawCenteredTextWithShadow(this.textRenderer, "BOSS CLIENT", 0, 0, 0xFFFF1E1E);
        m.pop();

        ctx.drawCenteredTextWithShadow(this.textRenderer, "Minecraft 1.21.1  |  Fabric",
                this.width / 2, this.height - 12, 0xFF777777);
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }

    /** Czerwono-czarny przycisk. */
    private static class BossButton extends ButtonWidget {
        BossButton(int x, int y, int w, int h, Text label, PressAction onPress) {
            super(x, y, w, h, label, onPress, DEFAULT_NARRATION_SUPPLIER);
        }

        @Override
        public void renderWidget(DrawContext ctx, int mouseX, int mouseY, float delta) {
            int x = getX(), y = getY(), w = getWidth(), h = getHeight();
            boolean hover = isHovered();
            ctx.fill(x - 1, y - 1, x + w + 1, y + h + 1, hover ? 0xFFFF1E1E : 0xFF8B0000);
            ctx.fill(x, y, x + w, y + h, hover ? 0xFF3A0000 : 0xFF141414);
            MinecraftClient mc = MinecraftClient.getInstance();
            ctx.drawCenteredTextWithShadow(mc.textRenderer, getMessage(),
                    x + w / 2, y + (h - 8) / 2, hover ? 0xFFFFFFFF : 0xFFDDDDDD);
        }
    }
}
