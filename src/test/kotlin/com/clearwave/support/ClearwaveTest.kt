package com.clearwave.support

import dev.kensa.UseSetupStrategy
import dev.kensa.kotest.KensaTest
import dev.kensa.kotest.WithKotest
import dev.kensa.state.SetupStrategy

@UseSetupStrategy(SetupStrategy.Grouped)
abstract class ClearwaveTest : KensaTest(), WithKotest
