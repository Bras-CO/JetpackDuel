## Overview

The game is complete and playable (menu, battle, victory and game over screens), it ships with an original soundtrack and sound effects, and a working `JetpackDuel.jar` is committed in the repository. The MVP is clearly reached and exceeded.

## Course Concepts Checklist

| Topic                                     | Verdict    | Evidence                                                                                                                                                                                                                        |
| ----------------------------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Java basics (types, arrays, control flow) | ✅ Solid    | `float` physics in `Player.update()`, `values()` arrays in `ProjectileType.randomProjectile()`,`switch` in `PowerUp`                                                                                                           |
| Classes, objects and encapsulation        | ⚠️ Partial | Most fields are `private`, but `Character` exposes `protected` fields (`hp`, `x`, `y`) that subclasses modify directly, and `getEffects()` returns the internal list                                                            |
| Methods (small, single-purpose)           | ✅ Solid    | `Game.update()` delegates to `updateBullets()`, `updateProjectiles()`, `updatePowerUps()`, `spawnPowerUp()`                                                                                                                     |
| Composition                               | ✅ Solid    | `Game` is composed of `Arena`, `HUD`, `BulletManager`, `SoundManager`; `Character` holds a list of `StatusEffect`                                                                                                               |
| Enums                                     | ✅ Solid    | `ProjectileType`, `PowerType`, `EffectType` carry real data (damage, speed, sounds, `isNegative()`)                                                                                                                             |
| `static` and constants                    | ⚠️ Partial | Many good `static final` constants in `Game`, `HUD` and `Bullet`, but `Player.FLY_POWER`/`GRAVITY` are not `static`, `CEILING`/`FLOOR` are not even `final`, and `535` and `30` (ticks per second) are repeated as bare numbers |
| Inheritance and abstract classes          | ⚠️ Partial | `Character` is a good abstract parent for `Player`/`Opponent`, but `Bullet`, `Projectile` and `PowerUp` duplicate the same fields and movement code                                                                             |
| Polymorphism                              | ✅ Solid    | `Character.update()` is abstract and each subclass moves differently; `CollisionDetector.collides()` works with any `Collidable`                                                                                                |
| Interfaces                                | ✅ Solid    | `Collidable` only exposes coordinates, which made collision testing with `FakeRectangles` possible                                                                                                                              |
| `Object` class methods                    | N/A        | No objects are compared by value or stored in sets/maps                                                                                                                                                                         |
| Access modifiers                          | ⚠️ Partial | Good use of `private` helpers in `Game`, but `protected` fields in `Character` and an unused public `setState()`                                                                                                                |
| Collections and generics                  | ✅ Solid    | `List<Projectile>`, `Map<String, Clip>`, generic types everywhere                                                                                                                                                               |
| Iterator                                  | ✅ Solid    | `Iterator.remove()` used correctly in `Game.updateProjectiles()`, `Game.updatePowerUps()` and `Character.updateEffects()`                                                                                                       |
| Nested classes                            | ✅ Solid    | Anonymous `WindowAdapter` in `Game.init()` to close the program when the window closes                                                                                                                                          |
| Factory design pattern                    | N/A        | Creation is simple enough today (`new Projectile(x, y, type)`), but see the roadmap                                                                                                                                             |
| Code conventions                          | ⚠️ Partial | Good package naming (`com.grupodosfixes.jetpackduel`), but leftover unused code, `System.out.println` in `gameOver()`, an unused import in `Main`, and a `testfolder` package inside `src`                                      |
| Packaging (JAR)                           | ✅ Solid    | `JetpackDuel.jar` is committed and runs; built through IntelliJ artifacts instead of the statement's `build.xml`                                                                                                                |

## What Works Well

- **Enums that carry data (`ProjectileType`, `PowerType`, `EffectType`)**
  This is the strongest construct in the project. Each projectile type bundles its damage, speed, status effect, duration, sprite and hit sound. Because the data lives in the enum, `Projectile` has no `if`/`switch` at all, and adding a fifth projectile is a one-line change. `EffectType(boolean negative)` with `isNegative()` is another elegant touch.

- **A real abstract class hierarchy in `Character`**
  `Character` holds everything both fighters share (HP, damage, healing, status effects, sprite syncing) and declares `public abstract void update()`. `Player` implements jetpack physics and `Opponent` implements bot movement, and `Game` simply calls `player.update()` and `opponent.update()`. This is inheritance and polymorphism used for exactly the right reason.

- **Correct, safe removal with `Iterator`**
  `updateProjectiles()` and `updatePowerUps()` use `iterator.remove()` instead of removing from the list inside a for-each loop, which would throw a `ConcurrentModificationException`. It is a classic beginner trap, and the team avoided it consistently, also in `Character.updateEffects()`.

