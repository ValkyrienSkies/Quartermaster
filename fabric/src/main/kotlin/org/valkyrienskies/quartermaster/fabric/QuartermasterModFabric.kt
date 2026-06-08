package org.valkyrienskies.quartermaster.fabric

import net.fabricmc.api.ModInitializer
import org.valkyrienskies.quartermaster.QuartermasterMod

/**
 * The fabric-side initializer for the mod. Used for fabric-platform-specific code.
 */
class quartermasterModFabric : ModInitializer {
    override fun onInitialize() {
        // Put anything initialized on fabric-side here, such as platform-specific registries.
        QuartermasterMod.init()
    }
}
