# Windborne 🌪️🔥

A 1v1 wizard duel. Ride the wind, dodge the bot's spells and fire back with gusts of air. Catch a flame and your wind turns into fire.

Built in Java with SimpleGraphics for the **Code for All** bootcamp (Week 8 MVP, Week 9 "Better Game").

> Windborne started life as **Jetpack Duel** in Week 8. The game was renamed in Week 9 after the wind/fire rework and the new art. The Java package (`com.grupodosfixes.jetpackduel`) and the repository keep the original name.

---

## 🎮 How to play

You can only move **up and down**. Hold **Space** to rise, let go to fall.
The bot on the other side casts projectiles at you: fireballs, ice balls, lightning beams and giant boulders. Dodge them and **shoot back** with wind.
Power-ups fly in from the right. Grab them to heal, become immune, speed up or turn your wind into fire.
The first one to reach **0 HP** loses.

<<<<<<< Updated upstream
=======
### Game modes

- **Normal**: one duel. Win and you get the Victory screen
- **Endless**: every time you defeat a bot, a stronger one takes its place. How many can you beat? The **top 5** runs are saved to a leaderboard with your initials

>>>>>>> Stashed changes
### Controls

| Action | Key |
|---|---|
<<<<<<< Updated upstream
| Start the game (on the menu) | **Space** |
| Fly up (hold) | **Space** |
| Shoot | **Left mouse button** |
=======
| Navigate menus | **Up / Down**, then **Enter** |
| Fly up (hold) | **Space** |
| Shoot | **Left mouse button** |
| Pause / resume | **Escape** |
| Go back from any menu screen | **Escape** or **Enter** |
| Sound settings | **Up / Down** to choose Music or Effects, **Left / Right** to change the volume |
| Enter your initials | **Up / Down** to change the letter, **Enter** to confirm, **Escape** to skip |
>>>>>>> Stashed changes
| Quit | Close the window |

---

## ✨ Features

<<<<<<< Updated upstream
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
- **Screens**: main menu, Victory and Game Over
- **Original soundtrack and sound effects**: menu and battle music, victory/defeat tracks, and 12 sound effects
- **AABB collision detection** shared by everything through the `Collidable` interface
=======
**Gameplay**
- **Flying physics**: thrust, gravity and a speed cap, so movement feels smooth instead of instant
- **4 enemy projectiles**, each with its own damage, speed, sprite, sound and status effect:
  - 🔥 **Fireball**: sets you on fire (damage over time)
  - ❄️ **Ice Ball**: slows you down
  - ⚡ **Lightning beam**: a beam that grows across the arena and shocks you
  - 🪨 **Boulder**: huge, slow and heavy. It has its own HP, so you can **shoot it down** before it reaches you
- **Your shots**:
  - 🌪️ **Wind**: your normal attack
  - 🔥 **Fire**: after catching the Flame power-up, your wind becomes fire for 10 seconds. Much more damage, and it sets the bot on fire
- **4 power-ups**:
  - ❤️ **Heart**: heals 25 HP
  - 🛡️ **Shield**: removes your negative effects and makes you immune for 5 seconds
  - ⚡ **Haste**: you fly 50% faster for 5 seconds
  - 🔥 **Flame**: fire shots for 10 seconds
- **Status effects** with on-screen visuals: on fire, shocked, slowed, immobilized, shielded, haste

**Endless mode**
- Each new bot has **+10% HP, speed and projectile speed** (it compounds, so round 9 is about twice as fast as round 1)
- From the 5th bot on, the AI switches strategy: it **evades** your line of fire most of the time, but always leaves an opening every few seconds
- Kills and round are shown live on the HUD
- **Persistent leaderboard**: the top 5 runs are saved to `highscores.csv`, so they survive closing the game

**Menus and screens**
- Main menu, Normal/Endless, Sound Settings, Controls, Credits (with clickable GitHub links) and Leaderboard
- Pause menu with a "Leave this game?" confirmation
- Victory, Game Over, New High Score and initials entry screens

**Audio**
- **Original soundtrack** (menu, battle, victory and defeat themes) and 16 sound effects
- Separate **music and effects volume**, adjustable in-game
- The menu music keeps playing between menu screens, and the battle music pauses with the game
>>>>>>> Stashed changes

---

## ▶️ Running the game

### Option 1: the JAR (easiest)

Requires **Java 17** or newer.

```bash
java -jar JetpackDuel.jar
```

The leaderboard file (`highscores.csv`) is created in the folder you run the game from.

### Option 2: from IntelliJ

