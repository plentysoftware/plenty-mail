# Household check: org.plentysoftware.mail.debug

## Problems

- Nothing happened after tapping **Settings > Plenty Connect > Sync now, Synced**
- CRASH after tapping **Settings > Your data > Move to a new phone > Save to a folder**
```
t com.fsck.k9.preferences.SettingsExporter.exportPreferences(SettingsExporter.kt:91)
12-06 15:56:10.846  4856 14089 E AndroidRuntime: 	at org.plentysoftware.mail.MailData$export$1.invokeSuspend(MailData.kt:34)
12-06 15:56:10.846  4856 14089 E AndroidRuntime: 	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(ContinuationImpl.kt:34)
12-06 15:56:10.846  4856 14089 E AndroidRuntime: 	at kotlinx.coroutines.DispatchedTask.run(DispatchedTask.kt:100)
12-06 15:56:10.846  4856 14089 E AndroidRuntime: 	at kotlinx.coroutines.EventLoopImplBase.processNextEvent(EventLoop.common.kt:256)
12-06 15:56:10.846  4856 14089 E AndroidRuntime: 	at kotlinx.coroutines.BlockingCoroutine.joinBlocking(Builders.kt:54)
12-06 15:56:10.846  4856 14089 E AndroidRuntime: 	at kotlinx.coroutines.BuildersKt__BuildersKt.runBlockingImpl(Builders.kt:30)
12-06 15:56:10.846  4856 14089 E AndroidRuntime: 	at kotlinx.coroutines.BuildersKt.runBlockingImpl(Unknown Source:1)
12-06 15:56:10.846  4856 14089 E AndroidRuntime: 	at kotlinx.coroutines.BuildersKt__Builders_concurrentKt.runBlockingK(Builders.concurrent.kt:172)
12-06 15:56:10.846  4856 14089 E AndroidRuntime: 	at kotlinx.coroutines.BuildersKt.runBlockingK(Unknown Source:1)
12-06 15:56:10.846  4856 14089 E AndroidRuntime: 	at kotlinx.coroutines.BuildersKt__Builders_concurrentKt.runBlockingK$default(Builders.concurrent.kt:157)
12-06 15:56:10.846  4856 14089 E AndroidRuntime: 	at kotlinx.coroutines.BuildersKt.runBlockingK$default(Unknown Source:1)
12-06 15:56:10.846  4856 14089 E AndroidRuntime: 	at org.plentysoftware.mail.MailData.export(MailData.kt:34)
12-06 15:56:10.846  4856 14089 E AndroidRuntime: 	at org.plentysoftware.share.PlentyEverything.exportChecked$lambda$1(PlentyEverything.kt:250)
12-06 15:56:10.846  4856 14089 E AndroidRuntime: 	at org.plentysoftware.share.PlentyEverything$$ExternalSyntheticLambda3.invoke(D8$$SyntheticClass:0)
12-06 15:56:10.846  4856 14089 E AndroidRuntime: 	at org.plentysoftware.share.PlentyEverythingZip.write(PlentyEverythingZip.kt:38)
12-06 15:56:10.846  4856 14089 E AndroidRuntime: 	at org.plentysoftware.share.PlentyEverything.exportChecked(PlentyEverything.kt:270)
12-06 15:56:10.846  4856 14089 E AndroidRuntime: 	at org.plentysoftware.share.PlentyTransferActivity.everything(PlentyTransferActivity.kt:138)
12-06 15:56:10.846  4856 14089 E AndroidRuntime: 	at org.plentysoftware.share.PlentyTransferActivity.withEverything$lambda$0(PlentyTransferActivity.kt:146)
12-06 15:56:10.846  4856 14089 E AndroidRuntime: 	at org.plentysoftware.share.PlentyTransferActivity$$ExternalSyntheticLambda26.invoke(D8$$SyntheticClass:0)
12-06 15:56:10.846  4856 14089 E AndroidRuntime: 	at org.fossify.commons.helpers.ConstantsKt.ensureBackgroundThread$lambda$0(Constants.kt:567)
12-06 15:56:10.846  4856 14089 E AndroidRuntime: 	at org.fossify.commons.helpers.ConstantsKt$$ExternalSyntheticLambda0.run(D8$$SyntheticClass:0)
12-06 15:56:10.846  4856 14089 E AndroidRuntime: 	at java.lang.Thread.run(Thread.java:1012)

```
- Nothing happened after tapping **Settings > Backups > Import from K-9 Mail or Thunderbird > Import from app**
- Nothing happened after tapping **Settings > Backups > Import from K-9 Mail or Thunderbird > Import**
- CRASH after tapping **Settings > Backups > Scan from Thunderbird on your computer > Back up to Plenty Connect**
```
FATAL EXCEPTION: main
12-06 16:00:53.399 14094 14094 E AndroidRuntime: Process: org.plentysoftware.mail.debug, PID: 14094
12-06 16:00:53.399 14094 14094 E AndroidRuntime: androidx.camera.core.InitializationException: androidx.camera.core.CameraUnavailableException: Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: 0
12-06 16:00:53.399 14094 14094 E AndroidRuntime: 	at androidx.camera.core.CameraX.lambda$initAndRetryRecursively$3$androidx-camera-core-CameraX(CameraX.java:529)
12-06 16:00:53.399 14094 14094 E AndroidRuntime: 	at androidx.camera.core.CameraX$$ExternalSyntheticLambda2.run(D8$$SyntheticClass:0)
12-06 16:00:53.399 14094 14094 E AndroidRuntime: 	at java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:487)
12-06 16:00:53.399 14094 14094 E AndroidRuntime: 	at java.util.concurrent.FutureTask.run(FutureTask.java:264)
12-06 16:00:53.399 14094 14094 E AndroidRuntime: 	at java.util.concurrent.ScheduledThreadPoolExecutor$ScheduledFutureTask.run(ScheduledThreadPoolExecutor.java:307)
12-06 16:00:53.399 14094 14094 E AndroidRuntime: 	at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1145)
12-06 16:00:53.399 14094 14094 E AndroidRuntime: 	at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:644)
12-06 16:00:53.399 14094 14094 E AndroidRuntime: 	at androidx.camera.core.CameraExecutor$1.lambda$newThread$0(CameraExecutor.java:76)
12-06 16:00:53.399 14094 14094 E AndroidRuntime: 	at androidx.camera.core.CameraExecutor$1$$ExternalSyntheticLambda0.run(D8$$SyntheticClass:0)
12-06 16:00:53.399 14094 14094 E AndroidRuntime: 	at java.lang.Thread.run(Thread.java:1012)
12-06 16:00:53.399 14094 14094 E AndroidRuntime: 	Suppressed: kotlinx.coroutines.internal.DiagnosticCoroutineContextException: [androidx.compose.ui.platform.MotionDurationScaleImpl@9b3f0d1, androidx.compose.runtime.BroadcastFrameClock@7a36736, androidx.compose.runtime.LaunchedEffectImpl@e83518c, StandaloneCoroutine{Cancelling}@3c99637, AndroidUiDispatcher@e23e7a4]
12-06 16:00:53.399 14094 14094 E AndroidRuntime: Caused by: androidx.camera.core.CameraUnavailableException: Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: 0
12-06 16:00:53.399 14094 14094 E AndroidRuntime: 	... 10 more

```
- Nothing happened after tapping **Settings > Backups > Export settings > General settings**
- Nothing happened after tapping **Settings > Backups > Export settings > demo@example.com**
- Nothing happened after tapping **Settings > Backups > Export settings > Export**
Screen: normal, 1080x2400, text 1x (set up by the workflow)


