package hollowknight.matinkhorasani.github.io.utils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import hollowknight.matinkhorasani.github.io.model.Language;

public class SettingsManager {
    private static final String PREFS_NAME = "hollowknight-settings";
    private static final float DEFAULT_BRIGHTNESS = 1f; // 0 = تاریک کامل، 1 = روشنایی عادی

    private static SettingsManager instance;

    private final Preferences prefs;

    private float musicVolume;
    private boolean musicMuted;
    private boolean sfxMuted;
    private float brightness;
    private Language language;

    private SettingsManager() {
        prefs = Gdx.app.getPreferences(PREFS_NAME);
        load();
        applyToAudioManager();
    }

    public static SettingsManager getInstance() {
        if (instance == null) {
            instance = new SettingsManager();
        }
        return instance;
    }

    private void load() {
        musicVolume = prefs.getFloat("musicVolume", 1f);
        musicMuted = prefs.getBoolean("musicMuted", false);
        sfxMuted = prefs.getBoolean("sfxMuted", false);
        brightness = prefs.getFloat("brightness", DEFAULT_BRIGHTNESS);
        String langName = prefs.getString("language", Language.ENGLISH.name());
        try {
            language = Language.valueOf(langName);
        } catch (IllegalArgumentException e) {
            language = Language.ENGLISH;
        }
    }

    private void save() {
        prefs.putFloat("musicVolume", musicVolume);
        prefs.putBoolean("musicMuted", musicMuted);
        prefs.putBoolean("sfxMuted", sfxMuted);
        prefs.putFloat("brightness", brightness);
        prefs.putString("language", language.name());
        prefs.flush();
    }

    private void applyToAudioManager() {
        AudioManager audio = AudioManager.getInstance();
        audio.setVolumeMultiplier(musicVolume);
        audio.setMusicMuted(musicMuted);
        audio.setSfxMuted(sfxMuted);
    }

    public float getMusicVolume() {
        return musicVolume;
    }

    public void setMusicVolume(float value) {
        musicVolume = Math.max(0f, Math.min(1f, value));
        AudioManager.getInstance().setVolumeMultiplier(musicVolume);
        save();
    }

    public boolean isMusicMuted() {
        return musicMuted;
    }

    public void setMusicMuted(boolean muted) {
        musicMuted = muted;
        AudioManager.getInstance().setMusicMuted(muted);
        save();
    }

    public boolean isSfxMuted() {
        return sfxMuted;
    }

    public void setSfxMuted(boolean muted) {
        sfxMuted = muted;
        AudioManager.getInstance().setSfxMuted(muted);
        save();
    }

    public float getBrightness() {
        return brightness;
    }

    public void setBrightness(float value) {
        brightness = Math.max(0f, Math.min(1f, value));
        save();
    }

    public Language getLanguage() {
        return language;
    }

    public void setLanguage(Language language) {
        this.language = language;
        save();
    }

    public void resetAudioDefaults() {
        setMusicVolume(1f);
        setMusicMuted(false);
        setSfxMuted(false);
    }
}
