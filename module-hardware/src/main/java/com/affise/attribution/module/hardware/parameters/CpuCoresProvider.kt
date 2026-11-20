package com.affise.attribution.module.hardware.parameters

import com.affise.attribution.parameters.ProviderType
import com.affise.attribution.parameters.base.LongPropertyProvider
import com.affise.attribution.module.hardware.usecase.ProcessInfoUseCase

class CpuCoresProvider(
    private val useCase: ProcessInfoUseCase,
) : LongPropertyProvider() {

    override val order: Float = 42.4f
    override val key: ProviderType = ProviderType.CPU_CORES

    override fun provide(): Long = useCase.getCpuCores()
}