## Plenty Connect app first


![Plenty Connect app: joined](shots/001-plenty-connect-app-joined.png)  
Plenty Connect app: joined

- the Plenty Connect app joined the test household


## light


![light: first open 1](shots/002-light-first-open-1.png)  
light: first open 1

![light: first open 2](shots/003-light-first-open-2.png)  
light: first open 2

![light: first open 3](shots/004-light-first-open-3.png)  
light: first open 3

![light: first open 4](shots/005-light-first-open-4.png)  
light: first open 4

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

![Settings > Plenty Connect](shots/025-settings-plenty-connect.png)  
Settings > Plenty Connect

- Settings > Plenty Connect: opened a new screen

- Settings > Plenty Connect > Sync now: changed something on the page

![Settings > Plenty Connect > Sync now (changed)](shots/026-settings-plenty-connect-sync-now-changed.png)  
Settings > Plenty Connect > Sync now (changed)

![Settings > Plenty Connect > Sync in the background, Every 15 minutes](shots/027-settings-plenty-connect-sync-in-the-background-every-15-minu.png)  
Settings > Plenty Connect > Sync in the background, Every 15 minutes

- Settings > Plenty Connect > Sync in the background, Every 15 minutes: opened a dialog

![Settings > Plenty Connect > About Sync in the background](shots/028-settings-plenty-connect-about-sync-in-the-background.png)  
Settings > Plenty Connect > About Sync in the background

