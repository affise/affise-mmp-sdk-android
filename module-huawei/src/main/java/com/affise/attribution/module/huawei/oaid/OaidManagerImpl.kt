package com.affise.attribution.module.huawei.oaid

import android.content.Context
import com.affise.attribution.executors.ExecutorServiceProvider
import com.affise.attribution.internal.InternalEventManager
import com.affise.attribution.logs.LogsManager
import com.affise.attribution.parameters.ProviderType
import com.affise.attribution.session.CurrentActiveActivityCountProvider
import com.huawei.hms.ads.identifier.AdvertisingIdClient


internal class OaidManagerImpl(
    private val logsManager: LogsManager?,
    private val executorServiceProvider: ExecutorServiceProvider,
    private val activityCountProvider: CurrentActiveActivityCountProvider?,
    private val internalEventManager: InternalEventManager?,
) : OaidManager {

    /**
     * is Available Msa Sdk
     */
    @Volatile
    private var oaid: String? = null

    @Volatile
    private var isRefreshing = false

    override fun init(app: Context?) {
        app ?: return
        refreshAdvertisingInfo(app)

        activityCountProvider?.addForegroundStateListener { isForeground ->
            if (!isForeground) return@addForegroundStateListener

            val previousId = getOaid()
            refreshAdvertisingInfo(app) {
                val newId = getOaid()
                if (!newId.isNullOrBlank() && newId != previousId) {
                    internalEventManager?.sendValueChange(
                        mapOf(ProviderType.OAID to newId)
                    )
                }
            }
        }
    }

    private fun refreshAdvertisingInfo(app: Context, onUpdated: (() -> Unit)? = null) {
        synchronized(this) {
            if (isRefreshing) return
            isRefreshing = true
        }

        executorServiceProvider.provideExecutorService().execute {
            try {
                val info = getAdvertisingIdInfo(app)
                if (info != null) {
                    oaid = info.id?.takeIf { it.isNotBlank() }
                }
            } catch (throwable: Throwable) {
                //Log error
                logsManager?.addDeviceError(throwable)
            } finally {
                isRefreshing = false
            }
            onUpdated?.invoke()
        }
    }

    /**
     * Get OAID
     */
    override fun getOaid() = oaid

    private fun getAdvertisingIdInfo(context: Context): AdvertisingIdClient.Info? = try {
        AdvertisingIdClient.getAdvertisingIdInfo(context)
    } catch (throwable: Throwable) {
        throwable.printStackTrace()
//        logsManager?.addDeviceError(throwable)
        null
    }

}
