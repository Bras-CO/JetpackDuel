# Jetpack Duel 🚀

Dodge fireballs, boulders and lightning in a jetpack showdown against a bot. Built in Java with SimpleGraphics.

A 1v1 arena duel made in one week for the **Code for All** bootcamp (Week 8 group project).

---

## 🎮 How to play

You can only move **up and down**. Hold **Space** to fire your jetpack and climb, and let go to fall.
The bot on the other side throws projectiles at you. Dodge them and **shoot back**.
Power-ups fly in from the right. Grab them to heal, shield yourself or hit the bot hard.
The first one to reach **0 HP** loses.

Choose **Normal** for a single duel, or **Endless** to face increasingly stronger opponents and see how many rounds you can survive. The five best Endless scores are saved locally in `highscores.csv` in the game's working directory. When a run qualifies for the leaderboard, enter a three-character name using letters and numbers.

### Controls

| Action | Key |
|---|---|
| Choose a menu option / start a game | **Up / Down**, then **Enter** |
| Fly up (hold) | **Space** |
| Shoot | **Left mouse button** |
| Pause or resume gameplay | **Escape** |
| Navigate pause menu / confirmation choices | **Up / Down**, then **Enter** |
| Cancel the return-to-menu confirmation | **Escape** or select **Cancel** |
| Adjust sound settings | **Up / Down** to choose, **Left / Right** to adjust |
| Quit | Close the window |

---

## ✨ Features

- **Jetpack physics**: gravity, thrust and a speed cap, so movement feels smooth instead of instant
- **Bot opponent**: moves up and down with random pauses and direction changes, and throws a projectile every 25–75 ticks
- **4 projectile types**, each with its own damage, speed, sprite and impact sound:
  - 🔥 **Flame**
  - 🪨 **Boulder**: slow but heavy
  - ⚡ **Lightning**: fastest, lower damage
  - ❄️ **Ice Ball**
- **4 power-ups**: ❤️ Heart (heal), 🛡️ Armor, 🔥 Flame and ⚡ Lightning Strike
- **Status effects** carried by projectiles and power-ups (on fire, shocked, slowed, immobilized, shielded, empowered)
- **HUD**: portraits and health bars for both fighters. The bars drain proportionally, fighting-game style
- **Game modes**: Normal ends after one duel; Endless increases opponent difficulty from round to round
- **Endless leaderboard**: locally saves the top five scores by completed opponents; qualifying runs can be recorded with a three-character alphanumeric name
- **Pause menu**: resume the current match or confirm returning to the main menu
- **Screens**: main menu, controls, sound settings, credits, pause menu, initials entry, leaderboard, Victory and Game Over
- **Original soundtrack and sound effects**: menu and battle music, victory/defeat tracks, and 16 sound effects
- **AABB collision detection** shared by everything through the `Collidable` interface

---

## ▶️ Running the game

### Option 1: the JAR (easiest)

Requires **Java 17** or newer.

```bash
java -jar JetpackDuel.jar
```

### Option 2: from IntelliJ

1. Clone the repo and open the project folder in IntelliJ
2. If a yellow bar asks you to **Setup SDK**, pick **Java 17**
3. If the SimpleGraphics imports are red: **File → Project Structure → Modules → Dependencies → + → JARs or Directories** → pick `lib/simple-graphics-0.2.2-SNAPSHOT.jar`
4. Make sure the `resources` folder is marked as **Resources Root** (right-click → Mark Directory as → Resources Root)
5. Run `com.grupodosfixes.jetpackduel.Main`

### Building the JAR yourself

The artifact config is already in the repo (`.idea/artifacts` + `META-INF/MANIFEST.MF`):

**Build → Build Artifacts → JetpackDuel:jar → Build**

The JAR is created in `out/artifacts/JetpackDuel_jar/JetpackDuel.jar`.

---

## 🗂️ Project structure

```
src/com/grupodosfixes/jetpackduel/
├── characters/   Character (abstract), Player, Opponent
├── effects/      StatusEffect
├── input/        GameKeyboard, GameMouse
├── objects/      Bullet, BulletManager, Projectile, PowerUp, Collidable, CollisionDetector
├── states/       Menu, Playing, Pause menu, Name Entry, Leaderboard, Controls, Sound Settings, Credits, Victory, Game Over
├── types/        EffectType, GameMode, PowerType, ProjectileType
├── ui/           Arena, HUD, SoundManager
├── Game.java     game loop and state transitions
├── Leaderboard.java
├── ScoreManager.java
└── Main.java     entry point

resources/
├── images/       backgrounds, characters, hud, power_ups, projectiles
└── sounds/       effects, music
```

---

## 👥 Team: Grupo dos Fixes

| Member | GitHub |
|---|---|---|
| Joel Araújo | [@Bras-CO](https://github.com/Bras-CO) 
| Margarida | [@margaridalerias](https://github.com/margaridalerias) 
| André Neto | [@DravenDary](https://github.com/DravenDary) 
| André Rocha | [@Dredre2](https://github.com/Dredre2) 

---

## 🙏 Credits

- **SimpleGraphics** library by Code for All
- **Music**: original work by Joel Araújo
- **Artwork**:  - Arena Background original design by André Rocha and his Girlfriend
                - All other artworks are AI-generated, then edited and resized by the team