- Settings > Plenty Connect > About Sync in the background: opened a dialog

![Settings > Plenty Connect > About Encrypted link](shots/029-settings-plenty-connect-about-encrypted-link.png)  
Settings > Plenty Connect > About Encrypted link

- Settings > Plenty Connect > About Encrypted link: opened a dialog

- Settings > Plenty Connect > Sync now, Synced: **nothing happened**

- Settings > Plenty Connect > Accounts and settings (never your email): changed something on the page

![Settings > Plenty Connect > Accounts and settings (never your email) (changed)](shots/030-settings-plenty-connect-accounts-and-settings-never-your-ema.png)  
Settings > Plenty Connect > Accounts and settings (never your email) (changed)

![Settings > Other ways to sync](shots/031-settings-other-ways-to-sync.png)  
Settings > Other ways to sync

- Settings > Other ways to sync: opened a new screen

![Settings > Other ways to sync > Sync with your other phone, Off](shots/032-settings-other-ways-to-sync-sync-with-your-other-phone-off.png)  
Settings > Other ways to sync > Sync with your other phone, Off

- Settings > Other ways to sync > Sync with your other phone, Off: opened a new screen

![Settings > Other ways to sync > Sync with your other phone, Off > Pair a phone](shots/033-settings-other-ways-to-sync-sync-with-your-other-phone-off-p.png)  
Settings > Other ways to sync > Sync with your other phone, Off > Pair a phone

- Settings > Other ways to sync > Sync with your other phone, Off > Pair a phone: opened a new screen

![Settings > Other ways to sync > Sync with your other phone, Off > About Pair a phone](shots/034-settings-other-ways-to-sync-sync-with-your-other-phone-off-a.png)  
Settings > Other ways to sync > Sync with your other phone, Off > About Pair a phone

- Settings > Other ways to sync > Sync with your other phone, Off > About Pair a phone: opened a dialog

![Settings > Other ways to sync > About Sync with your other phone](shots/035-settings-other-ways-to-sync-about-sync-with-your-other-phone.png)  
Settings > Other ways to sync > About Sync with your other phone

- Settings > Other ways to sync > About Sync with your other phone: opened a dialog

![Settings > Other ways to sync > Sync through a folder, Off](shots/036-settings-other-ways-to-sync-sync-through-a-folder-off.png)  
Settings > Other ways to sync > Sync through a folder, Off

- Settings > Other ways to sync > Sync through a folder, Off: opened a new screen

- Settings > Other ways to sync > Sync through a folder, Off > Choose folder, None: opened another app (com.google.android.documentsui)

![Settings > Other ways to sync > Sync through a folder, Off > About Choose folder](shots/037-settings-other-ways-to-sync-sync-through-a-folder-off-about-.png)  
Settings > Other ways to sync > Sync through a folder, Off > About Choose folder

- Settings > Other ways to sync > Sync through a folder, Off > About Choose folder: opened a dialog

![Settings > Other ways to sync > Sync through a folder, Off > Lock the sync files, With the backup password](shots/038-settings-other-ways-to-sync-sync-through-a-folder-off-lock-t.png)  
Settings > Other ways to sync > Sync through a folder, Off > Lock the sync files, With the backup password

