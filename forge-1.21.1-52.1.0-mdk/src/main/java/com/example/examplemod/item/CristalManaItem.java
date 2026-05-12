package com.example.examplemod.item;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class CristalManaItem extends Item {

    public CristalManaItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);

        if (!level.isClientSide()) {

            // 1. Abrimos la "mochila de datos" del jugador
            CompoundTag data = player.getPersistentData();

            // 2. Leemos el maná actual (si es la primera vez, Minecraft devuelve 0 automáticamente)
            int currentMana = data.getInt("mana");
            int maxMana = 1000; // Tu límite actual

            // 3. Verificamos si aún podemos absorber más maná
            if (currentMana < maxMana) {
                // Sumamos 50, pero usamos Math.min para no pasarnos de 1000
                int newMana = Math.min(currentMana + 50, maxMana);

                // Guardamos el nuevo valor en el jugador
                data.putInt("mana", newMana);

                // Consumir el ítem
                if (!player.isCreative()) {
                    itemStack.shrink(1);
                }

                // Proyectar el número REAL en la pantalla
                player.displayClientMessage(Component.literal("§bManá: " + newMana + " / " + maxMana), true);
            } else {
                // Si ya está lleno, le avisamos y NO consumimos el cristal
                player.displayClientMessage(Component.literal("§c¡Tu maná ya está al máximo!"), true);
            }
        }

        player.getCooldowns().addCooldown(this, 10);
        return InteractionResultHolder.sidedSuccess(itemStack, level.isClientSide());
    }
}