1. Clone the repo and open the project folder in IntelliJ
2. If a yellow bar asks you to **Setup SDK**, pick **Java 17**
3. If the SimpleGraphics imports are red: **File → Project Structure → Modules → Dependencies → + → JARs or Directories** → pick `lib/simple-graphics-0.2.2-SNAPSHOT.jar`
4. Make sure `resources` is marked as **Resources Root** (right-click → Mark Directory as → Resources Root)
5. Run `com.grupodosfixes.jetpackduel.Main`

### Building the JAR yourself

The artifact config is in the repo (`.idea/artifacts` + `META-INF/MANIFEST.MF`):

**Build → Build Artifacts → JetpackDuel:jar → Build**

The JAR is created in `out/artifacts/JetpackDuel_jar/`.

### Running the tests

Run `test/com/grupodosfixes/jetpackduel/test/GameTests.java`. Each check prints **PASS** or **FAIL** (no test framework needed).

---

## 🧠 How it's built

- **State pattern** for the screens: every screen is a `State` with `enter()`, `update()` and `exit()`. `update()` returns the next state (or itself), and `Game` runs whichever state is current on a Swing `Timer`
- **Strategy pattern** for the bot's movement: `MovementStrategy` with `RandomMovement` and `EvasiveMovement`, swapped without `Opponent` knowing which one it has
- **Factory**: `OpponentFactory` builds each new bot with the right stats and strategy for the round
- **Enums that carry data**: `ProjectileType`, `BulletType`, `PowerType`, `EffectType` and `GameMode` hold damage, speed, sprites, sounds and effects, so adding a new type is mostly a one-line change
- **Interfaces**: `Collidable` (AABB collisions for everything), `Deletable` (anything that can be removed from the screen), `MovementStrategy` and `State`
- **Shared config**: values used across classes (screen size, floor, tick rate) live in `GameConfig`

---

## 🗂️ Project structure

```
src/com/grupodosfixes/jetpackduel/
├── characters/   Character (abstract), Player, Opponent, OpponentFactory,
│                 MovementStrategy, RandomMovement, EvasiveMovement
├── effects/      StatusEffect
├── input/        GameKeyboard, GameMouse
<<<<<<< Updated upstream
├── objects/      Bullet, BulletManager, Projectile, PowerUp, Collidable, CollisionDetector
├── types/        EffectType, GameState, PowerType, ProjectileType
├── ui/           Arena, HUD, SoundManager
├── Game          game loop, states, spawning, collisions
└── Main          entry point
=======
├── objects/      Bullet, BulletManager, Projectile, LightningBeam, PowerUp,
│                 Collidable, Deletable, CollisionDetector
├── states/       State, MenuState, PlayingState, PauseMenuOverlay, VictoryState,
│                 GameOverState, NameEntryState, LeaderboardState,
│                 SoundSettingsState, ControlsState, CreditsState
├── types/        BulletType, EffectType, GameMode, PowerType, ProjectileType
├── ui/           Arena, HUD, SoundManager
├── Game.java         game loop and state transitions
├── GameConfig.java   shared constants
├── Leaderboard.java  top 5, saved to highscores.csv
├── ScoreManager.java kills and rounds of the current run
└── Main.java         entry point

test/com/grupodosfixes/jetpackduel/test/
└── GameTests, TestMain, FakeRectangles
>>>>>>> Stashed changes

resources/
├── images/   backgrounds, characters, hud, menu, power_ups, projectiles, status_effects
└── sounds/   effects, music
```

---

## 👥 Team: Grupo dos Fixes

<<<<<<< Updated upstream
| Member | GitHub | Main contributions |
|---|---|---|
| Joel Araújo | [@Bras-CO](https://github.com/Bras-CO) 
| Margarida | [@margaridalerias](https://github.com/margaridalerias) 
| André Neto | [@DravenDary](https://github.com/DravenDary) 
| André Rocha | [@Dredre2](https://github.com/Dredre2) 
=======
| Member | GitHub |
|---|---|
| Joel Araújo | [@Bras-CO](https://github.com/Bras-CO) |
| Margarida | [@margaridalerias](https://github.com/margaridalerias) |
| André Neto | [@DravenDary](https://github.com/DravenDary) |
| André Rocha | [@Dredre2](https://github.com/Dredre2) |

For the full story of how the game evolved, see [`PROGRESS_WEEK09.md`](PROGRESS_WEEK09.md) (Week 9) and [`PROGRESS.md`](PROGRESS.md) (Week 8 MVP).
>>>>>>> Stashed changes

---

## 🙏 Credits

- **SimpleGraphics** library by Code for All
- **Music and sound design**: original work by Joel Araújo
- **In-game art** (arena, characters, power-ups, projectiles): original designs by Ângela Aragão.
- **Menu screens and HUD frames**: AI-generated in the same style, then edited and resized by the team