- Settings > Other ways to sync > Sync through a folder, Off > Lock the sync files, With the backup password: opened a dialog

![Settings > Other ways to sync > Sync through a folder, Off > About Lock the sync files](shots/039-settings-other-ways-to-sync-sync-through-a-folder-off-about-.png)  
Settings > Other ways to sync > Sync through a folder, Off > About Lock the sync files

- Settings > Other ways to sync > Sync through a folder, Off > About Lock the sync files: opened a dialog

![Settings > Other ways to sync > About Sync through a folder](shots/040-settings-other-ways-to-sync-about-sync-through-a-folder.png)  
Settings > Other ways to sync > About Sync through a folder

- Settings > Other ways to sync > About Sync through a folder: opened a dialog

![Settings > Your data](shots/041-settings-your-data.png)  
Settings > Your data

- Settings > Your data: opened a new screen

![Settings > Your data > Choose what to export](shots/042-settings-your-data-choose-what-to-export.png)  
Settings > Your data > Choose what to export

- Settings > Your data > Choose what to export: opened a dialog

![Settings > Your data > About Choose what to export](shots/043-settings-your-data-about-choose-what-to-export.png)  
Settings > Your data > About Choose what to export

- Settings > Your data > About Choose what to export: opened a dialog

- Settings > Your data > Choose what to import: opened another app (com.google.android.documentsui)

![Settings > Your data > About Choose what to import](shots/044-settings-your-data-about-choose-what-to-import.png)  
Settings > Your data > About Choose what to import

- Settings > Your data > About Choose what to import: opened a dialog

![Settings > Your data > Move to a new phone](shots/045-settings-your-data-move-to-a-new-phone.png)  
Settings > Your data > Move to a new phone

- Settings > Your data > Move to a new phone: opened a new screen

- Settings > Your data > Move to a new phone > Save to a folder: **crashed**

![Settings > Your data > About Move to a new phone](shots/046-settings-your-data-about-move-to-a-new-phone.png)  
Settings > Your data > About Move to a new phone

- Settings > Your data > About Move to a new phone: opened a dialog

