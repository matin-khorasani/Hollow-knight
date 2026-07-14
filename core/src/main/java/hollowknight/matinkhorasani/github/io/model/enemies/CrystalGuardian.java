package hollowknight.matinkhorasani.github.io.model.enemies;

import com.badlogic.gdx.math.Rectangle;
import hollowknight.matinkhorasani.github.io.model.GameConfig;
import hollowknight.matinkhorasani.github.io.model.Knight;



public class CrystalGuardian extends Enemy{
    private Rectangle laserHitbox;
    private boolean laserIsActive;
    private float laserCooldownTimer;
    private float laserDisplayTimer = 0f;
    public CrystalGuardian(float x, float y) {
        super(x, y, GameConfig.CRYSTALGUARDIAN_WIDTH/2f, GameConfig.CRYSTALGUARDIAN_HEIGHT
        , GameConfig.CRYSTALGUARDIAN_HP);
        laserHitbox = new Rectangle();
        laserIsActive = false;
        laserCooldownTimer = 0;
        state = EnemyState.IDLE;
    }
    @Override
    public void updateAI(float delta, Knight knight) {
        if (isInKnockback()) return;
        laserCooldownTimer -= delta;
        if (laserDisplayTimer > 0) {
            laserDisplayTimer -= delta;
            if (laserDisplayTimer <= 0) laserIsActive = false;
        }
        switch (state) {
            case IDLE:      updateWatch(knight);          break;
            case ATTACKING: updateLaser(delta, knight);   break;
            case ENRAGED:   updateEnrage(delta, knight);  break;
            default: break;
        }

    }
    private boolean canSeeKnight(Knight knight) {
        boolean sameDirection;
        if (facingRight) sameDirection = knight.position.x > position.x;
        else sameDirection = knight.position.x < position.x;
        boolean sameHeight = Math.abs(knight.position.y - position.y) < 40f;
        boolean inRange = knight.position.x - position.x < GameConfig.CRYSTALGUARDIAN_LASER_RANGE;
        return sameHeight && sameDirection && inRange;
    }
    private void updateWatch(Knight knight) {
        facingRight = isKnightToTheRight(knight);
        if (canSeeKnight(knight) && laserCooldownTimer <= 0) {
            state = EnemyState.ATTACKING;
            stateTime = 0.5f;
        }
    }
    private void updateEnrage(float delta, Knight knight) {
        position.x += delta * velocity.x;
        if (stateTime <= 0) {
            state = EnemyState.IDLE;
            velocity.x = 0;
        }
    }
    private void fireLaser() {
        laserIsActive = true;
        laserDisplayTimer = 0.3f;
        float laserX, laserWidth;
        if (facingRight){
            laserX = position.x + GameConfig.CRYSTALGUARDIAN_WIDTH;
            laserWidth = 3000f;
        }
        else{
            laserWidth = 3000f;
            laserX = position.x - laserWidth;
        }
        laserHitbox.set(laserX, position.y + GameConfig.CRYSTALGUARDIAN_HEIGHT * 0.6f ,
            laserWidth, 12);
    }
    public float getLaserAlpha() {
        if (!laserIsActive) return 0f;
        return Math.max(0f, laserDisplayTimer / 0.3f); // fade out تدریجی
    }
    private void updateLaser(float delta, Knight knight) {
        if (stateTime > 0) {
            stateTime -= delta;
            return;
        }
        fireLaser();
        laserCooldownTimer = GameConfig.CRYSTALGUARDIAN_LASER_COOLDOWN;
        state = EnemyState.ENRAGED;
        stateTime = GameConfig.CRYSTALGUARDIAN_ENRAGE_DURATION;
        if (facingRight) velocity.x = GameConfig.CRYSTALGUARDIAN_ENRAGE_SPEED;
        else velocity.x = -GameConfig.CRYSTALGUARDIAN_ENRAGE_SPEED;
    }

    public boolean isLaserActive() {
        return laserIsActive;
    }

    public Rectangle getLaserHitbox() {
        return laserHitbox;
    }
}
