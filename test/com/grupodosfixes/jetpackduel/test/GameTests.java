package com.grupodosfixes.jetpackduel.test;

import com.grupodosfixes.jetpackduel.ScoreManager;
import com.grupodosfixes.jetpackduel.characters.Player;
import com.grupodosfixes.jetpackduel.objects.CollisionDetector;

public class GameTests {
    public static void main(String[] args) {
        testCollisionDetector();
        testTakeDamageNeverBellowZero();
        testHealNeverAboveMax();
        testScoreManagerReset();
        testScoreManagerAddKill();
        System.exit(0);
    }

    private static void check(String name, boolean passed) {
        System.out.println((passed ? "PASS" : "FAIL") + name);
    }

    private static void testScoreManagerReset() {
        ScoreManager score = new ScoreManager();
        score.addKill();
        score.addKill();
        score.updateHighScore();
        score.reset();
        check(" reset keeps high score" , score.getKills() == 0 && score.getHighScore() == 2);
    }

    private static void testCollisionDetector() {
        FakeRectangles a = new FakeRectangles(0, 0, 50, 50);
        FakeRectangles b = new FakeRectangles(25, 25, 50, 50);
        FakeRectangles c = new FakeRectangles(200, 200, 50, 50);

        check(" collides when overlapping", CollisionDetector.collides(a, b));
        check(" no collision when apart", !CollisionDetector.collides(a, c));
    }

    private static void testTakeDamageNeverBellowZero() {
        Player player = new Player(100, 100, 90, 80, 0, 720);

        player.takeDamage(500);

        check(" takeDamage never goes below 0", player.getHp() == 0);
    }

    private static void testHealNeverAboveMax() {
        Player player = new Player(100, 100, 90, 80, 0, 720);

        player.takeDamage(10);
        player.heal(50);

        check(" heal never goes above max HP", player.getHp() == player.getMaxHp());
    }

    private static void testScoreManagerAddKill() {
        ScoreManager score = new ScoreManager();
        score.addKill();
        score.addKill();
        check(" addKill adds one kill each time", score.getKills() == 2);
    }
}
