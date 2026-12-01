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
