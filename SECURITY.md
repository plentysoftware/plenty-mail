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
  yourself with Settings, Export settings.
- **End-to-end encryption** with OpenPGP, through OpenKeychain, if you turn it on for an account.
- **What setup looks up.** When you add an account, setup asks Thunderbird's public list of mail providers, and the
  domain itself, for the server settings of the part after the @. Nothing else about you goes with it.

## Permissions

Internet and network state (to fetch and send mail), notifications, start at boot, exact alarms and a foreground
service (to check for mail on time and keep push connections open), contacts (only to suggest addresses while you
type, if you allow it) and camera (only to scan a QR code to bring settings across, if you choose to).

## Security fixes from Thunderbird

Plenty Mail is kept up to date with Thunderbird for Android, so security fixes found there come here too.
Thunderbird's own audits (OSTIF and 7ASecurity, 2023; CASA tier 2) covered the code this is built on.

## Release signing

Plenty Mail is signed with the Plenty Apps release key, like every Plenty app (fingerprint in the README). It
installs alongside Thunderbird and K-9 Mail; it doesn't replace them.

## Reporting a problem

Found a way to get at someone's data, or anything else that weakens the promises below? Please tell us privately
first: open a [security advisory](https://github.com/plentysoftware/plenty-mail/security/advisories/new) on this repo
(only the maintainers can see it). Say what you found and how to repeat it. You'll get an answer within a week,
and credit in the release notes if you'd like it.

Please don't open a public issue for security problems until they're fixed.
