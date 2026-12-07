# Windborne – Week 9 Progress ("The Better Game")

**Team:** Grupo dos Fixes (Joel, Margarida, André Neto, André Rocha)
**Git master:** Joel
**Sprint:** Fri 4 Dec → Sun 6 Dec 2026, presented Mon 7 Dec
**Last update:** 7 Dec 2026

> This file is the story of Week 9: where we started, what we planned, what changed along the way and why. The Week 8 MVP log is still in [`PROGRESS.md`](PROGRESS.md), untouched, so the two can be read side by side.

---

## 1. Where we started (end of Week 8)

**Jetpack Duel** was a working MVP: a jetpack guy flies up and down, shoots bullets at a bot, dodges 4 kinds of projectiles and picks up 4 power-ups. One round, then Victory or Game Over. It had an original soundtrack, 12 sound effects and a working JAR.

Under the hood, though, it was held together by one big `Game` class:
- the screens were a `GameState` enum and a chain of `while (state == ...)` loops, so **the game couldn't restart** without closing it
- the bot only knew one way to move
- shared numbers like `535` (the floor) and `30` (ticks per second) were copied around as bare numbers
- some dead code and the test classes were shipped inside `src`

## 2. The feedback we got

Andreia reviewed the MVP ([`FEEDBACK.md`](FEEDBACK.md)). Strengths: enums with data, the abstract `Character`, safe `Iterator` removal, the `Collidable` interface, the self-taught sound system and the team workflow. She listed 9 improvements and a roadmap (State, Strategy, Factory, high scores, tests without frameworks).

We treated the improvements as **suggestions, not a checklist**. With 3 days and day jobs, we picked the ones that were quick or that our new features needed, and parked the rest on purpose:

| # | Suggestion | What we did |
|---|---|---|
| 1 | `playMusicOnce()` checked for `null` too late | ✅ Fixed |
| 2 | `Bullet`/`Projectile`/`PowerUp` duplicate code → `MovingObject` | ⏸️ Parked. Bullets and power-ups were being reworked all weekend, so it would have collided with that work |
| 3 | `PowerUp` used a `switch`, and `armor` was never read | ✅ Power-up data moved into the enums, unused fields removed |
| 4 | Magic `String` winner | ✅ Gone. The State pattern replaced `gameOver(String)` entirely |
| 5 | `protected` fields in `Character` | ⏸️ Parked. Changing `Character` on day 1 would have blocked the bot and effects work for a day |
| 6 | Fake constants and repeated magic numbers | ✅ `GameConfig` created (screen size, floor, `TICK_MS`, `TICKS_PER_SECOND`), and `Player`'s physics constants made `static final` |
| 7 | Dead code, tests inside `src` | ✅ Dead code removed, tests moved to their own `test/` source root |
| 8 | Setters instead of a constructor in `GameMouse` | ✅ Constructor with `final` fields, no more null checks |
| 9 | `build.xml` | ⏸️ Parked. The JAR is still built with IntelliJ artifacts |

From the roadmap: ✅ **State**, ✅ **Strategy**, ✅ **Factory**, ✅ **high scores** (saved to a file), ✅ **tests without frameworks**. ⏸️ Builder.

## 3. The plan

On Thursday night we wrote a task board for the weekend. The goal for Monday:

- A main menu with **Normal / Endless / Sound / Credits**
- Two modes: **Normal** (one duel → Victory) and **Endless** (rounds until you die → Game Over or New High Score)
- Harder bots each round, a score and a high score
- **Destructible boulders**, **fire bullets** from the flame power-up, a **speed boost** from lightning
- **Damage-over-time and shield visuals**
- The feedback fixes above, and a tested JAR

**How we split the work: by file ownership, to avoid merge conflicts.** Each area of the code had one owner at a time, and ownership of the busiest files (`Game`, `Player`, `Character`) changed hands on Saturday, once the Friday fixes were merged. Fixes and foundations came first on Friday, so nobody was blocked over the weekend.

We also wrote a **cut list** in priority order, so if time ran out we'd know what to drop without arguing: `MovingObject` → a tracking bot → extra effect icons → new menu sounds → tests → sound settings → (last resort) the State pattern.

**We cut almost nothing.** The only items left out were the ones we had already parked on purpose (`MovingObject`, private fields, `build.xml`).

## 4. What actually happened, and what changed

### Friday: fixes and foundations
- The feedback fixes: `GameConfig`, `Player` constants, the `playMusicOnce` fix, dead code removed, tests moved out of `src`, and the `GameMouse` constructor
- A new **`Deletable` interface** (`delete()`), so every screen can clean up its pictures the same way. It wasn't in the plan. It came from asking "why write `delete()` 3 times with no shared type?"
- The groundwork for the new screens: the keyboard now handles arrows, Enter and Esc (`wasPressed`), plus the `State` interface and `GameMode`
- The bot's brain moved out of `Opponent`: `MovementStrategy`, `RandomMovement` and `OpponentFactory`
- The boulder became bigger, with its own HP, so it can be destroyed, and lightning became a **growing beam** instead of a flying projectile

### Saturday: the State pattern goes live
- All gameplay moved out of `Game` into `PlayingState`, and the `while` loops were replaced by a **state loop on a Swing `Timer`**. The `GameState` enum was deleted. **From this point, restarting the game just works**
- A **volume API** in `SoundManager` (levels 0–10 converted to decibels)
- **Endless mode** came alive: a kills/round plaque on the HUD, a live counter, stronger bots every round and faster lightning
- **Status effect overlays** (burning, shielded, shocked...) and a fix for the HP bars drawing on top of their frames

