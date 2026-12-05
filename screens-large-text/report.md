# Screen check: org.plentysoftware.mail.debug

## Problems

- Nothing happened after tapping **Settings > Display > Expand Folders**
- Nothing happened after tapping **Settings > Display > Show Unified Inbox**
- Nothing happened after tapping **Settings > Display > Show starred count**
- Nothing happened after tapping **Settings > Display > Show stars**
- Nothing happened after tapping **Settings > Display > Show correspondent names**
- Nothing happened after tapping **Settings > Display > Correspondent above subject**
- Nothing happened after tapping **Settings > Display > Show contact names**
- Nothing happened after tapping **Settings > Display > Colorize contacts**
- Nothing happened after tapping **Settings > Display > Show correspondent names rather than their email addresses**
- Nothing happened after tapping **Settings > Display > Contact name color**
- Nothing happened after tapping **Settings > Display > Show contact pictures**
- Nothing happened after tapping **Settings > Display > Colorize contact pictures**
- Nothing happened after tapping **Settings > Display > Change colour when read**
- Nothing happened after tapping **Settings > Display > Threaded view**
- Nothing happened after tapping **Settings > Display > Show floating compose button**
- Nothing happened after tapping **Settings > Display > Fixed-width fonts**
- Nothing happened after tapping **Settings > Display > Group messages by conversation**
- Nothing happened after tapping **Settings > Display > Auto-fit messages**
- Nothing happened after tapping **Settings > Mail notifications > Disable notifications**
- Nothing happened after tapping **Settings > Mail notifications > Quiet Time starts**
- Nothing happened after tapping **Settings > Mail notifications > Quiet Time ends**
- Nothing happened after tapping **Settings > Mail notifications > Completely disable notifications during Quiet Time**
- Nothing happened after tapping **Settings > Mail notifications > Show contact pictures in notifications**
- Nothing happened after tapping **Settings > Import from K-9 Mail or Thunderbird > Import from app**
- Nothing happened after tapping **Settings > Import from K-9 Mail or Thunderbird > Import**
- CRASH after tapping **Settings > About Scan from Thunderbird on your computer**
```
FATAL EXCEPTION: main
12-05 16:40:33.733  4514  4514 E AndroidRuntime: Process: org.plentysoftware.mail.debug, PID: 4514
12-05 16:40:33.733  4514  4514 E AndroidRuntime: androidx.camera.core.InitializationException: androidx.camera.core.CameraUnavailableException: Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: 0
12-05 16:40:33.733  4514  4514 E AndroidRuntime: 	at androidx.camera.core.CameraX.lambda$initAndRetryRecursively$3$androidx-camera-core-CameraX(CameraX.java:529)
12-05 16:40:33.733  4514  4514 E AndroidRuntime: 	at androidx.camera.core.CameraX$$ExternalSyntheticLambda2.run(D8$$SyntheticClass:0)
12-05 16:40:33.733  4514  4514 E AndroidRuntime: 	at java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:487)
12-05 16:40:33.733  4514  4514 E AndroidRuntime: 	at java.util.concurrent.FutureTask.run(FutureTask.java:264)
12-05 16:40:33.733  4514  4514 E AndroidRuntime: 	at java.util.concurrent.ScheduledThreadPoolExecutor$ScheduledFutureTask.run(ScheduledThreadPoolExecutor.java:307)
12-05 16:40:33.733  4514  4514 E AndroidRuntime: 	at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1145)
12-05 16:40:33.733  4514  4514 E AndroidRuntime: 	at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:644)
12-05 16:40:33.733  4514  4514 E AndroidRuntime: 	at androidx.camera.core.CameraExecutor$1.lambda$newThread$0(CameraExecutor.java:76)
12-05 16:40:33.733  4514  4514 E AndroidRuntime: 	at androidx.camera.core.CameraExecutor$1$$ExternalSyntheticLambda0.run(D8$$SyntheticClass:0)
12-05 16:40:33.733  4514  4514 E AndroidRuntime: 	at java.lang.Thread.run(Thread.java:1012)
12-05 16:40:33.733  4514  4514 E AndroidRuntime: 	Suppressed: kotlinx.coroutines.internal.DiagnosticCoroutineContextException: [androidx.compose.ui.platform.MotionDurationScaleImpl@f7d75ec, androidx.compose.runtime.BroadcastFrameClock@2e14db5, androidx.compose.runtime.LaunchedEffectImpl@972491f, StandaloneCoroutine{Cancelling}@e996c4a, AndroidUiDispatcher@18dd7bb]
12-05 16:40:33.733  4514  4514 E AndroidRuntime: Caused by: androidx.camera.core.CameraUnavailableException: Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: 0
12-05 16:40:33.733  4514  4514 E AndroidRuntime: 	... 10 more

```
Screen: large-text, 1080x2400, text 1.5x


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

