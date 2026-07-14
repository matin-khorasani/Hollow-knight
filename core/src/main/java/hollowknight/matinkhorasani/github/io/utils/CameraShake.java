package hollowknight.matinkhorasani.github.io.utils;

import com.badlogic.gdx.math.MathUtils;

public class CameraShake {
    private static CameraShake instance;
    private float duration;
    private float timeRemaining;
    private float magnitude;
    private float offsetX;
    private float offsetY;
    private CameraShake() {
    }
    public static CameraShake getInstance() {
        if (instance == null) {
            instance = new CameraShake();
        }
        return instance;
    }
    public void trigger(float durationSeconds, float magnitudePixels) {
        if (timeRemaining > 0 && magnitudePixels <= magnitude) return;
        this.duration = durationSeconds;
        this.timeRemaining = durationSeconds;
        this.magnitude = magnitudePixels;
    }
    public void update(float delta) {
        if (timeRemaining <= 0) {
            offsetX = 0;
            offsetY = 0;
            return;
        }
        timeRemaining -= delta;
        float falloff = Math.max(timeRemaining / duration, 0f);
        float currentMagnitude = magnitude * falloff;
        offsetX = MathUtils.random(-currentMagnitude, currentMagnitude);
        offsetY = MathUtils.random(-currentMagnitude, currentMagnitude);
        if (timeRemaining <= 0) {
            offsetX = 0;
            offsetY = 0;
        }
    }

    public float getOffsetX() {
        return offsetX;
    }

    public float getOffsetY() {
        return offsetY;
    }
    public void shakeOnDamage() {
        trigger(0.25f, 8f);
    }

    public void shakeOnFocus() {
        trigger(0.15f, 3f);
    }

    public void shakeOnSpell() {
        trigger(0.3f, 6f);
    }
}
