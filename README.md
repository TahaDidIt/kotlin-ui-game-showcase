# Kotlin Based Game Showcase
This is a Kotlin Multiplatform project targeting Android, with aims for web in the future.

The purpose of this project is allow me to learn Kotlin and Compose UI, in the context of a simple application that lists and showcases some of the games I've enjoyed.

The technical hurdle is learning to build the app but also create a clean UI aesthetic using some challenging elements such as "Liquid Glass".

## WIP MVP plan



Design details: [design language document](https://claude.ai/artifact/AXNftpRJ6ELrwTipfj2Gs9)

### 1. Basic page structure

Simple vertically-scrollable page. Large container sections for each game. Additional settings screen for app info.

FUTURE: Possibly expandable content body via modals, accordions, or subpages.

#### 1.1 Containers and objects

Container layout design for one game on orientation: tablet - portrait
![image](./docs/img/container-design-tablet-portrait-2026-12-24.png)


#### 1.2 Layouts

- [ ] Tablet, landscape
- [ ] Tablet, portrait
- [ ] Phone, portrait

#### 1.3 Navigation

- [ ] Main page
- [ ] Skeleton Settings page
- [ ] Nav bar
- [ ] Flesh out settings page

### 2. Liquid glass Implementation

Library: [Backdrop](https://github.com/Kyant0/AndroidLiquidGlass)

- [ ] Frosted glass on Game Title letters
- [ ] Liquid glass nav bar
- [ ] Liquid glass on Title using Custom Shaders

## Project setup

* [/shared](./shared/src) is for code that will be shared across your Compose Multiplatform applications.
  It contains several subfolders:
    - [commonMain](./shared/src/commonMain/kotlin) is for code that’s common for all targets.
    - Other folders are for Kotlin code that will be compiled for only the platform indicated in the folder name.
      For example, if you want to use Apple’s CoreCrypto for the iOS part of your Kotlin app,
      the [iosMain](./shared/src/iosMain/kotlin) folder would be the right place for such calls.
      Similarly, if you want to edit the Desktop (JVM) specific part, the [jvmMain](./shared/src/jvmMain/kotlin)
      folder is the appropriate location.

### Running the apps

Use the run configurations provided by the run widget in your IDE's toolbar. You can also use these commands and
options:

- Android app: `./gradlew :androidApp:assembleDebug`

### Running tests

Use the run button in your IDE's editor gutter, or run tests using Gradle tasks:

- Android tests: `./gradlew :shared:testAndroidHostTest`

---

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)…
