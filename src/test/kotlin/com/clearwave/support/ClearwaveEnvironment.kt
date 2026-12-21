package com.clearwave.support

import com.clearwave.feasibility.FeasibilityService
import com.clearwave.order.OrderService
import com.clearwave.stubs.FibreVisionStub
import com.clearwave.stubs.OpenNetworkStub
import org.http4k.client.OkHttp

object ClearwaveEnvironment {
    // Ports reserved upfront so services can be wired together at construction time
    private val openNetworkPort  = FeasibilityService.findAvailablePort()
    private val fibreVisionPort  = FeasibilityService.findAvailablePort()
    private val feasibilityPort  = FeasibilityService.findAvailablePort()
    private val orderServicePort = OrderService.findAvailablePort()

    val openNetworkStub = OpenNetworkStub(openNetworkPort)
    val fibreVisionStub = FibreVisionStub(fibreVisionPort)

    val feasibilityService = FeasibilityService(
        port           = feasibilityPort,
        openNetworkUrl = "http://localhost:$openNetworkPort",
        fibreVisionUrl = "http://localhost:$fibreVisionPort",
    )

    val orderService = OrderService(
        port           = orderServicePort,
        openNetworkUrl = "http://localhost:$openNetworkPort",
        fibreVisionUrl = "http://localhost:$fibreVisionPort",
    )

    val httpClient = OkHttp()

    fun start() {
        openNetworkStub.start()
        fibreVisionStub.start()
        feasibilityService.start()
        orderService.start()
    }

    fun stop() {
        orderService.close()
        feasibilityService.close()
        fibreVisionStub.close()
        openNetworkStub.close()
    }
}