- Settings > Accounts, 1 account: opened a new screen or dialog

![Settings > Display](shots/026-settings-display.png)  
Settings > Display

- Settings > Display: opened a new screen or dialog

![Settings > Display > Search](shots/027-settings-display-search.png)  
Settings > Display > Search

- Settings > Display > Search: opened a new screen or dialog

![Settings > Display > Fixed message theme](shots/028-settings-display-fixed-message-theme.png)  
Settings > Display > Fixed message theme

- Settings > Display > Fixed message theme: opened a new screen or dialog

![Settings > Display > Message view theme](shots/029-settings-display-message-view-theme.png)  
Settings > Display > Message view theme

- Settings > Display > Message view theme: opened a new screen or dialog

![Settings > Display > Composer theme](shots/030-settings-display-composer-theme.png)  
Settings > Display > Composer theme

- Settings > Display > Composer theme: opened a new screen or dialog

![Settings > Display > Animation](shots/031-settings-display-animation.png)  
Settings > Display > Animation

- Settings > Display > Animation: opened a new screen or dialog

- Settings > Display > Expand Folders: **nothing happened**

- Settings > Display > Show Unified Inbox: **nothing happened**

- Settings > Display > Show starred count: **nothing happened**

![Settings > Display > Density](shots/032-settings-display-density.png)  
Settings > Display > Density

- Settings > Display > Density: opened a new screen or dialog

![Settings > Display > Preview lines](shots/033-settings-display-preview-lines.png)  
Settings > Display > Preview lines

- Settings > Display > Preview lines: opened a new screen or dialog

![Settings > Display > Date/Time Format](shots/034-settings-display-date-time-format.png)  
Settings > Display > Date/Time Format

- Settings > Display > Date/Time Format: opened a new screen or dialog

- Settings > Display > Show stars: **nothing happened**

- Settings > Display > Show correspondent names: **nothing happened**

- Settings > Display > Correspondent above subject: **nothing happened**

- Settings > Display > Show contact names: **nothing happened**

- Settings > Display > Colorize contacts: **nothing happened**

- Settings > Display > Show correspondent names rather than their email addresses: **nothing happened**

- Settings > Display > Contact name color: **nothing happened**

- Settings > Display > Show contact pictures: **nothing happened**

- Settings > Display > Colorize contact pictures: **nothing happened**

- Settings > Display > Change colour when read: **nothing happened**

- Settings > Display > Threaded view: **nothing happened**

- Settings > Display > Show floating compose button: **nothing happened**

![Settings > Display > Show split-screen](shots/035-settings-display-show-split-screen.png)  
Settings > Display > Show split-screen

- Settings > Display > Show split-screen: opened a new screen or dialog

- Settings > Display > Fixed-width fonts: **nothing happened**

![Settings > Display > Visible message actions](shots/036-settings-display-visible-message-actions.png)  
Settings > Display > Visible message actions

- Settings > Display > Visible message actions: opened a new screen or dialog

- Settings > Display > Group messages by conversation: **nothing happened**

- Settings > Display > Auto-fit messages: **nothing happened**

![Settings > Display > Body Content-Type](shots/037-settings-display-body-content-type.png)  
Settings > Display > Body Content-Type

- Settings > Display > Body Content-Type: opened a new screen or dialog

![Settings > Interaction](shots/038-settings-interaction.png)  
Settings > Interaction

- Settings > Interaction: opened a new screen or dialog

![Settings > Interaction > Search](shots/039-settings-interaction-search.png)  
Settings > Interaction > Search

- Settings > Interaction > Search: opened a new screen or dialog

![Settings > Interaction > Volume key navigation](shots/040-settings-interaction-volume-key-navigation.png)  
Settings > Interaction > Volume key navigation

- Settings > Interaction > Volume key navigation: opened a new screen or dialog

![Settings > Interaction > After deleting or moving a message](shots/041-settings-interaction-after-deleting-or-moving-a-message.png)  
Settings > Interaction > After deleting or moving a message

- Settings > Interaction > After deleting or moving a message: opened a new screen or dialog

![Settings > Interaction > After marking a message as unread](shots/042-settings-interaction-after-marking-a-message-as-unread.png)  
Settings > Interaction > After marking a message as unread

- Settings > Interaction > After marking a message as unread: opened a new screen or dialog

![Settings > Interaction > Confirm actions](shots/043-settings-interaction-confirm-actions.png)  
Settings > Interaction > Confirm actions

