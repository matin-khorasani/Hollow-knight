package hollowknight.matinkhorasani.github.io.model;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import hollowknight.matinkhorasani.github.io.utils.AudioManager;
import hollowknight.matinkhorasani.github.io.utils.CameraShake;

public class Knight {
    public Vector2 position;
    public Vector2 velocity;
    public Rectangle hitbox;

    private KnightState state;
    private boolean facingRight;
    private boolean onGround;
    private boolean canDoubleJump;
    private boolean canDash;
    private Vector2 lastSafePosition;

    private float dashTimer;
    private float dashCooldownTimer;
    private float attackCooldownTimer;
    private float focusTimer;
    private float invincibilityTimer;
    private float hurtLockTimer;
    private float jumpHoldTimer;
    private boolean isJumpHeld;
    private AttackDirection attackDirection;
    private float stateAnimTime;

    private int masks;
    private int soul;
    private boolean emergencyHealCheatEnabled = false;

    private final CharmInventory charms = new CharmInventory();

    public CharmInventory getCharms() {
        return charms;
    }

    public Knight(float startX, float startY) {
        position = new Vector2(startX, startY);
        velocity = new Vector2(0, 0);
        hitbox = new Rectangle(startX, startY, GameConfig.KNIGHT_WIDTH, GameConfig.KNIGHT_HEIGHT);
        masks = GameConfig.MAX_MASKS;
        soul = 0;
        state = KnightState.IDLE;
        facingRight = true;
        onGround = false;
        canDoubleJump = false;
        canDash = true;
        lastSafePosition = new Vector2(startX, startY);
    }

    private boolean canAct() {
        return state != KnightState.DEAD
            && state != KnightState.FOCUSING
            && !(state == KnightState.HURT && hurtLockTimer > 0)
            && !(state == KnightState.DASHING && dashTimer > 0);
    }

    private void refreshState() {
        if (!canAct()) return;
        if (state == KnightState.ATTACKING) return;
        if (!onGround) {
            if (velocity.y <= 0) state = KnightState.FALLING;
        } else {
            if (Math.abs(velocity.x) > 5f) state = KnightState.RUNNING;
            else state = KnightState.IDLE;
        }
    }

    public void update(float delta) {
        if (dashTimer > 0) dashTimer -= delta;
        if (dashCooldownTimer > 0) dashCooldownTimer -= delta;
        if (attackCooldownTimer > 0) attackCooldownTimer -= delta;
        if (focusTimer > 0) focusTimer -= delta;
        if (invincibilityTimer > 0) invincibilityTimer -= delta;
        if (hurtLockTimer > 0) hurtLockTimer -= delta;
        if (jumpHoldTimer > 0) jumpHoldTimer -= delta;
        hitbox.setPosition(position.x, position.y);
        refreshState();
        if (state == KnightState.ATTACKING) {
            if (attackCooldownTimer <= 0) {
                setState(KnightState.IDLE);
            }
        }
    }

    public void moveLeft() {
        if (!canAct()) return;
        velocity.x = -GameConfig.MOVE_SPEED;
        facingRight = false;
    }

    public void moveRight() {
        if (!canAct()) return;
        velocity.x = GameConfig.MOVE_SPEED;
        facingRight = true;
    }

    public void stopHorizontal() {
        if (!canAct()) return;
        velocity.x = 0;
    }

    public boolean jump() {
        if (!canAct()) return false;
        if (!onGround) return false;

        velocity.y = GameConfig.JUMP_FORCE;
        onGround = false;
        canDoubleJump = true;
        jumpHoldTimer = GameConfig.JUMP_HOLD_DURATION;
        isJumpHeld = true;
        state = KnightState.JUMPING;
        return true;
    }

