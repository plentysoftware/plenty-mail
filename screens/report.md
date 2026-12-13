# Screen check: org.plentysoftware.mail.debug

## Problems

- CRASH after tapping **Settings > Your data > Export everything**
```
FATAL EXCEPTION: Thread-29
12-13 13:50:43.313  4506 23691 E AndroidRuntime: Process: org.plentysoftware.mail.debug, PID: 4506
12-13 13:50:43.313  4506 23691 E AndroidRuntime: java.lang.AssertionError: Unsupported type: demo
12-13 13:50:43.313  4506 23691 E AndroidRuntime: 	at com.fsck.k9.preferences.ServerTypeConverter.fromServerSettingsType(ServerTypeConverter.kt:14)
12-13 13:50:43.313  4506 23691 E AndroidRuntime: 	at com.fsck.k9.preferences.SettingsExporter.writeAccount(SettingsExporter.kt:161)
12-13 13:50:43.313  4506 23691 E AndroidRuntime: 	at com.fsck.k9.preferences.SettingsExporter.exportPreferences(SettingsExporter.kt:91)
12-13 13:50:43.313  4506 23691 E AndroidRuntime: 	at org.plentysoftware.mail.MailData$export$1.invokeSuspend(MailData.kt:34)
12-13 13:50:43.313  4506 23691 E AndroidRuntime: 	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(ContinuationImpl.kt:34)
12-13 13:50:43.313  4506 23691 E AndroidRuntime: 	at kotlinx.coroutines.DispatchedTask.run(DispatchedTask.kt:100)
12-13 13:50:43.313  4506 23691 E AndroidRuntime: 	at kotlinx.coroutines.EventLoopImplBase.processNextEvent(EventLoop.common.kt:256)
12-13 13:50:43.313  4506 23691 E AndroidRuntime: 	at kotlinx.coroutines.BlockingCoroutine.joinBlocking(Builders.kt:54)
12-13 13:50:43.313  4506 23691 E AndroidRuntime: 	at kotlinx.coroutines.BuildersKt__BuildersKt.runBlockingImpl(Builders.kt:30)
12-13 13:50:43.313  4506 23691 E AndroidRuntime: 	at kotlinx.coroutines.BuildersKt.runBlockingImpl(Unknown Source:1)
12-13 13:50:43.313  4506 23691 E AndroidRuntime: 	at kotlinx.coroutines.BuildersKt__Builders_concurrentKt.runBlockingK(Builders.concurrent.kt:172)
12-13 13:50:43.313  4506 23691 E AndroidRuntime: 	at kotlinx.coroutines.BuildersKt.runBlockingK(Unknown Source:1)
12-13 13:50:43.313  4506 23691 E AndroidRuntime: 	at kotlinx.coroutines.BuildersKt__Builders_concurrentKt.runBlockingK$default(Builders.concurrent.kt:157)
12-13 13:50:43.313  4506 23691 E AndroidRuntime: 	at kotlinx.coroutines.BuildersKt.runBlockingK$default(Unknown Source:1)
12-13 13:50:43.313  4506 23691 E AndroidRuntime: 	at org.plentysoftware.mail.MailData.export(MailData.kt:34)
12-13 13:50:43.313  4506 23691 E AndroidRuntime: 	at org.plentysoftware.share.PlentyEverything.export(PlentyEverything.kt:136)
12-13 13:50:43.313  4506 23691 E AndroidRuntime: 	at org.plentysoftware.share.PlentyEverythingActivity.exportParts$lambda$0(PlentyEverything.kt:316)
12-13 13:50:43.313  4506 23691 E AndroidRuntime: 	at org.plentysoftware.share.PlentyEverythingActivity$$ExternalSyntheticLambda8.invoke(D8$$SyntheticClass:0)
12-13 13:50:43.313  4506 23691 E AndroidRuntime: 	at org.fossify.commons.helpers.ConstantsKt.ensureBackgroundThread$lambda$0(Constants.kt:534)
12-13 13:50:43.313  4506 23691 E AndroidRuntime: 	at org.fossify.commons.helpers.ConstantsKt$$ExternalSyntheticLambda0.run(D8$$SyntheticClass:0)
12-13 13:50:43.313  4506 23691 E AndroidRuntime: 	at java.lang.Thread.run(Thread.java:1012)

```
- Nothing happened after tapping **Settings > Import from K-9 Mail or Thunderbird > Import from app**
- Nothing happened after tapping **Settings > Import from K-9 Mail or Thunderbird > Import**
- CRASH after tapping **Settings > Scan from Thunderbird on your computer > OK**
```
FATAL EXCEPTION: main
12-13 13:52:28.392 23696 23696 E AndroidRuntime: Process: org.plentysoftware.mail.debug, PID: 23696
12-13 13:52:28.392 23696 23696 E AndroidRuntime: androidx.camera.core.InitializationException: androidx.camera.core.CameraUnavailableException: Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: 0
12-13 13:52:28.392 23696 23696 E AndroidRuntime: 	at androidx.camera.core.CameraX.lambda$initAndRetryRecursively$3$androidx-camera-core-CameraX(CameraX.java:529)
12-13 13:52:28.392 23696 23696 E AndroidRuntime: 	at androidx.camera.core.CameraX$$ExternalSyntheticLambda2.run(D8$$SyntheticClass:0)
12-13 13:52:28.392 23696 23696 E AndroidRuntime: 	at java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:487)
12-13 13:52:28.392 23696 23696 E AndroidRuntime: 	at java.util.concurrent.FutureTask.run(FutureTask.java:264)
12-13 13:52:28.392 23696 23696 E AndroidRuntime: 	at java.util.concurrent.ScheduledThreadPoolExecutor$ScheduledFutureTask.run(ScheduledThreadPoolExecutor.java:307)
12-13 13:52:28.392 23696 23696 E AndroidRuntime: 	at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1145)
12-13 13:52:28.392 23696 23696 E AndroidRuntime: 	at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:644)
12-13 13:52:28.392 23696 23696 E AndroidRuntime: 	at androidx.camera.core.CameraExecutor$1.lambda$newThread$0(CameraExecutor.java:76)
12-13 13:52:28.392 23696 23696 E AndroidRuntime: 	at androidx.camera.core.CameraExecutor$1$$ExternalSyntheticLambda0.run(D8$$SyntheticClass:0)
12-13 13:52:28.392 23696 23696 E AndroidRuntime: 	at java.lang.Thread.run(Thread.java:1012)
12-13 13:52:28.392 23696 23696 E AndroidRuntime: 	Suppressed: kotlinx.coroutines.internal.DiagnosticCoroutineContextException: [androidx.compose.ui.platform.MotionDurationScaleImpl@4b504e9, androidx.compose.runtime.BroadcastFrameClock@dc8456e, androidx.compose.runtime.LaunchedEffectImpl@4797416, StandaloneCoroutine{Cancelling}@481440f, AndroidUiDispatcher@60bc9c]
12-13 13:52:28.392 23696 23696 E AndroidRuntime: Caused by: androidx.camera.core.CameraUnavailableException: Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: 0
12-13 13:52:28.392 23696 23696 E AndroidRuntime: 	... 10 more

```
Screen: normal, 1080x2400, text 1x


