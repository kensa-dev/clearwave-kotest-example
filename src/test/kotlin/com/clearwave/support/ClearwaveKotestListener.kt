package com.clearwave.support

import dev.kensa.Kensa.konfigure
import dev.kensa.PackageDisplay
import dev.kensa.Tab
import dev.kensa.fixture.FixtureRegistry.registerFixtures
import dev.kensa.outputs.CapturedOutputsRegistry.registerCapturedOutputs
import dev.kensa.sentence.Acronym.Companion.of
import dev.kensa.withRenderers
import io.kotest.core.listeners.AfterProjectListener
import io.kotest.core.listeners.BeforeProjectListener

class ClearwaveKotestListener : BeforeProjectListener, AfterProjectListener {

    override suspend fun beforeProject() {
        registerFixtures(TelecomsFixtures)
        registerCapturedOutputs(TelecomsCapturedOutputs)
        konfigure {
            packageDisplay     = PackageDisplay.HideCommonPackages
            packageDisplayRoot = "com.clearwave"
            autoOpenTab        = Tab.SequenceDiagram
            acronyms(
                of("FTTP", "Fibre to the Premises"),
                of("FTTC", "Fibre to the Cabinet"),
                of("CLI",  "Calling Line Identity"),
                of("SLA",  "Service Level Agreement"),
                of("PSTN", "Public Switched Telephone Network"),
            )
            withRenderers {
                interactionRenderer(RequestRenderer)
                interactionRenderer(ResponseRenderer)
            }
        }
        ClearwaveEnvironment.start()
    }

    override suspend fun afterProject() {
        ClearwaveEnvironment.stop()
    }
}
