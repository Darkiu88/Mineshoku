package com.example.examplemod;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ExampleMod.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ManaEvents {

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {

        // Todo ocurre en el servidor para tener precisión matemática exacta
        if (event.phase == TickEvent.Phase.END && !event.player.level().isClientSide()) {
            Player player = event.player;
            CompoundTag data = player.getPersistentData();

            int currentMana = data.getInt("mana");
            int maxMana = 1000;

            // 1. LÓGICA DE REGENERACIÓN
            if (currentMana < maxMana) {
                int timer = data.getInt("mana_timer") + 1;
                if (timer >= 40) { // Sube maná cada 2 segundos
                    currentMana = Math.min(currentMana + 10, maxMana);
                    data.putInt("mana", currentMana);
                    data.putInt("mana_timer", 0);
                } else {
                    data.putInt("mana_timer", timer);
                }
            }

            // 2. LÓGICA DEL HUD TIPO TERMINAL (Barra Permanente)
            // player.level().getGameTime() % 10 == 0 hace que se actualice cada medio segundo
            // Esto evita el lag y mantiene la barra visible eternamente
            if (player.level().getGameTime() % 10 == 0) {

                // Calculamos cuántos bloques de 10 rellenar
                int barrasLlenas = (int) ((currentMana / (float) maxMana) * 10);
                StringBuilder barraVisual = new StringBuilder("§8[ ");

                for (int i = 0; i < 10; i++) {
                    if (i < barrasLlenas) {
                        barraVisual.append("§b■"); // Cuadrado Azul (Lleno)
                    } else {
                        barraVisual.append("§7■"); // Cuadrado Gris (Vacío)
                    }
                }

                barraVisual.append(" §8] §b").append(currentMana).append(" MP");

                // Enviamos la barra proyectada a la pantalla
                player.displayClientMessage(Component.literal(barraVisual.toString()), true);
            }
        }
    }
}