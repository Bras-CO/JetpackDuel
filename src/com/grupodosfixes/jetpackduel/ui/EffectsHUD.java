package com.grupodosfixes.jetpackduel.ui;

import com.codeforall.online.simplegraphics.graphics.Color;
import com.codeforall.online.simplegraphics.graphics.Text;
import com.codeforall.online.simplegraphics.pictures.Picture;
import com.grupodosfixes.jetpackduel.GameConfig;
import com.grupodosfixes.jetpackduel.characters.Character;
import com.grupodosfixes.jetpackduel.characters.Player;
import com.grupodosfixes.jetpackduel.effects.StatusEffect;
import com.grupodosfixes.jetpackduel.objects.Deletable;
import com.grupodosfixes.jetpackduel.types.EffectType;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class EffectsHUD implements Deletable {

    private static final int ENTRY_SPACING = 165;
    private static final int PLAYER_X = 20;
    private static final int BUFF_Y = GameConfig.SCREEN_HEIGHT - 144;
    private static final int DEBUFF_Y = GameConfig.SCREEN_HEIGHT - 74;
    private static final int OPPONENT_X = GameConfig.SCREEN_WIDTH - 210;

    private final Map<String, Entry> buffs = new HashMap<>();
    private final Map<String, Entry> playerDebuffs = new HashMap<>();
    private final Map<String, Entry> opponentDebuffs = new HashMap<>();

    public void update(Player player, Character opponent) {
        List<EffectView> buffViews = new ArrayList<>();
        List<EffectView> playerDebuffViews = new ArrayList<>();
        List<EffectView> opponentDebuffViews = new ArrayList<>();

        for (StatusEffect effect : player.getEffects()) {
            EffectView view = createView(effect);
            if (effect.getEffect().isNegative()) {
                playerDebuffViews.add(view);
            } else {
                buffViews.add(view);
            }
        }

        int flameTicks = player.getFireBulletTicksRemaining();
        if (flameTicks > 0) {
            buffViews.add(new EffectView(
                    "FIRE BULLETS",
                    "Fire Bullets",
                    "images/status_effects/icons/player_bullet_fire.png",
                    flameTicks
            ));
        }

        for (StatusEffect effect : opponent.getEffects()) {
            if (effect.getEffect() == EffectType.ON_FIRE) {
                opponentDebuffViews.add(createView(effect));
            }
        }

        syncEntries(buffs, buffViews, PLAYER_X, BUFF_Y, ENTRY_SPACING);
        syncEntries(playerDebuffs, playerDebuffViews, PLAYER_X, DEBUFF_Y, ENTRY_SPACING);
        syncEntries(opponentDebuffs, opponentDebuffViews, OPPONENT_X, DEBUFF_Y, 0);
    }

    private EffectView createView(StatusEffect effect) {
        switch (effect.getEffect()) {
            case ON_FIRE:
                return new EffectView("ON_FIRE", "On Fire",
                        "images/status_effects/icons/on_fire.png", effect.getTicksRemaining());
            case IMMOBILIZED:
                return new EffectView("IMMOBILIZED", "Immobilized",
                        "images/status_effects/icons/immobilized.png", effect.getTicksRemaining());
            case SHOCKED:
                return new EffectView("SHOCKED", "Shocked",
                        "images/status_effects/icons/shocked.png", effect.getTicksRemaining());
            case SLOWED:
                return new EffectView("SLOWED", "Slowed",
                        "images/status_effects/icons/slowed.png", effect.getTicksRemaining());
            case SHIELDED:
                return new EffectView("SHIELDED", "Shield",
                        "images/status_effects/icons/ornate_shield.png", effect.getTicksRemaining());
            case HASTE:
                return new EffectView("HASTED", "Hasted",
                        "images/status_effects/icons/empowered.png", effect.getTicksRemaining());
            default:
                throw new IllegalArgumentException("Unsupported effect: " + effect.getEffect());
        }
    }

    private void syncEntries(
            Map<String, Entry> entries,
            List<EffectView> views,
            int startX,
            int y,
            int spacing
    ) {
        Set<String> activeKeys = new HashSet<>();

        for (int i = 0; i < views.size(); i++) {
            EffectView view = views.get(i);
            activeKeys.add(view.key);

            Entry entry = entries.get(view.key);
            if (entry == null) {
                entry = new Entry(view);
                entries.put(view.key, entry);
            }

            entry.update(view, startX + i * spacing, y);
        }

        Iterator<Map.Entry<String, Entry>> iterator = entries.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, Entry> entry = iterator.next();
            if (!activeKeys.contains(entry.getKey())) {
                entry.getValue().delete();
                iterator.remove();
            }
        }
    }

    public void bringToFront() {
        bringEntriesToFront(buffs);
        bringEntriesToFront(playerDebuffs);
        bringEntriesToFront(opponentDebuffs);
    }

    private void bringEntriesToFront(Map<String, Entry> entries) {
        for (Entry entry : entries.values()) {
            entry.bringToFront();
        }
    }

    @Override
    public void delete() {
        deleteEntries(buffs);
        deleteEntries(playerDebuffs);
        deleteEntries(opponentDebuffs);
    }

    private void deleteEntries(Map<String, Entry> entries) {
        for (Entry entry : entries.values()) {
            entry.delete();
        }
        entries.clear();
    }

    private static String formatDuration(int ticks) {
        int deciseconds = (ticks * 10 + GameConfig.TICKS_PER_SECOND - 1)
                / GameConfig.TICKS_PER_SECOND;
        return String.format("%02d:%d", deciseconds / 10, deciseconds % 10);
    }

    private static class EffectView {
        private final String key;
        private final String label;
        private final String imagePath;
        private final int ticksRemaining;

        private EffectView(String key, String label, String imagePath, int ticksRemaining) {
            this.key = key;
            this.label = label;
            this.imagePath = imagePath;
            this.ticksRemaining = ticksRemaining;
        }
    }

    private static class Entry implements Deletable {
        private final Picture icon;
        private final Text label;
        private final Text timer;
        private int x;
        private int y;

        private Entry(EffectView view) {
            icon = new Picture(0, 0, view.imagePath);
            label = new Text(icon.getWidth() + 6, 8, view.label);
            timer = new Text(icon.getWidth() + 6, 30, formatDuration(view.ticksRemaining));

            label.setColor(Color.WHITE);
            timer.setColor(Color.WHITE);

            icon.draw();
            label.draw();
            timer.draw();
        }

        private void update(EffectView view, int targetX, int targetY) {
            int deltaX = targetX - x;
            int deltaY = targetY - y;

            icon.translate(deltaX, deltaY);
            label.translate(deltaX, deltaY);
            timer.translate(deltaX, deltaY);

            x = targetX;
            y = targetY;
            timer.setText(formatDuration(view.ticksRemaining));
        }

        private void bringToFront() {
            icon.delete();
            label.delete();
            timer.delete();

            icon.draw();
            label.draw();
            timer.draw();
        }

        @Override
        public void delete() {
            icon.delete();
            label.delete();
            timer.delete();
        }
    }
}
