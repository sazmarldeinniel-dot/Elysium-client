package com.elysium.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

public class ElysiumClient implements ClientModInitializer {

    public static final String NAME = "Elysium Client";
    public static final int PURE_RED = 0xFFFF0000;

    @Override
    public void onInitializeClient() {
        HudRenderCallback.EVENT.register(ElysiumClient::renderHud);
    }

    private static void renderHud(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.options.hudHidden || client.player == null) {
            return;
        }

        int x = 6;
        int y = 6;

        context.drawTextWithShadow(client.textRenderer, NAME, x, y, PURE_RED);

        String fps = client.getCurrentFps() + " FPS";
        context.drawTextWithShadow(client.textRenderer, fps, x, y + 11, PURE_RED);

        String pos = String.format("XYZ: %.1f / %.1f / %.1f",
                client.player.getX(), client.player.getY(), client.player.getZ());
        context.drawTextWithShadow(client.textRenderer, pos, x, y + 22, PURE_RED);
    }
}
