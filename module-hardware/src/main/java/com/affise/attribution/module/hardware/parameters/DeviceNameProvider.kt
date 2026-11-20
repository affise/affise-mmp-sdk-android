package com.affise.attribution.module.hardware.parameters

import com.affise.attribution.parameters.ProviderType
import com.affise.attribution.parameters.base.StringPropertyProvider
import com.affise.attribution.module.hardware.usecase.HardwareInfoUseCase

/**
 * Provider for parameter [ProviderType.DEVICE_NAME]
 *
 * @property useCase to retrieve global settings
 */
internal class DeviceNameProvider(
    private val useCase: HardwareInfoUseCase,
) : StringPropertyProvider() {

    override val order: Float = 41.0f
    override val key: ProviderType = ProviderType.DEVICE_NAME

    override fun provide(): String? = useCase.getDeviceName()
}