### Sunday: features, playtests and a new identity
- New screens: **Sound Settings** with live volume bars, **Controls**, and **Credits** with clickable GitHub links (they open the browser)
- **Pause menu**, with the music pausing too
- The **persistent leaderboard** and the initials entry screen
- **Bullets and power-ups reworked** around wind and fire
- **`GameTests`** with PASS/FAIL checks
- New sounds (menu move, new opponent, boulder hit and break)
- Several playtest rounds that reshaped the bot AI (see below)
- **New art, and the game was renamed to Windborne** (see below)

### Plan vs reality

| Topic | Planned | What we shipped | Why it changed |
|---|---|---|---|
| **Score** | 100 × round per kill | **Kill count + round reached** ("You have defeated X enemies and made it to round Y!") | Simpler to understand at a glance, and it's what players actually brag about |
| **Victory screen** | Kept for Normal, New High Score for Endless | Same ✅ | |
| **Fire bullets** | Flame → fire bullets for a few seconds | Your shots became **wind**, and Flame turns the wind into **fire** for 10 seconds | We briefly considered a right-click "special shot", but SimpleGraphics can't tell mouse buttons apart. Turning the normal shot into fire was simpler and better |
| **Armor** | Reduces damage taken | **Clears negative effects + full immunity for 5 seconds** | Feels better to use, and it's easier to read on screen |
| **Lightning power-up** | Speed boost | ✅ **Haste**: 50% faster flying for 5 seconds (renamed from `EMPOWERED`) | |
| **Power-ups hitting the bot** | Flame and Lightning damaged the bot directly | **All damage now comes from your shots** | Power-ups became upgrades to your attack, not free hits |
| **Smarter bot** | `TrackingMovement`: follow the player's height | `EvasiveMovement`: **dodge** the player, with planned openings | See the story below |
| **High scores** | In memory only (saving to a file was out of scope) | **Top 5 saved to `highscores.csv`**, with 3-letter initials | We had the time, and it covers the I/O and exceptions topics |
| **Pause** | Not planned | ✅ Pause menu with a "leave this game?" confirmation, and the music pauses too | Came out of playtesting. It's also handy during a presentation |
| **Menu** | 4 options | **6**: Normal, Endless, Sound, Controls, Credits, Leaderboard | Controls and Leaderboard were added on Sunday |
| **Name** | Jetpack Duel | **Windborne** | See below |

### The bot AI story (the best lesson of the week)

1. **Tracking:** the bot followed the player's height. In playtesting it made the game **easier**: if the bot is always level with you, your straight shots always hit, and its projectiles always come straight at you, so dodging was trivial
2. **Evasive:** we flipped the idea. The bot flies to whichever edge of the arena is **farther** from you. Harder, but the next playtest found a stalemate: stay at the bottom and the bot camps at the top forever
3. **Evasive + random:** every 2 seconds the bot makes a decision: 80% evade, 20% fly to a random height. It's better, but by round 5 the bot is so fast that the rare random moves are invisible, and you can go 10+ seconds with no opening
4. **Pity timer:** the bot can evade **at most 2 times in a row**. On the 3rd decision it's forced to go random. Now there's always an opening within ~6 seconds, but you never know exactly when

Every step came from **playing the game, not from theory**.

### From Jetpack Duel to Windborne

Once the shots became wind that catches fire, "Jetpack Duel" stopped describing the game. New hand-drawn art arrived for the arena, characters, power-ups and projectiles, and we made the menu screens and HUD frames to match it. The new name and logo went in with the art.

We renamed **what the player sees** (logo, screens, README) and deliberately **kept the Java package and the repo name** (`jetpackduel`). Renaming the package touches every file the night before a presentation, for zero visible benefit.

## 5. Testing

`GameTests` runs without any framework and prints PASS/FAIL for:
- `CollisionDetector`: overlapping vs apart
- `takeDamage()` never goes below 0
- `heal()` never goes above max HP
- `ScoreManager`: `addKill()` and `reset()` (which keeps the high score)

Every PR was also playtested before merging, including Endless runs past round 9 on Sunday to check balance and sound.

## 6. How we worked

- **One feature = one branch = one PR**, and nobody merged their own PR. 35 PRs were merged between Friday and Sunday
- **File ownership by day** kept merge conflicts rare. The few we had were 2-line conflicts, fixed in minutes
- A **cut list decided in advance**, so there were no late-night arguments about what to drop
- **Playtest before merge.** Most of Sunday's improvements (pause, bot AI, the high score text) came from someone playing and saying "this feels wrong"

## 7. Known issues and next steps

**Known issues**
- While shielded, standing in a lightning beam replays its hit sound every tick (one-line fix: only play the sound when the hit counts)
- The pause overlay, name entry and some effect overlays still use placeholder visuals (rectangles and text, or the old art)

**Cleanup**
- An unused battle track and a few old images are still in `resources`, which makes the JAR heavier
- A broken line in `.gitignore` (two entries glued together)

**Next steps from the feedback**
- `MovingObject` for `Bullet`/`Projectile`/`PowerUp`
- `private` fields in `Character`
- A `Map<EffectType, Picture>` for the effect overlays in `Player`, instead of 5 copies of the same block
- `build.xml`, so the JAR can be built without IntelliJ
- Renaming the package and repo to Windborne

**Ideas we liked but left out on purpose:** coins and a shop, more opponent types, and a 2-player mode.