    public void applyJumpHold(float delta) {
        if (!isJumpHeld) return;
        if (jumpHoldTimer <= 0) return;
        if (velocity.y <= 0) return; //دیگه جاذبه به سرعت پرش ما غلبه کرده
        velocity.y += GameConfig.JUMP_HOLD_FORCE * delta;
        if (velocity.y > GameConfig.MAX_JUMP_VELOCITY)
            velocity.y = GameConfig.MAX_JUMP_VELOCITY;
    }

    public void cutJump() {
        isJumpHeld = false;
        if (velocity.y > 0) velocity.y *= GameConfig.JUMP_CUT_MULTIPLIER;
        // اینو گذاشتم که بلافاصله بعد از ول کردن کلید سرعت عمودیمون کم بشه
    }

    public void doubleJump() {
        if (!canAct()) return;
        if (!canDoubleJump) return;
        if (onGround) return;
        velocity.y = GameConfig.JUMP_FORCE;
        canDoubleJump = false;
        jumpHoldTimer = GameConfig.JUMP_HOLD_DURATION;
        isJumpHeld = true;
        setState(KnightState.DOUBLE_JUMPING);
    }

    public boolean dash() {
        if (!canAct()) return false;
        if (!canDash) return false;
        if (dashCooldownTimer > 0) return false;
        if (facingRight) velocity.x = GameConfig.DASH_SPEED;
        if (!facingRight) velocity.x = -GameConfig.DASH_SPEED;
        velocity.y = 0;
        // Sharp Shadow
        dashTimer = GameConfig.DASH_DURATION * charms.getDashDurationMultiplier();
        // Dashmaster
        dashCooldownTimer = GameConfig.DASH_COOLDOWN * charms.getDashCooldownMultiplier();
        canDash = false;
        state = KnightState.DASHING;
        return true;
    }

    public boolean attack(AttackDirection direction) {
        if (attackCooldownTimer > 0) return false;
        if (state == KnightState.DASHING) return false;
        if (state == KnightState.FOCUSING) return false;
        // Quick Slash
        attackCooldownTimer = GameConfig.ATTACK_COOLDOWN * charms.getAttackCooldownMultiplier();
        state = KnightState.ATTACKING;
        attackDirection = direction;
        AudioManager.getInstance().playSfx(SfxType.SLASH_NAIL);
        return true;
    }

    public boolean startFocus() {
        if (!onGround) return false;
        if (soul < GameConfig.SOUL_COST_FOCUS) return false;
        if (state == KnightState.FOCUSING) return false;
        if (!canAct()) return false;
        state = KnightState.FOCUSING;
        // Quick Focus
        focusTimer = GameConfig.FOCUS_DURATION / charms.getFocusSpeedMultiplier();
        velocity.x = 0;
        AudioManager.getInstance().playSfx(SfxType.FOCUS);
        CameraShake.getInstance().shakeOnFocus();
        return true;
    }
    public void respawnAtLastSafe() {
        position.set(lastSafePosition);
    }

    public boolean updateFocus() {
        if (state != KnightState.FOCUSING) return false;
        if (focusTimer <= 0) {
            if (masks < GameConfig.MAX_MASKS) {
                masks++;
                soul -= GameConfig.SOUL_COST_FOCUS;
            }
            state = KnightState.IDLE;
            return true;
        }
        return false;
    }

    public void cancelFocus() {
        if (state == KnightState.FOCUSING) {
            state = KnightState.IDLE;
            focusTimer = 0;
        }
    }

    public boolean takeDamage(Vector2 damageSource) {
        return takeDamage(damageSource, 1);
    }

