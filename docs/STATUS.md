# Plenty Mail: status

## Version

0.20.3 (beta), December 2026. Shared code: plenty-apps a1d4cc4.

## What it does now

Thunderbird for Android with the Plenty look: every account, unified inbox, filters and sorting; settings in the shared Settings order; a locked backup of Mail's settings on Plenty Connect (never email, never passwords).

## In 0.20.1

- Connect page: `waitingFor` says "Set a passphrase to back up" until there is one.
- A refused backup gives the server's reason.
- Move to a new phone: Thunderbird's exporter failing (an Error, seen in the household check) no longer closes Mail; Move leaves Mail's part out and says so. The cause inside `SettingsExporter.writeAccount` isn't known yet (the report cut off the exception's name).
- Isolated projects tried again and left off: the build failed the same way (see gradle.properties).
- Shared code 807f0c0; Screens on all six variants (small phone, tablet and sideways added); Screens and Household run on p3-* branches.

## Held (waiting for Declan's go)

- Nothing.

## Known issues

- The Sort tick: the handover asked for "the Sort submenu tick"; not done. Thunderbird's newer sort dropdown is Compose (`MessageListFragment.prepareSortMenu`), so check on the phone which menu shows no tick first.

## Click-test first

- Settings › Plenty Connect with no passphrase: the card says "Set a passphrase to back up".

## For the Plenty Connect chat

- Shared code (`commons/build.gradle.kts`): also read `plenty.commons.prebuiltRoom` as a system property, because Mail brings plenty-apps in with includeBuild and an included build never sees Mail's gradle.properties. Mail would then set `systemProp.plenty.commons.prebuiltRoom=true` and turn isolated projects on again.
