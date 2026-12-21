package io.kotest.provided

import com.clearwave.support.ClearwaveKotestListener
import dev.kensa.kotest.KensaKotestListener
import io.kotest.core.config.AbstractProjectConfig

object ProjectConfig : AbstractProjectConfig() {
    // Clearwave first: Kensa must be configured before KensaKotestListener initialises it
    override val extensions = listOf(ClearwaveKotestListener(), KensaKotestListener())
}
