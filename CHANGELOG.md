# Changelog

## [1.7.20] - 2026-12-22

### Changed

- Migrate from `Sonatype` to `Google Artifact Registry`
- Provider `OAID` update
- Provider `REFERRER` update

## [1.7.19] - 2026-12-01

### Fixed

- Provider `GAID_ADID` update

## [1.7.18] - 2026-11-20

### Add

- New module `Hardware`

### Fixed

- Fix `RANDOM_USER_ID`

### Changed

- Provider `USER_AGENT` moved to module `Hardware`
- Provider `CPU_TYPE` moved to module `Hardware`
- Provider `CPU_CORES` moved to module `Hardware`
- Provider `DEVICE` moved to module `Hardware`
- Provider `BUILD` moved to module `Hardware`
- Provider `DEVICE_NAME` moved to module `Hardware`
- Provider `SCREEN_WIDTH` moved to module `Hardware`
- Provider `SCREEN_HEIGHT` moved to module `Hardware`
- Provider `DENSITY` moved to module `Hardware`
- Provider `HARDWARE_NAME` moved to module `Hardware`
- Provider `DEVICE_TYPE` moved to module `Hardware`
- Provider `OS_VERSION` moved to module `Hardware`
- Provider `OS_AND_VERSION` moved to module `Hardware`
- Provider `MCCODE` moved to module `Hardware`
- Provider `MNCODE` moved to module `Hardware`
- Provider `TIMEZONE_DEV` moved to module `Hardware`
- Provider `LANGUAGE` moved to module `Hardware`
- Provider `COUNTRY` moved to module `Hardware`
- Provider `REGION` moved to module `Hardware`

## [1.7.17] - 2026-10-15

### Changed

- Sync versions

## [1.7.16] - 2026-09-24

### Changed

- Sync versions

## [1.7.15] - 2026-09-10

### Changed

- Sync versions

## [1.7.14] - 2026-08-31

### Changed

- Sync versions
  
## [1.7.13] - 2026-08-20

### Changed

- Sync versions

## [1.7.12] - 2026-08-13

### Changed

- Sync versions

## [1.7.11] - 2026-07-31

### Changed

- Sync versions

## [1.7.10] - 2026-07-13

### Changed

- Sync versions

## [1.7.9] - 2026-06-19

### Added

- Provider `ADVERTISER_TRACKING_ENABLED`
- Provider `APPLICATION_TRACKING_ENABLED`
- Provider `CPU_CORES`
- Provider `SCREEN_WIDTH`
- Provider `SCREEN_HEIGHT`
- Provider `DENSITY`
- Provider `TOTAL_DISK`
- Provider `FREE_DISK`

## [1.7.8] - 2026-06-10

### Changed

- Initial data send

## [1.7.7] - 2026-05-18

### Changed

- Sync versions

## [1.7.6] - 2026-05-11

### Changed

- Sync versions

## [1.7.5] - 2026-04-24

### Removed

- Remove AlarmManager

### Changed

- minSdk 24

## [1.7.4] - 2026-04-16

### Added

- BroadcastReceiver data send

### Fixed

- Fix `Affise.settings.setOnInitSuccess`
- Fix `Affise.settings.setOnInitError`

## [1.7.3] - 2026-04-03

### Fixed

- Fix response body is skipped

## [1.7.2] - 2026-04-02

### Changed

- Update `kotlin` version `1.9.24`

## [1.7.1] - 2026-02-24

### Fixed

- Fix `InstallReferrer` reconnect for `Google`

## [1.7.0] - 2026-02-24

### Removed

- Deprecated Api `Affise.isInitialized`
- Deprecated Api `Affise.getReferrer`
- Deprecated Api `Affise.getReferrerValue`
- Deprecated Api `Affise.getReferrerOnServer`
- Deprecated Api `Affise.getReferrerOnServerValue`
- Deprecated Api `Affise.getStatus`
- Deprecated Api `Affise.getModulesInstalled`
- Deprecated Api `Affise.Module.linkResolve`
- Deprecated Api `Affise.Module.hasSubscriptionModule`
- Deprecated Api `Affise.Module.fetchProducts`
- Deprecated Api `Affise.Module.purchase`
- Deprecated Api `Affise.hasSubscriptionModule`
- Deprecated Api `Affise.fetchProducts`
- Deprecated Api `Affise.purchase`

