# Household check: org.plentysoftware.mail

## Problems

- The app's test data script (tools/screens_seed.sh) failed:
```
seed: couldn't add the demo account

```
- Nothing happened after tapping **Settings > Plenty Connect > IMAP**
- Nothing happened after tapping **Settings > Plenty Connect > None**
- Nothing happened after tapping **Settings > Plenty Connect > Auto-detect IMAP namespace**
- Nothing happened after tapping **Settings > Plenty Connect > Use compression**
- Nothing happened after tapping **Settings > Plenty Connect > Send client information**
Screen: normal, 1080x2400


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

- test data from tools/screens_seed.sh: FAILED

![light: main screen](shots/006-light-main-screen.png)  
light: main screen

![light: main screen: .example.com](shots/007-light-main-screen-example-com.png)  
light: main screen: .example.com

- light: main screen: opened .example.com

![light: main screen: .example.com > IMAP (changed)](shots/008-light-main-screen-example-com-imap-changed.png)  
light: main screen: .example.com > IMAP (changed)

![light: main screen: .example.com > .example.com (changed)](shots/009-light-main-screen-example-com-example-com-changed.png)  
light: main screen: .example.com > .example.com (changed)

![light: main screen: SSL/TLS](shots/010-light-main-screen-ssl-tls.png)  
light: main screen: SSL/TLS

- light: main screen: opened SSL/TLS

![light: tab Back](shots/011-light-tab-back.png)  
light: tab Back

![light: tab Back: Configuration not found](shots/012-light-tab-back-configuration-not-found.png)  
light: tab Back: Configuration not found

- light: tab Back: opened Configuration not found

![light: tab Back: Configuration not found > IMAP (changed)](shots/013-light-tab-back-configuration-not-found-imap-changed.png)  
light: tab Back: Configuration not found > IMAP (changed)

![light: tab Back: Configuration not found > .example.com (changed)](shots/014-light-tab-back-configuration-not-found-example-com-changed.png)  
light: tab Back: Configuration not found > .example.com (changed)

![light: tab Next](shots/015-light-tab-next.png)  
light: tab Next

![light: tab Next: .example.com](shots/016-light-tab-next-example-com.png)  
light: tab Next: .example.com

- light: tab Next: opened .example.com

![light: tab Next: .example.com > IMAP (changed)](shots/017-light-tab-next-example-com-imap-changed.png)  
light: tab Next: .example.com > IMAP (changed)

![light: tab Next: .example.com > .example.com (changed)](shots/018-light-tab-next-example-com-example-com-changed.png)  
light: tab Next: .example.com > .example.com (changed)

![light: top bar IMAP](shots/019-light-top-bar-imap.png)  
light: top bar IMAP

![light: top bar .example.com](shots/020-light-top-bar-example-com.png)  
light: top bar .example.com

![light: settings](shots/021-light-settings.png)  
light: settings

![Settings > Plenty Connect](shots/022-settings-plenty-connect.png)  
Settings > Plenty Connect

- Settings > Plenty Connect: opened a new screen or dialog

![Settings > Plenty Connect > Sync now](shots/023-settings-plenty-connect-sync-now.png)  
Settings > Plenty Connect > Sync now

- Settings > Plenty Connect > Sync now: opened a new screen or dialog

- Settings > Plenty Connect > IMAP: **nothing happened**

![Settings > Plenty Connect > .example.com](shots/024-settings-plenty-connect-example-com.png)  
Settings > Plenty Connect > .example.com

- Settings > Plenty Connect > .example.com: opened a new screen or dialog

![Settings > Plenty Connect > SSL/TLS](shots/025-settings-plenty-connect-ssl-tls.png)  
Settings > Plenty Connect > SSL/TLS

- Settings > Plenty Connect > SSL/TLS: opened a new screen or dialog

![Settings > Plenty Connect > 993](shots/026-settings-plenty-connect-993.png)  
Settings > Plenty Connect > 993

- Settings > Plenty Connect > 993: opened a new screen or dialog

![Settings > Plenty Connect > Normal password](shots/027-settings-plenty-connect-normal-password.png)  
Settings > Plenty Connect > Normal password

