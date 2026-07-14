package hollowknight.matinkhorasani.github.io.model.enemies;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import hollowknight.matinkhorasani.github.io.model.GameConfig;
import hollowknight.matinkhorasani.github.io.model.Knight;
import hollowknight.matinkhorasani.github.io.model.SfxType;
import hollowknight.matinkhorasani.github.io.utils.AudioManager;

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
    private float knockbackTimer = 0f;
    private float invincibilityTimer = 0f;
    private boolean landed = false;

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
        if (state == EnemyState.DEAD) {
            applyDeathGravity(delta);
            return;
        }
        if (knockbackTimer > 0) {
            knockbackTimer -= delta;
            if (knockbackTimer <= 0) {
                velocity.x = 0;
            }
        }
        if (hurtTime > 0) hurtTime -= delta;
        if (stateTime > 0) stateTime -= delta;
        hitbox.setPosition(position.x, position.y);
        updateAI(delta, knight);
        tickStateAnimTime(delta);
        if (invincibilityTimer > 0) invincibilityTimer -= delta;
    }

    public void tickStateAnimTime(float delta) {
        if (lastState != state) {
            stateAnimTime = 0f;
            lastState = state;
        }
        stateAnimTime += delta;
    }

    public void takeDamage(int amount) {
        if (isInvincible()) return;
        AudioManager.getInstance().playSfx(SfxType.DAMAGE);
        hp -= amount;
        invincibilityTimer = 0.0f; // برای اینکه اسپل دمیج بینهایت نداشته باشه
        if (hp <= 0) {
            state = EnemyState.DEAD;
            hp = 0;
            velocity.set(0, 0);
        }
    }

    public void takeDamage(int amount, float knockbackDir) {
        if (isInvincible()) return;
        takeDamage(amount);
        if (state != EnemyState.DEAD) {
            velocity.x = knockbackDir * GameConfig.ENEMY_KNOCKBACK_X;
            knockbackTimer = 1.4f;
            if (this instanceof HuskHornhead) {
                state = EnemyState.PATROLLING;
                ((HuskHornhead) this).resetStateTime();
            }
        }
        else velocity.x = knockbackDir * GameConfig.ENEMY_DEATH_KNOCKBACK_X;
    }

    /**
     * Heavy Blow: نسخه‌ای که یک ضریب اضافه هم می‌گیره تا نیروی ناک‌بک رو بیشتر کنه.
     * وقتی Heavy Blow equip نباشه knockbackMultiplier همیشه ۱ هست، پس رفتار دقیقاً
     * مثل takeDamage(amount, knockbackDir) معمولیه.
     */
    public void takeDamage(int amount, float knockbackDir, float knockbackMultiplier) {
        if (isInvincible()) return;
        takeDamage(amount);
        if (state != EnemyState.DEAD) {
            velocity.x = knockbackDir * GameConfig.ENEMY_KNOCKBACK_X * knockbackMultiplier;
            knockbackTimer = 1.4f;
            if (this instanceof HuskHornhead) {
                state = EnemyState.PATROLLING;
                ((HuskHornhead) this).resetStateTime();
            }
        }
        else velocity.x = knockbackDir * GameConfig.ENEMY_DEATH_KNOCKBACK_X;
    }

    public float distance(Knight knight) {
        return Vector2.dst(position.x, position.y, knight.position.x, knight.position.y);
    }
    public void resolveGroundCollision(Array<Rectangle> platforms) {
        if (landed) return;
        for (Rectangle platform : platforms) {
            if (!hitbox.overlaps(platform)) continue;
            position.y = platform.y + platform.height;
            hitbox.setPosition(position.x, position.y);
            velocity.set(0, 0);
            landed = true;
            return;
        }
    }
    private void applyDeathGravity(float delta) {
        if (landed) return;
        velocity.y += GameConfig.GRAVITY * delta;
        if (velocity.y < GameConfig.MAX_FALL_SPEED) velocity.y = GameConfig.MAX_FALL_SPEED;
        position.x += velocity.x * delta;
        position.y += velocity.y * delta;
        hitbox.setPosition(position.x, position.y);
    }
    public boolean isLanded() {
        return landed;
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

    public float getStateAnimTime() {
        return stateAnimTime;
    }

    public boolean isInKnockback() {
        return knockbackTimer > 0;
    }

    public boolean isInvincible() {
        return invincibilityTimer > 0;
    }
}
