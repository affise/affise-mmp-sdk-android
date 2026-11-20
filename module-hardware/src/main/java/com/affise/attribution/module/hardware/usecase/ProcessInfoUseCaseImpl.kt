package com.affise.attribution.module.hardware.usecase

internal class ProcessInfoUseCaseImpl : ProcessInfoUseCase {

    override fun getCpuCores(): Long = Runtime.getRuntime().availableProcessors().toLong()
}
