package com.grupodosfixes.jetpackduel.ui;

import javax.sound.sampled.*;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class SoundManager {

    private Clip music;
    private int musicLevel = 10;
    private int effectsLevel = 10;
    private String currentTrack;
    private boolean isLooping = false;

    private Map<String, Clip> sounds = new HashMap<>();

    public void pauseMusic() {
        if (music != null) {
            music.stop();
        }
    }

    public void resumeMusic() {
        if (music != null) {
            if (isLooping) {
                music.loop(Clip.LOOP_CONTINUOUSLY);
            }
            else  {
                music.stop();
            }
        }
    }

    private void applyVolume(Clip clip, int level) {
        if (clip == null || !clip.isControlSupported(FloatControl.Type.MASTER_GAIN)) {
            return;
        }
        FloatControl gain = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
        if (level == 0) {
            gain.setValue(gain.getMinimum());
        }
        else {
            gain.setValue((float) (20 * Math.log10(level / 10.0)));
        }

    }

    public void setMusicVolume(int musicLevel) {
        if (musicLevel >= 10) {
            musicLevel = 10;
        }
        if (musicLevel <= 0) {
            musicLevel = 0;
        }
        this.musicLevel = musicLevel;
        applyVolume(music, musicLevel);
    }

    public void setEffectsVolume(int effectsLevel) {
        if (effectsLevel >= 10) {
            effectsLevel = 10;
        }
        if (effectsLevel <= 0) {
            effectsLevel = 0;
        }
        this.effectsLevel = effectsLevel;
        for (Clip sound : sounds.values()) {
            applyVolume(sound, effectsLevel);

        }
    }

    public int getMusicLevel() {
        return musicLevel;
    }

    public int getEffectsLevel() {
        return effectsLevel;
    }

    private Clip loadClip(String path) {
        URL url = getClass().getResource(path);
        if (url == null) {
            System.out.println("Sound not found: " + path);
            return null;
        }

    try {
            AudioInputStream audioInput = AudioSystem.getAudioInputStream(url);
            Clip clip = AudioSystem.getClip();
            clip.open(audioInput);
            return clip;
        } catch (Exception e) {
            System.out.println("Could not load sound: " + path);
            return null;
        }

    }

    public SoundManager() {
        loadEffect("armor_power_up_player");
        loadEffect("boulder_hit_opponent");
        loadEffect("bullet_firing_player");
        loadEffect("flame_hit_player_opponent");
        loadEffect("health_heart");
        loadEffect("ice_ball_hit");
        loadEffect("jetpack");
        loadEffect("lightning_opponent");
        loadEffect("menu_click_sound");
        loadEffect("obstacle_throwing");
        loadEffect("player_hit");
        loadEffect("enemy_hit");
        loadEffect("menu_selecting");
        loadEffect("new_opponent_spawn");
        loadEffect("rock_hit");
        loadEffect("boulder_destroyed");

    }

    private void loadEffect(String name) {
        sounds.put(name, loadClip("/sounds/effects/" + name + ".wav"));
    }

    public void playEffect(String name) {
        Clip clip = sounds.get(name);
        if (clip == null) {
            return;
        }
        clip.stop();
        clip.setFramePosition(0);
        clip.start();
    }

    public void loopEffect(String name) {
        Clip clip = sounds.get(name);
        if (clip == null || clip.isRunning()) {
            return;
        }
        clip.setFramePosition(0);
        clip.loop(Clip.LOOP_CONTINUOUSLY);
    }

    public void stopEffect(String name) {
        Clip clip = sounds.get(name);
        if (clip != null) {
            clip.stop();
        }
    }
    public void playMusic(String fileName, double loopStartSeconds) {
        stopMusic();
        music = loadClip("/sounds/music/" + fileName + ".wav");
        if (music == null) {
            return;
        }
        currentTrack = fileName;
        applyVolume(music, musicLevel);
        int startFrame = (int) (loopStartSeconds * music.getFormat().getFrameRate());
        music.setLoopPoints(startFrame, -1);
        music.loop(Clip.LOOP_CONTINUOUSLY);
        isLooping = true;
    }

    public void playMusicOnce(String fileName) {
        stopMusic();
        music = loadClip("/sounds/music/" + fileName + ".wav");
        if (music == null) {
            return;
        }
        currentTrack = fileName;
        applyVolume(music, musicLevel);
        music.start();
        isLooping = false;

    }

    public void stopMusic() {
        if (music != null) {
            currentTrack = null;
            music.stop();
            music.close();
            music = null;
        }
    }

    public void stopAll() {
        stopMusic();
        for (Clip clip : sounds.values()) {
            if (clip != null) {
                clip.stop();
            }
        }
    }

    public boolean isMusicPlaying(String fileName) {
        if (music != null && music.isRunning() && fileName.equals(currentTrack)) {
            return true;
        }
        return false;
    }
}
