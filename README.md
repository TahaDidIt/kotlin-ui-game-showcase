# Kotlin Based Game Showcase

This is a Kotlin Multiplatform project targeting Android, with hopes for web in the future.

The purpose of this project is allow me to learn Kotlin and Compose UI, in the context of a simple application that
lists and showcases some of the games I've found meaningful.

The technical hurdle is learning to build the app from scratch but also creating a clean UI aesthetic using some
challenging elements such as "Liquid Glass".

## Features plan

Design details: [design language document](https://claude.ai/artifact/AXNftpRJ6ELrwTipfj2Gs9)

### 1. Basic page structure

Simple vertically-scrollable page. Large container sections for each game. Additional settings screen for app info.

FUTURE: Possibly expandable content body via modals, accordions, or subpages.

#### 1.1 Containers and objects

- [X] Read game data and copy from somewhere and render dynamically
- [X] Game art and text styling

Container layout design for one game on orientation: tablet - portrait
![image](./docs/img/container-design-tablet-portrait-2026-12-24.png)

#### 1.2 Layouts

- [X] Tablet, portrait
- [ ] Tablet, landscape
- [ ] Phone, portrait

#### 1.3 Navigation

- [X] Main page
- [ ] Settings page
- [ ] Simple nav bar
- [X] Controlled snap-scrolling on main page

### 2. Liquid glass Implementation

Library: [Backdrop](https://github.com/Kyant0/AndroidLiquidGlass)

- [ ] Frosted glass on Game Title letters
- [ ] Frosted glass on nav bar
- [ ] Liquid glass on Title using Custom Shaders

### 3. Polish

- [ ] App icon
- [ ] Fleshed out settings page with experimental feature flags
- [ ] Scroll:
    - [ ] Optimise dotted background rendering
    - [ ] Small tweaks to scroll animation fluidity
    - [ ] Game container entry/exit effects (enlarge, fade?)

### 4. Bonuses

- [ ] Loading indicator / splash screen
- [ ] Audio Design
    - [ ] Background OST
    - [ ] Audio simulation: Another page is like being in a neighbouring room, muffled and reverb sound
- [ ] Dark theme makes dotted background dark grey

---

## Project setup

* [/shared](./shared/src) is for code that will be shared across your Compose Multiplatform applications.
  It contains several subfolders:
    - [commonMain](./shared/src/commonMain/kotlin) is for code that’s common for all targets.
    - Other folders are for Kotlin code that will be compiled for only the platform indicated in the folder name.

### Running the apps

Use the run configurations provided by the run widget in your IDE's toolbar. You can also use these commands and
options:

- Android app: `./gradlew :androidApp:assembleDebug`

### Running tests

Use the run button in your IDE's editor gutter, or run tests using Gradle tasks:

- Android tests: `./gradlew :shared:testAndroidHostTest`

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)…
