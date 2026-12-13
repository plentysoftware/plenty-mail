# screens-dim-dark: success

- commit: 0545711bd5c7f9470c8c3f6197397c35ef9ae217
- ref: dev
- run: https://github.com/plentysoftware/plenty-mail/actions/runs/49112082411
- time: 2026-12-13T13:40:58Z

## Errors
```
```
## End of the log
```
Note: Recompile with -Xlint:unchecked for details.

> Task :legacy:ui:legacy:compressDebugJavaRes FROM-CACHE
> Task :legacy:ui:legacy:bundleLibCompileToJarDebug
> Task :legacy:ui:legacy:bundleLibRuntimeToDirDebug

> Task :feature:widget:message-list:compileDebugKotlin
w: file:///home/runner/work/plenty-mail/plenty-mail/feature/widget/message-list/src/main/kotlin/app/k9mail/feature/widget/message/list/BaseMessageListWidgetProvider.kt:42:15 'fun setRemoteAdapter(p0: Int, p1: Intent!): Unit' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-mail/plenty-mail/feature/widget/message-list/src/main/kotlin/app/k9mail/feature/widget/message/list/MessageListWidgetManager.kt:93:31 'fun notifyAppWidgetViewDataChanged(p0: IntArray!, p1: Int): Unit' is deprecated. Deprecated in Java.

> Task :feature:widget:message-list:compileDebugJavaWithJavac NO-SOURCE
> Task :feature:widget:message-list:bundleLibCompileToJarDebug
> Task :feature:widget:message-list-glance:compileDebugKotlin
> Task :feature:widget:message-list-glance:compileDebugJavaWithJavac NO-SOURCE
> Task :feature:widget:unread:compileDebugKotlin
> Task :feature:widget:unread:compileDebugJavaWithJavac NO-SOURCE
> Task :feature:widget:unread:bundleLibCompileToJarDebug
> Task :feature:widget:message-list-glance:bundleLibCompileToJarDebug
> Task :feature:widget:shortcut:compileDebugKotlin
> Task :feature:widget:shortcut:compileDebugJavaWithJavac NO-SOURCE
> Task :feature:widget:shortcut:bundleLibCompileToJarDebug
> Task :feature:widget:message-list:compressDebugJavaRes FROM-CACHE
> Task :feature:widget:message-list-glance:compressDebugJavaRes FROM-CACHE
> Task :feature:widget:shortcut:compressDebugJavaRes FROM-CACHE
> Task :feature:widget:unread:compressDebugJavaRes FROM-CACHE
> Task :feature:widget:message-list:bundleLibRuntimeToDirDebug
> Task :feature:widget:message-list-glance:bundleLibRuntimeToDirDebug
> Task :feature:widget:shortcut:bundleLibRuntimeToDirDebug
> Task :feature:widget:unread:bundleLibRuntimeToDirDebug
> Task :legacy:common:compileDebugKotlin

> Task :legacy:common:compileDebugJavaWithJavac
Note: [1] Wrote GeneratedAppGlideModule with: [com.fsck.k9.contacts.ContactPictureGlideModule]

> Task :legacy:common:bundleLibCompileToJarDebug
> Task :feature:account:settings:impl:compileDebugKotlin
> Task :feature:account:settings:impl:compileDebugJavaWithJavac NO-SOURCE
> Task :feature:account:settings:impl:bundleLibCompileToJarDebug
> Task :feature:migration:qrcode:compileDebugKotlin
> Task :feature:migration:qrcode:compileDebugJavaWithJavac NO-SOURCE
> Task :feature:migration:qrcode:bundleLibCompileToJarDebug
> Task :feature:migration:launcher:thunderbird:compileDebugKotlin
> Task :feature:migration:launcher:thunderbird:compileDebugJavaWithJavac NO-SOURCE
> Task :feature:migration:launcher:thunderbird:bundleLibCompileToJarDebug
> Task :legacy:common:compressDebugJavaRes FROM-CACHE
> Task :feature:migration:qrcode:compressDebugJavaRes FROM-CACHE
> Task :feature:account:settings:impl:compressDebugJavaRes FROM-CACHE
> Task :feature:migration:launcher:thunderbird:compressDebugJavaRes FROM-CACHE
> Task :feature:account:settings:impl:bundleLibRuntimeToDirDebug
> Task :feature:migration:launcher:thunderbird:bundleLibRuntimeToDirDebug
> Task :feature:migration:qrcode:bundleLibRuntimeToDirDebug
> Task :legacy:common:bundleLibRuntimeToDirDebug

> Task :app-common:compileDebugKotlin
w: file:///home/runner/work/plenty-mail/plenty-mail/app-common/src/main/kotlin/org/plentysoftware/mail/FirstAccountActivity.kt:71:16 'var statusBarColor: Int' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-mail/plenty-mail/app-common/src/main/kotlin/org/plentysoftware/mail/FirstAccountActivity.kt:72:16 'var navigationBarColor: Int' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-mail/plenty-mail/app-common/src/main/kotlin/org/plentysoftware/mail/MailRestoreActivity.kt:217:28 'fun announceForAccessibility(p0: CharSequence!): Unit' is deprecated. Deprecated in Java.
w: file:///home/runner/work/plenty-mail/plenty-mail/app-common/src/main/kotlin/org/plentysoftware/mail/MailRestoreActivity.kt:222:32 'fun announceForAccessibility(p0: CharSequence!): Unit' is deprecated. Deprecated in Java.

> Task :app-common:compressDebugJavaRes FROM-CACHE
> Task :app-common:compileDebugJavaWithJavac
> Task :app-common:bundleLibCompileToJarDebug
> Task :app-common:bundleLibRuntimeToDirDebug
> Task :app-thunderbird:compileFossDebugKotlin
> Task :app-thunderbird:compressFossDebugJavaRes FROM-CACHE
> Task :app-thunderbird:compileFossDebugJavaWithJavac
> Task :app-thunderbird:mergeFossDebugJavaResource
> Task :app-thunderbird:mergeLibDexFossDebug
> Task :app-thunderbird:dexBuilderFossDebug
> Task :app-thunderbird:mergeProjectDexFossDebug
> Task :app-thunderbird:packageFossDebug
> Task :app-thunderbird:assembleFossDebug
> Task :app-thunderbird:createFossDebugApkListingFileRedirect
gradle/actions: Writing build results to /home/runner/work/_temp/.gradle-actions/build-results/__run_2-1797166985548.json

[Incubating] Problems report is available at: file:///home/runner/work/plenty-mail/plenty-mail/build/reports/problems/problems-report.html

Deprecated Gradle features were used in this build, making it incompatible with Gradle 10.

You can use '--warning-mode all' to show the individual deprecation warnings and determine if they come from your own scripts or plugins.

For more on this, please refer to https://docs.gradle.org/9.7.0/userguide/command_line_interface.html#sec:command_line_warnings in the Gradle documentation.

BUILD SUCCESSFUL in 4m 14s
2187 actionable tasks: 1010 executed, 1177 from cache
Configuration cache entry stored.
Screen: dim-dark, 1080x2400, text 1x

## dark (not true black)

- test data from tools/screens_seed.sh: added
- dark (not true black): tab Accounts, tab 3 of 4: opened demo@example.com, demo@example.com, 7 unread
- Settings > Accounts, 1 account: opened a new screen
- Settings > Display: opened a new screen
- Settings > Interaction: opened a new screen
- Settings > Swipe actions: opened a new screen
- Settings > Background sync: opened a new screen
- Settings > Make it yours: opened a new screen
- Settings > Accessibility: opened a new screen
- Settings > Language and region: opened a new screen
- Settings > Mail notifications: opened a new screen
- Settings > Notification settings: opened another app (com.android.settings)
- Settings > About Notification settings: opened a dialog
- Settings > Plenty Connect: opened a new screen
- Settings > Back up accounts and settings: opened a new screen
- Settings > Your data: opened a new screen
- Settings > Import from K-9 Mail or Thunderbird: opened a new screen
- Settings > About Import from K-9 Mail or Thunderbird: opened a dialog
- Settings > Scan from Thunderbird on your computer: opened a new screen
- Settings > About Scan from Thunderbird on your computer: opened a dialog
- Settings > Export settings: opened a new screen
- Settings > About Export settings: opened a dialog
- Settings > Privacy and security: opened a new screen
- Settings > Advanced: opened a new screen
- Settings > Help: opened another app (com.android.chrome)
- Settings > About: opened a new screen

## The icon on the home screen

0 problems
```
