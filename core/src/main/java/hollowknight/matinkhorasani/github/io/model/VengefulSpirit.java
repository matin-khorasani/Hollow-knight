package hollowknight.matinkhorasani.github.io.model;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public class VengefulSpirit {
    public Vector2 position;
    public Vector2 velocity;
    public Rectangle hitbox;
    private boolean  active;
    private float elapsedTime;
    public VengefulSpirit(float startX, float startY, boolean facingRight) {
        position = new Vector2(startX, startY);
        hitbox = new Rectangle(startX, startY, GameConfig.VENGEFUL_SPIRIT_WIDTH,
            GameConfig.VENGEFUL_SPIRIT_HEIGHT);
        active = true;
        float speed;
        if (facingRight) speed = GameConfig.VENGEFUL_SPIRIT_SPEED;
        else speed = -GameConfig.VENGEFUL_SPIRIT_SPEED;
        velocity = new Vector2(speed, 0);
        elapsedTime = 0f;
    }
    public void update(float delta) {
        if (!active) return;
        position.x += velocity.x * delta;
        hitbox.setPosition(position.x, position.y);
        elapsedTime += delta;
    }
    public void deactivate() {
        active = false;
    }
    public boolean isActive() {
        return active;
    }
    public float getElapsedTime() {
        return elapsedTime;
    }
}
