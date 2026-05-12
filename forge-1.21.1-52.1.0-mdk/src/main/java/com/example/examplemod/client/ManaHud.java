package com.example.examplemod.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class ManaHud {
    public static void render(GuiGraphics guiGraphics, float partialTick) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.options.hideGui) return;

        // Leemos los datos persistentes del jugador
        int mana = minecraft.player.getPersistentData().getInt("mana");
        int maxMana = 1000;

        int width = minecraft.getWindow().getGuiScaledWidth();
        int height = minecraft.getWindow().getGuiScaledHeight();

        // Posición sobre la barra de comida
        int x = width / 2 + 10;
        int y = height - 48;

        // Dibujar Fondo (Gris)
        guiGraphics.fill(x, y, x + 80, y + 8, 0xFF333333);

        // Calcular y dibujar Barra (Azul)
        int barWidth = (int) ((mana / (float) maxMana) * 80);
        guiGraphics.fill(x, y, x + barWidth, y + 8, 0xFF00AFFF);

        // Texto MP
        guiGraphics.drawString(minecraft.font, mana + " MP", x, y - 10, 0xFFFFFFFF);
    }
}