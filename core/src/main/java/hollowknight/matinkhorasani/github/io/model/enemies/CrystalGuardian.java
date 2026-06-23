package hollowknight.matinkhorasani.github.io.model.enemies;

import com.badlogic.gdx.math.Rectangle;
import hollowknight.matinkhorasani.github.io.model.GameConfig;
import hollowknight.matinkhorasani.github.io.model.Knight;



public class CrystalGuardian extends Enemy{
    private Rectangle laserHitbox;
    private boolean laserIsActive;
    private float laserCooldownTimer;
    public CrystalGuardian(float x, float y) {
        super(x, y, GameConfig.CRYSTALGUARDIAN_WIDTH, GameConfig.CRYSTALGUARDIAN_HEIGHT
        , GameConfig.CRYSTALGUARDIAN_HP);
        laserHitbox = new Rectangle();
        laserIsActive = false;
        laserCooldownTimer = 0;
        state = EnemyState.IDLE;
    }
    @Override
    public void updateAI(float delta, Knight knight) {
        laserCooldownTimer -= delta;
        laserIsActive = false;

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
        position.x = delta * velocity.x;
        if (stateTime <= 0) {
            state = EnemyState.IDLE;
            velocity.x = 0;
        }
    }
    private void fireLaser() {
        laserIsActive = true;
        float laserX;
        if (facingRight) laserX = position.x + GameConfig.CRYSTALGUARDIAN_WIDTH;
        else laserX = position.x - GameConfig.CRYSTALGUARDIAN_LASER_RANGE;
        laserHitbox.set(laserX, position.y + GameConfig.CRYSTALGUARDIAN_HEIGHT * 0.6f ,
            GameConfig.CRYSTALGUARDIAN_LASER_RANGE, 12);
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
}
