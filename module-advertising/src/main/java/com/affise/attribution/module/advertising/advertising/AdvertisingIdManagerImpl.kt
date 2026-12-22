package com.affise.attribution.module.advertising.advertising

import android.app.Application
import android.content.Context
import com.affise.attribution.executors.ExecutorServiceProvider
import com.affise.attribution.internal.InternalEventManager
import com.affise.attribution.logs.LogsManager
import com.affise.attribution.parameters.ProviderType
import com.affise.attribution.session.CurrentActiveActivityCountProvider
import com.google.android.gms.ads.identifier.AdvertisingIdClient


/**
 * Manager to track google advertising id changes
 *
 * @property executorProvider An Executor that provides methods to manage termination and methods
 * that can produce a Future for tracking progress of one or more asynchronous tasks.
 * @property logsManager for save errors
 */
internal class AdvertisingIdManagerImpl(
    private val executorProvider: ExecutorServiceProvider,
    private val logsManager: LogsManager?,
    private val activityCountProvider: CurrentActiveActivityCountProvider?,
    private val internalEventManager: InternalEventManager?,
) : AdvertisingIdManager {

    /**
     * Google Advertising ID
     */
    private data class AdvertisingData(
        val id: String? = null,
        val adPersonalization: Boolean = false,
        val trackingEnabled: Boolean = false
    )

    @Volatile
    private var advertisingData = AdvertisingData()

    @Volatile
    private var isRefreshing = false

    /**
     * Init Advertising IdManager
     */
    override fun init(app: Application?) {
        app ?: return
        refreshAdvertisingInfo(app)

        activityCountProvider?.addForegroundStateListener { isForeground ->
            if (!isForeground) return@addForegroundStateListener

            val previousId = getAdvertisingId()
            refreshAdvertisingInfo(app) {
                val newId = getAdvertisingId()
                if (!newId.isNullOrBlank() && newId != previousId) {
                    internalEventManager?.sendValueChange(
                        mapOf(ProviderType.GAID_ADID to newId)
                    )
                }
            }
        }
    }

    private fun refreshAdvertisingInfo(app: Application, onUpdated: (() -> Unit)? = null) {
        synchronized(this) {
            if (isRefreshing) return
            isRefreshing = true
        }

        executorProvider.provideExecutorService().execute {
            try {
                val info = getAdvertisingIdInfo(app)
                updateData(info)
            } catch (throwable: Throwable) {
                //Log error
                logsManager?.addDeviceError(throwable)
            } finally {
                isRefreshing = false
            }
            onUpdated?.invoke()
        }
    }

    private fun updateData(info: AdvertisingIdClient.Info?) {
        info ?: return
        val id = getGoogleAdvertisingId(info)
        advertisingData = AdvertisingData(
            id = id,
            adPersonalization = checkGoogleAdPersonalization(id),
            trackingEnabled = info.isLimitAdTrackingEnabled.not()
        )
    }

    /**
     * Get cashed Google Advertising ID
     * @return Google Advertising ID
     */
    override fun getAdvertisingId() = advertisingData.id

    /**
     * Get cashed Google Advertising Personalization
     * @return Google Advertising Personalization
     */
    override fun getAdPersonalization() = advertisingData.adPersonalization

    override fun isAdvertiserTrackingEnabled(): Boolean {
        return advertisingData.trackingEnabled
    }

    private fun getAdvertisingIdInfo(context: Context) = try {
        AdvertisingIdClient.getAdvertisingIdInfo(context)
    } catch (throwable: Throwable) {
        throwable.printStackTrace()
//        logsManager?.addDeviceError(throwable)
        null
    }

    /**
     * Get Google Advertising ID
     */
    private fun getGoogleAdvertisingId(info: AdvertisingIdClient.Info?): String? {
        //Get Google Advertising ID
        val advertisingId = info?.id
        if (advertisingId.isNullOrBlank()) return null
        return advertisingId
    }

    private fun checkGoogleAdPersonalization(advertisingId: String?): Boolean {
        advertisingId?.let {
            return !it.startsWith("00000000-", false)
        }
        return false
    }
}