## light


![light: first open 1](shots/001-light-first-open-1.png)  
light: first open 1

![light: first open 2](shots/002-light-first-open-2.png)  
light: first open 2

![light: first open 3](shots/003-light-first-open-3.png)  
light: first open 3

![light: first open 4](shots/004-light-first-open-4.png)  
light: first open 4

![light: first open 5](shots/005-light-first-open-5.png)  
light: first open 5

- test data from tools/screens_seed.sh: added

![light: main screen](shots/006-light-main-screen.png)  
light: main screen

![light: tab Mail, tab 1 of 4](shots/007-light-tab-mail-tab-1-of-4.png)  
light: tab Mail, tab 1 of 4

![light: tab Folders, tab 2 of 4](shots/008-light-tab-folders-tab-2-of-4.png)  
light: tab Folders, tab 2 of 4

![light: tab Accounts, tab 3 of 4](shots/009-light-tab-accounts-tab-3-of-4.png)  
light: tab Accounts, tab 3 of 4

![light: tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread](shots/010-light-tab-accounts-tab-3-of-4-demo-example-com-demo-example-.png)  
light: tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread

- light: tab Accounts, tab 3 of 4: opened demo@example.com, demo@example.com, 7 unread

![light: tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > Switch account (changed)](shots/011-light-tab-accounts-tab-3-of-4-demo-example-com-demo-example-.png)  
light: tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > Switch account (changed)

![light: tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > Sort by… (changed)](shots/012-light-tab-accounts-tab-3-of-4-demo-example-com-demo-example-.png)  
light: tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > Sort by… (changed)

![light: tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > Filter (changed)](shots/013-light-tab-accounts-tab-3-of-4-demo-example-com-demo-example-.png)  
light: tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > Filter (changed)

![light: tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > More options (changed)](shots/014-light-tab-accounts-tab-3-of-4-demo-example-com-demo-example-.png)  
light: tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > More options (changed)

![light: tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > Inbox, 7 unread (changed)](shots/015-light-tab-accounts-tab-3-of-4-demo-example-com-demo-example-.png)  
light: tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > Inbox, 7 unread (changed)

![light: tab Settings, tab 4 of 4](shots/016-light-tab-settings-tab-4-of-4.png)  
light: tab Settings, tab 4 of 4

![light: top bar Switch account](shots/017-light-top-bar-switch-account.png)  
light: top bar Switch account

![light: top bar Sort by…](shots/018-light-top-bar-sort-by.png)  
light: top bar Sort by…

![light: top bar Filter](shots/019-light-top-bar-filter.png)  
light: top bar Filter

![light: top bar More options](shots/020-light-top-bar-more-options.png)  
light: top bar More options

