package com.affise.attribution.module.hardware.parameters

import com.affise.attribution.parameters.ProviderType
import com.affise.attribution.parameters.base.StringPropertyProvider
import com.affise.attribution.module.hardware.usecase.HardwareInfoUseCase

/**
 * Provider for parameter [ProviderType.MCCODE]
 *
 * @property useCase to fetch resources from
 */
internal class MCCProvider(
    private val useCase: HardwareInfoUseCase,
) : StringPropertyProvider() {

    override val order: Float = 36.0f
    override val key: ProviderType = ProviderType.MCCODE

    override fun provide(): String = useCase.getMCC()
}
