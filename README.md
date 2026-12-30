# ARTEVA — Folk Arts & Heritage

An offline-first Android application built with **Kotlin** and **Jetpack Compose** that celebrates, documents, and teaches traditional Indian folk arts through curated stories, local illustrations, instant search, interactive quizzes, and bilingual **English / Tamil (தமிழ்)** support.

---

## 1. Project Metadata

| Field | Value |
| --- | --- |
| **App Name** | ARTEVA |
| **Subtitle / Tagline** | Folk Arts & Heritage |
| **Package / Application ID** | `com.arteva.folkarts` |
| **Version** | `1.0.0` (`versionCode = 1`) |
| **Platform** | Android (`minSdk = 24`, `targetSdk = 34`, `compileSdk = 34`) |
| **Language** | Kotlin `1.9.22` (Java 17 bytecode) |
| **UI Framework** | Jetpack Compose (Material 3, BOM `2024.02.00`) |
| **Build System** | Gradle `8.5` (Kotlin DSL + Version Catalog) / AGP `8.2.1` |
| **Storage Mode** | 100% Offline Local Storage (`SharedPreferences` + internal JSON files) |
| **Release Artifact** | `app/build/outputs/apk/release/app-release.apk` (~6.13 MB, signed v2) |
| **Debug Artifact** | `app/build/outputs/apk/debug/app-debug.apk` (~9.25 MB) |

---

## 2. Overview

**ARTEVA** is a modern cultural discovery and learning app designed around an earthy heritage palette of **terracotta, cream, brown, and antique gold**. It transforms traditional folk arts—including Tamil heritage forms (**Kolam, Therukoothu, Karagattam, Oyilattam, Thappattam**) and pan-Indian classics (**Madhubani, Warli, Pattachitra, Gond Art, Pochampally Ikat, Kalamkari, Bankura Terracotta, Jaipur Pottery, Chhau Masks**)—into an accessible, beautifully illustrated, completely offline mobile experience.

---

## 3. Objectives

- **Preserve & Celebrate Heritage**: Present authentic history, materials, techniques, and cultural significance for each folk art form in a calm, editorial layout.
- **Make Learning Simple & Engaging**: Pair concise beginner explanations and *Did You Know?* cultural facts with short stories and an interactive multiple-choice quiz.
- **Ensure Offline Accessibility**: Cache all essential folk art descriptions, illustrations (local Android vector drawables), saved favourites, and learning progress locally on device.
- **Support Inclusive Access**: Offer instant **English / Tamil (தமிழ்)** language switching, **Light / Dark / System** themes, live app-wide **Font Size** scaling, and adaptive layouts for phones and tablets.

---

## 4. End-Users & Capabilities

| User Group | Key Capabilities |
| --- | --- |
| **Students & Learners** | Read simple folk art explanations, cycle through cultural facts, explore short stories, and test knowledge with the 8-question quiz. |
| **Culture & Art Enthusiasts** | Browse 14 curated traditions with bespoke local artwork, filter by discipline, and bookmark favourites into a personal archive. |
| **Educators & Researchers** | Reference structured metadata (origin, history, materials, techniques, cultural importance) completely offline without network access. |
| **Tamil & English Readers** | Switch instantaneously between **English** and **தமிழ் (Tamil)** and adjust font sizes (`Small`, `Normal`, `Large`) for comfortable reading. |

---

## 5. Implemented Features

