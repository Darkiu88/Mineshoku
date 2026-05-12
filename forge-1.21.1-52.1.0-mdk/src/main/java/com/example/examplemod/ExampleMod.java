package com.example.examplemod;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

@Mod(ExampleMod.MODID)
public class ExampleMod {
    public static final String MODID = "examplemod";

    // 1. Registro para las pestañas del inventario
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    // 2. Creación de tu pestaña exclusiva
    public static final RegistryObject<CreativeModeTab> MINESHOKU_TAB = CREATIVE_MODE_TABS.register("mineshoku_tab",
            () -> CreativeModeTab.builder()
                    // Título que buscará en el archivo en_us.json o es_mx.json
                    .title(Component.translatable("itemGroup.mineshoku_tab"))
                    // El ícono de la pestaña será tu Cristal
                    .icon(() -> ModItems.CRISTAL_MANA.get().getDefaultInstance())
                    // Agregamos tus objetos aquí
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.CRISTAL_MANA.get());
                        output.accept(ModItems.VARITA_MAGICA.get());
                    }).build());

    public ExampleMod(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();

        // 3. Conectamos tus ítems y tu nueva pestaña al juego
        ModItems.ITEMS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(this);
    }
}