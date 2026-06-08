package org.valkyrienskies.quartermaster.forge

import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.Item
import net.minecraft.world.level.block.Block
import net.minecraftforge.fml.common.Mod
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext
import net.minecraftforge.fml.loading.FMLEnvironment
import net.minecraftforge.registries.DeferredRegister
import net.minecraftforge.registries.ForgeRegistries
import net.minecraftforge.registries.RegistryObject
import org.valkyrienskies.quartermaster.QuartermasterMod
import org.valkyrienskies.quartermaster.forge.client.QuartermasterModForgeClient
import thedarkcolour.kotlinforforge.forge.MOD_BUS

@Mod(QuartermasterMod.MOD_ID)
class QuartermasterModForge {

    init {
        val modEventBus = MOD_BUS

        modEventBus.addListener(::init)
        if (FMLEnvironment.dist.isClient) {
            modEventBus.addListener(QuartermasterModForgeClient.Companion::clientInit)
        }

        // Run our common setup.
        QuartermasterMod.init();
    }


    companion object {
        @JvmStatic
        fun init (event: FMLCommonSetupEvent) {
            // Put anything initialized on forge-side here.
        }
    }
}
