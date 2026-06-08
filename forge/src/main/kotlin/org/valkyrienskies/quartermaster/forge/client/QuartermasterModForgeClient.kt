package org.valkyrienskies.quartermaster.forge.client

import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent
import org.valkyrienskies.quartermaster.client.QuartermasterModClient

class QuartermasterModForgeClient {
    companion object {
        @JvmStatic
        fun clientInit(event: FMLClientSetupEvent) {
            // Put anything initialized on forge-side client here.
            QuartermasterModClient.initClient()
        }
    }
}
