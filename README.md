<p align="center">
  <img src="docs/icon.svg" width="112" alt="Plenty Mail icon">
</p>

<h1 align="center">Plenty Mail</h1>

<p align="center">
  <strong>Plenty of mail, sealed and sent.</strong><br>
  Free and open source, for Android. Private by design: no account, no ads, no tracking.
</p>

<p align="center">
  <a href="https://github.com/plentysoftware/plenty-mail/releases"><img alt="Beta version" src="https://img.shields.io/github/v/release/plentysoftware/plenty-mail?include_prereleases&label=beta&color=ffcd00"></a>
  <img alt="Android 8.0 or newer" src="https://img.shields.io/badge/Android-8.0%2B-0B6E4F">
  <img alt="Licence: GPL-3.0" src="https://img.shields.io/badge/licence-GPL--3.0-0F1F3A">
  <img alt="No account, no ads, no tracking" src="https://img.shields.io/badge/no%20account%20·%20no%20ads%20·%20no%20tracking-grey">
</p>

<p align="center">
  <a href="https://github.com/plentysoftware/plenty-mail/releases/latest"><img alt="Download the APK from GitHub" src="docs/badge-download-apk.svg" height="54"></a>
  <a href="https://apps.plentysoftware.org/mail/#install"><img alt="Get it on F-Droid from the Plenty Apps repo" src="docs/badge-fdroid.svg" height="54"></a>
  <a href="https://apps.obtainium.imranr.dev/redirect?r=obtainium://add/https://github.com/plentysoftware/plenty-mail"><img alt="Get it on Obtainium" src="https://raw.githubusercontent.com/ImranR98/Obtainium/main/assets/graphics/badge_obtainium.png" height="62"></a>
</p>

<p align="center">
  <a href="#install">Get it</a> ·
  <a href="#what-it-does">What it does</a> ·
  <a href="#build">Build it</a> ·
  <a href="#help">Help</a> ·
  <a href="#privacy">Privacy</a> ·
  <a href="SECURITY.md">Security</a> ·
  <a href="https://apps.plentysoftware.org/mail/">Website</a> ·
  <a href="#part-of-plenty-apps">All Plenty apps</a>
</p>


<p align="center">
  <img src="https://apps.plentysoftware.org/mail/shots/1.webp" width="200" alt="Plenty Mail: main screen">
  <img src="https://apps.plentysoftware.org/mail/shots/2.webp" width="200" alt="Plenty Mail: Setting up a Gmail account">
  <img src="https://apps.plentysoftware.org/mail/shots/3.webp" width="200" alt="Plenty Mail: main screen, dark">
</p>

Plenty Mail is Thunderbird for Android made to look and work like the rest of Plenty Apps: every Thunderbird feature and setting, for every email account you have, in Plenty's screens and menus. It never signs up with Google or Microsoft, so nothing goes through them that doesn't have to, and setup shows you step by step what to do for the providers that make it harder.

> **Beta.** Plenty Mail is in beta (versions 0.x; the badge above shows the newest). It works and people use it every day, but expect the odd rough edge, and back up anything important.

## What it does

- **Every account**: IMAP and POP3, as many accounts as you like, all inboxes together or one account at a time, folders, push and sync on your schedule. Self-hosted and most other servers are found and set up by themselves.
- **The Plenty look**: the Plenty top and bottom bars (Mail, Folders, Accounts, Settings), Filter and Sort at the top, messages on cards, an account sheet to switch accounts, and Make it yours for the colours.
- **Help where it's needed**: Type a Gmail, iCloud, Yahoo, AOL or Fastmail address and setup shows how to make an app password, step by step. Outlook and Hotmail addresses get a guide to forwarding that mail to one that works.
- **Everything Thunderbird does**: Threads, search, swipe actions, identities and signatures, OpenPGP encryption with OpenKeychain, and Import from K-9 Mail or Thunderbird.
- **Locked settings backup**: your accounts and settings (never your email, never passwords), locked with your passphrase before they leave the phone, on your Plenty Connect server or your other phone (Other ways to sync), so a new phone is set up in a minute.
- **Private**: No telemetry, no Thundermail sign-up, no donation prompts, and none of Thunderbird's remote settings. App lock and Hide from screenshots, like every Plenty app. Your mail goes only between your phone and your mail server.

