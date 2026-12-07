package com.grupodosfixes.jetpackduel.states;

import com.codeforall.online.simplegraphics.keyboard.KeyboardEvent;
import com.grupodosfixes.jetpackduel.Game;
import com.grupodosfixes.jetpackduel.GameConfig;
import com.grupodosfixes.jetpackduel.ScoreManager;
import com.grupodosfixes.jetpackduel.characters.Opponent;
import com.grupodosfixes.jetpackduel.characters.OpponentFactory;
import com.grupodosfixes.jetpackduel.characters.Player;
import com.grupodosfixes.jetpackduel.effects.StatusEffect;
import com.grupodosfixes.jetpackduel.input.GameKeyboard;
import com.grupodosfixes.jetpackduel.input.GameMouse;
import com.grupodosfixes.jetpackduel.objects.*;
import com.grupodosfixes.jetpackduel.types.*;
import com.grupodosfixes.jetpackduel.ui.Arena;
import com.grupodosfixes.jetpackduel.ui.EffectsHUD;
import com.grupodosfixes.jetpackduel.ui.HUD;
import com.grupodosfixes.jetpackduel.ui.SoundManager;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class PlayingState implements State{

    private static final int PLAYER_X = 100;
    private static final int PLAYER_WIDTH = 90;
    private static final int PLAYER_HEIGHT = 80;
    private static final int PLAYER_SPEED = 0;

    private static final int OPPONENT_WIDTH = 109;
    private static final int OPPONENT_HEIGHT = 100;
    private static final int OPPONENT_SPEED = 5;

    private static final int MIN_PROJECTILE_DELAY_TICKS = 25;
    private static final int MAX_PROJECTILE_DELAY_TICKS = 75;

    private static final int POWER_UP_SPAWN_TICKS = 300;
    private static final int POWER_UP_LIFETIME = 300;
    private static final int POWER_UP_SPAWN_MARGIN = 100;
    private static final int POWER_UP_MAX_Y = 575;

    private final Game game;
    private final GameMode mode;
    private PauseMenuOverlay pauseMenu;

    private SoundManager sound;
    private GameKeyboard keyboard;
    private ScoreManager score;

    private Arena arena;
    private HUD hud;
    private EffectsHUD effectsHUD;
    private Player player;
    private Opponent opponent;
    private OpponentFactory opponentFactory;
    private BulletManager bullets;
    private GameMouse mouse;

    private final List<Projectile> projectiles = new ArrayList<>();
    private final List<LightningBeam> beams = new ArrayList<>();
    private final List<PowerUp> powerUps = new ArrayList<>();

    private int ticks;
    private int ticksUntilProjectile;

    private long runStartedNanos;
    private long pausedDurationNanos;
    private long pauseStartedNanos;

    public PlayingState(Game game, GameMode mode) {
        this.game = game;
        this.mode = mode;
    }

    @Override
    public void enter() {
        sound = game.getSound();
        keyboard = game.getKeyboard();
        score = game.getScore();

        keyboard.clearPressedKeys();
        score.reset();

        arena = new Arena();

        hud = new HUD(mode == GameMode.ENDLESS);
        hud.updateScore(score.getKills(), score.getRound());
        effectsHUD = new EffectsHUD();

        player = new Player(PLAYER_X, arena.getHeight() / 2 - PLAYER_HEIGHT / 2, PLAYER_WIDTH, PLAYER_HEIGHT, PLAYER_SPEED, arena.getHeight());

        int opponentX = arena.getWidth() - OPPONENT_WIDTH - 100;
        int opponentY = arena.getHeight() - OPPONENT_HEIGHT - 100;
        int opponentMaxY = Math.min(arena.getHeight() - OPPONENT_HEIGHT, GameConfig.FLOOR_Y);
        opponentFactory = new OpponentFactory(opponentX, opponentY, OPPONENT_WIDTH, OPPONENT_HEIGHT,
                OPPONENT_SPEED, 0, opponentMaxY, mode, player);
        opponent = opponentFactory.createNextOpponent();

        bullets = new BulletManager(arena.getWidth());
        mouse = new GameMouse(player, bullets, sound);
        mouse.init();
        mouse.setEnabled(true);

        ticks = 0;
        ticksUntilProjectile = 0;

        sound.playMusic("game_soundtrack_2", 54);

        runStartedNanos = System.nanoTime();
        pausedDurationNanos = 0;
        pauseStartedNanos = 0;
    }

    @Override
    public State update() {
        if (pauseMenu != null) {
            PauseMenuOverlay.Action action = pauseMenu.update(keyboard, sound);

            if (action == PauseMenuOverlay.Action.RESUME) {
                resumeGame();
            } else if (action == PauseMenuOverlay.Action.RETURN_TO_MAIN_MENU) {
                return new MenuState(game);
            }
            return this;
        }

        if (keyboard.wasPressed(KeyboardEvent.KEY_ESC)) {
            pauseGame();
            return this;
        }

        ticks++;
        arena.update();
        player.setGoingUp(keyboard.isSpaceHeld());

        if (keyboard.isSpaceHeld()) {
            sound.loopEffect("jetpack");
        }
        else {
            sound.stopEffect("jetpack");
        }

        player.updateEffects();
        opponent.updateEffects();
        hud.updatePlayerHP(player.getHp());
        hud.updateOpponentHP(opponent.getHp(), opponent.getMaxHp());
        effectsHUD.update(player, opponent);

        player.update();
        opponent.update();
        updateBullets();
        updateProjectiles();
        updateBeams();
        updatePowerUps();

        if (player.isDead()) {
            return new GameOverState(game, mode, getActivePlayMillis());
        }

        if (opponent.isDead()) {
            if (mode == GameMode.NORMAL) {
                score.addKill();
                return new VictoryState(game);
            }
            score.addKill();
            score.nextRound();
            hud.updateScore(score.getKills(), score.getRound());
            spawnNextOpponent();
            sound.playEffect("new_opponent_spawn");
        }

        return this;

    }

    private void pauseGame() {
        keyboard.clearPressedKeys();
        player.setGoingUp(false);
        sound.stopEffect("jetpack");
        mouse.setEnabled(false);
        pauseStartedNanos = System.nanoTime();
        pauseMenu = new PauseMenuOverlay();
        game.getSound().pauseMusic();
    }

    private void resumeGame() {
        pauseMenu.delete();
        pauseMenu = null;
        pausedDurationNanos += System.nanoTime() - pauseStartedNanos;
        pauseStartedNanos = 0;
        keyboard.clearPressedKeys();
        mouse.setEnabled(true);
        game.getSound().resumeMusic();
    }

    @Override
    public void exit() {
        if (pauseMenu != null) {
            pauseMenu.delete();
            pauseMenu = null;
        }

        mouse.setEnabled(false);
        sound.stopEffect("jetpack");

        for (Projectile projectile : projectiles) {
            projectile.remove();
        }
        projectiles.clear();

        for (LightningBeam beam : beams) {
            beam.delete();
        }

        beams.clear();

        for (PowerUp powerUp : powerUps) {
            powerUp.delete();
        }
        powerUps.clear();

        for (Bullet bullet : bullets.getBullets()) {
            bullets.removeBullet(bullet);
        }

        player.delete();
        opponent.delete();
        effectsHUD.delete();
        hud.delete();
        arena.delete();
    }

    private void updateProjectiles() {
        Iterator<Projectile> iterator = projectiles.iterator();

        while (iterator.hasNext()) {
            Projectile projectile = iterator.next();
            projectile.update();

            if (CollisionDetector.collides(projectile, player)) {
                ProjectileType type = projectile.getType();
                sound.playEffect(type.getHitSound());
                sound.playEffect("player_hit");

                player.takeDamage(type.getDamage());
                player.applyEffect(new StatusEffect(type.getEffect(), type.getEffectSeconds()));
                hud.updatePlayerHP(player.getHp());

                projectile.remove();
                iterator.remove();
            } else if (projectile.isOffScreen()) {
                projectile.remove();
                iterator.remove();
            }
        }

        if(--ticksUntilProjectile <= 0) {
            sound.playEffect("obstacle_throwing");
            int projectileCenterX = opponent.getX();
            int projectileCenterY = opponent.getY() + opponent.getHeight() / 2;
            ProjectileType projectileType = ProjectileType.randomProjectile();

            double speedMultiplier = opponentFactory.getCurrentProjectileSpeedMultiplier();

            if (projectileType == ProjectileType.LIGHTNING) {
                beams.add(new LightningBeam(projectileCenterX, projectileCenterY, projectileType, speedMultiplier));
            } else {
                projectiles.add(new Projectile(projectileCenterX, projectileCenterY, projectileType, speedMultiplier));
            }
            ticksUntilProjectile = randomProjectileDelay();
        }
    }

    private int randomProjectileDelay() {
        return MIN_PROJECTILE_DELAY_TICKS + (int) (Math.random() * (MAX_PROJECTILE_DELAY_TICKS - MIN_PROJECTILE_DELAY_TICKS + 1));
    }

    private void updateBeams() {
        Iterator<LightningBeam> iterator = beams.iterator();

        while (iterator.hasNext()) {
            LightningBeam beam = iterator.next();
            beam.update();

            if (beam.isFinished()) {
                iterator.remove();
                continue;
            }

            if (!beam.hasHit() && CollisionDetector.collides(beam, player)) {
                ProjectileType type = beam.getType();
                if (!player.hasEffect(EffectType.SHIELDED)) {
                    beam.markHit();
                    player.takeDamage(type.getDamage());
                    player.applyEffect(new StatusEffect(type.getEffect(), type.getEffectSeconds()));
                    hud.updatePlayerHP(player.getHp());
                }
                sound.playEffect(type.getHitSound());
            }
        }
    }

    private void updateBullets() {
        bullets.update();

        for (Bullet bullet : bullets.getBullets()) {
            if (hitDestructibleProjectile(bullet)) {
                continue;
            }
            if (CollisionDetector.collides(bullet, opponent)) {
                BulletType type = bullet.getType();
                sound.playEffect("enemy_hit");
                opponent.takeDamage(type.getDamage());
                if (type.hasEffect()) {
                    opponent.applyEffect(new StatusEffect(type.getEffect(), type.getEffectSeconds()));
                }
                hud.updateOpponentHP(opponent.getHp(), opponent.getMaxHp());
                bullets.removeBullet(bullet);
            }
        }
    }

    private boolean hitDestructibleProjectile(Bullet bullet) {
        Iterator<Projectile> iterator = projectiles.iterator();

        while (iterator.hasNext()) {
            Projectile projectile = iterator.next();

            if (!projectile.isDestructible() || !CollisionDetector.collides(bullet, projectile)) {
                continue;
            }

            projectile.takeDamage(bullet.getType().getDamage());
            sound.playEffect("rock_hit");
            bullets.removeBullet(bullet);

            if (projectile.isDestroyed()) {
                sound.playEffect("boulder_destroyed");
                projectile.remove();
                iterator.remove();
            }
            return true;
        }
        return false;
    }

    private void updatePowerUps() {
        Iterator<PowerUp> iterator = powerUps.iterator();

        while (iterator.hasNext()) {
            PowerUp powerUp = iterator.next();
            powerUp.move();

            if (CollisionDetector.collides(powerUp, player)) {
                sound.playEffect(powerUp.getType().getSound());
                powerUp.apply(player);
                hud.updatePlayerHP(player.getHp());
                hud.updateOpponentHP(opponent.getHp(), opponent.getMaxHp());
                powerUp.delete();
                iterator.remove();
            } else if (powerUp.isExpired() || powerUp.getX() + powerUp.getWidth() < 0) {
                powerUp.delete();
                iterator.remove();
            }
        }

        if (ticks % POWER_UP_SPAWN_TICKS == 0) {
            spawnPowerUp();
        }
    }

    private void spawnPowerUp() {
        PowerType type = PowerType.randomPower();
        int x = arena.getWidth() - POWER_UP_SPAWN_MARGIN;
        int y = (int) (Math.random() * POWER_UP_MAX_Y);
        powerUps.add(new PowerUp(type, POWER_UP_LIFETIME, x, y));
    }

    private void spawnNextOpponent() {
        opponent.delete();
        opponent = opponentFactory.createNextOpponent();
        hud.updateOpponentHP(opponent.getHp(), opponent.getMaxHp());
    }

    private long getActivePlayMillis() {
        long elapsedNanos = System.nanoTime() - runStartedNanos - pausedDurationNanos;
        return Math.max(0, elapsedNanos / 1_000_000L);
    }
}