- Settings > Plenty Connect > Normal password: opened a new screen or dialog

![Settings > Plenty Connect > demo@example.com](shots/028-settings-plenty-connect-demo-example-com.png)  
Settings > Plenty Connect > demo@example.com

- Settings > Plenty Connect > demo@example.com: opened a new screen or dialog

![Settings > Plenty Connect > Password](shots/029-settings-plenty-connect-password.png)  
Settings > Plenty Connect > Password

- Settings > Plenty Connect > Password: opened a new screen or dialog

- Settings > Plenty Connect > Show password: changed something on the page

![Settings > Plenty Connect > Show password (changed)](shots/030-settings-plenty-connect-show-password-changed.png)  
Settings > Plenty Connect > Show password (changed)

- Settings > Plenty Connect > None: **nothing happened**

- Settings > Plenty Connect > Auto-detect IMAP namespace: **nothing happened**

![Settings > Plenty Connect > IMAP path prefix](shots/031-settings-plenty-connect-imap-path-prefix.png)  
Settings > Plenty Connect > IMAP path prefix

- Settings > Plenty Connect > IMAP path prefix: opened a new screen or dialog

- Settings > Plenty Connect > Use compression: **nothing happened**

- Settings > Plenty Connect > Send client information: **nothing happened**

- Settings > Plenty Connect > Next: changed something on the page

![Settings > Plenty Connect > Next (changed)](shots/032-settings-plenty-connect-next-changed.png)  
Settings > Plenty Connect > Next (changed)


## Scenarios (checked on the server)


- first install, after the Plenty Connect app: {"devices": [["s1:xOBy3Y8lm0TVMFLxZEpVzMdcDKJRe8JVHT4eoXxV0Vquo6TCHAJdRI4rp1KdLpeA-BMZd_6l", "dev_p2_DjBpT.", "on", null]], "records": {}}

![reinstalled: first open 1](shots/033-reinstalled-first-open-1.png)  
reinstalled: first open 1

![reinstalled: first open 2](shots/034-reinstalled-first-open-2.png)  
reinstalled: first open 2

![reinstalled: first open 3](shots/035-reinstalled-first-open-3.png)  
reinstalled: first open 3

![reinstalled: after Use Plenty Connect](shots/036-reinstalled-after-use-plenty-connect.png)  
reinstalled: after Use Plenty Connect

![reinstalled: first open 4](shots/037-reinstalled-first-open-4.png)  
reinstalled: first open 4

- uninstalled and installed again: {"devices": [["s1:xOBy3Y8lm0TVMFLxZEpVzMdcDKJRe8JVHT4eoXxV0Vquo6TCHAJdRI4rp1KdLpeA-BMZd_6l", "dev_p2_DjBpT.", "removed", "dev_e4WmfX1XCb-p"], ["s1:xOBy3Y8lm0TVMFLxZEpVzMdcDKJRe8JVHT4eoXxV0Vquo6TCHAJdRI4rp1KdLpeA-BMZd_6l", "dev_e4WmfX1X.", "on", null]], "records": {}}

![reinstalled: main screen](shots/038-reinstalled-main-screen.png)  
reinstalled: main screen

![Plenty Connect page](shots/039-plenty-connect-page.png)  
Plenty Connect page

![left Plenty Connect](shots/040-left-plenty-connect.png)  
left Plenty Connect

![join screen](shots/041-join-screen.png)  
join screen

- left and joined again: {"devices": [["s1:xOBy3Y8lm0TVMFLxZEpVzMdcDKJRe8JVHT4eoXxV0Vquo6TCHAJdRI4rp1KdLpeA-BMZd_6l", "dev_p2_DjBpT.", "removed", "dev_e4WmfX1XCb-p"], ["s1:xOBy3Y8lm0TVMFLxZEpVzMdcDKJRe8JVHT4eoXxV0Vquo6TCHAJdRI4rp1KdLpeA-BMZd_6l", "dev_e4WmfX1X.", "on", null]], "records": {}}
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
Plenty Connect 0.20.1 on port 8787, data in /tmp/household-5cLenx
```
