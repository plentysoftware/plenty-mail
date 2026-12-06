# Security and privacy

Plenty Mail is Thunderbird for Android with the Plenty look. This page says exactly what it does with your mail and
passwords, so you (or anyone) can check it against the code.

## What it promises

- **No ads, no analytics, no tracking, no account.** Thunderbird's telemetry is replaced with a version that does
  nothing, its donation prompts are left out, and it never downloads Thunderbird's remote feature flags.
- **Your mail goes only between your phone and your mail servers**, over TLS whenever the server offers it (you
  choose, per account, and certificates you haven't seen before are shown to you to accept or refuse).
- **No sign-in through Google or Microsoft.** Plenty Mail isn't registered with either, so there's no OAuth token
  anywhere. Providers that need it get an app password, made on their website and kept on the phone.
- **Passwords stay on the phone**, in the app's private storage, which other apps can't read.
- **No accidental cloud copies.** Android's cloud backup is switched off (`allowBackup="false"`). You move accounts
  yourself with Settings, Backups, Export settings, or Settings, Your data.
- **The Plenty Connect backup holds settings only, locked.** If the phone is joined to your household's Plenty
  Connect server, Mail backs up Thunderbird's settings export (accounts, servers, identities, signatures, folder and
  app settings) and the Plenty settings file (Make it yours, Accessibility, Format; never App lock codes or anything
  secret). Passwords and sign-ins are left out (the export is made without them), and the
  whole thing is encrypted on the phone before it's sent: AES-256-GCM with a key made from your passphrase by
  PBKDF2-HMAC-SHA256 (600,000 rounds, a random salt), with the record's time, phone name and account count
  authenticated too. The server keeps only the locked box, the time, the phone's name and how many accounts. The key
  is kept on the phone wrapped by an Android Keystore key; the passphrase itself is never stored. The server only
  takes it as private (never shared with anyone in the household), never lets it be downloaded, and an admin can
  only delete it.
- **Your other phone gets the same locked backup, nothing more.** Other ways to sync (Settings, Plenty Connect) sends
  only that locked record, never the plain settings, over an encrypted link to a phone you paired by QR code and a
  matching six-digit code (or in a folder file locked with your backup password). A backup from your other phone is
  kept locked and is never put in place on its own: you open it with your passphrase on Restore your accounts, and
  Mail's import screen asks for each password. Sharing with someone else: Mail has nothing to share, and never your
  email.
- **App lock and Hide from screenshots**, like every Plenty app (Settings, Privacy and security).
- **End-to-end encryption** with OpenPGP, through OpenKeychain, if you turn it on for an account.
- **What setup looks up.** When you add an account, setup asks Thunderbird's public list of mail providers, and the
  domain itself, for the server settings of the part after the @. Nothing else about you goes with it.

## Permissions

Internet and network state (to fetch and send mail, and to reach your Plenty Connect server if you join one), Wi-Fi
state and multicast (only to find your paired phone on your own Wi-Fi), notifications, start at boot, exact alarms and a foreground
service (to check for mail on time and keep push connections open), contacts (only to suggest addresses while you
type, if you allow it) and camera (only to scan a QR code to bring settings across or join Plenty Connect, if you choose to), and fingerprint
or face unlock (for App lock if you turn it on, and before Thunderbird shows a saved server password).

## Security fixes from Thunderbird

Plenty Mail is kept up to date with Thunderbird for Android, so security fixes found there come here too.
Thunderbird's own audits (OSTIF and 7ASecurity, 2023; CASA tier 2) covered the code this is built on.

## Release signing

Plenty Mail is signed with the Plenty Apps release key, like every Plenty app (fingerprint in the README). It
installs alongside Thunderbird and K-9 Mail; it doesn't replace them.

## Reporting a problem

Found a way to get at someone's data, or anything else that weakens the promises above? Please tell us privately
first: open a [security advisory](https://github.com/plentysoftware/plenty-mail/security/advisories/new) on this repo
(only the maintainers can see it). Say what you found and how to repeat it. You'll get an answer within a week,
and credit in the release notes if you'd like it.

Please don't open a public issue for security problems until they're fixed.
