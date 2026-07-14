package hollowknight.matinkhorasani.github.io.utils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.utils.ObjectMap;
import hollowknight.matinkhorasani.github.io.model.GameState;
import hollowknight.matinkhorasani.github.io.model.SfxType;

public class AudioManager {
    private static final float MAX_VOLUME = 0.6f;
    private static final float FADE_SPEED = 0.5f;
    private static AudioManager instance; // استفاده از پترن سینگلتون
    private Music currentBgm;
    private String currentBgmPath;

    private Music incomingBgm;
    private String incomingBgmPath;

    private boolean fadingOut = false;
    private boolean fadingIn = false;

    private float volumeMultiplier = 1f;
    private boolean musicMuted = false;
    private boolean sfxMuted = false;

    private final ObjectMap<SfxType, Sound> sfxCache = new ObjectMap<>();

    private AudioManager() {
    }

    public static AudioManager getInstance() {
        if (instance == null) {
            instance = new AudioManager();
        }
        return instance;
    }

    public void update(float delta) {
        float target = MAX_VOLUME * volumeMultiplier;
        if (fadingOut && currentBgm != null) {
            float vol = currentBgm.getVolume() - FADE_SPEED * delta;
            if (vol <= 0f) {
                currentBgm.stop();
                currentBgm.dispose();
                currentBgm = incomingBgm;
                currentBgmPath = incomingBgmPath;
                incomingBgm = null;
                incomingBgmPath = null;
                fadingOut = false;
                if (currentBgm != null) {
                    currentBgm.setVolume(0f);
                    if (!musicMuted) currentBgm.play();
                    fadingIn = true;
                }
            } else {
                currentBgm.setVolume(vol);
            }
        } else if (fadingIn && currentBgm != null) {
            float vol = currentBgm.getVolume() + FADE_SPEED * delta;
            if (vol >= target) {
                currentBgm.setVolume(target);
                fadingIn = false;
            } else {
                currentBgm.setVolume(vol);
            }
        } else if (currentBgm != null) {
            currentBgm.setVolume(musicMuted ? 0f : target);
        }
    }

    public void changeBgm(String musicPath) {
        if (musicPath == null || musicPath.isBlank()) return;
        if (musicPath.equals(currentBgmPath)) return;

        Music newMusic = Gdx.audio.newMusic(Gdx.files.internal(musicPath));
        newMusic.setLooping(true);

        if (currentBgm == null) {
            currentBgm = newMusic;
            currentBgmPath = musicPath;
            currentBgm.setVolume(0f);
            if (!musicMuted) currentBgm.play();
            fadingIn = true;
        } else {
            if (incomingBgm != null) {
                incomingBgm.dispose();
            }
            incomingBgm = newMusic;
            incomingBgmPath = musicPath;
            fadingOut = true;
        }
    }

    public void playSfx(SfxType type) {
        if (sfxMuted) return;
        Sound sound = sfxCache.get(type);
        if (sound == null) {
            sound = Gdx.audio.newSound(Gdx.files.internal(type.getFileName()));
            sfxCache.put(type, sound);
        }
        sound.play(1f * volumeMultiplier);
    }

    public void setVolumeMultiplier(float multiplier) {
        this.volumeMultiplier = Math.max(0f, Math.min(1f, multiplier));
    }

    public void setMusicMuted(boolean muted) {
        this.musicMuted = muted;
        if (currentBgm != null) {
            if (muted) {
                currentBgm.pause();
            } else if (!fadingIn && !fadingOut) {
                currentBgm.setVolume(MAX_VOLUME * volumeMultiplier);
                currentBgm.play();
            }
        }
    }

    public void setSfxMuted(boolean muted) {
        this.sfxMuted = muted;
    }

    public void dispose() {
        if (currentBgm != null) currentBgm.dispose();
        if (incomingBgm != null) incomingBgm.dispose();
        for (Sound sound : sfxCache.values()) {
            sound.dispose();
        }
        sfxCache.clear();
    }
}

