package hollowknight.matinkhorasani.github.io.model.enemies;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import hollowknight.matinkhorasani.github.io.model.GameConfig;

public class Projectile {
    public Vector2 position;
    public Vector2 velocity;
    public Rectangle hitbox;
    public Vector2 target;
    private boolean active;

    public Projectile(float startX, float startY, Vector2 target) {
        this.position = new Vector2(startX, startY);
        this.target = new Vector2(target);
        this.hitbox = new Rectangle(startX, startY, GameConfig.PROJECTILE_SIZE, GameConfig.PROJECTILE_SIZE);
        active = true;
        Vector2 direction = new Vector2(target.x - startX, target.y - startY).nor();
        this.velocity = new Vector2(direction.x * GameConfig.PROJECTILE_SPEED
        , direction.y * GameConfig.PROJECTILE_SPEED);
    }
    public void update(float delta) {
        if (!active) return;
        position.x = velocity.x * delta;
        position.y = velocity.y * delta;
        hitbox.setPosition(position.x , position.y);
        if (position.dst(target) < GameConfig.PROJECTILE_ARRIVAL_THRESHOLD) active = false;
    }
    public void deActive() {
        this.active = false;
    }
    public boolean isActive() {
        return active;
    }
}
