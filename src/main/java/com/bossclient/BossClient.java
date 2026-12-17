package com.bossclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.gui.screen.TitleScreen;

public class BossClient implements ClientModInitializer {
    public static final String MOD_ID = "bossclient";

    @Override
    public void onInitializeClient() {
        // HUD: FPS + koordynaty
        HudRenderCallback.EVENT.register(BossHud::render);

        // Podmiana vanilla menu glownego na czerwono-czarne
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.currentScreen instanceof TitleScreen) {
                client.setScreen(new BossTitleScreen());
            }
        });
    }
}
