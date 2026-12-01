package com.affise.attribution.internal.predefined

import com.affise.attribution.internal.InternalEvent
import com.affise.attribution.internal.InternalEventName
import com.affise.attribution.parameters.ProviderType

/**
 * When a provider value changes.
 */
internal class ProviderValueChangeInternalEvent(
    providers: Map<ProviderType, Any?>,
) : InternalEvent() {

    init {
        providers.forEach { (providerType, value) ->
            addPropertyRaw(providerType.provider, value)
        }
    }

    override fun getName() = InternalEventName.PROVIDER_VALUE_CHANGE
}
