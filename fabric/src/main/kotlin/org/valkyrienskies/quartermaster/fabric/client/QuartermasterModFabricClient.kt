package org.valkyrienskies.quartermaster.fabric.client

import net.fabricmc.api.ClientModInitializer
import org.valkyrienskies.quartermaster.client.QuartermasterModClient

/**
 * The fabric-side client initializer for the mod. Used for fabric-platform-specific code that runs on the client exclusively.
 */
class QuartermasterModFabricClient : ClientModInitializer {
    override fun onInitializeClient() {
        // Put anything initialized on fabric-side client here.
        QuartermasterModClient.initClient()
    }
}