![light: top bar Search mail, people, attachments](shots/021-light-top-bar-search-mail-people-attachments.png)  
light: top bar Search mail, people, attachments

![light: top bar Select](shots/022-light-top-bar-select.png)  
light: top bar Select

![light: top bar Add star](shots/023-light-top-bar-add-star.png)  
light: top bar Add star

![light: settings](shots/024-light-settings.png)  
light: settings

![Settings > Accounts, 1 account](shots/025-settings-accounts-1-account.png)  
Settings > Accounts, 1 account

- Settings > Accounts, 1 account: opened a new screen

![Settings > Accounts, 1 account > demo@example.com](shots/026-settings-accounts-1-account-demo-example-com.png)  
Settings > Accounts, 1 account > demo@example.com

- Settings > Accounts, 1 account > demo@example.com: opened a new screen

![Settings > Accounts, 1 account > Add an account](shots/027-settings-accounts-1-account-add-an-account.png)  
Settings > Accounts, 1 account > Add an account

- Settings > Accounts, 1 account > Add an account: opened a new screen

![Settings > Display](shots/028-settings-display.png)  
Settings > Display

- Settings > Display: opened a new screen

- Settings > Display > Search: changed something on the page

![Settings > Display > Search (changed)](shots/029-settings-display-search-changed.png)  
Settings > Display > Search (changed)

- Settings > Display > Fixed message theme: changed something on the page

![Settings > Display > Fixed message theme (changed)](shots/030-settings-display-fixed-message-theme-changed.png)  
Settings > Display > Fixed message theme (changed)

- Settings > Display > Message view theme: changed something on the page

![Settings > Display > Message view theme (changed)](shots/031-settings-display-message-view-theme-changed.png)  
Settings > Display > Message view theme (changed)

- Settings > Display > Composer theme: changed something on the page

![Settings > Display > Composer theme (changed)](shots/032-settings-display-composer-theme-changed.png)  
Settings > Display > Composer theme (changed)

- Settings > Display > Animation: changed something on the page

![Settings > Display > Animation (changed)](shots/033-settings-display-animation-changed.png)  
Settings > Display > Animation (changed)

- Settings > Display > Expand Folders: changed something on the page

![Settings > Display > Expand Folders (changed)](shots/034-settings-display-expand-folders-changed.png)  
Settings > Display > Expand Folders (changed)

- Settings > Display > Show Unified Inbox: changed something on the page

![Settings > Display > Show Unified Inbox (changed)](shots/035-settings-display-show-unified-inbox-changed.png)  
Settings > Display > Show Unified Inbox (changed)

- Settings > Display > Show starred count: changed something on the page

![Settings > Display > Show starred count (changed)](shots/036-settings-display-show-starred-count-changed.png)  
Settings > Display > Show starred count (changed)

- Settings > Display > Density: changed something on the page

![Settings > Display > Density (changed)](shots/037-settings-display-density-changed.png)  
Settings > Display > Density (changed)

![Settings > Interaction](shots/038-settings-interaction.png)  
Settings > Interaction

- Settings > Interaction: opened a new screen

- Settings > Interaction > Search: changed something on the page

![Settings > Interaction > Search (changed)](shots/039-settings-interaction-search-changed.png)  
Settings > Interaction > Search (changed)

- Settings > Interaction > Volume key navigation: changed something on the page

![Settings > Interaction > Volume key navigation (changed)](shots/040-settings-interaction-volume-key-navigation-changed.png)  
Settings > Interaction > Volume key navigation (changed)

- Settings > Interaction > After deleting or moving a message: changed something on the page

![Settings > Interaction > After deleting or moving a message (changed)](shots/041-settings-interaction-after-deleting-or-moving-a-message-chan.png)  
Settings > Interaction > After deleting or moving a message (changed)

- Settings > Interaction > After marking a message as unread: changed something on the page

![Settings > Interaction > After marking a message as unread (changed)](shots/042-settings-interaction-after-marking-a-message-as-unread-chang.png)  
Settings > Interaction > After marking a message as unread (changed)

- Settings > Interaction > Confirm actions: changed something on the page

![Settings > Interaction > Confirm actions (changed)](shots/043-settings-interaction-confirm-actions-changed.png)  
Settings > Interaction > Confirm actions (changed)

- Settings > Interaction > Swipe actions: changed something on the page

![Settings > Interaction > Swipe actions (changed)](shots/044-settings-interaction-swipe-actions-changed.png)  
Settings > Interaction > Swipe actions (changed)

![Settings > Swipe actions](shots/045-settings-swipe-actions.png)  
Settings > Swipe actions

- Settings > Swipe actions: opened a new screen

![Settings > Swipe actions > Search](shots/046-settings-swipe-actions-search.png)  
Settings > Swipe actions > Search

- Settings > Swipe actions > Search: opened a new screen

![Settings > Swipe actions > Right swipe](shots/047-settings-swipe-actions-right-swipe.png)  
Settings > Swipe actions > Right swipe

- Settings > Swipe actions > Right swipe: opened a dialog