![Settings > Your data > What's stored](shots/047-settings-your-data-what-s-stored.png)  
Settings > Your data > What's stored

- Settings > Your data > What's stored: opened a dialog

![Settings > Your data > About What's stored](shots/048-settings-your-data-about-what-s-stored.png)  
Settings > Your data > About What's stored

- Settings > Your data > About What's stored: opened a dialog

![Settings > Backups](shots/049-settings-backups.png)  
Settings > Backups

- Settings > Backups: opened a new screen

- Settings > Backups > Back up to Plenty Connect: changed something on the page

![Settings > Backups > Back up to Plenty Connect (changed)](shots/050-settings-backups-back-up-to-plenty-connect-changed.png)  
Settings > Backups > Back up to Plenty Connect (changed)

![Settings > Backups > About Back up to Plenty Connect](shots/051-settings-backups-about-back-up-to-plenty-connect.png)  
Settings > Backups > About Back up to Plenty Connect

- Settings > Backups > About Back up to Plenty Connect: opened a dialog

![Settings > Backups > Back up now, Not backed up yet](shots/052-settings-backups-back-up-now-not-backed-up-yet.png)  
Settings > Backups > Back up now, Not backed up yet

- Settings > Backups > Back up now, Not backed up yet: opened a dialog

![Settings > Backups > Backup passphrase, Not set](shots/053-settings-backups-backup-passphrase-not-set.png)  
Settings > Backups > Backup passphrase, Not set

- Settings > Backups > Backup passphrase, Not set: opened a dialog

![Settings > Backups > About Backup passphrase](shots/054-settings-backups-about-backup-passphrase.png)  
Settings > Backups > About Backup passphrase

- Settings > Backups > About Backup passphrase: opened a dialog

![Settings > Backups > Restore from a backup](shots/055-settings-backups-restore-from-a-backup.png)  
Settings > Backups > Restore from a backup

- Settings > Backups > Restore from a backup: opened a new screen

![Settings > Backups > Restore from a backup > Use a settings file instead](shots/056-settings-backups-restore-from-a-backup-use-a-settings-file-i.png)  
Settings > Backups > Restore from a backup > Use a settings file instead

- Settings > Backups > Restore from a backup > Use a settings file instead: opened a new screen

![Settings > Backups > About Restore from a backup](shots/057-settings-backups-about-restore-from-a-backup.png)  
Settings > Backups > About Restore from a backup

- Settings > Backups > About Restore from a backup: opened a dialog

![Settings > Backups > Import from K-9 Mail or Thunderbird](shots/058-settings-backups-import-from-k-9-mail-or-thunderbird.png)  
Settings > Backups > Import from K-9 Mail or Thunderbird

- Settings > Backups > Import from K-9 Mail or Thunderbird: opened a new screen

- Settings > Backups > Import from K-9 Mail or Thunderbird > Select file: opened another app (com.google.android.documentsui)

![Settings > Backups > Import from K-9 Mail or Thunderbird > Scan QR code](shots/059-settings-backups-import-from-k-9-mail-or-thunderbird-scan-qr.png)  
Settings > Backups > Import from K-9 Mail or Thunderbird > Scan QR code

- Settings > Backups > Import from K-9 Mail or Thunderbird > Scan QR code: opened a new screen

- Settings > Backups > Import from K-9 Mail or Thunderbird > Import from app: **nothing happened**

- Settings > Backups > Import from K-9 Mail or Thunderbird > Import: **nothing happened**

![Settings > Backups > About Import from K-9 Mail or Thunderbird](shots/060-settings-backups-about-import-from-k-9-mail-or-thunderbird.png)  
Settings > Backups > About Import from K-9 Mail or Thunderbird

- Settings > Backups > About Import from K-9 Mail or Thunderbird: opened a dialog

![Settings > Backups > Scan from Thunderbird on your computer](shots/061-settings-backups-scan-from-thunderbird-on-your-computer.png)  
Settings > Backups > Scan from Thunderbird on your computer

- Settings > Backups > Scan from Thunderbird on your computer: opened a new screen

- Settings > Backups > Scan from Thunderbird on your computer > Back up to Plenty Connect: **crashed**

![Settings > Backups > About Scan from Thunderbird on your computer](shots/062-settings-backups-about-scan-from-thunderbird-on-your-compute.png)  
Settings > Backups > About Scan from Thunderbird on your computer

- Settings > Backups > About Scan from Thunderbird on your computer: opened a dialog

![Settings > Backups > Export settings](shots/063-settings-backups-export-settings.png)  
Settings > Backups > Export settings

- Settings > Backups > Export settings: opened a new screen

- Settings > Backups > Export settings > General settings: **nothing happened**

- Settings > Backups > Export settings > demo@example.com: **nothing happened**

- Settings > Backups > Export settings > Export: **nothing happened**

![Settings > Backups > About Export settings](shots/064-settings-backups-about-export-settings.png)  
Settings > Backups > About Export settings

- Settings > Backups > About Export settings: opened a dialog

![Settings > Accounts](shots/065-settings-accounts.png)  
Settings > Accounts

- Settings > Accounts: opened a new screen

![Settings > Accounts > demo@example.com](shots/066-settings-accounts-demo-example-com.png)  
Settings > Accounts > demo@example.com

- Settings > Accounts > demo@example.com: opened a new screen

![Settings > Accounts > demo@example.com > Name and colour](shots/067-settings-accounts-demo-example-com-name-and-colour.png)  
Settings > Accounts > demo@example.com > Name and colour

- Settings > Accounts > demo@example.com > Name and colour: opened a new screen

![Settings > Accounts > demo@example.com > Reading mail](shots/068-settings-accounts-demo-example-com-reading-mail.png)  
Settings > Accounts > demo@example.com > Reading mail

- Settings > Accounts > demo@example.com > Reading mail: opened a new screen

![Settings > Accounts > demo@example.com > Writing messages](shots/069-settings-accounts-demo-example-com-writing-messages.png)  
Settings > Accounts > demo@example.com > Writing messages

- Settings > Accounts > demo@example.com > Writing messages: opened a new screen

![Settings > Accounts > demo@example.com > Identities and signatures](shots/070-settings-accounts-demo-example-com-identities-and-signatures.png)  
Settings > Accounts > demo@example.com > Identities and signatures

- Settings > Accounts > demo@example.com > Identities and signatures: opened a new screen

![Settings > Accounts > demo@example.com > Folders](shots/071-settings-accounts-demo-example-com-folders.png)  
Settings > Accounts > demo@example.com > Folders

- Settings > Accounts > demo@example.com > Folders: opened a new screen

![Settings > Accounts > demo@example.com > Search](shots/072-settings-accounts-demo-example-com-search.png)  
Settings > Accounts > demo@example.com > Search

- Settings > Accounts > demo@example.com > Search: opened a new screen

![Settings > Accounts > demo@example.com > Incoming server](shots/073-settings-accounts-demo-example-com-incoming-server.png)  
Settings > Accounts > demo@example.com > Incoming server

- Settings > Accounts > demo@example.com > Incoming server: opened a new screen

![Settings > Accounts > demo@example.com > Fetching mail](shots/074-settings-accounts-demo-example-com-fetching-mail.png)  
Settings > Accounts > demo@example.com > Fetching mail

- Settings > Accounts > demo@example.com > Fetching mail: opened a new screen

![Settings > Accounts > demo@example.com > Outgoing server](shots/075-settings-accounts-demo-example-com-outgoing-server.png)  
Settings > Accounts > demo@example.com > Outgoing server

- Settings > Accounts > demo@example.com > Outgoing server: opened a new screen

![Settings > Accounts > demo@example.com > Sending mail](shots/076-settings-accounts-demo-example-com-sending-mail.png)  
Settings > Accounts > demo@example.com > Sending mail

- Settings > Accounts > demo@example.com > Sending mail: opened a new screen

![Settings > Accounts > demo@example.com > Advanced fetching](shots/077-settings-accounts-demo-example-com-advanced-fetching.png)  
Settings > Accounts > demo@example.com > Advanced fetching

- Settings > Accounts > demo@example.com > Advanced fetching: opened a new screen

![Settings > Accounts > demo@example.com > Sync and notifications](shots/078-settings-accounts-demo-example-com-sync-and-notifications.png)  
Settings > Accounts > demo@example.com > Sync and notifications

- Settings > Accounts > demo@example.com > Sync and notifications: opened a new screen

![Settings > Accounts > demo@example.com > More notification settings](shots/079-settings-accounts-demo-example-com-more-notification-setting.png)  
Settings > Accounts > demo@example.com > More notification settings

- Settings > Accounts > demo@example.com > More notification settings: opened a new screen

![Settings > Accounts > demo@example.com > End-to-end encryption](shots/080-settings-accounts-demo-example-com-end-to-end-encryption.png)  
Settings > Accounts > demo@example.com > End-to-end encryption

- Settings > Accounts > demo@example.com > End-to-end encryption: opened a new screen

![Settings > Accounts > Add an account](shots/081-settings-accounts-add-an-account.png)  
Settings > Accounts > Add an account

- Settings > Accounts > Add an account: opened a new screen

- Settings > Accounts > Add an account > Next: changed something on the page

![Settings > Accounts > Add an account > Next (changed)](shots/082-settings-accounts-add-an-account-next-changed.png)  
Settings > Accounts > Add an account > Next (changed)

![Settings > Display](shots/083-settings-display.png)  
Settings > Display

- Settings > Display: opened a new screen

- Settings > Display > Search: changed something on the page

![Settings > Display > Search (changed)](shots/084-settings-display-search-changed.png)  
Settings > Display > Search (changed)

- Settings > Display > Fixed message theme: changed something on the page

![Settings > Display > Fixed message theme (changed)](shots/085-settings-display-fixed-message-theme-changed.png)  
Settings > Display > Fixed message theme (changed)

- Settings > Display > Message view theme: changed something on the page

![Settings > Display > Message view theme (changed)](shots/086-settings-display-message-view-theme-changed.png)  
Settings > Display > Message view theme (changed)

- Settings > Display > Composer theme: changed something on the page

![Settings > Display > Composer theme (changed)](shots/087-settings-display-composer-theme-changed.png)  
Settings > Display > Composer theme (changed)

- Settings > Display > Animation: changed something on the page

![Settings > Display > Animation (changed)](shots/088-settings-display-animation-changed.png)  
Settings > Display > Animation (changed)

- Settings > Display > Expand Folders: changed something on the page

![Settings > Display > Expand Folders (changed)](shots/089-settings-display-expand-folders-changed.png)  
Settings > Display > Expand Folders (changed)

- Settings > Display > Show Unified Inbox: changed something on the page

![Settings > Display > Show Unified Inbox (changed)](shots/090-settings-display-show-unified-inbox-changed.png)  
Settings > Display > Show Unified Inbox (changed)

- Settings > Display > Show starred count: changed something on the page

![Settings > Display > Show starred count (changed)](shots/091-settings-display-show-starred-count-changed.png)  
Settings > Display > Show starred count (changed)

- Settings > Display > Density: changed something on the page

![Settings > Display > Density (changed)](shots/092-settings-display-density-changed.png)  
Settings > Display > Density (changed)

![Settings > Interaction](shots/093-settings-interaction.png)  
Settings > Interaction

- Settings > Interaction: opened a new screen

- Settings > Interaction > Search: changed something on the page

![Settings > Interaction > Search (changed)](shots/094-settings-interaction-search-changed.png)  
Settings > Interaction > Search (changed)

- Settings > Interaction > Volume key navigation: changed something on the page

![Settings > Interaction > Volume key navigation (changed)](shots/095-settings-interaction-volume-key-navigation-changed.png)  
Settings > Interaction > Volume key navigation (changed)

- Settings > Interaction > After deleting or moving a message: changed something on the page

![Settings > Interaction > After deleting or moving a message (changed)](shots/096-settings-interaction-after-deleting-or-moving-a-message-chan.png)  
Settings > Interaction > After deleting or moving a message (changed)

- Settings > Interaction > After marking a message as unread: changed something on the page

![Settings > Interaction > After marking a message as unread (changed)](shots/097-settings-interaction-after-marking-a-message-as-unread-chang.png)  
Settings > Interaction > After marking a message as unread (changed)

- Settings > Interaction > Confirm actions: changed something on the page

![Settings > Interaction > Confirm actions (changed)](shots/098-settings-interaction-confirm-actions-changed.png)  
Settings > Interaction > Confirm actions (changed)

- Settings > Interaction > Swipe actions: changed something on the page

![Settings > Interaction > Swipe actions (changed)](shots/099-settings-interaction-swipe-actions-changed.png)  
Settings > Interaction > Swipe actions (changed)

![Settings > Swipe actions](shots/100-settings-swipe-actions.png)  
Settings > Swipe actions

- Settings > Swipe actions: opened a new screen

![Settings > Swipe actions > Search](shots/101-settings-swipe-actions-search.png)  
Settings > Swipe actions > Search

- Settings > Swipe actions > Search: opened a new screen

![Settings > Swipe actions > Search > Collapse](shots/102-settings-swipe-actions-search-collapse.png)  
Settings > Swipe actions > Search > Collapse

- Settings > Swipe actions > Search > Collapse: opened a new screen

![Settings > Swipe actions > Search > Switch account](shots/103-settings-swipe-actions-search-switch-account.png)  
Settings > Swipe actions > Search > Switch account

- Settings > Swipe actions > Search > Switch account: opened a new screen

![Settings > Swipe actions > Search > Sort by…](shots/104-settings-swipe-actions-search-sort-by.png)  
Settings > Swipe actions > Search > Sort by…

- Settings > Swipe actions > Search > Sort by…: opened a new screen

![Settings > Swipe actions > Search > Filter](shots/105-settings-swipe-actions-search-filter.png)  
Settings > Swipe actions > Search > Filter

- Settings > Swipe actions > Search > Filter: opened a new screen

- Settings > Swipe actions > Search > Search mail, people, attachments: changed something on the page

![Settings > Swipe actions > Search > Search mail, people, attachments (changed)](shots/106-settings-swipe-actions-search-search-mail-people-attachments.png)  
Settings > Swipe actions > Search > Search mail, people, attachments (changed)


## Scenarios (checked on the server)


- first install, after the Plenty Connect app: {"devices": [["s1:KsydHh2c7nT0nL_eqgRk4LMEQ6WJcg1WSFr3IUznCE6nNbNs3MLqw7y7SQzdvxSGyGxIGyv6", "dev_KPPow581.", "on", null]], "records": {}}

![reinstalled: first open 1](shots/107-reinstalled-first-open-1.png)  
reinstalled: first open 1

![reinstalled: first open 2](shots/108-reinstalled-first-open-2.png)  
reinstalled: first open 2

![reinstalled: first open 3](shots/109-reinstalled-first-open-3.png)  
reinstalled: first open 3

![reinstalled: after Use Plenty Connect](shots/110-reinstalled-after-use-plenty-connect.png)  
reinstalled: after Use Plenty Connect

![reinstalled: first open 4](shots/111-reinstalled-first-open-4.png)  
reinstalled: first open 4

- uninstalled and installed again: {"devices": [["s1:KsydHh2c7nT0nL_eqgRk4LMEQ6WJcg1WSFr3IUznCE6nNbNs3MLqw7y7SQzdvxSGyGxIGyv6", "dev_KPPow581.", "removed", "dev_CT5-AEVqIORQ"], ["s1:KsydHh2c7nT0nL_eqgRk4LMEQ6WJcg1WSFr3IUznCE6nNbNs3MLqw7y7SQzdvxSGyGxIGyv6", "dev_CT5-AEVq.", "on", null]], "records": {}}

![reinstalled: main screen](shots/112-reinstalled-main-screen.png)  
reinstalled: main screen

![Plenty Connect page](shots/113-plenty-connect-page.png)  
Plenty Connect page

![left Plenty Connect](shots/114-left-plenty-connect.png)  
left Plenty Connect

![join screen](shots/115-join-screen.png)  
join screen

- left and joined again: {"devices": [["s1:KsydHh2c7nT0nL_eqgRk4LMEQ6WJcg1WSFr3IUznCE6nNbNs3MLqw7y7SQzdvxSGyGxIGyv6", "dev_KPPow581.", "removed", "dev_CT5-AEVqIORQ"], ["s1:KsydHh2c7nT0nL_eqgRk4LMEQ6WJcg1WSFr3IUznCE6nNbNs3MLqw7y7SQzdvxSGyGxIGyv6", "dev_CT5-AEVq.", "on", null]], "records": {}}
# The test household

- Declan (admin): the app on the emulator joins as him.
- Sam: shares a calendar (Sam's footy), a note (Holiday ideas) and a list (Camping gear) with Declan, can edit;
  keeps a diary note and a text to himself (Declan must not see them).
- The household: Family calendar (with Dinner at Nan's), School terms (a calendar link, from the server),
  Groceries shopping list, a Wi-Fi note (view only), Aunty May (a family contact), a library card in Wallet.
- Declan's old phone (removed from the server): one of each thing for every app, "From your old phone (…)". They must come back.
- Declan's work phone (still on the server): one of each, "From your other phone (…)". They stay that phone's.
- Recordings (with their audio): from the old phone, a plain one, a WAV meeting with a description, transcript and markers, a FLAC
  song idea and a 41 MB WAV lecture (sent in pieces); one from the work phone; and "Sam's voice memo" shared with Declan, view only.
- Recipes: a meal on the plan with each recipe. Warranty: a warranty. Plants: a home with a plant in it. Files: Declan's settings with two clouds, from the old phone.
- Talk: a contact, a call and a text from each phone (and the same for Contacts, Phone and Messages on their own).

## Server log
```
plenty-connect: not set up yet. Open the web page and use this setup code: TEST-HOUS-EHLD
Plenty Connect 0.20.2 on port 8787, data in /tmp/household-cpQ5Xx
```
