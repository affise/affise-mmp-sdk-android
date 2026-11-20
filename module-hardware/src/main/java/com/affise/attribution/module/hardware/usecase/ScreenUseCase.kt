package com.affise.attribution.module.hardware.usecase

interface ScreenUseCase {

    fun getScreenWidth(): Long

    fun getScreenHeight(): Long

    fun getDensity(): Float
}
