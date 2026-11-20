package com.affise.attribution.module.hardware.usecase

internal interface HardwareInfoUseCase {
    fun getMCC(): String

    fun getMNC(): String

    fun getDeviceName(): String?

    fun getDeviceType(): String?
}