- **Earthy Cultural Theme** (`Color.kt`, `Type.kt`, `Shape.kt`, `Theme.kt`): Material 3 light & dark themes built with terracotta, cream, espresso brown, and antique gold, pairing editorial serif headings with clean sans-serif body typography and soft rounded shapes.
- **Animated Splash Screen** (`SplashScreen.kt`): Custom geometric mandala backdrop, spring-animated ARTEVA monogram, expanding gold divider, `FOLK ARTS & HERITAGE` subtitle, and smooth fade/scale exit transition.
- **3-Screen Onboarding Flow** (`OnboardingScreen.kt`): Swipeable `HorizontalPager` explaining *Timeless Folk Arts*, *Cultural Heritage*, and *Discover Traditional Art*, complete with custom `Canvas` illustrations, parallax motion, Skip/Back/Next controls, and pill indicators.
- **Bottom Navigation Shell** (`MainShellScreen.kt`): 4 primary tabs (**Home**, **Explore**, **Saved**, **Profile**) with custom vector icons, `Crossfade` tab switching, and full Android system `BackHandler` support.
- **Attractive Home Screen** (`HomeScreen.kt`): Welcome header, live search bar with instant category filter chips & quick suggestions, featured story spotlight banner, horizontal featured folk arts carousel, **Heritage Stories** carousel, interactive **Did You Know?** card with fact cycling, **Folk Art Quiz** promo card, and adaptive category cards.
- **Searchable Discovery Page** (`ExploreScreen.kt`): Adaptive 2/3/4-column grid of custom-illustrated cards, live ranked search by name/category/origin/description, query-aware category filter chips with dynamic counts, bookmark toggles, and resettable empty state.
- **Curated Content & Local Vector Artwork** (`FolkArtModels.kt`, `res/drawable/art_*.xml`):
  - **14 Traditions** with 14 matching 4:3 (`320×240 dp`) local vector drawables.
  - **6 Multi-Tag Filters**: `Painting`, `Dance`, `Music`, `Crafts`, `Storytelling`, `Traditional Performance`.
- **Detailed Art Pages** (`ArtDetailScreen.kt`): Full-bleed illustrated hero banner, overlay Back/Bookmark buttons, category & origin pills, serif title, **History**, **Materials** (`FlowRow` chips), **Techniques**, highlighted **Cultural Importance** card, linked **Short Story** card, and **Save to Archive** button.
- **Short Stories Reader** (`FolkArtStories.kt`, `StoryReaderScreen.kt`): 8 multi-paragraph cultural stories linked to their traditions with region/read-time badges, highlighted **Heritage Note**, and one-tap jump to the full tradition detail page.
- **Learning Section** (`FolkArtLearning.kt`, `LearnScreen.kt`): 5 beginner-friendly explanations with **Key Idea** callouts and 8 *Did You Know?* cultural facts.
- **Multiple-Choice Quiz** (`FolkArtQuiz.kt`, `QuizScreen.kt`): 8-question interactive quiz with live progress bar, score pill, immediate answer feedback & explanations, animated circular score gauge results screen, tier headlines, accuracy breakdown, and retake flow.
- **Persistent Saved Collection** (`FavoritesStore.kt`, `SavedScreen.kt`): Saves and removes favourites locally with `SharedPreferences`, archive summary stats (**Saved / Categories / Regions**), saved-category filter chips, **Clear All**, and a custom empty-state design with quick-start suggestions.
- **Profile & Settings** (`ProfileScreen.kt`, `ProgressStore.kt`, `SettingsStore.kt`): Live explorer rank, **Saved / Explored / Best Quiz** stats, animated overall & per-category learning progress bars, **Light / Dark / System** mode, live **Small / Normal / Large** font scaling, **Notifications** switch, **English / Tamil** language selector, **Clear Saved Data** confirmation dialog, and detailed **App Information** including offline cache size.
- **Offline Local Archive** (`OfflineArchiveStore.kt`): Background-synced JSON files (`Dispatchers.IO`) caching all 14 essential descriptions and the user's saved collection snapshot.
- **Responsive Design & Smooth Animations** (`ResponsiveLayout.kt`): Adaptive 2/3/4-column grids, centered `880 dp` max content width on tablets/landscape, `animateContentSize` on dynamic cards, and smooth `AnimatedContent` transitions.

---

## 6. Technical Stack