## [1.6.76] - 2026-02-18

### Changed

- Provider `REFERRER_UPDATED` for modules `Huawei`, `RuStore`

## [1.6.75] - 2026-02-09

### Fixed

- Fix `Affise.Module.Link.resolve` Fatal Exception `OutOfMemoryError`
- Fix `Affise.module.link.resolve` content downloading will be skipped

## [1.6.74] - 2026-02-03

### Added

- Provider `REFERRER_UPDATED`

### Fixed

- InstallReferrer reconnect on service disconnected

## [1.6.73] - 2026-01-20

### Fixed

- Fix `Affise.Module.Link.resolve` redirect

## [1.6.72] - 2025-12-17

### Changed

- Refactoring

## [1.6.71] - 2025-12-16

### Added

- Api `Affise.getRandomUserId` added new algorithm for id generation
- Api `Affise.getRandomDeviceId` added new algorithm for id generation
- Error value for `AffiseError.UUID_NO_VALID_METHOD` is `22222222-2222-2222-2222-222222222222`
- Error value for `AffiseError.UUID_NOT_INITIALIZED` is `11111111-1111-1111-1111-111111111111`

### Changed

- Update Api `Affise.getRandomUserId` return `AffiseError.UUID_NOT_INITIALIZED` if SDK not initialized
- Update Api `Affise.getRandomUserId` return `AffiseError.UUID_NO_VALID_METHOD` if no valid methods to retrieve id
- Update Api `Affise.getRandomDeviceId` return `AffiseError.UUID_NOT_INITIALIZED` if SDK not initialized
- Update Api `Affise.getRandomDeviceId` return `AffiseError.UUID_NO_VALID_METHOD` if no valid methods to retrieve id

## [1.6.70] - 2025-12-12

### Changed

- Api `Affise.getRandomUserId` return `11111111-1111-1111-1111-111111111111` if SDK not initialized
- Api `Affise.getRandomDeviceId` return `11111111-1111-1111-1111-111111111111` if SDK not initialized

## [1.6.69] - 2025-12-12

### Changed

- Api `Affise.getRandomUserId` return `AffiseError.NOT_INITIALIZED` if SDK not initialized
- Api `Affise.getRandomDeviceId` return `AffiseError.NOT_INITIALIZED` if SDK not initialized

## [1.6.68] - 2025-12-05

### Fixed

- Fix `Affise.getReferrerUrl`
- Fix `Affise.getReferrerUrlValue`

## [1.6.67] - 2025-11-24

### Fixed

- Fix `AffiseError` parsing

## [1.6.66] - 2025-09-29

### Added

- Error `SDK is already initialized` to `Affise.settings.setOnInitError`

## [1.6.65] - 2025-09-05

### Added

- Api `Affise.settings.setDisableModules`

### Removed

- Api `Affise.Module.moduleStart`

## [1.6.64] - 2025-08-26

### Fixed

- Fix module `TikTok` for crossplatform

## [1.6.63] - 2025-08-14

### Fixed

- Fix module `TikTok`

## [1.6.62] - 2025-08-06

### Added

- New module `TikTok`
- Api `Affise.Module.TikTok.sendEvent`

## [1.6.61] - 2025-07-29

### Fixed

- Fix android API < 24 crash for cross platform

## [1.6.60] - 2025-07-03

### Added

- Provider `PUSHTOKEN_SERVICE`

### Fixed

- Fix `CI/CD` `sonatype` repository

## [1.6.59] - 2025-06-16

### Added

- Api `Affise.Module.AppsFlyer.hasModule`
- Api `Affise.Module.Link.hasModule`
- Api `Affise.Module.Subscription.hasModule`

### Changed

