package hollowknight.matinkhorasani.github.io.model;

import com.badlogic.gdx.math.Rectangle;

public class HowlingWraiths {
    public Rectangle hitbox;
    private boolean active;
    private float elapsedTime;
    private int damageTicksRemaining;
    private float tickTimer;
    public HowlingWraiths(float knightX, float knightY) {
        hitbox = new Rectangle(
            knightX - GameConfig.HOWLING_WRAITHS_WIDTH / 2f, knightY + GameConfig.KNIGHT_HEIGHT,
            GameConfig.HOWLING_WRAITHS_WIDTH, GameConfig.HOWLING_WRAITHS_HEIGHT);
        active = true;
        damageTicksRemaining = 3;
        tickTimer = GameConfig.HOWLING_WRAITHS_TICK_INTERVAL;
        elapsedTime = 0f;
    }
    public void update(float delta) {
        if (!active) return;
        tickTimer -= delta;
        elapsedTime += delta;
    }
    public boolean shouldDealDamage() {
        if (!active) return false;
        if (tickTimer <= 0) {
            tickTimer = GameConfig.HOWLING_WRAITHS_TICK_INTERVAL;
            damageTicksRemaining--;
            if (damageTicksRemaining <= 0) active = false;
            return true;
        }
        return false;
    }
    public boolean isActive() {
        return active;
    }
    public float getElapsedTime() {
        return elapsedTime;
    }
}