- **Core**: Kotlin `1.9.22`, AndroidX Core KTX `1.12.0`, Lifecycle Runtime KTX `2.7.0`, Activity Compose `1.8.2`
- **UI**: Jetpack Compose BOM `2024.02.00`, Material 3, Foundation Pager, Compose Compiler `1.5.10`
- **Graphics**: 14 local Android Vector Drawables (`res/drawable/art_*.xml`) + custom Jetpack Compose `Canvas` illustrations/icons
- **Local Persistence**: Android `SharedPreferences` + internal JSON files via `org.json`
- **Concurrency**: Kotlin Coroutines (`LaunchedEffect`, `rememberCoroutineScope`, `Dispatchers.IO`)
- **Testing**: JUnit `4.13.2` (`ArtevaDataTest.kt` — 6/6 passing)
- **Build & Signing**: Gradle `8.5`, Android Gradle Plugin `8.2.1`, OpenJDK 21 (Android Studio JBR targeting Java 17 bytecode), `apksigner` v2 verification

---

## 7. Architecture & Storage Schemas

ARTEVA uses a clean, unidirectional-state-flow Compose architecture with zero third-party networking or database bloat:

```text
d:\ARTEVA\
├── app/src/main/
│   ├── AndroidManifest.xml
│   ├── res/
│   │   ├── drawable/art_*.xml        # 14 local folk art vector illustrations
│   │   ├── mipmap-anydpi-v26/        # Adaptive launcher icons
│   │   └── values/                   # colors.xml, strings.xml, themes.xml
│   └── java/com/arteva/folkarts/
│       ├── MainActivity.kt           # App entry, Settings state, Splash -> Onboarding -> Shell
│       ├── data/
│       │   ├── FolkArtModels.kt      # Models, 14 traditions, 6 categories, filterTraditions()
│       │   ├── FolkArtStories.kt     # 8 curated short stories
│       │   ├── FolkArtLearning.kt    # 5 learning concepts & 8 cultural facts
│       │   ├── FolkArtQuiz.kt        # 8 multiple-choice quiz questions
│       │   ├── FavoritesStore.kt     # SharedPreferences for saved IDs
│       │   ├── ProgressStore.kt      # SharedPreferences for explored/stories/quiz score
│       │   ├── SettingsStore.kt      # SharedPreferences for theme/font/notifications/language
│       │   └── OfflineArchiveStore.kt# Internal JSON offline archive & saved snapshot
│       └── ui/
│           ├── theme/                # Color, Type, Shape, Theme, ArtevaStrings, ResponsiveLayout
│           └── screens/              # Splash, Onboarding, MainShell, Home, Explore, Saved,
│                                     # ArtDetail, StoryReader, Learn, Quiz, Profile
└── app/src/test/java/com/arteva/folkarts/
    └── ArtevaDataTest.kt             # 6 unit tests validating data, search, quiz & localization
```

### App Navigation & Data Flow

```mermaid
flowchart TD
    Launch["App Launch (MainActivity)"] --> LoadSettings["Load SettingsStore (Theme, Font Scale, Language)"]
    LoadSettings --> Splash["SplashScreen (Animated Logo & Mandala)"]
    Splash --> Onboarding["OnboardingScreen (3-Page Swipeable Intro)"]
    Onboarding --> Shell["MainShellScreen (Bottom Nav + BackHandler)"]

    Shell --> Home["HomeScreen"]
    Shell --> Explore["ExploreScreen"]
    Shell --> Saved["SavedScreen"]
    Shell --> Profile["ProfileScreen"]

    Home --> Search["Instant Search + 6 Category Filters"]
    Explore --> Search
    Search --> Detail["ArtDetailScreen"]
    Home --> Story["StoryReaderScreen"]
    Detail --> Story
    Story --> Detail

    Home --> Learn["LearnScreen (Explanations & Facts)"]
    Home --> Quiz["QuizScreen (8 Questions & Results)"]
    Learn --> Quiz
    Learn --> Detail
    Saved --> Detail

    Detail -. "bookmark toggle" .-> FavStore[("FavoritesStore (SharedPreferences)")]
    Saved -. "read / remove / clear" .-> FavStore
    Detail -. "mark explored" .-> ProgStore[("ProgressStore (SharedPreferences)")]
    Story -. "mark read" .-> ProgStore
    Quiz -. "save best score" .-> ProgStore
    Profile -. "update theme / font / lang" .-> SetStore[("SettingsStore (SharedPreferences)")]
    Profile -. "read stats & progress" .-> ProgStore
    Profile -. "read saved count" .-> FavStore
    Shell -. "Dispatchers.IO sync" .-> OfflineCache[("OfflineArchiveStore (Internal JSON)")]
    FolkImg["FolkArtImage (Coil)"] -. "online photo / offline vector fallback" .-> Detail
```

