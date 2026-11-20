package com.affise.attribution.module.hardware.usecase

import android.app.Application
import android.app.UiModeManager
import android.content.Context
import android.content.res.Configuration
import android.provider.Settings

internal class HardwareInfoUseCaseImpl(
    private val app: Application,
) : HardwareInfoUseCase {

    override fun getMCC(): String {
        return app.resources.configuration.mcc.toString()
    }

    override fun getMNC(): String {
        return app.resources.configuration.mnc.toString()
    }

    override fun getDeviceName(): String? {
        return Settings.Global
            .getString(app.contentResolver, "device_name")
    }

    override fun getDeviceType(): String? {
        return detectDeviceTypeByUIMode()
            ?: if (isTablet()) "tablet" else "smartphone"
    }

    /**
     * Check configuration if is tablet
     * @return is tablet or not
     */
    private fun isTablet(): Boolean {
        val size = (app.resources.configuration.screenLayout
                and Configuration.SCREENLAYOUT_SIZE_MASK)
        return (size >= Configuration.SCREENLAYOUT_SIZE_LARGE)
    }

    /**
     * Check mode typ if is television or car
     * @return mode type name
     */
    private fun detectDeviceTypeByUIMode(): String? {
        val manager = app.getSystemService(Context.UI_MODE_SERVICE) as? UiModeManager ?: return null

        return when (manager.currentModeType) {
            Configuration.UI_MODE_TYPE_TELEVISION -> "tv"
            Configuration.UI_MODE_TYPE_CAR -> "car"
            else -> null
        }
    }
}