## Install

| | |
|---|---|
| **F-Droid** (recommended) | Add the Plenty Apps repo: on your phone, open [https://apps.plentysoftware.org/mail/](https://apps.plentysoftware.org/mail/) and tap **Add the Plenty Apps repo**, or in F-Droid go to Settings → Repositories → + and paste the link below. Then search for Plenty Mail. |
| **Obtainium** | [Add Plenty Mail to Obtainium](https://apps.obtainium.imranr.dev/redirect?r=obtainium://add/https://github.com/plentysoftware/plenty-mail), or add `https://github.com/plentysoftware/plenty-mail`. |
| **APK** | Download it from [Releases](https://github.com/plentysoftware/plenty-mail/releases/latest). |

```
https://apps.plentysoftware.org/repo?fingerprint=DA44D65827E471D60B6237021C0DF362D208F990466E1C71A360FDCD469E2A87
```

Every Plenty app is signed with the same key, so all three give you exactly the same app. To check you have the
real thing (SHA-256):

- App signing certificate: `1A:5E:1A:45:D5:A3:11:F2:80:6E:65:D2:73:CE:D9:68:AE:A7:37:F7:D7:0C:9C:5C:8E:B4:BF:E6:2A:45:D8:3B`
- F-Droid repo key: `DA:44:D6:58:27:E4:71:D6:0B:62:37:02:1C:0D:F3:62:D2:08:F9:90:46:6E:1C:71:A3:60:FD:CD:46:9E:2A:87`

## Help

### Plenty Mail

<details>
<summary><b>Why does Gmail (or iCloud, Yahoo, AOL, Fastmail) want an app password?</b></summary>

Plenty Mail doesn't sign up with Google or the others, so it signs in the plain way, with a password made just for it. Type your address in setup and Plenty Mail shows the steps: turn on two-step sign-in, make an app password on their website, and paste it in. Your normal password never goes in.

</details>

<details>
<summary><b>Can I add an Outlook or Hotmail address?</b></summary>

Not directly: Microsoft only lets apps it has approved sign in. Forward that mail to another address you add here (setup shows how), and add your Outlook address as an identity to reply from it.

</details>

<details>
<summary><b>Does it work with my own mail server?</b></summary>

Yes. Most servers are found and set up by themselves; if not, tap Edit configuration and type the IMAP or POP3 and SMTP details.

</details>

<details>
<summary><b>Can I bring my accounts across from Thunderbird or K-9 Mail?</b></summary>

Yes: in Thunderbird or K-9 Mail, Settings › Export settings, then in Plenty Mail, Settings › Backups › Import from K-9 Mail or Thunderbird. Plenty Mail installs alongside Thunderbird, so you can try it first.

</details>

<details>
<summary><b>Is it encrypted?</b></summary>

Connections to your mail server are encrypted (TLS) whenever the server allows it. For end-to-end encrypted mail, install OpenKeychain and turn on OpenPGP in the account's settings.

</details>

### Getting it

**Getting started**

<details>
<summary><b>Is it really free? What's the catch?</b></summary>

There isn't one. Every Plenty app is free and open source (GPL-3.0): no ads, no account, no analytics, no tracking and nothing to pay for. The code is all on GitHub for anyone to read and check.

</details>

<details>
<summary><b>Which Android do I need?</b></summary>

Android 8 or newer, on any phone or tablet. No Google Play services needed, so they run on GrapheneOS, CalyxOS, /e/OS and LineageOS too.

</details>

<details>
<summary><b>How do I get updates?</b></summary>

If you installed from the [Plenty F-Droid repo](https://apps.plentysoftware.org/), F-Droid (or Droid-ify, Neo Store) updates them for you. With Obtainium, use the **Add to Obtainium** button on each app's page. From GitHub, download the newest APK from the app's releases and open it: it installs over the old one and keeps everything.

</details>

<details>
<summary><b>Why is it called "beta"?</b></summary>

Versions starting with 0 (like 0.20.0) are beta releases: they work, and people use them every day, but expect the odd rough edge and keep a backup of anything important. Version 1.0 means the app is finished and checked on real phones.

</details>

<details>
<summary><b>Android says the app is from an unknown source, or blocks a setting</b></summary>

That's normal for apps not from the Play Store. Allow your app store (or browser) to install apps when Android asks. On Android 13 and newer, some settings (like being the default phone app, or reading notifications) are blocked for side-loaded apps until you allow them: open **Settings › Apps ›** the app, tap the three dots at the top right, then **Allow restricted settings**, and confirm with your screen lock.

</details>

**Problems and ideas**

<details>
<summary><b>How do I report a problem or suggest something?</b></summary>

Open an issue on the app's GitHub page (**Issues › New issue**): say what you did, what you expected and what happened, with your app and Android versions. Or email [support@plentysoftware.org](mailto:support@plentysoftware.org). Security problems: please follow the app's **SECURITY.md** instead of a public issue.

</details>

<details>
<summary><b>Can I help?</b></summary>

Yes: report bugs, suggest ideas, or send a pull request. Every app builds with Android Studio from its GitHub repo (see **Build** on its page).

</details>

Still stuck? [Open an issue](https://github.com/plentysoftware/plenty-mail/issues/new) or email [support@plentysoftware.org](mailto:support@plentysoftware.org).

## Build

Plenty Mail is built from Thunderbird for Android's own code, with Java 21. Raising `PLENTY_VERSION_NAME` in
`gradle.properties` on `main` makes a release.

```
git clone https://github.com/plentysoftware/plenty-mail
cd plenty-mail
./gradlew :app-thunderbird:assembleFossDebug
```

## Credits

Built on [Thunderbird for Android](https://github.com/thunderbird/thunderbird-android), [K-9 Mail](https://k9mail.app/) and [Fossify Commons](https://github.com/FossifyOrg/Commons). Thank you to everyone who made them.

And the libraries in every Plenty app (Android Jetpack, Material Components, Glide, ZXing and more): [every one, with its licence](https://apps.plentysoftware.org/credits/).

## Privacy

No ads, no analytics, no tracking. Your mail goes only between your phone and your own mail servers, and your passwords stay on your phone. When you add an account, setup looks up the settings for the part after the @ (like `example.com`) in Thunderbird's public list of mail providers, and asks that domain itself; nothing else about you goes with it.

If your phone is joined to your household's Plenty Connect server, Mail backs up its settings there: your accounts, servers, identities, signatures and every setting, never your email and never a password or sign-in. The backup is locked on the phone with your passphrase (AES-256-GCM, with a key made from it by PBKDF2-HMAC-SHA256), so the server only keeps a box it can't open. You can turn it off in Settings, Backups. If you pair your other phone (Settings, Plenty Connect, Other ways to sync), the same locked backup goes to it over your Wi-Fi, encrypted on the way too, and nothing goes in on its own: you bring it in with your passphrase.

## Part of Plenty Apps

<p align="center"><a href="https://apps.plentysoftware.org/"><img src="https://apps.plentysoftware.org/brand/plenty-apps-logo.svg" width="300" alt="Plenty Apps"></a></p>

<p align="center">A family of free, open-source, local-first Android apps. Private by design, open for anyone to
check, and built to keep working for years without anyone's cloud.</p>

<p align="center"><a href="https://apps.plentysoftware.org/talk/"><img src="https://apps.plentysoftware.org/brand/icons/talk.svg" width="52" alt="Plenty Talk" title="Plenty Talk"></a> <a href="https://apps.plentysoftware.org/phone/"><img src="https://apps.plentysoftware.org/brand/icons/phone.svg" width="52" alt="Plenty Phone" title="Plenty Phone"></a> <a href="https://apps.plentysoftware.org/messages/"><img src="https://apps.plentysoftware.org/brand/icons/messages.svg" width="52" alt="Plenty Messages" title="Plenty Messages"></a> <a href="https://apps.plentysoftware.org/contacts/"><img src="https://apps.plentysoftware.org/brand/icons/contacts.svg" width="52" alt="Plenty Contacts" title="Plenty Contacts"></a> <a href="https://apps.plentysoftware.org/calendar/"><img src="https://apps.plentysoftware.org/brand/icons/calendar.svg" width="52" alt="Plenty Calendar" title="Plenty Calendar"></a> <a href="https://apps.plentysoftware.org/notes/"><img src="https://apps.plentysoftware.org/brand/icons/notes.svg" width="52" alt="Plenty Notes" title="Plenty Notes"></a> <a href="https://apps.plentysoftware.org/to-do/"><img src="https://apps.plentysoftware.org/brand/icons/to-do.svg" width="52" alt="Plenty To Do" title="Plenty To Do"></a> <a href="https://apps.plentysoftware.org/clock/"><img src="https://apps.plentysoftware.org/brand/icons/clock.svg" width="52" alt="Plenty Clock" title="Plenty Clock"></a> <a href="https://apps.plentysoftware.org/calculator/"><img src="https://apps.plentysoftware.org/brand/icons/calculator.svg" width="52" alt="Plenty Calculator" title="Plenty Calculator"></a> <a href="https://apps.plentysoftware.org/voice-recorder/"><img src="https://apps.plentysoftware.org/brand/icons/voice-recorder.svg" width="52" alt="Plenty Voice Recorder" title="Plenty Voice Recorder"></a> <a href="https://apps.plentysoftware.org/wallet/"><img src="https://apps.plentysoftware.org/brand/icons/wallet.svg" width="52" alt="Plenty Wallet" title="Plenty Wallet"></a> <a href="https://apps.plentysoftware.org/music/"><img src="https://apps.plentysoftware.org/brand/icons/music.svg" width="52" alt="Plenty Music" title="Plenty Music"></a> <a href="https://apps.plentysoftware.org/recipes/"><img src="https://apps.plentysoftware.org/brand/icons/recipes.svg" width="52" alt="Plenty Recipes" title="Plenty Recipes"></a> <a href="https://apps.plentysoftware.org/files/"><img src="https://apps.plentysoftware.org/brand/icons/files.svg" width="52" alt="Plenty Files" title="Plenty Files"></a> <a href="https://apps.plentysoftware.org/weather/"><img src="https://apps.plentysoftware.org/brand/icons/weather.svg" width="52" alt="Plenty Weather" title="Plenty Weather"></a> <a href="https://apps.plentysoftware.org/warranty/"><img src="https://apps.plentysoftware.org/brand/icons/warranty.svg" width="52" alt="Plenty Warranty" title="Plenty Warranty"></a> <a href="https://apps.plentysoftware.org/gallery/"><img src="https://apps.plentysoftware.org/brand/icons/gallery.svg" width="52" alt="Plenty Gallery" title="Plenty Gallery"></a> <a href="https://apps.plentysoftware.org/maps/"><img src="https://apps.plentysoftware.org/brand/icons/maps.svg" width="52" alt="Plenty Maps" title="Plenty Maps"></a> <a href="https://apps.plentysoftware.org/plants/"><img src="https://apps.plentysoftware.org/brand/icons/plants.svg" width="52" alt="Plenty Plants" title="Plenty Plants"></a> <a href="https://apps.plentysoftware.org/connect/"><img src="https://apps.plentysoftware.org/brand/icons/connect.svg" width="52" alt="Plenty Connect" title="Plenty Connect"></a></p>

<p align="center"><a href="https://apps.plentysoftware.org/">See all the apps</a> · <a href="https://github.com/plentysoftware/plenty-apps">The shared code</a></p>

## Licence

GPL-3.0. See [LICENSE](LICENSE).
