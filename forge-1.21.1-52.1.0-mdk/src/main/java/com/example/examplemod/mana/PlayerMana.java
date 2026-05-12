package com.example.examplemod.mana;

import net.minecraft.nbt.CompoundTag;

public class PlayerMana {
    private int mana;
    private final int maxMana;

    // Constructor: Al nacer, el jugador empieza con 1000 de maná (nivel Principiante)
    public PlayerMana() {
        this.mana = 1000;
        this.maxMana = 1000;
    }

    public int getMana() {
        return mana;
    }

    public int getMaxMana() {
        return maxMana;
    }

    public void addMana(int amount) {
        this.mana = Math.min(mana + amount, maxMana);
    }

    public void consumeMana(int amount) {
        this.mana = Math.max(mana - amount, 0);
    }

    // --- MÉTODOS DE GUARDADO ---
    // Esto convierte nuestros datos a formato NBT (el JSON de Minecraft)
    // para guardarlo en el disco duro y no perderlo al cerrar el mundo.
    public void saveNBTData(CompoundTag nbt) {
        nbt.putInt("mana", mana);
    }

    public void loadNBTData(CompoundTag nbt) {
        mana = nbt.getInt("mana");
    }
}