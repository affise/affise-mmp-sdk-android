package com.affise.attribution.session

/**
 * Active activity count provider interface
 */
interface CurrentActiveActivityCountProvider {

    /**
     * Start provider
     */
    fun init()

    /**
     * Add [listener] to subscribe opened activity count
     */
    fun addActivityCountListener(listener: ((count: Long) -> Unit))

    /**
     * @return current foreground activity count
     */
    fun getActivityCount(): Long


    /**
     * Add [listener] to subscribe activity stop
     */
    fun addActivityStopListener(listener: (() -> Unit))

    /**
     * Add [listener] for foreground state changes: true on return, false on background.
     * Initial startup and activity configuration changes do not trigger the listener.
     */
    fun addForegroundStateListener(listener: (isForeground: Boolean) -> Unit)
}