- Settings > Interaction > Confirm actions: opened a new screen or dialog

![Settings > Interaction > Swipe actions](shots/044-settings-interaction-swipe-actions.png)  
Settings > Interaction > Swipe actions

- Settings > Interaction > Swipe actions: opened a new screen or dialog

![Settings > Swipe actions](shots/045-settings-swipe-actions.png)  
Settings > Swipe actions

- Settings > Swipe actions: opened a new screen or dialog

![Settings > Swipe actions > Search](shots/046-settings-swipe-actions-search.png)  
Settings > Swipe actions > Search

- Settings > Swipe actions > Search: opened a new screen or dialog

![Settings > Swipe actions > Right swipe](shots/047-settings-swipe-actions-right-swipe.png)  
Settings > Swipe actions > Right swipe

- Settings > Swipe actions > Right swipe: opened a new screen or dialog

![Settings > Swipe actions > Left swipe](shots/048-settings-swipe-actions-left-swipe.png)  
Settings > Swipe actions > Left swipe

- Settings > Swipe actions > Left swipe: opened a new screen or dialog

![Settings > Background sync](shots/049-settings-background-sync.png)  
Settings > Background sync

- Settings > Background sync: opened a new screen or dialog

![Settings > Background sync > Search](shots/050-settings-background-sync-search.png)  
Settings > Background sync > Search

- Settings > Background sync > Search: opened a new screen or dialog

![Settings > Background sync > Background sync](shots/051-settings-background-sync-background-sync.png)  
Settings > Background sync > Background sync

- Settings > Background sync > Background sync: opened a new screen or dialog

![Settings > Make it yours](shots/052-settings-make-it-yours.png)  
Settings > Make it yours

- Settings > Make it yours: opened a new screen or dialog

![Settings > Accessibility](shots/053-settings-accessibility.png)  
Settings > Accessibility

- Settings > Accessibility: opened a new screen or dialog

![Settings > Language and region](shots/054-settings-language-and-region.png)  
Settings > Language and region

- Settings > Language and region: opened a new screen or dialog

![Settings > Mail notifications](shots/055-settings-mail-notifications.png)  
Settings > Mail notifications

- Settings > Mail notifications: opened a new screen or dialog

![Settings > Mail notifications > Search](shots/056-settings-mail-notifications-search.png)  
Settings > Mail notifications > Search

- Settings > Mail notifications > Search: opened a new screen or dialog

![Settings > Mail notifications > Quiet Time](shots/057-settings-mail-notifications-quiet-time.png)  
Settings > Mail notifications > Quiet Time

- Settings > Mail notifications > Quiet Time: opened a new screen or dialog

- Settings > Mail notifications > Disable notifications: **nothing happened**

- Settings > Mail notifications > Quiet Time starts: **nothing happened**

- Settings > Mail notifications > Quiet Time ends: **nothing happened**

![Settings > Mail notifications > Lock Screen Notifications](shots/058-settings-mail-notifications-lock-screen-notifications.png)  
Settings > Mail notifications > Lock Screen Notifications

- Settings > Mail notifications > Lock Screen Notifications: opened a new screen or dialog

![Settings > Mail notifications > Notification actions](shots/059-settings-mail-notifications-notification-actions.png)  
Settings > Mail notifications > Notification actions

- Settings > Mail notifications > Notification actions: opened a new screen or dialog

- Settings > Mail notifications > Completely disable notifications during Quiet Time: **nothing happened**

- Settings > Mail notifications > Show contact pictures in notifications: **nothing happened**

- Settings > Notification settings: opened another app (com.android.settings)

![Settings > About Notification settings](shots/060-settings-about-notification-settings.png)  
Settings > About Notification settings

- Settings > About Notification settings: opened a new screen or dialog

![Settings > Plenty Connect](shots/061-settings-plenty-connect.png)  
Settings > Plenty Connect

- Settings > Plenty Connect: opened a new screen or dialog

![Settings > Back up accounts and settings](shots/062-settings-back-up-accounts-and-settings.png)  
Settings > Back up accounts and settings

- Settings > Back up accounts and settings: opened a new screen or dialog

![Settings > Your data](shots/063-settings-your-data.png)  
Settings > Your data

- Settings > Your data: opened a new screen or dialog

![Settings > Import from K-9 Mail or Thunderbird](shots/064-settings-import-from-k-9-mail-or-thunderbird.png)  
Settings > Import from K-9 Mail or Thunderbird

- Settings > Import from K-9 Mail or Thunderbird: opened a new screen or dialog

