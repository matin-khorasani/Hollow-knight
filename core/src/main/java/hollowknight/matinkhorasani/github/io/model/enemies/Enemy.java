package hollowknight.matinkhorasani.github.io.model.enemies;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import hollowknight.matinkhorasani.github.io.model.GameConfig;
import hollowknight.matinkhorasani.github.io.model.Knight;

public abstract class Enemy {
    public Vector2 position;
    public Vector2 velocity;
    public Rectangle hitbox;
    public EnemyState state;
    public boolean facingRight;
    private int hp;
    private int maxHp;
    public float hurtTime;
    public float stateTime;
    public final float width;
    public final float height;
    private float stateAnimTime;
    private EnemyState lastState;
    public Enemy(float x, float y, float width, float height, int hp) {
        this.width = width;
        this.height = height;
        this.hp = hp;
        this.maxHp = hp;
        this.position = new Vector2(x, y);
        this.velocity = new Vector2(0, 0);
        this.hitbox = new Rectangle(x, y, width, height);
        this.state = EnemyState.IDLE;
        this.facingRight = true;
    }
    public abstract void updateAI(float delta, Knight knight);
    public void update(float delta, Knight knight) {
        if (state == EnemyState.DEAD) return;
        if (hurtTime > 0) hurtTime -= delta;
        if (stateTime > 0) stateTime -= delta;
        hitbox.setPosition(position.x, position.y);
        updateAI(delta, knight);
        tickStateAnimTime(delta);
    }
    public void tickStateAnimTime(float delta) {
        if (lastState != state) {
            stateAnimTime = 0f;
            lastState = state;
        }
        stateAnimTime += delta;
    }
    public void takeDamage(int amount) {
        hp -= amount;
        if (hp <= 0) {
            state = EnemyState.DEAD;
            hp = 0;
            velocity.set(0, 0);
        }
    }
    public void takeDamage(int amount, float knockbackDir) {
        takeDamage(amount);
        if (state != EnemyState.DEAD) {
            velocity.x = knockbackDir * GameConfig.ENEMY_KNOCKBACK_X;
        }
    }
    public float distance(Knight knight) {
        return Vector2.dst(position.x, position.y , knight.position.x, knight.position.y);
    }
    public boolean isKnightToTheRight(Knight knight) {
        return knight.position.x > position.x;
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }
    public boolean isAlive() {
        return !(state == EnemyState.DEAD);
    }

    public EnemyState getState() {
        return state;
    }
    public float getStateAnimTime() { return stateAnimTime; }
}
