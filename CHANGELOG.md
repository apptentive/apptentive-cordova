# Apptentive Cordova Changelog

This document lets you know what has changed in the Cordova plugin. For changes in each version of the native SDKs, please see:

- [Android Changelog](https://github.com/apptentive/apptentive-kit-android/blob/master/CHANGELOG.md)
- [iOS Changelog](https://github.com/apptentive/apptentive-kit-ios/blob/master/CHANGELOG.md)

# 2026-12-01 - v7.4.0

- Apptentive Android SDK: 7.4.0
- Apptentive iOS SDK: 7.4.0

#### Requirements

- iOS 15.0 or later (required by ApptentiveKit 7.4.0). Set `<preference name="deployment-target" value="15.0" />` in your app's `config.xml`.
- cordova-ios 8.0.0 or later
- cordova-android 12.0.0 or later

#### New & Improved

- First npm release of the 7.x plugin (previous published version: 6.9.3)
- Added support for EU and CA (Canada) regions via the `REGION` plugin variable
- The SDK can now be remotely disabled, and interaction throttling is configured from the server
- ApptentiveKit is now installed from the CocoaPods CDN instead of the full CocoaPods Specs git repository

#### Breaking Changes

- `registerWithLogs` no longer accepts an API base URL argument. Use the `OVERRIDE_BASE_URL` plugin variable instead (`cordova plugin add apptentive-cordova --variable OVERRIDE_BASE_URL=...`)
- Region and iOS font are set with the new `REGION` and `IOS_FONT_NAME` plugin variables at install time
- The `IOS_SANITIZE_LOG_MESSAGES` plugin variable has been removed

#### Android SDK Changes (7.1.1 → 7.4.0)

**New Features**
- SDK kill switch support: the SDK can now be remotely disabled for churned customers; disabled state persists across process restarts
- Interaction throttling (per-session interaction limit) is now fully enabled and enforced from the server
- Support for positioning prompts at the top, bottom, or center of the screen
- Person and Device custom data API updates are now consolidated and sent on app exit
- SDK now sends `where_event` data identifying the triggering event with all interaction launch events

**Improvements**
- Target SDK bumped to 36 with Gradle/AGP upgrade to support Android 17

**Fixes**
- Android Activity resumption crash resolved
- Survey edge-to-edge layout issues fixed on Android 15/16
- `EnjoymentDialog` dismiss incorrectly triggered during device rotation while Love Dialog was open
- Links in Prompt titles, content, Card Survey introductions, and question text are now tappable
- Accessibility: Survey min/max labels no longer recognized as actionable with an external keyboard
- 422 error resolved when answering required survey questions
- Dialog creation flow updated to apply Material theming during early initialization, preventing crashes

# 2026-04-29 - v7.1.0

- Apptentive Android SDK: 7.1.1
- Apptentive iOS SDK: 7.1.0

# 2026-02-11 - v7.0.0

- Apptentive Android SDK: 7.0.0
- Apptentive iOS SDK: 7.0.0

# 2025-05-21 - v6.9.3

- Apptentive Android SDK: 6.9.3
- Apptentive iOS SDK: 6.9.1
- Upgraded the plugin to support targeting Android 35

# 2024-10-03 - v6.9.0

- Apptentive Android SDK: 6.9.0
- Apptentive iOS SDK: 6.9.0

# 2024-06-26 - v6.8.0

- Apptentive Android SDK: 6.8.0
- Apptentive iOS SDK: 6.8.1

# 2024-04-24 - v6.7.0

- Apptentive Android SDK: 6.7.0
- Apptentive iOS SDK: 6.7.0

# 2023-08-02 - v6.2.1

- Apptentive Android SDK: 6.1.0
- Apptentive iOS SDK: 6.2.2

# 2023-04-17 - v6.2.0

- Apptentive Android SDK: 6.0.4
- Apptentive iOS SDK: 6.1.0

# 2023-02-08 - v6.1.0

- Apptentive Android SDK: 5.8.4
- Apptentive iOS SDK: 6.1.0

# 2022-09-28 - v6.0.1

- Apptentive Android SDK: 5.8.4
- Apptentive iOS SDK: 6.0.4

# 2022-06-21 - v6.0.0

- Apptentive Android SDK: 5.8.3
- Apptentive iOS SDK: 6.0.0

# 2022-04-13 - v5.8.4

**Fixes**
- Add registerWithLogs() to set Apptentive log level
- Add missing callback calls to iOS registration function

- Apptentive Android SDK: 5.8.3
- Apptentive iOS SDK: 5.3.4

# 2022-03-23 - v5.8.3

- Apptentive Android SDK: 5.8.3
- Apptentive iOS SDK: 5.3.4

# 2022-01-10 - v5.8.0

- Apptentive Android SDK: 5.8.0
- Apptentive iOS SDK: 5.3.4

# 2021-08-26 - v5.7.1

- Apptentive Android SDK: 5.7.1
- Apptentive iOS SDK: 5.3.4

# 2021-08-04 - v5.7.0

- Apptentive Android SDK: 5.7.0
- Apptentive iOS SDK: 5.3.4

# 2021-07-28 - v5.6.5

- Apptentive Android SDK: 5.6.4
- Apptentive iOS SDK: 5.3.3

# 2021-07-07 - v5.6.4

- Apptentive Android SDK: 5.6.3
- Apptentive iOS SDK: 5.3.3

# 2021-02-02 - v5.6.3

- Apptentive Android SDK: 5.6.2
- Apptentive iOS SDK: 5.3.1

# 2021-01-12 - v5.6.2

- Apptentive Android SDK: 5.6.1
- Apptentive iOS SDK: 5.3.1

# 2020-10-20 - v5.6.1

**Fixes:**
- Fixed missing framework crash on device.

- Apptentive Android SDK: 5.6.0
- Apptentive iOS SDK: 5.3.1

# 2020-09-28 - v5.6.0

- Apptentive Android SDK: 5.6.0
- Apptentive iOS SDK: 5.3.1

# 2020-09-16 - v5.5.2

- Apptentive Android SDK: 5.5.4
- Apptentive iOS SDK: 5.3.1

# 2020-09-08 - v5.5.1

- Apptentive Android SDK: 5.5.4
- Apptentive iOS SDK: 5.2.14

# 2020-07-08 - v5.5.0

- Apptentive Android SDK: 5.5.3
- Apptentive iOS SDK: 5.2.14

# 2019-09-16 - v5.4.3

- Apptentive Android SDK: 5.4.6
- Apptentive iOS SDK: 5.2.7

# 2019-09-16 - v5.4.2

- Apptentive Android SDK: 5.4.6
- Apptentive iOS SDK: 5.2.6

# 2019-09-06 - v5.4.1

- Apptentive Android SDK: 5.4.6
- Apptentive iOS SDK: 5.2.5

# 2019-01-31 - v5.4.0

- Apptentive Android SDK: 5.4.0
- Apptentive iOS SDK: 5.2.3

# 2018-12-05 - v5.3.3

- Apptentive Android SDK: 5.3.3
- Apptentive iOS SDK: 5.2.3

# 2018-11-29 - v5.3.2

- Apptentive Android SDK: 5.3.2
- Apptentive iOS SDK: 5.2.3

# 2018-10-19 - v5.3.1

- Apptentive Android SDK: 5.3.2
- Apptentive iOS SDK: 5.2.2

# 2018-10-19 - v5.3.0

- Apptentive Android SDK: 5.3.1
- Apptentive iOS SDK: 5.2.1

# 2018-07-26 - v5.1.1

**Fixes:**
- Build error due to missing header files.

- Apptentive Android SDK: 5.1.3
- Apptentive iOS SDK: 5.1.0

# 2018-05-14 - v5.1.0

- Apptentive Android SDK: 5.1.1
- Apptentive iOS SDK: 5.1.0

# 2018-01-18 - v5.0.0

- Apptentive Android SDK: 5.0.2
- Apptentive iOS SDK: 5.0.0

# 2018-01-17 - v4.1.1

- Apptentive Android SDK: 4.1.4
- Apptentive iOS SDK: 4.1.2

# 2017-11-13 - v4.1.0

- Apptentive Android SDK: 4.1.2
- Apptentive iOS SDK: 4.1.0

# 2017-10-13 - v4.0.2

- Apptentive Android SDK: 4.0.2
- Apptentive iOS SDK: 4.0.7

# 2017-08-01 - v4.0.1

- Apptentive Android SDK: 4.0.1
- Apptentive iOS SDK: 4.0.1

# 2017-06-12 - v3.5.1

- Apptentive Android SDK: 3.4.1
- Apptentive iOS SDK: 3.5.0

# 2017-04-10 - v3.5.0

- Apptentive Android SDK: 3.4.1
- Apptentive iOS SDK: 3.5.0

# 2017-03-07 - v3.4.1

- Apptentive Android SDK: 3.4.1
- Apptentive iOS SDK: 3.4.2

# 2016-12-12 - v3.4.0

- Apptentive Android SDK: 3.4.0
- Apptentive iOS SDK: 3.4.0

# 2016-11-09 - v3.3.0

- Apptentive Android SDK: 3.3.0
- Apptentive iOS SDK: 3.3.2

# 2016-08-10 - v3.2.0

- Apptentive Android SDK: 3.2.1
- Apptentive iOS SDK: 3.2.1

# 2016-06-13 - v3.1.0

- Apptentive Android SDK: 3.1.0
- Apptentive iOS SDK: 3.1.0
- Removed Android integration requirement on changing Application class

# 2016-05-02 - v3.0.0

- Apptentive Android SDK: 3.0.0
- Apptentive iOS SDK: 3.0.0
- New Android required integration
- Removed `pause` and `resume` functions

# 2016-03-22 - v2.1.3

- Apptentive Android SDK: 2.1.4
- Apptentive iOS SDK: 2.1.3

# 2016-01-21 - v2.1.2

- Apptentive Android SDK: 2.1.3
- Apptentive iOS SDK: 2.1.1

# 2016-01-12 - v2.1.1

- Apptentive Android SDK: 2.1.2

# 2015-12-22 - v2.1.0

- Apptentive Android SDK: 2.1.1
- Apptentive iOS SDK: 2.1.0
- Sending custom data through `Apptentive.showMessageCenter()`, `Apptentive.addCustomDeviceData(successCallback, errorCallback, key, value)` and `Apptentive.addCustomPersonData(successCallback, errorCallback, key, value)` now support typed `value`. The supported value types are Number, Boolean and String
- Updated to the latest Apptentive iOS SDK v2.1.0

# 2015-11-05 - v2.0.1

- Apptentive Android SDK: 2.0.1
- Apptentive iOS SDK: 2.0.5
- Fixed a bug where the callback provided to `Apptentive.addUnreadMessagesListener()` wasn't getting called on Android.
- Updated to the latest Apptentive iOS SDK v2.0.5

# 2015-09-22 - v2.0.0

- Apptentive Android SDK: 2.0.1
- Apptentive iOS SDK: 2.0.2
- Upgrades the Apptentive Cordova plugin with v2.0 of our Android and iOS SDKs
- Includes a completely redesigned Message Center