- Api `Affise.Module.linkResolve` moved to `Affise.Module.Link.resolve`
- Api `Affise.Module.fetchProducts` moved to `Affise.Module.Subscription.fetchProducts`
- Api `Affise.Module.purchase` moved to `Affise.Module.Subscription.purchase`

## [1.6.58] - 2025-05-15

### Added

- New module `AppsFlyer`
- Api `Affise.Module.AppsFlyer.logEvent`

## [1.6.57] - 2025-05-02

### Added

- New module `meta` for `Facebook`
- Provider for `Facebook` install referrer

## [1.6.56] - 2025-04-09

### Changed

- Update `OAID` to use `com.huawei.hms:ads-identifier`
- Provider api `OAID` moved to module `huawei`
- Provider api `OAID_MD5` moved to module `huawei`

## [1.6.55] - 2025-03-21

### Added

- Api `Affise.settings.setOnInitSuccess`
- Api `Affise.settings.setOnInitError`
- Api `Affise.Debug.version`

## [1.6.54] - 2025-03-11

### Changed

- Update api `Affise.getReferrerOnServer` moved to `Affise.getDeferredDeeplink`
- Update api `Affise.getReferrerOnServerValue` moved to `Affise.getDeferredDeeplinkValue`

## [1.6.53] - 2025-02-21

### Added

- Persistent `AFFISE_DEVICE_ID`

## [1.6.52] - 2025-02-04

### Added

- New event index `affise_event_id_index`
- New postback index `uuid_index`

### Fixed

- Fix `ProviderType.INSTALL_FIRST_EVENT`

## [1.6.51] - 2025-01-20

### Added

- Api `Affise.getReferrerOnServer`
- Api `Affise.getReferrerOnServerValue`

## [1.6.50] - 2024-12-12

### Added

- New module `huawei` for AppGallery install referrer

## [1.6.49] - 2024-11-25

### Fixed

- Fix event writing to storage exception

## [1.6.48] - 2024-11-21

### Added

- New module `RuStore`

## [1.6.47] - 2024-10-21

### Fixed

- Fix `Internal` library for crossplatform

## [1.6.46] - 2024-10-21

### Fixed

- Fix CPU overhead for activity listeners

### Removed

- Api `setEnabledMetrics`
- Api `setAutoCatchingTypes`

## [1.6.45] - 2024-10-03

### Fixed

- Fix `Affise.Module.getStatus` timing retry

## [1.6.44] - 2024-09-04

### Fixed

- Fix `Gaid` in `Advertising` module

## [1.6.43] - 2024-09-03

### Fixed

- Module `Subscription`

### Changed

- Update `internal` library for crossplatform

## [1.6.42] - 2024-08-19

### Changed

- Api `Affise.getReferrer` to `Affise.getReferrerUrl`
- Api `Affise.getReferrerValue` to `Affise.getReferrerUrlValue`

## [1.6.41] - 2024-08-14

### Added

- New internal events

## [1.6.40] - 2024-07-29

### Fixed

- Api `Affise.Module.getStatus`

## [1.6.39] - 2024-07-22

### Added

- Modules compatibility check

## [1.6.38] - 2024-07-03

### Changed

- Update `kotlin` version `1.8.22`

### Fixed

- AGP error for `crossplatform`
- Event timestamp field for `crossplatform`

## [1.6.37] - 2024-06-24

### Added

- New module `Link`

### Changed

- Update api `Affise.getStatus` moved to `Affise.Module.getStatus`
- Update api `Affise.moduleStart` moved to `Affise.Module.moduleStart`
- Update api `Affise.getModulesInstalled` moved to `Affise.Module.getModulesInstalled`

## [1.6.36] - 2024-06-19

### Changed

- Update `registerDeeplinkCallback` change uri to convenient values
- Update `registerDeeplinkCallback` return removed

## [1.6.35] - 2024-06-13

### Changed

- Update `Demo app`
- Update modules extensions

## [1.6.34] - 2024-06-03

### Changed

- Update `internal` library for `crossplatform`

## [1.6.33] - 2024-05-29

### Removed

- Result for failed `sendNow`

### Changed