- Settings > Import from K-9 Mail or Thunderbird > Select file: opened another app (com.google.android.documentsui)

![Settings > Import from K-9 Mail or Thunderbird > Scan QR code](shots/065-settings-import-from-k-9-mail-or-thunderbird-scan-qr-code.png)  
Settings > Import from K-9 Mail or Thunderbird > Scan QR code

- Settings > Import from K-9 Mail or Thunderbird > Scan QR code: opened a new screen or dialog

- Settings > Import from K-9 Mail or Thunderbird > Import from app: **nothing happened**

- Settings > Import from K-9 Mail or Thunderbird > Import: **nothing happened**

![Settings > About Import from K-9 Mail or Thunderbird](shots/066-settings-about-import-from-k-9-mail-or-thunderbird.png)  
Settings > About Import from K-9 Mail or Thunderbird

- Settings > About Import from K-9 Mail or Thunderbird: opened a new screen or dialog

![Settings > Scan from Thunderbird on your computer](shots/067-settings-scan-from-thunderbird-on-your-computer.png)  
Settings > Scan from Thunderbird on your computer

- Settings > Scan from Thunderbird on your computer: opened a new screen or dialog

- Settings > About Scan from Thunderbird on your computer: **crashed**


## dark (true black)


![dark (true black): first open 1](shots/068-dark-true-black-first-open-1.png)  
dark (true black): first open 1

![dark (true black): first open 2](shots/069-dark-true-black-first-open-2.png)  
dark (true black): first open 2

![dark (true black): first open 3](shots/070-dark-true-black-first-open-3.png)  
dark (true black): first open 3

![dark (true black): first open 4](shots/071-dark-true-black-first-open-4.png)  
dark (true black): first open 4

![dark (true black): first open 5](shots/072-dark-true-black-first-open-5.png)  
dark (true black): first open 5

- test data from tools/screens_seed.sh: added

![dark (true black): main screen](shots/073-dark-true-black-main-screen.png)  
dark (true black): main screen

![dark (true black): tab Mail, tab 1 of 4](shots/074-dark-true-black-tab-mail-tab-1-of-4.png)  
dark (true black): tab Mail, tab 1 of 4

![dark (true black): tab Folders, tab 2 of 4](shots/075-dark-true-black-tab-folders-tab-2-of-4.png)  
dark (true black): tab Folders, tab 2 of 4

![dark (true black): tab Accounts, tab 3 of 4](shots/076-dark-true-black-tab-accounts-tab-3-of-4.png)  
dark (true black): tab Accounts, tab 3 of 4

![dark (true black): tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread](shots/077-dark-true-black-tab-accounts-tab-3-of-4-demo-example-com-dem.png)  
dark (true black): tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread

- dark (true black): tab Accounts, tab 3 of 4: opened demo@example.com, demo@example.com, 7 unread

![dark (true black): tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > Switch account (changed)](shots/078-dark-true-black-tab-accounts-tab-3-of-4-demo-example-com-dem.png)  
dark (true black): tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > Switch account (changed)

![dark (true black): tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > Sort by… (changed)](shots/079-dark-true-black-tab-accounts-tab-3-of-4-demo-example-com-dem.png)  
dark (true black): tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > Sort by… (changed)

![dark (true black): tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > Filter (changed)](shots/080-dark-true-black-tab-accounts-tab-3-of-4-demo-example-com-dem.png)  
dark (true black): tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > Filter (changed)

![dark (true black): tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > More options (changed)](shots/081-dark-true-black-tab-accounts-tab-3-of-4-demo-example-com-dem.png)  
dark (true black): tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > More options (changed)

![dark (true black): tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > Inbox, 7 unread (changed)](shots/082-dark-true-black-tab-accounts-tab-3-of-4-demo-example-com-dem.png)  
dark (true black): tab Accounts, tab 3 of 4: demo@example.com, demo@example.com, 7 unread > Inbox, 7 unread (changed)

![dark (true black): tab Settings, tab 4 of 4](shots/083-dark-true-black-tab-settings-tab-4-of-4.png)  
dark (true black): tab Settings, tab 4 of 4

![dark (true black): top bar Switch account](shots/084-dark-true-black-top-bar-switch-account.png)  
dark (true black): top bar Switch account

![dark (true black): top bar Sort by…](shots/085-dark-true-black-top-bar-sort-by.png)  
dark (true black): top bar Sort by…

![dark (true black): top bar Filter](shots/086-dark-true-black-top-bar-filter.png)  
dark (true black): top bar Filter

![dark (true black): top bar More options](shots/087-dark-true-black-top-bar-more-options.png)  
dark (true black): top bar More options