- **A `Collidable` interface independent of the graphics**
  `Collidable` only asks for `getX()`, `getY()`, `getWidth()` and `getHeight()`, not for a SimpleGraphics shape. That design decision is what let the team write `FakeRectangles` and check `CollisionDetector.collides()` with expected results in `TestMain`, without opening a window. Keeping logic separate from drawing will pay off immediately in week 09, which asks for tests without frameworks.

- **Self-taught sound with `javax.sound.sampled`**
  Sound isn't part of the course, and the team studied `AudioSystem` and `Clip` on its own. `SoundManager` is a single class with a clear job, loads files with `getClass().getResource(...)` so they work inside the JAR, caches effects in a `Map<String, Clip>` instead of reloading them on every shot, and even uses loop points so the battle music loops seamlessly. The original soundtrack is a lovely bonus.

- **Readable game loop split into small methods**
  `Game.update()` reads almost like a description of a frame: update the arena, the player input, effects, HUD, characters, bullets, projectiles and power-ups. Each step lives in its own `private` method with a descriptive name.

- **Physics that feel good**
  `Player.update()` uses velocity, gravity and a speed cap (`Math.max(MAX_UP_SPEED, Math.min(MAX_DOWN_SPEED, velocityY))`) and stores the position as a `float` so small accelerations aren't lost to rounding. This is what makes the jetpack feel smooth rather than jerky.

- **Defensive constructors and methods**
  `Character.takeDamage()` and `heal()` reject negative values, `Opponent`'s constructor validates that `speed` is positive and `minY <= maxY`, and HP is clamped with `Math.max(0, ...)`/`Math.min(MAX_HP, ...)`. Objects that refuse to enter an invalid state are much easier to reason about.

- **Clever scrolling background in `Arena`**
  Two copies of the background image leapfrog each other to create an infinite scroll. It's a small, self-contained class that does one visual job well.

- **Excellent team workflow and documentation**
  The history shows many small, feature-named pull requests merged by different team members, none merged by their own author, exactly as the statement's ground rules ask. The `README.md` and `PROGRESS.md` explain the controls, features, structure and how to build, which is professional-grade documentation.

## Areas for Improvement

### 1. `playMusicOnce()` checks for `null` too late
In `SoundManager.playMusicOnce()` the clip is started *before* checking whether it loaded. If a file is missing or misnamed, `loadClip()` returns `null` and `music.start()` crashes the game with a `NullPointerException`, at the moment the player wins or loses. The check after it can never help. Swap the order, as you already do in `playMusic()`.

### 2. `Bullet`, `Projectile` and `PowerUp` duplicate each other
All three classes store `x`, `y` and a `Picture`, move horizontally by a fixed speed (`x += SPEED; sprite.translate(SPEED, 0)`), delete their sprite (called `remove()` in two classes and `delete()` in the third) and implement the same four `Collidable` getters. This is the same situation you already solved well with `Character`: an abstract class such as `MovingObject implements Collidable` could own the position, the sprite, `getX()`/`getY()`/`getWidth()`/`getHeight()`, a `move(int dx)` method and one consistently named `delete()`. Each subclass would then only add what makes it special (projectile type, power-up lifetime).

### 3. `PowerUp` ignores the enum approach you used everywhere else
`PowerUp.getImagePath()` and `PowerUp.apply()` use `switch (type)` to decide the image and who receives the effect, while `ProjectileType` keeps that kind of data inside the enum. Also, `PowerType` declares an `armor` value that nothing ever reads (`getArmor()` is unused; the shield comes from `EffectType.SHIELDED`). Move the image path and a "who gets the effect" field into `PowerType` (for example a `boolean targetsOpponent`) and delete `armor`. `apply()` then shrinks to a few lines with no `switch`, and adding a power-up only touches the enum.

### 4. The winner is a magic `String`
`gameOver(String winner)` compares `winner.equals("Player")` and `winner.equals("Opponent")`, and the callers pass those strings in three places. A typo such as `"player"` would silently show no end screen, and the compiler couldn't warn you. You already have the tool for this: an enum (`enum Winner { PLAYER, OPPONENT }`) or a `boolean playerWon` makes invalid values impossible. While refactoring, notice the "is someone dead → `gameOver(...)`" check is repeated in `update()`, `updateProjectiles()` and `updateBullets()`; checking once at the end of `update()` is enough.

