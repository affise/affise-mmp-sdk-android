package com.affise.attribution.module.hardware.parameters

import com.affise.attribution.parameters.ProviderType
import com.affise.attribution.parameters.base.FloatPropertyProvider
import com.affise.attribution.module.hardware.usecase.ScreenUseCase

class DensityProvider(
    private val useCase: ScreenUseCase,
) : FloatPropertyProvider() {

    override val order: Float = 42.3f
    override val key: ProviderType = ProviderType.DENSITY

    override fun provide(): Float = useCase.getDensity()
}
