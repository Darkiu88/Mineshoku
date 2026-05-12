package com.example.examplemod;

import com.example.examplemod.item.CristalManaItem;
import com.example.examplemod.item.VaritaMagicaItem; // Importamos la varita
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, "examplemod");

    // Tu cristal
    public static final RegistryObject<Item> CRISTAL_MANA = ITEMS.register("cristal_mana",
            () -> new CristalManaItem(new Item.Properties()));

    // AQUÍ AGREGAMOS LA VARITA MAGICA
    public static final RegistryObject<Item> VARITA_MAGICA = ITEMS.register("varita_magica",
            () -> new VaritaMagicaItem(new Item.Properties()));
}