### Local Storage Schemas

1. **`arteva_favorites_prefs`** (`SharedPreferences`)
   - `saved_tradition_ids`: `Set<String>` (seeded on first launch only with `["madhubani", "pattachitra"]`; persisted defensively with `HashSet` copies).
2. **`arteva_progress_prefs`** (`SharedPreferences`)
   - `explored_tradition_ids`: `Set<String>`
   - `read_story_ids`: `Set<String>`
   - `best_quiz_score`: `Int` (`0..8`)
3. **`arteva_settings_prefs`** (`SharedPreferences`)
   - `theme_mode`: `"LIGHT"` | `"DARK"` | `"SYSTEM"`
   - `font_scale`: `"SMALL"` | `"NORMAL"` | `"LARGE"`
   - `notifications_enabled`: `Boolean`
   - `language`: `"ENGLISH"` | `"TAMIL"`
4. **`arteva_offline_archive.json` & `arteva_saved_collection.json`** (`context.filesDir`)
   ```json
   {
     "version": 1,
     "updatedAtMillis": 1767080000000,
     "traditions": [
       {
         "id": "kolam",
         "title": "Kolam",
         "origin": "Tamil Nadu, India",
         "category": "Crafts",
         "filterTags": ["Crafts", "Floor Art"],
         "description": "...",
         "history": "...",
         "materials": ["Coarse rice flour", "..."],
         "techniques": "...",
         "culturalImportance": "..."
       }
     ]
   }
   ```

---

## 8. Collection & Rules Summary

- **14 Curated Folk Arts**: `Kolam`, `Therukoothu`, `Karagattam`, `Oyilattam`, `Thappattam`, `Madhubani`, `Warli`, `Pattachitra`, `Gond Art`, `Pochampally Ikat`, `Kalamkari`, `Bankura Terracotta`, `Jaipur Pottery`, `Chhau Masks`.
- **6 Multi-Tag Filter Categories**: `Painting`, `Dance`, `Music`, `Crafts`, `Storytelling`, `Traditional Performance`. A tradition can belong to multiple categories via `filterTags` without duplicating cards.
- **Instant Ranked Search (`filterTraditions`)**:
  1. Exact title match (`rank 0`)
  2. Title prefix match (`rank 1`)
  3. Title substring match (`rank 2`)
  4. Primary category or tag prefix match (`rank 3`)
  5. Category or tag substring match (`rank 4`)
  6. Origin match (`rank 5`)
  7. Description match (`rank 6`)
- **Offline Integrity**: Every tradition must have unique `id`, non-blank metadata, non-empty `materials`, and a valid `R.drawable.art_*` resource (enforced by `ArtevaDataTest`).

---

## 9. Installation & Setup Steps

1. **Prerequisites**
   - Windows/macOS/Linux with **Android Studio** (or Android SDK + JDK 17/21)
   - Android SDK Platform `34` and Build Tools `34.0.0`+
