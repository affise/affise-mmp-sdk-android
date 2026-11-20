package com.affise.attribution.module.hardware.parameters

import com.affise.attribution.parameters.ProviderType
import com.affise.attribution.parameters.base.StringPropertyProvider
import com.affise.attribution.module.hardware.usecase.RemarketingUseCase

/**
 * Provider for parameter [ProviderType.OS_AND_VERSION]
 */
internal class OsAndVersionProvider(
    private val useCase: RemarketingUseCase
) : StringPropertyProvider() {

    override val order: Float = 68.0f
    override val key: ProviderType = ProviderType.OS_AND_VERSION

    override fun provide(): String = useCase.osAndVersion
}
