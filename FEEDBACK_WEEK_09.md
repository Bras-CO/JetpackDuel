## What Works Well

- **One interface for every screen (`State`)**
  `State` has just three methods, and `update()` returns the next state. Each screen (`MenuState`, `PlayingState`, `GameOverState`, `NameEntryState`...) cleans up its own pictures in `exit()`, so `Game` only has to swap the current state when `update()` returns a different one. Restarting, which the week 08 loops could not do, now works for free, and adding the Controls and Leaderboard screens was just two more small classes.

- **Strategy and Factory working together for difficulty**
  `Opponent.update()` is a single line, `movementStrategy.move(this)`, so the bot never knows how it moves. `OpponentFactory.createNextOpponent()` decides the stats and the strategy for each round (`EvasiveMovement` from the fifth opponent in Endless). Balancing difficulty therefore happens in one place.

- **Careful, defensive high score file handling (`Leaderboard`)**
  `load()` checks that the file exists, rejects rows with the wrong number of columns or an invalid name, converts a `NumberFormatException` into an `IOException` with the line number, and `addScore()` refuses invalid names with an `IllegalArgumentException`. On the screen side, `NameEntryState` catches the `IOException` from `addScore()` and shows "Could not save score" instead of crashing. This is exactly the kind of exception thinking week 09 is about.

- **Tests without a framework (`GameTests`)**
  The small `check(String name, boolean passed)` helper and one method per behaviour (`testTakeDamageNeverBellowZero()`, `testHealNeverAboveMax()`...) make the results easy to read, and `FakeRectangles` is a clever way to test `CollisionDetector` without drawing anything. Moving the tests out of `src` also keeps them out of the delivered JAR.

- **Written planning that works asynchronously**
  `PROGRESS_WEEK09.md` records which feedback items were taken, which were parked and why, a cut list decided in advance and a plan-vs-reality table. For a team that mostly works evenings and weekends, this is the kind of written trail that lets everyone catch up without a call.

### 2. `Character.takeDamage()` checks the shield twice
The second block can never run, because a shielded character has already returned. It is a leftover from the old "armor reduces damage" design, and it misleads a reader into thinking shields reduce damage to 25%. Meanwhile, `PlayingState.updateBeams()` checks `SHIELDED` again on its own, which is why the hit sound replays every tick (the known issue in your progress file). Keep the rule in one place: delete the second block, and let `takeDamage()` return a `boolean` saying whether damage was applied, so `updateBeams()` only plays the sound and marks the hit when it returns `true`.

### 3. Five copies of the same overlay code in `Player`
Each status effect has four fields (`shockedOverlay`, `shockedOverlayVisible`, `shockedOverlayX`, `shockedOverlayY`, and the same for empowered, slowed, immobilized and shielded), and `updateEffects()`, `updateSpritePosition()` and `delete()` repeat the same block five times:
```java
boolean slowed = hasEffect(EffectType.SLOWED);
if (slowed && !slowedOverlayVisible) {
    slowedOverlay.draw();
    slowedOverlayVisible = true;
} else if (!slowed && slowedOverlayVisible) { ...
```
Create a small `Overlay` class that owns a `Picture`, its `visible` flag and its last position, with `setVisible(boolean)`, `moveTo(int x, int y)` and `delete()`. Then `Player` keeps a `Map<EffectType, Overlay>` (week 07), and each of the three methods becomes a loop over the map, for example `overlays.get(type).setVisible(hasEffect(type))`. Adding a sixth effect visual would then be one `put()` instead of edits in four places.

### 4. `int` codes where an enum fits, and dead code
`MenuState` numbers its options with `private static final int NORMAL = 0` up to `LEADERBOARD = 5`, and `SoundSettingsState` does the same with `SELECT_MUSIC`/`SELECT_EFFECTS`, while `PauseMenuOverlay` correctly uses `enum Action` and `enum Screen`. An enum such as `MenuOption { NORMAL, ENDLESS, SOUND, CONTROLS, CREDITS, LEADERBOARD }` lets the `switch` in `MenuState.update()` work on named values, and `MenuOption.values().length` replaces the separate `ARROW_Y.length` bound. Separately, there are some unused overloaded constructors in `Opponent`.

## Summary
Super congratulations!
Windborne is a big step up from the week 08 MVP: State, Strategy and Factory are all used where they genuinely help, the high score code takes exceptions seriously, and the team's written planning is a model for asynchronous work. I llok forward to see what you guys come up with next!