- Update `kotlin` version `1.6`
- Update each modules for separate `kotlin` version
- Update `internal` library for `crossplatform`
- Update `gradle-wrapper` version `7.5`

## [1.6.32] - 2024-04-26

### Fixed

- CI/CD

## [1.6.31] - 2024-04-26

### Added

- New module `AndroidId`

### Changed

- Fix typos in `Subscription` module

## [1.6.30] - 2024-04-19

### Added

- Event api `sendNow`

### Removed

- Api `sendEvents`

### Changed

- Fix ExecutorServiceProvider

## [1.6.29] - 2024-04-16

### Added

- New module `Subscription`
- New event `FailedPurchaseEvent`
- New values in `PredefinedString`

### Changed

- Improve `AffiseModuleManager`
- Update gradle for demo app

[1.7.20]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.7.19...v1.7.20
[1.7.19]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.7.18...v1.7.19
[1.7.18]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.7.17...v1.7.18
[1.7.17]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.7.16...v1.7.17
[1.7.16]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.7.15...v1.7.16
[1.7.15]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.7.14...v1.7.15
[1.7.14]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.7.13...v1.7.14
[1.7.13]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.7.12...v1.7.13
[1.7.12]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.7.11...v1.7.12
[1.7.11]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.7.10...v1.7.11
[1.7.10]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.7.9...v1.7.10
[1.7.9]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.7.8...v1.7.9
[1.7.8]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.7.7...v1.7.8
[1.7.7]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.7.6...v1.7.7
[1.7.6]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.7.5...v1.7.6
[1.7.5]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.7.4...v1.7.5
[1.7.4]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.7.3...v1.7.4
[1.7.3]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.7.2...v1.7.3
[1.7.2]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.7.1...v1.7.2
[1.7.1]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.7.0...v1.7.1
[1.7.0]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.76...v1.7.0
[1.6.76]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.75...v1.6.76
[1.6.75]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.74...v1.6.75
[1.6.74]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.73...v1.6.74
[1.6.73]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.72...v1.6.73
[1.6.72]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.71...v1.6.72
[1.6.71]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.70...v1.6.71
[1.6.70]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.69...v1.6.70
[1.6.69]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.68...v1.6.69
[1.6.68]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.67...v1.6.68
[1.6.67]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.66...v1.6.67
[1.6.66]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.65...v1.6.66
[1.6.65]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.64...v1.6.65
[1.6.64]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.63...v1.6.64
[1.6.63]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.62...v1.6.63
[1.6.62]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.61...v1.6.62
[1.6.61]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.60...v1.6.61
[1.6.60]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.59...v1.6.60
[1.6.59]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.58...v1.6.59
[1.6.58]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.57...v1.6.58
[1.6.57]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.56...v1.6.57
[1.6.56]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.55...v1.6.56
[1.6.55]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.54...v1.6.55
[1.6.54]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.53...v1.6.54
[1.6.53]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.52...v1.6.53
[1.6.52]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.51...v1.6.52
[1.6.51]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.50...v1.6.51
[1.6.50]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.49...v1.6.50
[1.6.49]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.48...v1.6.49
[1.6.48]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.47...v1.6.48
[1.6.47]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.46...v1.6.47
[1.6.46]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.45...v1.6.46
[1.6.45]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.44...v1.6.45
[1.6.44]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.43...v1.6.44
[1.6.43]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.42...v1.6.43
[1.6.42]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.41...v1.6.42
[1.6.41]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.40...v1.6.41
[1.6.40]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.39...v1.6.40
[1.6.39]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.38...v1.6.39
[1.6.38]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.37...v1.6.38
[1.6.37]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.36...v1.6.37
[1.6.36]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.35...v1.6.36
[1.6.35]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.34...v1.6.35
[1.6.34]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.33...v1.6.34
[1.6.33]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.32...v1.6.33
[1.6.32]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.31...v1.6.32
[1.6.31]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.30...v1.6.31
[1.6.30]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.29...v1.6.30
[1.6.29]: https://github.com/affise/affise-mmp-sdk-android/compare/v1.6.28...v1.6.29
