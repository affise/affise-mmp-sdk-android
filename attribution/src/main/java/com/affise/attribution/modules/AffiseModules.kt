package com.affise.attribution.modules


enum class AffiseModules(val module: String) {
    Advertising("Advertising"),
    AndroidId("AndroidId"),
    AppsFlyer("AppsFlyer"),
    Link("Link"),
    Network("Network"),
    Phone("Phone"),
    Status("Status"),
    Subscription("Subscription"),
    RuStore("RuStore"),
    TikTok("TikTok"),
    Huawei("Huawei"),
    Meta("Meta"),
    Hardware("Hardware");

    companion object {
        @JvmStatic
        fun from(name: String?): AffiseModules? {
            name ?:  return null
            return values().firstOrNull { it.module.contains(name, true) }
        }
    }
}

internal val AffiseModules.className: String
    get() = "${MODULE_PREFIX}.${this.module.lowercase()}.${this.module}Module"

private const val MODULE_PREFIX = "com.affise.attribution.module"