![dark (true black): top bar Search mail, people, attachments](shots/088-dark-true-black-top-bar-search-mail-people-attachments.png)  
dark (true black): top bar Search mail, people, attachments

![dark (true black): top bar Select](shots/089-dark-true-black-top-bar-select.png)  
dark (true black): top bar Select

![dark (true black): top bar Add star](shots/090-dark-true-black-top-bar-add-star.png)  
dark (true black): top bar Add star

![dark (true black): settings](shots/091-dark-true-black-settings.png)  
dark (true black): settings

![Settings > Accounts, 1 account](shots/092-settings-accounts-1-account.png)  
Settings > Accounts, 1 account

- Settings > Accounts, 1 account: opened a new screen or dialog

![Settings > Display](shots/093-settings-display.png)  
Settings > Display

- Settings > Display: opened a new screen or dialog

![Settings > Interaction](shots/094-settings-interaction.png)  
Settings > Interaction

- Settings > Interaction: opened a new screen or dialog

![Settings > Swipe actions](shots/095-settings-swipe-actions.png)  
Settings > Swipe actions

- Settings > Swipe actions: opened a new screen or dialog

![Settings > Background sync](shots/096-settings-background-sync.png)  
Settings > Background sync

- Settings > Background sync: opened a new screen or dialog

![Settings > Make it yours](shots/097-settings-make-it-yours.png)  
Settings > Make it yours

- Settings > Make it yours: opened a new screen or dialog

![Settings > Accessibility](shots/098-settings-accessibility.png)  
Settings > Accessibility

- Settings > Accessibility: opened a new screen or dialog

![Settings > Language and region](shots/099-settings-language-and-region.png)  
Settings > Language and region

- Settings > Language and region: opened a new screen or dialog

![Settings > Mail notifications](shots/100-settings-mail-notifications.png)  
Settings > Mail notifications

- Settings > Mail notifications: opened a new screen or dialog

- Settings > Notification settings: opened another app (com.android.settings)

![Settings > About Notification settings](shots/101-settings-about-notification-settings.png)  
Settings > About Notification settings

- Settings > About Notification settings: opened a new screen or dialog

![Settings > Plenty Connect](shots/102-settings-plenty-connect.png)  
Settings > Plenty Connect

- Settings > Plenty Connect: opened a new screen or dialog

![Settings > Back up accounts and settings](shots/103-settings-back-up-accounts-and-settings.png)  
Settings > Back up accounts and settings

- Settings > Back up accounts and settings: opened a new screen or dialog

![Settings > Your data](shots/104-settings-your-data.png)  
Settings > Your data

- Settings > Your data: opened a new screen or dialog

![Settings > Import from K-9 Mail or Thunderbird](shots/105-settings-import-from-k-9-mail-or-thunderbird.png)  
Settings > Import from K-9 Mail or Thunderbird

- Settings > Import from K-9 Mail or Thunderbird: opened a new screen or dialog

![Settings > About Import from K-9 Mail or Thunderbird](shots/106-settings-about-import-from-k-9-mail-or-thunderbird.png)  
Settings > About Import from K-9 Mail or Thunderbird

- Settings > About Import from K-9 Mail or Thunderbird: opened a new screen or dialog

![Settings > Scan from Thunderbird on your computer](shots/107-settings-scan-from-thunderbird-on-your-computer.png)  
Settings > Scan from Thunderbird on your computer

- Settings > Scan from Thunderbird on your computer: opened a new screen or dialog

![Settings > About Scan from Thunderbird on your computer](shots/108-settings-about-scan-from-thunderbird-on-your-computer.png)  
Settings > About Scan from Thunderbird on your computer

- Settings > About Scan from Thunderbird on your computer: opened a new screen or dialog

![Settings > Export settings](shots/109-settings-export-settings.png)  
Settings > Export settings

- Settings > Export settings: opened a new screen or dialog

![Settings > About Export settings](shots/110-settings-about-export-settings.png)  
Settings > About Export settings

- Settings > About Export settings: opened a new screen or dialog

![Settings > Privacy and security](shots/111-settings-privacy-and-security.png)  
Settings > Privacy and security

- Settings > Privacy and security: opened a new screen or dialog

![Settings > Advanced](shots/112-settings-advanced.png)  
Settings > Advanced

- Settings > Advanced: opened a new screen or dialog

- Settings > Help: opened another app (com.android.chrome)

![Settings > About](shots/113-settings-about.png)  
Settings > About

- Settings > About: opened a new screen or dialog


## The icon on the home screen


![app drawer](shots/114-app-drawer.png)  
app drawer