![Settings > Swipe actions > Left swipe](shots/048-settings-swipe-actions-left-swipe.png)  
Settings > Swipe actions > Left swipe

- Settings > Swipe actions > Left swipe: opened a dialog

![Settings > Background sync](shots/049-settings-background-sync.png)  
Settings > Background sync

- Settings > Background sync: opened a new screen

![Settings > Background sync > Search](shots/050-settings-background-sync-search.png)  
Settings > Background sync > Search

- Settings > Background sync > Search: opened a new screen

![Settings > Make it yours](shots/051-settings-make-it-yours.png)  
Settings > Make it yours

- Settings > Make it yours: opened a new screen

![Settings > Make it yours > Light or dark, Follow phone](shots/052-settings-make-it-yours-light-or-dark-follow-phone.png)  
Settings > Make it yours > Light or dark, Follow phone

- Settings > Make it yours > Light or dark, Follow phone: opened a new screen

![Settings > Make it yours > About Light or dark](shots/053-settings-make-it-yours-about-light-or-dark.png)  
Settings > Make it yours > About Light or dark

- Settings > Make it yours > About Light or dark: opened a dialog

![Settings > Make it yours > Style, Plenty](shots/054-settings-make-it-yours-style-plenty.png)  
Settings > Make it yours > Style, Plenty

- Settings > Make it yours > Style, Plenty: opened a new screen

![Settings > Make it yours > About Style](shots/055-settings-make-it-yours-about-style.png)  
Settings > Make it yours > About Style

- Settings > Make it yours > About Style: opened a dialog

- Settings > Make it yours > True black in dark mode: changed something on the page

![Settings > Make it yours > True black in dark mode (changed)](shots/056-settings-make-it-yours-true-black-in-dark-mode-changed.png)  
Settings > Make it yours > True black in dark mode (changed)

![Settings > Make it yours > About True black in dark mode](shots/057-settings-make-it-yours-about-true-black-in-dark-mode.png)  
Settings > Make it yours > About True black in dark mode

- Settings > Make it yours > About True black in dark mode: opened a dialog

- Settings > Make it yours > Use the Plenty Apps colours: changed something on the page

![Settings > Make it yours > Use the Plenty Apps colours (changed)](shots/058-settings-make-it-yours-use-the-plenty-apps-colours-changed.png)  
Settings > Make it yours > Use the Plenty Apps colours (changed)

![Settings > Make it yours > About Use the Plenty Apps colours](shots/059-settings-make-it-yours-about-use-the-plenty-apps-colours.png)  
Settings > Make it yours > About Use the Plenty Apps colours

- Settings > Make it yours > About Use the Plenty Apps colours: opened a dialog

