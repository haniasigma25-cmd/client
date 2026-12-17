package com.bossclient;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

import java.util.Locale;

public final class BossHud {
    private static final int ACCENT = 0xFFFF1E1E;

    private BossHud() {}

    public static void render(DrawContext ctx, RenderTickCounter tickCounter) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden if (mc.player == null || mc.options.hudHidden)
 return;

        TextRenderer tr = mc.textRenderer;
        String fps = mc.getCurrentFps() + " FPS";
        String xyz = String.format(Locale.ROOT, "XYZ: %.1f / %.1f / %.1f",
                mc.player.getX(), mc.player.getY(), mc.player.getZ());

        int x = 4, y = 4;
        int w = Math.max(tr.getWidth(xyz), tr.getWidth("BOSS CLIENT")) + 10;
        int h = 38;

        ctx.fill(x, y, x + w, y + h, 0xA0000000);      // tlo
        ctx.fill(x, y, x + 2, y + h, ACCENT);          // czerwony pasek
        ctx.drawTextWithShadow(tr, "BOSS CLIENT", x + 6, y + 4, ACCENT);
        ctx.drawTextWithShadow(tr, fps, x + 6, y + 15, 0xFFFFFFFF);
        ctx.drawTextWithShadow(tr, xyz, x + 6, y + 26, 0xFFFFFFFF);
    }
}
