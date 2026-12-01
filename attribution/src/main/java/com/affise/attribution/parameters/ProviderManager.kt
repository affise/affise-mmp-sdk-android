package com.affise.attribution.parameters

import com.affise.attribution.internal.StoreInternalEventUseCase
import com.affise.attribution.internal.predefined.ProviderValueChangeInternalEvent
import com.affise.attribution.usecase.SendDataToServerUseCase

class ProviderManager internal constructor(
    private val storeInternalEventUseCase: StoreInternalEventUseCase,
    private val sendDataToServerUseCase: SendDataToServerUseCase,
) {

    fun sendValueChange(providers: Map<ProviderType, Any?>) {
        storeInternalEventUseCase.storeInternalEvent(ProviderValueChangeInternalEvent(providers)) {
            sendDataToServerUseCase.send(withDelay = false, sendEmpty = true)
        }
    }
}
