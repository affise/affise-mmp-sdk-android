package com.affise.attribution.module.hardware.parameters

import com.affise.attribution.parameters.ProviderType
import com.affise.attribution.parameters.base.StringPropertyProvider
import com.affise.attribution.module.hardware.usecase.HardwareInfoUseCase

/**
 * Provider for parameter [ProviderType.DEVICE_TYPE]
 *
 * @property useCase to retrieve system service and configuration
 */
internal class DeviceTypeProvider(
    private val useCase: HardwareInfoUseCase,
) : StringPropertyProvider() {

    override val order: Float = 42.0f
    override val key: ProviderType = ProviderType.DEVICE_TYPE

    override fun provide() = useCase.getDeviceType()
}
