<h1 align="center">Jellyfin for Android TV, with a profile lock</h1>
<h3 align="center">A fork that keeps children out of the grown-ups' profile on a shared TV</h3>

---

<p align="center">
<img width="800" alt="The PIN screen shown after picking the Adults profile" src=".github/readme/profile-lock-pin.png"/>
</p>

## Profile lock

On a family TV, anyone holding the remote can open any profile. This fork adds an optional PIN to each profile, so the children can open theirs
straight away while the adult one stays locked.

- **A PIN made for a remote.** It has 4 to 6 digits. Up and down pick a row, then left, OK or right picks the digit.
- **Locks by itself.** A locked profile goes back to the profile picker when no button is pressed for 5 minutes, or a time you pick, from
  1 to 60 minutes. Playing media never counts as idle. It also locks when you press Home or the TV goes to sleep.
- **Children can't switch it off.** Changing or removing the PIN asks for the current PIN or the account password first.
- **Guessing is slowed down.** After 5 wrong PINs there is a growing wait, and after 10 only the password works.
- **Forgotten PINs are easy to fix.** Sign in with the password instead.

To set it up, open the profile you want to lock and go to **Settings → Profile lock → Set PIN**. Give that account a password too, because the
password also opens the profile.

<p align="center">
<img width="800" alt="The profile lock settings: change PIN, lock when idle for 5 minutes, remove PIN" src=".github/readme/profile-lock-settings.png"/>
</p>

The PIN is stored as a salted hash on the TV and is never sent to the server, so it works with any Jellyfin server and each TV can have its own.
It is a barrier for children, not strong security: someone with developer access to the TV could get around it.

The lock is only in this fork. The official app in the stores below doesn't have it, so [build the app](#building) to use it.

## About Jellyfin for Android TV

This fork is based on the official app, which is part of the [Jellyfin Project](https://jellyfin.org). The rest of this page comes from there.

<p align="center">
<img alt="Logo banner" src="https://raw.githubusercontent.com/jellyfin/jellyfin-ux/master/branding/SVG/banner-logo-solid.svg?sanitize=true"/>
<br/><br/>
<a href="https://github.com/jellyfin/jellyfin-androidtv">
<img alt="GPL 2.0 License" src="https://img.shields.io/github/license/jellyfin/jellyfin-androidtv.svg"/>
</a>
<a href="https://github.com/jellyfin/jellyfin-androidtv/releases">
<img alt="Current Release" src="https://img.shields.io/github/release/jellyfin/jellyfin-androidtv.svg"/>
</a>
<a href="https://translate.jellyfin.org/projects/jellyfin-android/jellyfin-androidtv/">
<img alt="Translation Status" src="https://translate.jellyfin.org/widgets/jellyfin-android/-/jellyfin-androidtv/svg-badge.svg"/>
</a>
<br/>
<a href="https://opencollective.com/jellyfin">
<img alt="Donate" src="https://img.shields.io/opencollective/all/jellyfin.svg?label=backers"/>
</a>
<a href="https://features.jellyfin.org">
<img alt="Feature Requests" src="https://img.shields.io/badge/fider-vote%20on%20features-success.svg"/>
</a>
<a href="https://matrix.to/#/+jellyfin:matrix.org">
<img alt="Chat on Matrix" src="https://img.shields.io/matrix/jellyfin:matrix.org.svg?logo=matrix"/>
</a>
<br/>
<a href="https://play.google.com/store/apps/details?id=org.jellyfin.androidtv">
<img width="153" alt="Jellyfin on Google Play" src="https://jellyfin.org/images/store-icons/google-play.png"/>
</a>
<a href="https://www.amazon.com/gp/aw/d/B07TX7Z725">
<img width="153" alt="Jellyfin on Amazon Appstore" src="https://jellyfin.org/images/store-icons/amazon.png"/>
</a>
<a href="https://f-droid.org/en/packages/org.jellyfin.androidtv/">
<img width="153" alt="Jellyfin on F-Droid" src="https://jellyfin.org/images/store-icons/fdroid.png"/>
</a>
<br/>
<a href="https://repo.jellyfin.org/releases/client/androidtv/">Download archive</a>
</p>

Jellyfin for Android TV is a Jellyfin client for Android TV, Nvidia Shield, and Amazon Fire TV devices. We welcome all contributions and pull
requests! If you have a larger feature in mind please open an issue so we can discuss the implementation before you start. 

## Building

The app uses Gradle and requires the Android SDK. We recommend using Android Studio, which includes all required dependencies, for
development and building. For manual building without Android Studio make sure a compatible JDK and Android SDK are installed and in your
PATH, then use the Gradle wrapper (`./gradlew`) to build the project with the `assembleDebug` Gradle task to generate an apk file:

```shell
./gradlew assembleDebug
```

The task will create an APK file in the `/app/build/outputs/apk/debug` directory. This APK file uses a different app-id from our stable
builds and can be manually installed to your device.

## Branching

The `master` branch is the primary development branch and the target for all pull requests. It is **unstable** and may contain breaking
changes or unresolved bugs. For production deployments and forks, always use the latest `release-x.y.z` branch. Do not base production work
or long-lived forks on `master`.

Release branches are created at the start of a beta cycle and are kept up to date with each published release. Maintainers will cherry-pick
selected changes into release branches as needed for backports. These branches are reused for subsequent patch releases.

## Translating

Translations can be improved very easily from our [Weblate](https://translate.jellyfin.org/projects/jellyfin-android/jellyfin-androidtv)
instance. Look through the following graphic to see if your native language could use some work! We cannot accept changes to translation
files via pull requests.

<p align="center">
<a href="https://translate.jellyfin.org/engage/jellyfin-android/">
<img alt="Detailed Translation Status" src="https://translate.jellyfin.org/widgets/jellyfin-android/-/jellyfin-androidtv/multi-auto.svg"/>
</a>
</p>