### 5. Encapsulation leaks in `Character` and `Player`
`Character` declares `hp`, `x`, `y`, `speed` as `protected`, so `Player` and `Opponent` modify them directly. `Player` even overrides `heal()` with a line-for-line copy of the parent method, which adds nothing and means a future change to healing must be made twice. Make the fields `private`, give subclasses `protected` methods where they genuinely need access (for example `setY(int y)` that also updates the sprite), and delete the duplicated `heal()` override. Similarly, `getEffects()` hands out the internal `LinkedList`, so anyone can add or remove effects without going through `applyEffect()`.

### 6. Constants that aren't constants, and repeated magic numbers
In `Player`, `FLY_POWER`, `GRAVITY`, `MAX_UP_SPEED` and `MAX_DOWN_SPEED` are named like constants but are instance fields (not `static`), and `CEILING`/`FLOOR` are neither `static` nor `final`. Meanwhile, `535` appears in both `Game` and `Player`, and "30 ticks per second" is hard-coded in `StatusEffect` (`seconds * 30`, `ticksElapsed % 30`) and implied by `Thread.sleep(30)` in `Game`. Declare real `private static final` constants, and keep values shared between classes (floor height, ticks per second) in one place so the game doesn't break when one copy is changed and the other isn't.

### 7. Dead code and test code shipped with the game
Several pieces of code are never used: `Arena.isOutOfBounds()`, `Game.setState()`, `Character.clearNegativeEffects()`, `getSprite()`, `getEffects()`, `SoundManager.stopAll()`, the `player` field and `setPlayer()` in `GameKeyboard`, `getSound()` in `GameMouse`, plus the unused `Arena` import in `Main`. The `testfolder` package also lives in `src`, so `TestMain` and `FakeRectangles` are packaged inside `JetpackDuel.jar`. Delete the unused code (it makes readers wonder what they are missing), remove the `System.out.println` in `gameOver()`, and keep test code out of the game's packages. Your `TestMain` idea itself is excellent, see the roadmap.

### 8. Many setters instead of constructor arguments in `GameMouse`
`GameMouse` gets its collaborators through `setPlayer()`, `setBullets()` and `setSound()`, and then has to check `player != null && bullets != null` on every click because it might be used before they are set. Passing them in the constructor (`new GameMouse(player, bullets, sound)`) guarantees the object is complete from the start, removes three setters and the null checks, and makes the dependencies visible at a glance.

### 9. The JAR can only be rebuilt from IntelliJ
The JAR works, but it is produced through IntelliJ's artifact configuration in `.idea/`, so anyone without IntelliJ (or with different IDE settings) cannot rebuild it. The statement provides a `build.xml` so the game can be built with a single `ant` command from any machine. Adding it makes the build reproducible and independent of the IDE.

## Roadmap to Week 09 (Better Game)

- **Design patterns:** you already have a `GameState` enum, but the flow is still a sequence of `while (state == ...)` loops in `start()`, and the game can't restart after game over. The **State** pattern from this week's materials would turn each screen into an object that updates itself and decides the next state, making restart trivial. **Strategy** fits the bot perfectly: `Opponent.update()` hard-codes one movement style, and a `MovementStrategy` (random, tracking the player, aggressive) would allow difficulty levels. A **Factory** would take spawning logic (`spawnPowerUp()`, projectile creation) out of `Game`. **Builder** is worth considering for constructors like `Opponent(x, y, width, height, speed, minY, maxY)`, where seven `int` arguments are easy to pass in the wrong order.
- **High scores:** today the game only knows who won. Decide what a "score" means (time survived, HP left, damage dealt), keep it in one class, and the end-of-game moment in `gameOver()` is where it will be saved and loaded using next week's I/O topics. The same week covers exceptions, which will help you handle missing files more deliberately than the current `catch (Exception e)` in `SoundManager`.
- **Testing without frameworks:** you have a head start. `TestMain` already checks `CollisionDetector` with expected results. Turn it into a proper test class outside the game packages that prints PASS/FAIL, and extend it to `Character.takeDamage()` (shield reduces damage), `heal()` (never above `MAX_HP`) and `StatusEffect.consumeFireDamage()`. `Player` and `Opponent` create a `Picture` in their constructor, so they will be harder to test until drawing is separated from logic.
- **Rising complexity:** from here the course moves to I/O, exceptions, networking and concurrency. The clean separation you already have between logic and drawing is exactly the foundation those topics need.

## Summary
Congratulations!
This is an ambitious, polished game with excellent use of enums, a clean abstract `Character` hierarchy, self-taught sound and an exemplary team workflow. Most of the improvements are refinements rather than rework. The key takeaway: apply the good ideas you already have consistently (data in enums, shared code in abstract classes, private fields), and then the State and Strategy patterns will slot in naturally.