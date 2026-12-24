# 🎬 MurphMirror TV — Fire TV Stick Streaming App

**MurphMirror TV** is a native Android TV / Amazon Fire TV Stick streaming application built with Jetpack Compose. It lets you browse, search, and play movies and TV shows across multiple catalogs — optimized for the 10-foot experience with D-pad remote navigation, Alexa voice search, and Fire TV remote support.

---

## 📦 Download

### Fire TV Release APK

| Version | File | Date |
|---------|------|------|
| Latest | [`mirphmirror-tv-release.apk`](https://github.com/SXNCH1T/murphmirror/releases/latest/download/murphmirror-tv-release.apk) | Dec 2026 |

**Install on Fire TV Stick:**
1. Enable **"Apps from Unknown Sources"** → Settings → My Fire TV → Developer Options → ON
2. Download the APK above to your phone or PC
3. Transfer to Fire TV (USB, Send Files to TV, or ADB)
4. Open the APK and install
5. Launch **MurphMirror TV** from your Apps section

---

## 🎤 Alexa Voice Search

Press the **mic button** on your Fire TV remote and say:

| Command | What happens |
|---------|--------------|
| *"Play Big Boss in Netflix"* | Opens Netflix catalog, finds Big Boss, plays it (if movie) or opens details (if series) |
| *"Search Alice in Borderland"* | Opens search results for Alice in Borderland |
| *"Stranger Things"* | Searches and shows results |
| *"Watch Stranger Things on Prime"* | Searches Prime Video catalog for Stranger Things |

Voice commands support: **play / watch / start / stream** (PLAY action) and **search / find / look up** (SEARCH action). Platforms: Netflix, Prime Video, Hotstar, Anime.

---

## 🖥️ Features

- **10-foot UI** — Jetpack Compose built specifically for TV remote navigation
- **Fire TV remote support** — D-pad, OK/Enter, Menu, Play/Pause, Back
- **Alexa voice search** — Press mic button on remote to search by voice
- **Auto OTP verify** — Automatic playback verification (111111) on app open
- **Hold OK to remove** — Long-press OK on Continue Watching to remove from history
- **Continue Watching** — Resume where you left off
- **Watchlist** — Bookmark your favorite titles
- **Multi-catalog** — Netflix, Prime Video, Hotstar, Anime sources
- **Subtitles & audio tracks** — Full subtitle styling and audio language selection
- **Quality selection** — Auto / 480p / 720p / 1080p / Best
- **Playback speed** — 0.75× to 2.0×

---

## 🛠️ Build from Source

```bash
# Clone
git clone https://github.com/SXNCH1T/murphmirror.git
cd murphmirror

# Build Fire TV APK
cd android-app
./gradlew :app-tv:assembleRelease

# Output: android-app/app-tv/build/outputs/apk/release/app-tv-release.apk
```

Requirements: JDK 17, Android SDK, Gradle

---

## 👨‍💻 Developer

**MurphMirror**  
Telegram: [@SXNCH1T](https://t.me/SXNCH1T)

---

## 📄 License

MIT License — see [LICENSE](LICENSE)
