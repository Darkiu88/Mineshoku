package com.example.examplemod.item;

// ¡Nuevos imports necesarios para el rayo y apuntar!
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class VaritaMagicaItem extends Item {

    public VaritaMagicaItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);

        if (!level.isClientSide()) {
            CompoundTag data = player.getPersistentData();
            int currentMana = data.getInt("mana");
            int maxMana = 1000;
            int costeHechizo = 100; // Cuesta 100 de maná usar la varita

            // ¿Tenemos suficiente maná?
            if (currentMana >= costeHechizo) {
                // 1. Restamos el maná y guardamos
                int newMana = currentMana - costeHechizo;
                data.putInt("mana", newMana);

                // --- INICIO DEL HECHIZO: INVOCACIÓN DE RAYO ---

                // Obtenemos la posición de los ojos del jugador y hacia dónde mira
                Vec3 eyePosition = player.getEyePosition();
                Vec3 lookVector = player.getLookAngle();

                // Multiplicamos la mirada por 30 para que el alcance sea de 30 bloques
                Vec3 traceEnd = eyePosition.add(lookVector.x * 30, lookVector.y * 30, lookVector.z * 30);

                // Trazamos una línea invisible para ver si chocas con un bloque
                BlockHitResult hitResult = level.clip(new ClipContext(eyePosition, traceEnd, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, player));

                // Si chocó con un bloque físico...
                if (hitResult.getType() == HitResult.Type.BLOCK) {
                    BlockPos targetPos = hitResult.getBlockPos();

                    // Creamos el rayo
                    LightningBolt lightning = EntityType.LIGHTNING_BOLT.create(level);
                    if (lightning != null) {
                        lightning.moveTo(Vec3.atBottomCenterOf(targetPos));
                        level.addFreshEntity(lightning); // Lo hacemos caer
                    }
                }
                // --- FIN DEL HECHIZO ---

                // Efecto Mágico: Reproducimos un sonido de amatista
                level.playSound(null, player.blockPosition(), SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 1.0F, 1.0F);

                // Ya no mostramos el mensaje de "Hechizo lanzado" en la pantalla porque
                // tu barra permanente de ManaEvents ya se encarga de mostrar el maná actualizado.

            } else {
                // Fallo: No hay maná suficiente (texto en rojo)
                player.displayClientMessage(Component.literal("§c¡Maná insuficiente! §b(" + currentMana + "/" + costeHechizo + ")"), true);
            }
        }

        // Cooldown de 1 segundo para no spamear rayos y crashear el juego
        player.getCooldowns().addCooldown(this, 20);
        return InteractionResultHolder.sidedSuccess(itemStack, level.isClientSide());
    }
}