    public boolean takeDamage(Vector2 damageSource, int maskDamage) {
        if (invincibilityTimer > 0) return false;
        cancelFocus();
        masks -= maskDamage;
        invincibilityTimer = GameConfig.INVINCIBILITY_DURATION;
        hurtLockTimer = GameConfig.HURT_LOCK_DURATION;
        state = KnightState.HURT;
        float dir;
        AudioManager.getInstance().playSfx(SfxType.DAMAGE);
        CameraShake.getInstance().shakeOnDamage();
        if (damageSource.x < position.x) dir = 1f;
        else dir = -1f;
        velocity.x = dir * GameConfig.KNOCKBACK_X;
        velocity.y = GameConfig.KNOCKBACK_Y;
        if (masks <= 0) {
            if (emergencyHealCheatEnabled) {
                masks = 1;
            } else {
                masks = 0;
                die();
            }
        }
        return true;
    }

    private void die() {
        state = KnightState.DEAD;
        velocity.set(0, 0);
        stateAnimTime = 0f;
    }

    public void onDeath(Vector2 gameStartPoint) {
        position.set(gameStartPoint);
        velocity.set(0, 0);
        masks = GameConfig.MAX_MASKS;
        soul = 0;
        state = KnightState.IDLE;
        invincibilityTimer = 0;
        onGround = false;
        canDoubleJump = false;
        canDash = true;
    }

    public void onRoomChange(Vector2 newSpawnPoint) {
        position.set(newSpawnPoint);
        velocity.set(0, 0);
        state = KnightState.IDLE;
        invincibilityTimer = 0;
        onGround = false;
        canDoubleJump = false;
        canDash = true;
    }

    public boolean tryPogoAttack() {
        if (onGround) return false;
        return attack(AttackDirection.DOWN);
    }

    public void onPogoSuccess() {
        velocity.y = GameConfig.JUMP_FORCE;
        canDoubleJump = true;
        canDash = true;
        //state = KnightState.JUMPING;
    }

    public void land() {
        onGround = true;
        canDoubleJump = false;
        canDash = true;
        lastSafePosition = new Vector2(position.x, position.y);
    }

    public void gainSoul(int amount) {
        // Soul Catcher
        int adjusted = Math.round(amount * charms.getSoulGainMultiplier());
        if (adjusted > 0 && soul < GameConfig.MAX_SOUL) {
            AudioManager.getInstance().playSfx(SfxType.SOUL_GAIN);
        }
        soul = Math.min(soul + adjusted, GameConfig.MAX_SOUL);
    }
    public void restoreState(int masks, int soul) {
        this.masks = masks;
        this.soul = soul;
    }

    public KnightState getState() {
        return state;
    }

    public boolean isFacingRight() {
        return facingRight;
    }

    public boolean isOnGround() {
        return onGround;
    }

    public boolean isDashing() {
        return dashTimer > 0;
    }

    public boolean isInvincible() {
        return invincibilityTimer > 0;
    }

    public boolean canDoubleJump() {
        return canDoubleJump;
    }

    public boolean canDash() {
        return canDash && dashCooldownTimer <= 0;
    }

    public int getMasks() {
        return masks;
    }

    public int getSoul() {
        return soul;
    }

    public void setOnGround(boolean g) {
        this.onGround = g;
    }

    public float getSoulRatio() {
        return (float) soul / GameConfig.MAX_SOUL;
    }

    public AttackDirection getAttackDirection() {
        return attackDirection;
    }

    public void setState(KnightState newState) {
        if (this.state != newState) {
            this.state = newState;
            this.stateAnimTime = 0f;
        }
    }
    public void cheatFillSoul() {
        soul = GameConfig.MAX_SOUL;
    }

    public void tickStateAnimTime(float delta) {
        stateAnimTime += delta;
    }

    public float getStateAnimTime() {
        return stateAnimTime;
    }
    public boolean isFocusing() {
        return state == KnightState.FOCUSING;
    }
    public boolean hasSharpShadowPassThrough() {
        return charms.hasSharpShadow() && isDashing();
    }
    public void toggleEmergencyHealCheat() {
        emergencyHealCheatEnabled = !emergencyHealCheatEnabled;
    }

    public boolean isEmergencyHealCheatEnabled() {
        return emergencyHealCheatEnabled;
    }
}
