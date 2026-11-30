# Jetpack Duel – Progress

**Team:** Grupo dos Fixes
**Git master:** Joel
**Last update:** 30 Nov 2026
**Status:** ✅ **MVP complete**. The game runs from a standalone JAR

---

## 🎮 The game

A 1v1 duel. You only move **up and down**: hold Space to fly up, let go to fall.
The bot throws projectiles at you. **Click** to shoot back.
Power-ups fly in from the right. First one to 0 HP loses.

---

## ✅ Done this week (MVP)

**Core**
- `Game`: init, a fixed-tick loop (~33 FPS), and states **MENU → PLAYING → GAME_OVER**
- `Collidable` + `CollisionDetector`: AABB collisions used by every object
- `Arena`: a 1280×720 background picture and a bounds check (`isOutOfBounds(Collidable)`)

**Characters**
- `Character` (abstract): HP, `takeDamage` (clamped at 0), `isDead`, and sprite movement synced with the logic position
- `Player`: jetpack physics (fly power, gravity, max up/down speed), ceiling and floor limits
- `Opponent`: moves between minY/maxY with random pauses and direction changes

**Combat**
- `Projectile` + `ProjectileType`: 4 types, each with damage, speed, effect, sprite and hit sound. They spawn from the bot on a random delay
- `Bullet` + `BulletManager`: the player shoots on click. Uses a `CopyOnWriteArrayList`, so bullets can be added on the mouse thread while the game loop iterates
- `PowerUp` + `PowerType`: 4 types that spawn periodically, drift left, expire, and heal/damage/apply effects on pickup

**UI**
- `HUD`: portraits plus health bar frames for both sides. The fill is a Rectangle under the frame, resized proportionally to HP. The opponent's bar drains toward the center
- Menu, Victory and Game Over screens: full-size pictures drawn on top, driven by `GameState`

**Audio**
- `SoundManager`: **one** shared instance owned by Game. Effects are stored in a `Map<String, Clip>` and loaded from the classpath (JAR-safe)
- `playEffect`, `loopEffect` (jetpack), `stopEffect`, `playMusic` (looping with a loop point), `playMusicOnce` (victory/defeat), `stopMusic`, `stopAll`
- 12 sound effects + menu, battle, victory and defeat tracks (original)
- Sound names live in the enums (`ProjectileType.getHitSound()`, `PowerType.getSound()`)
- Volumes balanced per file with `sox`

**Build**
- JAR artifact (`.idea/artifacts` + `META-INF/MANIFEST.MF`), tested outside IntelliJ ✅
- The window close button exits the whole program (music included)

---


## 🛠️ Setup (first time)

1. Clone the repo
2. Open the project folder in IntelliJ
3. If you see a yellow bar saying **"Setup SDK"**, pick **Java 17**
4. If the SimpleGraphics imports are red: **File → Project Structure → Modules → Dependencies → + → JARs or Directories** → pick `lib/simple-graphics-0.2.2-SNAPSHOT.jar`
5. Right-click `resources` → **Mark Directory as → Resources Root**

---

## 📏 Team rules

- **Never push directly to `main`**
- **One feature = one branch:** `feature/<what-it-does>`
- **Always branch off an up-to-date `main`:** `git checkout main` → `git pull` → `git checkout -b feature/...`
- **Don't reuse a branch after its PR is merged**. Start a new one
- **Commit before you pull**, and merge main into your branch with `git pull origin main --no-rebase`
- **Run the game before pushing** after any merge
- **Open a PR when you're done** and ask someone to review it. **Never approve your own PR**
- **Don't rewrite or delete someone else's code without talking to them first**
- **Image paths:** always `"images/..."`. **Sound names:** without `.wav`
