package hollowknight.matinkhorasani.github.io.model;

import com.badlogic.gdx.math.Rectangle;

public class BreakableWall {
    public static final int MAX_HITS = 3;
    public static final float CRUMBLE_ANIM_DURATION = 0.5f;
    private final Rectangle bounds;
    private final Rectangle secretAreaBounds;
    private final float rotationDegrees;
    private final boolean flippedHorizontally;
    private int hitsTaken;
    private boolean destroyed;
    private float hitFlashTimer;
    private float crumbleAnimTimer;

    public BreakableWall(Rectangle bounds, Rectangle secretAreaBounds) {
        this(bounds, secretAreaBounds, 0f, false);
    }

    public BreakableWall(Rectangle bounds, Rectangle secretAreaBounds, float rotationDegrees, boolean flippedHorizontally) {
        this.bounds = bounds;
        this.secretAreaBounds = secretAreaBounds;
        this.rotationDegrees = rotationDegrees;
        this.flippedHorizontally = flippedHorizontally;
    }

    public boolean hit() {
        if (destroyed) return false;
        hitsTaken++;
        hitFlashTimer = 0.2f;
        if (hitsTaken >= MAX_HITS) {
            destroyed = true;
            crumbleAnimTimer = 0f;
            return true;
        }
        return false;
    }

    public void update(float delta) {
        if (hitFlashTimer > 0) hitFlashTimer -= delta;
        if (destroyed) crumbleAnimTimer += delta;
    }

    public Rectangle getBounds() {
        return bounds;
    }

    public Rectangle getSecretAreaBounds() {
        return secretAreaBounds;
    }

    public float getRotationDegrees() {
        return rotationDegrees;
    }

    public boolean isFlippedHorizontally() {
        return flippedHorizontally;
    }

    public int getHitsTaken() {
        return hitsTaken;
    }

    public boolean isDestroyed() {
        return destroyed;
    }

    public boolean isShowingHitFlash() {
        return hitFlashTimer > 0;
    }

    public float getCrumbleAnimTimer() {
        return crumbleAnimTimer;
    }

    public boolean isCrumbleAnimDone() {
        return destroyed && crumbleAnimTimer >= CRUMBLE_ANIM_DURATION;
    }

    public int getCrackFrameIndex() {
        return hitsTaken >= 2 ? 1 : 0;
    }
}
