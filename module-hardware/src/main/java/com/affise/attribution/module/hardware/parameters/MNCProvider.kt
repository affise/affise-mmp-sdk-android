package com.affise.attribution.module.hardware.parameters

import com.affise.attribution.parameters.ProviderType
import com.affise.attribution.parameters.base.StringPropertyProvider
import com.affise.attribution.module.hardware.usecase.HardwareInfoUseCase

/**
 * Provider for parameter [ProviderType.MNCODE]
 *
 * @property useCase to fetch resources from
 */
internal class MNCProvider(
    private val useCase: HardwareInfoUseCase,
) : StringPropertyProvider() {

    override val order: Float = 37.0f
    override val key: ProviderType = ProviderType.MNCODE

    override fun provide(): String = useCase.getMNC()
}
