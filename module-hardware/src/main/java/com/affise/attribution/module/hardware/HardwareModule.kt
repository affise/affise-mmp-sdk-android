package com.affise.attribution.module.hardware

import com.affise.attribution.build.BuildConfigPropertiesProviderImpl
import com.affise.attribution.module.hardware.parameters.*
import com.affise.attribution.module.hardware.usecase.HardwareInfoUseCaseImpl
import com.affise.attribution.module.hardware.usecase.ProcessInfoUseCaseImpl
import com.affise.attribution.module.hardware.usecase.RemarketingUseCaseImpl
import com.affise.attribution.module.hardware.usecase.ScreenUseCaseImpl
import com.affise.attribution.modules.AffiseModule
import com.affise.attribution.parameters.base.PropertyProvider

class HardwareModule : AffiseModule() {

    override val version: String = BuildConfig.AFFISE_VERSION

    private var providers: List<PropertyProvider<*>> = emptyList()

    override fun start() {
        val app = application ?: return
        val buildConfigPropertiesProvider = BuildConfigPropertiesProviderImpl()
        val hardwareInfoUseCase = HardwareInfoUseCaseImpl(app)
        val screenUseCase = ScreenUseCaseImpl(app)
        val processInfoUseCase = ProcessInfoUseCaseImpl()
        val remarketingUseCase = RemarketingUseCaseImpl()

        providers = listOf(
            UserAgentProvider(),
            CpuTypeProvider(buildConfigPropertiesProvider),
            CpuCoresProvider(processInfoUseCase),
            DeviceProvider(remarketingUseCase),
            BuildProvider(remarketingUseCase),
            DeviceNameProvider(hardwareInfoUseCase),
            ScreenWidthProvider(screenUseCase),
            ScreenHeightProvider(screenUseCase),
            DensityProvider(screenUseCase),
            HardwareNameProvider(buildConfigPropertiesProvider),
            DeviceTypeProvider(hardwareInfoUseCase),
            OSVersionProvider(buildConfigPropertiesProvider),
            OsAndVersionProvider(remarketingUseCase),
            MCCProvider(hardwareInfoUseCase),
            MNCProvider(hardwareInfoUseCase),
            TimezoneDeviceProvider(),
            LanguageProvider(remarketingUseCase),
            CountryProvider(),
            RegionProvider(),
        )
    }

    override fun providers(): List<PropertyProvider<*>> = providers
}