![Settings > Make it yours > Accent colour, Yellow #F5B82E](shots/060-settings-make-it-yours-accent-colour-yellow-f5b82e.png)  
Settings > Make it yours > Accent colour, Yellow #F5B82E

- Settings > Make it yours > Accent colour, Yellow #F5B82E: opened a dialog

![Settings > Make it yours > About Accent colour](shots/061-settings-make-it-yours-about-accent-colour.png)  
Settings > Make it yours > About Accent colour

- Settings > Make it yours > About Accent colour: opened a dialog

![Settings > Make it yours > Theme colour, Blue #0B6E99](shots/062-settings-make-it-yours-theme-colour-blue-0b6e99.png)  
Settings > Make it yours > Theme colour, Blue #0B6E99

- Settings > Make it yours > Theme colour, Blue #0B6E99: opened a dialog

![Settings > Make it yours > About Theme colour](shots/063-settings-make-it-yours-about-theme-colour.png)  
Settings > Make it yours > About Theme colour

- Settings > Make it yours > About Theme colour: opened a dialog

![Settings > Make it yours > Corners, Round](shots/064-settings-make-it-yours-corners-round.png)  
Settings > Make it yours > Corners, Round

- Settings > Make it yours > Corners, Round: opened a new screen

![Settings > Make it yours > About Corners](shots/065-settings-make-it-yours-about-corners.png)  
Settings > Make it yours > About Corners

- Settings > Make it yours > About Corners: opened a dialog

![Settings > Make it yours > Spacing, Normal](shots/066-settings-make-it-yours-spacing-normal.png)  
Settings > Make it yours > Spacing, Normal

- Settings > Make it yours > Spacing, Normal: opened a new screen

![Settings > Make it yours > About Spacing](shots/067-settings-make-it-yours-about-spacing.png)  
Settings > Make it yours > About Spacing

- Settings > Make it yours > About Spacing: opened a dialog

![Settings > Make it yours > Names under the tabs, Always](shots/068-settings-make-it-yours-names-under-the-tabs-always.png)  
Settings > Make it yours > Names under the tabs, Always

- Settings > Make it yours > Names under the tabs, Always: opened a new screen

![Settings > Make it yours > About Names under the tabs](shots/069-settings-make-it-yours-about-names-under-the-tabs.png)  
Settings > Make it yours > About Names under the tabs

- Settings > Make it yours > About Names under the tabs: opened a dialog

![Settings > Accessibility](shots/070-settings-accessibility.png)  
Settings > Accessibility

- Settings > Accessibility: opened a new screen

- Settings > Accessibility > Bold text: changed something on the page

![Settings > Accessibility > Bold text (changed)](shots/071-settings-accessibility-bold-text-changed.png)  
Settings > Accessibility > Bold text (changed)

![Settings > Accessibility > About Bold text](shots/072-settings-accessibility-about-bold-text.png)  
Settings > Accessibility > About Bold text

- Settings > Accessibility > About Bold text: opened a dialog

- Settings > Accessibility > High contrast: changed something on the page

![Settings > Accessibility > High contrast (changed)](shots/073-settings-accessibility-high-contrast-changed.png)  
Settings > Accessibility > High contrast (changed)

![Settings > Accessibility > About High contrast](shots/074-settings-accessibility-about-high-contrast.png)  
Settings > Accessibility > About High contrast

- Settings > Accessibility > About High contrast: opened a dialog

- Settings > Accessibility > Easier reading spacing: changed something on the page

![Settings > Accessibility > Easier reading spacing (changed)](shots/075-settings-accessibility-easier-reading-spacing-changed.png)  
Settings > Accessibility > Easier reading spacing (changed)

![Settings > Accessibility > About Easier reading spacing](shots/076-settings-accessibility-about-easier-reading-spacing.png)  
Settings > Accessibility > About Easier reading spacing

- Settings > Accessibility > About Easier reading spacing: opened a dialog

- Settings > Accessibility > Show ticks on switches: changed something on the page

![Settings > Accessibility > Show ticks on switches (changed)](shots/077-settings-accessibility-show-ticks-on-switches-changed.png)  
Settings > Accessibility > Show ticks on switches (changed)

![Settings > Accessibility > About Show ticks on switches](shots/078-settings-accessibility-about-show-ticks-on-switches.png)  
Settings > Accessibility > About Show ticks on switches

- Settings > Accessibility > About Show ticks on switches: opened a dialog

- Settings > Accessibility > Bigger buttons: changed something on the page

![Settings > Accessibility > Bigger buttons (changed)](shots/079-settings-accessibility-bigger-buttons-changed.png)  
Settings > Accessibility > Bigger buttons (changed)

![Settings > Accessibility > About Bigger buttons](shots/080-settings-accessibility-about-bigger-buttons.png)  
Settings > Accessibility > About Bigger buttons

- Settings > Accessibility > About Bigger buttons: opened a dialog

- Settings > Accessibility > No swiping: changed something on the page

![Settings > Accessibility > No swiping (changed)](shots/081-settings-accessibility-no-swiping-changed.png)  
Settings > Accessibility > No swiping (changed)

![Settings > Accessibility > About No swiping](shots/082-settings-accessibility-about-no-swiping.png)  
Settings > Accessibility > About No swiping

- Settings > Accessibility > About No swiping: opened a dialog

- Settings > Accessibility > Less motion: changed something on the page

![Settings > Accessibility > Less motion (changed)](shots/083-settings-accessibility-less-motion-changed.png)  
Settings > Accessibility > Less motion (changed)

![Settings > Accessibility > About Less motion](shots/084-settings-accessibility-about-less-motion.png)  
Settings > Accessibility > About Less motion

- Settings > Accessibility > About Less motion: opened a dialog

- Settings > Accessibility > Messages stay longer: changed something on the page

![Settings > Accessibility > Messages stay longer (changed)](shots/085-settings-accessibility-messages-stay-longer-changed.png)  
Settings > Accessibility > Messages stay longer (changed)

![Settings > Accessibility > About Messages stay longer](shots/086-settings-accessibility-about-messages-stay-longer.png)  
Settings > Accessibility > About Messages stay longer

- Settings > Accessibility > About Messages stay longer: opened a dialog

- Settings > Accessibility > Phone's accessibility settings: opened another app (com.android.settings)

![Settings > Language and region](shots/087-settings-language-and-region.png)  
Settings > Language and region

- Settings > Language and region: opened a new screen

![Settings > Language and region > Language, English](shots/088-settings-language-and-region-language-english.png)  
Settings > Language and region > Language, English

- Settings > Language and region > Language, English: opened a new screen

![Settings > Language and region > About Language](shots/089-settings-language-and-region-about-language.png)  
Settings > Language and region > About Language

- Settings > Language and region > About Language: opened a dialog

![Settings > Language and region > Date format, As the phone: 12/13/2026](shots/090-settings-language-and-region-date-format-as-the-phone-12-13-.png)  
Settings > Language and region > Date format, As the phone: 12/13/2026

- Settings > Language and region > Date format, As the phone: 12/13/2026: opened a new screen

![Settings > Language and region > About Date format](shots/091-settings-language-and-region-about-date-format.png)  
Settings > Language and region > About Date format

- Settings > Language and region > About Date format: opened a dialog

![Settings > Language and region > Time format, As the phone: 12-hour](shots/092-settings-language-and-region-time-format-as-the-phone-12-hou.png)  
Settings > Language and region > Time format, As the phone: 12-hour

- Settings > Language and region > Time format, As the phone: 12-hour: opened a new screen

![Settings > Language and region > About Time format](shots/093-settings-language-and-region-about-time-format.png)  
Settings > Language and region > About Time format

- Settings > Language and region > About Time format: opened a dialog

![Settings > Language and region > First day of the week, As the phone: Sunday](shots/094-settings-language-and-region-first-day-of-the-week-as-the-ph.png)  
Settings > Language and region > First day of the week, As the phone: Sunday

- Settings > Language and region > First day of the week, As the phone: Sunday: opened a new screen

![Settings > Language and region > About First day of the week](shots/095-settings-language-and-region-about-first-day-of-the-week.png)  
Settings > Language and region > About First day of the week

- Settings > Language and region > About First day of the week: opened a dialog

![Settings > Mail notifications](shots/096-settings-mail-notifications.png)  
Settings > Mail notifications

- Settings > Mail notifications: opened a new screen

- Settings > Mail notifications > Search: changed something on the page

![Settings > Mail notifications > Search (changed)](shots/097-settings-mail-notifications-search-changed.png)  
Settings > Mail notifications > Search (changed)

- Settings > Mail notifications > Quiet Time: changed something on the page

![Settings > Mail notifications > Quiet Time (changed)](shots/098-settings-mail-notifications-quiet-time-changed.png)  
Settings > Mail notifications > Quiet Time (changed)

- Settings > Mail notifications > Disable notifications: changed something on the page

![Settings > Mail notifications > Disable notifications (changed)](shots/099-settings-mail-notifications-disable-notifications-changed.png)  
Settings > Mail notifications > Disable notifications (changed)

- Settings > Mail notifications > Quiet Time starts: changed something on the page

![Settings > Mail notifications > Quiet Time starts (changed)](shots/100-settings-mail-notifications-quiet-time-starts-changed.png)  
Settings > Mail notifications > Quiet Time starts (changed)

- Settings > Mail notifications > Quiet Time ends: changed something on the page

![Settings > Mail notifications > Quiet Time ends (changed)](shots/101-settings-mail-notifications-quiet-time-ends-changed.png)  
Settings > Mail notifications > Quiet Time ends (changed)

- Settings > Mail notifications > Lock Screen Notifications: changed something on the page

![Settings > Mail notifications > Lock Screen Notifications (changed)](shots/102-settings-mail-notifications-lock-screen-notifications-change.png)  
Settings > Mail notifications > Lock Screen Notifications (changed)

- Settings > Mail notifications > Notification actions: changed something on the page

![Settings > Mail notifications > Notification actions (changed)](shots/103-settings-mail-notifications-notification-actions-changed.png)  
Settings > Mail notifications > Notification actions (changed)

- Settings > Mail notifications > Show contact pictures in notifications: changed something on the page

![Settings > Mail notifications > Show contact pictures in notifications (changed)](shots/104-settings-mail-notifications-show-contact-pictures-in-notific.png)  
Settings > Mail notifications > Show contact pictures in notifications (changed)

- Settings > Notification settings: opened another app (com.android.settings)

![Settings > About Notification settings](shots/105-settings-about-notification-settings.png)  
Settings > About Notification settings

- Settings > About Notification settings: opened a dialog

![Settings > Plenty Connect](shots/106-settings-plenty-connect.png)  
Settings > Plenty Connect

- Settings > Plenty Connect: opened a new screen

![Settings > Plenty Connect > Back up accounts and settings](shots/107-settings-plenty-connect-back-up-accounts-and-settings.png)  
Settings > Plenty Connect > Back up accounts and settings

- Settings > Plenty Connect > Back up accounts and settings: opened a new screen

![Settings > Plenty Connect > Scan the QR code](shots/108-settings-plenty-connect-scan-the-qr-code.png)  
Settings > Plenty Connect > Scan the QR code

- Settings > Plenty Connect > Scan the QR code: opened a dialog

![Settings > Plenty Connect > About Scan the QR code](shots/109-settings-plenty-connect-about-scan-the-qr-code.png)  
Settings > Plenty Connect > About Scan the QR code

- Settings > Plenty Connect > About Scan the QR code: opened a dialog

![Settings > Plenty Connect > Paste a join link](shots/110-settings-plenty-connect-paste-a-join-link.png)  
Settings > Plenty Connect > Paste a join link

- Settings > Plenty Connect > Paste a join link: opened a dialog

![Settings > Back up accounts and settings](shots/111-settings-back-up-accounts-and-settings.png)  
Settings > Back up accounts and settings

- Settings > Back up accounts and settings: opened a new screen

![Settings > Back up accounts and settings > Plenty Connect](shots/112-settings-back-up-accounts-and-settings-plenty-connect.png)  
Settings > Back up accounts and settings > Plenty Connect

- Settings > Back up accounts and settings > Plenty Connect: opened a new screen

![Settings > Back up accounts and settings > Restore from a backup](shots/113-settings-back-up-accounts-and-settings-restore-from-a-backup.png)  
Settings > Back up accounts and settings > Restore from a backup

- Settings > Back up accounts and settings > Restore from a backup: opened a new screen

![Settings > Back up accounts and settings > About Restore from a backup](shots/114-settings-back-up-accounts-and-settings-about-restore-from-a-.png)  
Settings > Back up accounts and settings > About Restore from a backup

- Settings > Back up accounts and settings > About Restore from a backup: opened a dialog

![Settings > Your data](shots/115-settings-your-data.png)  
Settings > Your data

- Settings > Your data: opened a new screen

- Settings > Your data > Export everything: **crashed**

![Settings > Import from K-9 Mail or Thunderbird](shots/116-settings-import-from-k-9-mail-or-thunderbird.png)  
Settings > Import from K-9 Mail or Thunderbird

- Settings > Import from K-9 Mail or Thunderbird: opened a new screen

- Settings > Import from K-9 Mail or Thunderbird > Select file: opened another app (com.google.android.documentsui)

![Settings > Import from K-9 Mail or Thunderbird > Scan QR code](shots/117-settings-import-from-k-9-mail-or-thunderbird-scan-qr-code.png)  
Settings > Import from K-9 Mail or Thunderbird > Scan QR code

- Settings > Import from K-9 Mail or Thunderbird > Scan QR code: opened a new screen

- Settings > Import from K-9 Mail or Thunderbird > Import from app: **nothing happened**

- Settings > Import from K-9 Mail or Thunderbird > Import: **nothing happened**

![Settings > About Import from K-9 Mail or Thunderbird](shots/118-settings-about-import-from-k-9-mail-or-thunderbird.png)  
Settings > About Import from K-9 Mail or Thunderbird

- Settings > About Import from K-9 Mail or Thunderbird: opened a dialog

![Settings > Scan from Thunderbird on your computer](shots/119-settings-scan-from-thunderbird-on-your-computer.png)  
Settings > Scan from Thunderbird on your computer

- Settings > Scan from Thunderbird on your computer: opened a new screen

- Settings > Scan from Thunderbird on your computer > OK: **crashed**


## dark (true black)


![dark (true black): first open 1](shots/120-dark-true-black-first-open-1.png)  
dark (true black): first open 1

![dark (true black): first open 2](shots/121-dark-true-black-first-open-2.png)  
dark (true black): first open 2

![dark (true black): first open 3](shots/122-dark-true-black-first-open-3.png)  
dark (true black): first open 3

![dark (true black): first open 4](shots/123-dark-true-black-first-open-4.png)  
dark (true black): first open 4

![dark (true black): first open 5](shots/124-dark-true-black-first-open-5.png)  
dark (true black): first open 5

- test data from tools/screens_seed.sh: added

![dark (true black): main screen](shots/125-dark-true-black-main-screen.png)  
dark (true black): main screen

![dark (true black): tab Mail, tab 1 of 4](shots/126-dark-true-black-tab-mail-tab-1-of-4.png)  
dark (true black): tab Mail, tab 1 of 4

![dark (true black): tab Folders, tab 2 of 4](shots/127-dark-true-black-tab-folders-tab-2-of-4.png)  
dark (true black): tab Folders, tab 2 of 4

![dark (true black): tab Accounts, tab 3 of 4](shots/128-dark-true-black-tab-accounts-tab-3-of-4.png)  
dark (true black): tab Accounts, tab 3 of 4

![dark (true black): tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread](shots/129-dark-true-black-tab-accounts-tab-3-of-4-demo-example-com-dem.png)  
dark (true black): tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread

- dark (true black): tab Accounts, tab 3 of 4: opened demo@example.com, demo@example.com, 7 unread

![dark (true black): tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > Switch account (changed)](shots/130-dark-true-black-tab-accounts-tab-3-of-4-demo-example-com-dem.png)  
dark (true black): tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > Switch account (changed)

![dark (true black): tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > Sort by… (changed)](shots/131-dark-true-black-tab-accounts-tab-3-of-4-demo-example-com-dem.png)  
dark (true black): tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > Sort by… (changed)

![dark (true black): tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > Filter (changed)](shots/132-dark-true-black-tab-accounts-tab-3-of-4-demo-example-com-dem.png)  
dark (true black): tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > Filter (changed)

![dark (true black): tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > More options (changed)](shots/133-dark-true-black-tab-accounts-tab-3-of-4-demo-example-com-dem.png)  
dark (true black): tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > More options (changed)

![dark (true black): tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > Inbox, 7 unread (changed)](shots/134-dark-true-black-tab-accounts-tab-3-of-4-demo-example-com-dem.png)  
dark (true black): tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > Inbox, 7 unread (changed)

![dark (true black): tab Settings, tab 4 of 4](shots/135-dark-true-black-tab-settings-tab-4-of-4.png)  
dark (true black): tab Settings, tab 4 of 4

![dark (true black): top bar Switch account](shots/136-dark-true-black-top-bar-switch-account.png)  
dark (true black): top bar Switch account

![dark (true black): top bar Sort by…](shots/137-dark-true-black-top-bar-sort-by.png)  
dark (true black): top bar Sort by…

![dark (true black): top bar Filter](shots/138-dark-true-black-top-bar-filter.png)  
dark (true black): top bar Filter

![dark (true black): top bar More options](shots/139-dark-true-black-top-bar-more-options.png)  
dark (true black): top bar More options

![dark (true black): top bar Search mail, people, attachments](shots/140-dark-true-black-top-bar-search-mail-people-attachments.png)  
dark (true black): top bar Search mail, people, attachments

![dark (true black): top bar Select](shots/141-dark-true-black-top-bar-select.png)  
dark (true black): top bar Select

![dark (true black): top bar Add star](shots/142-dark-true-black-top-bar-add-star.png)  
dark (true black): top bar Add star

![dark (true black): settings](shots/143-dark-true-black-settings.png)  
dark (true black): settings

![Settings > Accounts, 1 account](shots/144-settings-accounts-1-account.png)  
Settings > Accounts, 1 account

- Settings > Accounts, 1 account: opened a new screen

![Settings > Display](shots/145-settings-display.png)  
Settings > Display

- Settings > Display: opened a new screen

![Settings > Interaction](shots/146-settings-interaction.png)  
Settings > Interaction

- Settings > Interaction: opened a new screen

![Settings > Swipe actions](shots/147-settings-swipe-actions.png)  
Settings > Swipe actions

- Settings > Swipe actions: opened a new screen

![Settings > Background sync](shots/148-settings-background-sync.png)  
Settings > Background sync

- Settings > Background sync: opened a new screen

![Settings > Make it yours](shots/149-settings-make-it-yours.png)  
Settings > Make it yours

- Settings > Make it yours: opened a new screen

![Settings > Accessibility](shots/150-settings-accessibility.png)  
Settings > Accessibility

- Settings > Accessibility: opened a new screen

![Settings > Language and region](shots/151-settings-language-and-region.png)  
Settings > Language and region

- Settings > Language and region: opened a new screen

![Settings > Mail notifications](shots/152-settings-mail-notifications.png)  
Settings > Mail notifications

- Settings > Mail notifications: opened a new screen

- Settings > Notification settings: opened another app (com.android.settings)

![Settings > About Notification settings](shots/153-settings-about-notification-settings.png)  
Settings > About Notification settings

- Settings > About Notification settings: opened a dialog

![Settings > Plenty Connect](shots/154-settings-plenty-connect.png)  
Settings > Plenty Connect

- Settings > Plenty Connect: opened a new screen

![Settings > Back up accounts and settings](shots/155-settings-back-up-accounts-and-settings.png)  
Settings > Back up accounts and settings

- Settings > Back up accounts and settings: opened a new screen

![Settings > Your data](shots/156-settings-your-data.png)  
Settings > Your data

- Settings > Your data: opened a new screen

![Settings > Import from K-9 Mail or Thunderbird](shots/157-settings-import-from-k-9-mail-or-thunderbird.png)  
Settings > Import from K-9 Mail or Thunderbird

- Settings > Import from K-9 Mail or Thunderbird: opened a new screen

![Settings > About Import from K-9 Mail or Thunderbird](shots/158-settings-about-import-from-k-9-mail-or-thunderbird.png)  
Settings > About Import from K-9 Mail or Thunderbird

- Settings > About Import from K-9 Mail or Thunderbird: opened a dialog

![Settings > Scan from Thunderbird on your computer](shots/159-settings-scan-from-thunderbird-on-your-computer.png)  
Settings > Scan from Thunderbird on your computer

- Settings > Scan from Thunderbird on your computer: opened a new screen

![Settings > About Scan from Thunderbird on your computer](shots/160-settings-about-scan-from-thunderbird-on-your-computer.png)  
Settings > About Scan from Thunderbird on your computer

- Settings > About Scan from Thunderbird on your computer: opened a dialog

![Settings > Export settings](shots/161-settings-export-settings.png)  
Settings > Export settings

- Settings > Export settings: opened a new screen

![Settings > About Export settings](shots/162-settings-about-export-settings.png)  
Settings > About Export settings

- Settings > About Export settings: opened a dialog

![Settings > Privacy and security](shots/163-settings-privacy-and-security.png)  
Settings > Privacy and security

- Settings > Privacy and security: opened a new screen

![Settings > Advanced](shots/164-settings-advanced.png)  
Settings > Advanced

- Settings > Advanced: opened a new screen

- Settings > Help: opened another app (com.android.chrome)

![Settings > About](shots/165-settings-about.png)  
Settings > About

- Settings > About: opened a new screen


## The icon on the home screen


![app drawer](shots/166-app-drawer.png)  
app drawer
