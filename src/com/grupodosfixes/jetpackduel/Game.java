package com.grupodosfixes.jetpackduel;

import com.codeforall.online.simplegraphics.pictures.Picture;
import com.codeforall.online.simplegraphics.graphics.Canvas;
import com.grupodosfixes.jetpackduel.characters.Opponent;
import com.grupodosfixes.jetpackduel.characters.OpponentFactory;
import com.grupodosfixes.jetpackduel.characters.Player;
import com.grupodosfixes.jetpackduel.effects.StatusEffect;
import com.grupodosfixes.jetpackduel.input.GameKeyboard;
import com.grupodosfixes.jetpackduel.input.GameMouse;
import com.grupodosfixes.jetpackduel.objects.*;
import com.grupodosfixes.jetpackduel.states.MenuState;
import com.grupodosfixes.jetpackduel.states.State;
import com.grupodosfixes.jetpackduel.types.GameState;
import com.grupodosfixes.jetpackduel.types.PowerType;
import com.grupodosfixes.jetpackduel.types.ProjectileType;
import com.grupodosfixes.jetpackduel.ui.Arena;
import com.grupodosfixes.jetpackduel.ui.HUD;
import com.grupodosfixes.jetpackduel.ui.SoundManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Game {
    private Arena arena;
    private HUD hud;
    private GameState state;
    private Player player;
    private Opponent opponent;
    private OpponentFactory opponentFactory;
    private GameKeyboard keyboard;
    private int ticks;
    private Picture menuScreen;
    private Picture victoryScreen;
    private Picture gameoverScreen;
    private SoundManager sound;
    private ScoreManager score;
    private State currentState;


    private static final int PLAYER_X = 100;
    private static final int PLAYER_WIDTH = 90;
    private static final int PLAYER_HEIGHT = 80;
    private static final int PLAYER_SPEED = 0;

    private static final int OPPONENT_WIDTH = 109;
    private static final int OPPONENT_HEIGHT = 100;
    private static final int OPPONENT_SPEED = 5;

    private final List<Projectile> projectiles = new ArrayList<>();
    private final List<LightningBeam> beams = new ArrayList<>();
    private int ticksUntilProjectile;
    private static final int MIN_PROJECTILE_DELAY_TICKS = 25;
    private static final int MAX_PROJECTILE_DELAY_TICKS = 75;

    private BulletManager bullets;
    private GameMouse mouse;
    private static final int BULLET_DAMAGE = 2;
    private static final int POWER_UP_SPAWN_TICKS = 300;
    private static final int POWER_UP_LIFETIME = 300;
    private static final int POWER_UP_SPAWN_MARGIN = 100;
    private static final int POWER_UP_MAX_Y = 575;
    private final List<PowerUp> powerUps = new ArrayList<>();
    private Timer gameTimer;

    public void init() {
        sound = new SoundManager();
        Canvas.setMaxY(GameConfig.SCREEN_HEIGHT);
        Canvas.setMaxX(GameConfig.SCREEN_WIDTH);
        /*this.arena = new Arena();*/
        /*this.player = new Player(PLAYER_X, arena.getHeight()/2 - PLAYER_HEIGHT/2, PLAYER_WIDTH, PLAYER_HEIGHT, PLAYER_SPEED, arena.getHeight());*/
        /*int opponentX = arena.getWidth() - OPPONENT_WIDTH - 100;
        int opponentY = arena.getHeight() - OPPONENT_HEIGHT - 100;
        int opponentMaxY = Math.min(arena.getHeight() - OPPONENT_HEIGHT, GameConfig.FLOOR_Y);
        this.opponentFactory = new OpponentFactory(opponentX, opponentY, OPPONENT_WIDTH, OPPONENT_HEIGHT, OPPONENT_SPEED, 0, opponentMaxY);
        this.opponent = opponentFactory.createNextOpponent();*/
        this.keyboard = new GameKeyboard();
        /*this.hud = new HUD();*/
        keyboard.init();
        /*this.bullets = new BulletManager(arena.getWidth());
        this.mouse = new GameMouse(player, bullets, sound);
        mouse.init();
        ticksUntilProjectile = 0;
        menuScreen = new Picture(0,0,"images/backgrounds/menu_screen.png");
        menuScreen.draw();
        state = GameState.MENU;*/
        score = new ScoreManager();

        for (Frame frame : Frame.getFrames()) {
            frame.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent e) {
                    System.exit(0);
                }
            });
        }

    }

    public void start() {
        /*sound.playMusicOnce("menu_soundtrack");

        gameTimer = new Timer(GameConfig.TICK_MS, event -> {
            if (state == GameState.MENU) {
                if (keyboard.isSpaceHeld()) {
                    mouse.setEnabled(true);
                    sound.playEffect("menu_click_sound");
                    menuScreen.delete();
                    state = GameState.PLAYING;
                    sound.playMusic("game_soundtrack", 82);
                }
                return;
            }

            if(state == GameState.PLAYING) {
                update();

                if(state == GameState.GAME_OVER) {
                    gameTimer.stop();
                }
            } else {
                gameTimer.stop();
            }
        });

        gameTimer.start();*/

        currentState = new MenuState(this);
        currentState.enter();

        gameTimer = new Timer(GameConfig.TICK_MS, event -> {
            State next = currentState.update();

            if (next != currentState) {
                currentState.exit();
                currentState = next;
                currentState.enter();
            }
        });

        gameTimer.start();
    }

    public void update() {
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
        if (player.isDead()) {
            gameOver("Opponent");
            return;
        }
        player.update();
        opponent.update();
        updateBullets();
        updateProjectiles();
        updateBeams();
        updatePowerUps();

        if (opponent.isDead()) {
            spawnNextOpponent();
        }
    }

    public void gameOver(String winner) {
        mouse.setEnabled(false);
        if (state == GameState.GAME_OVER) {
            return;
        }
        state = GameState.GAME_OVER;
        if (winner.equals("Player")) {
            sound.playMusicOnce("victory");
            victoryScreen = new Picture(0,0,"images/backgrounds/victory_screen.png");
            victoryScreen.draw();
        } else if (winner.equals("Opponent")) {
            sound.playMusicOnce("game_over_sad_face");
            gameoverScreen = new Picture(0,0,"images/backgrounds/game_over.png");
            gameoverScreen.draw();
        }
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

                if (player.isDead()) {
                    gameOver("Opponent");
                    return;
                }
            } else if (projectile.isOffScreen()) {
                projectile.remove();
                iterator.remove();
            }
        }

        if (--ticksUntilProjectile <= 0) {
            sound.playEffect("obstacle_throwing");
            int projectileCenterX = opponent.getX();
            int projectileCenterY = opponent.getY() + opponent.getHeight() / 2;
            ProjectileType projectileType = ProjectileType.randomProjectile();

            if (projectileType == ProjectileType.LIGHTNING) {
                beams.add(new LightningBeam(projectileCenterX, projectileCenterY, projectileType));
            } else {
                double projectileSpeed = projectileType.getSpeed() * opponentFactory.getCurrentProjectileSpeedMultiplier();
                projectiles.add(new Projectile(projectileCenterX, projectileCenterY, projectileType, projectileSpeed));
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

            // damage only once per beam, even though the line stays on screen for a while
            if (!beam.hasHit() && CollisionDetector.collides(beam, player)) {
                beam.markHit();
                ProjectileType type = beam.getType();
                sound.playEffect(type.getHitSound());
                sound.playEffect("player_hit");

                player.takeDamage(type.getDamage());
                player.applyEffect(new StatusEffect(type.getEffect(), type.getEffectSeconds()));
                hud.updatePlayerHP(player.getHp());

                if (player.isDead()) {
                    gameOver("Opponent");
                    return;
                }
            }
        }
    }

    private void updateBullets() {
        bullets.update();

        for (Bullet bullet : bullets.getBullets()) {
            if(hitDestructibleProjectile(bullet)){
                continue;
            }
            if (CollisionDetector.collides(bullet, opponent)) {
                sound.playEffect("enemy_hit");
                opponent.takeDamage(BULLET_DAMAGE);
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

            projectile.takeDamage(BULLET_DAMAGE);
            bullets.removeBullet(bullet);

            if (projectile.isDestroyed()) {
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
                powerUp.apply(player, opponent);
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

    public GameKeyboard getKeyboard() {
        return keyboard;
    }

    public SoundManager getSound() {
        return sound;
    }

    public ScoreManager getScore() {
        return score;
    }
}
