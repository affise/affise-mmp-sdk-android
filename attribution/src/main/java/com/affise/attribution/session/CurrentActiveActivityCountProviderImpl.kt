package com.affise.attribution.session

import com.affise.attribution.utils.ActivityActionsManager
import com.affise.attribution.utils.ActivityLifecycleCallback

/**
 * Provider for change activities count
 */
internal class CurrentActiveActivityCountProviderImpl(
    private val activityActionsManager: ActivityActionsManager
) : CurrentActiveActivityCountProvider {
    /**
     * Count of open activity
     */
    private var activityCount: Long = 0

    /**
     * Listener of change count of open activity
     */
    private var activityCountListener: MutableList<((count: Long) -> Unit)> = mutableListOf()

    /**
     * Listener of change of stop activity
     */
    private var activityStopListener: MutableList<(() -> Unit)> = mutableListOf()

    private val foregroundStateListeners: MutableList<(Boolean) -> Unit> = mutableListOf()
    private var isBackground: Boolean = false

    /**
     * Listener of start activity
     */
    private var onStartedSubscription: ActivityLifecycleCallback? = null

    /**
     * Listener of stop activity
     */
    private var onStoppedSubscription: ActivityLifecycleCallback? = null

    /**
     * Start provider
     */
    @Synchronized
    override fun init() {
        if (onStartedSubscription == null) {
            onStartedSubscription = ActivityLifecycleCallback { _ ->
                val returnedFromBackground = activityCount == 0L && isBackground
                isBackground = false

                //Update open activity count
                activityCount += 1

                //Notify new count
                activityCountListener.forEach {
                    it.invoke(activityCount)
                }

                if (returnedFromBackground) {
                    foregroundStateListeners.forEach {
                        it.invoke(true)
                    }
                }
            }.apply {
                activityActionsManager.addOnActivityStartedListener(this)
            }
        }

        if (onStoppedSubscription == null) {
            onStoppedSubscription = ActivityLifecycleCallback { activity ->
                var enteredBackground = false
                //Update open activity count
                if (activityCount > 0) {
                    activityCount -= 1
                    if (activityCount == 0L && !activity.isChangingConfigurations && !isBackground) {
                        isBackground = true
                        enteredBackground = true
                    }
                }

                //Notify new count
                activityCountListener.forEach {
                    it.invoke(activityCount)
                }

                //Notify stop activity
                activityStopListener.forEach {
                    it.invoke()
                }

                if (enteredBackground) {
                    foregroundStateListeners.forEach {
                        it.invoke(false)
                    }
                }
            }.apply {
                activityActionsManager.addOnActivityStoppedListener(this)
            }
        }
    }

    /**
     * Add [listener] for change activity count
     */
    override fun addActivityCountListener(listener: (count: Long) -> Unit) {
        activityCountListener.add(listener)
    }

    /**
     * Get current open activities count
     */
    override fun getActivityCount(): Long = activityCount

    /**
     * Add [listener] for change activity stop
     */
    override fun addActivityStopListener(listener: () -> Unit) {
        activityStopListener.add(listener)
    }

    override fun addForegroundStateListener(listener: (isForeground: Boolean) -> Unit) {
        foregroundStateListeners.add(listener)
    }
}