2. **Environment Variables**
   - Ensure `ANDROID_HOME` points to your Android SDK (e.g., `C:\Android\Sdk`).
   - Set `JAVA_HOME` to a JDK 17 or 21 installation (e.g., Android Studio's bundled JBR: `C:\Program Files\Android\Android Studio\jbr`).
3. **Open / Clone the Project**
   - Open `d:\ARTEVA` in Android Studio and verify `local.properties` points to your SDK path:
     ```properties
     sdk.dir=C\:\\Android\\Sdk
     ```

---

## 10. Building & Installing the APK

### Run Unit Tests
```powershell
$env:JAVA_HOME = "C:\Program Files\Android\Android Studio\jbr"
.\gradlew.bat testDebugUnitTest --no-daemon
```

### Build Debug APK
```powershell
$env:JAVA_HOME = "C:\Program Files\Android\Android Studio\jbr"
.\gradlew.bat assembleDebug --offline --no-daemon
```
Output: `app\build\outputs\apk\debug\app-debug.apk`

### Build Signed Release APK
The project reads signing credentials from `keystore.properties` (excluded from Git via `.gitignore`).
```powershell
$env:JAVA_HOME = "C:\Program Files\Android\Android Studio\jbr"
.\gradlew.bat assembleRelease --offline --no-daemon
```
Output: `app\build\outputs\apk\release\app-release.apk`

### Verify Release Signature
```powershell
& "C:\Android\Sdk\build-tools\34.0.0\apksigner.bat" verify --verbose --print-certs "app\build\outputs\apk\release\app-release.apk"
```

### Install & Launch on Device / Emulator
Connect an Android device (USB debugging enabled) or start an AVD emulator, then run:
```powershell
& "C:\Android\Sdk\platform-tools\adb.exe" install -r "app\build\outputs\apk\release\app-release.apk"
& "C:\Android\Sdk\platform-tools\adb.exe" shell am start -n com.arteva.folkarts/.MainActivity
```

---

## 11. Security Practices Implemented

- **Minimal Permissions**: Only declares optional `android.permission.POST_NOTIFICATIONS` (Android 13+). No intrusive permissions (location, camera, microphone, contacts, external storage, or unrestricted internet access).
- **Safe Release Signing & Secret Hygiene**: Signed with a 2048-bit RSA keystore verified under APK Signature Scheme **v2**. Both `*.jks` and `keystore.properties` are excluded from version control in `.gitignore`.
- **Safe Local Storage**: Uses app-private internal storage (`context.filesDir` and `MODE_PRIVATE` `SharedPreferences`), defensive `HashSet` copies on `putStringSet`, and off-main-thread file I/O (`Dispatchers.IO`).
- **Offline Attack Surface Reduction**: Zero remote endpoints or third-party tracking/analytics SDKs, minimizing external data exposure.

---

## 12. Future Enhancements

- Full Tamil translation of all 14 detailed folk art descriptions, 8 short stories, learning concepts, and quiz questions.
- Real scheduled daily folk art notifications via `WorkManager` honoring the persisted **Notifications** toggle.
- High-resolution photographic galleries and short audio/video clips of live performances (e.g., *parai* rhythms and *Therukoothu* songs).
- Interactive regional map of India highlighting folk art origins by state.
- Additional quizzes by category (`Tamil Heritage`, `Paintings`, `Textiles & Pottery`) and shareable achievement cards.
- Optional R8/ProGuard shrinking (`isMinifyEnabled = true`) once Compose keep-rules are audited on device.

---

## 13. Contributions

Contributions that celebrate cultural heritage accurately and respect artisan communities are welcome:

1. Fork or branch from the repository and keep changes focused on a single feature or bug fix.
2. When adding a new folk art tradition, include complete metadata (`history`, `materials`, `techniques`, `culturalImportance`), a local vector illustration in `res/drawable/art_<id>.xml`, and accurate `filterTags`.
3. Update or extend `ArtevaDataTest.kt` and ensure `.\gradlew.bat testDebugUnitTest assembleDebug` passes before submitting.
4. Keep signing keys (`*.jks`) and `keystore.properties` out of commits.
