package hollowknight.matinkhorasani.github.io.model.enemies;

import com.badlogic.gdx.math.Vector2;
import hollowknight.matinkhorasani.github.io.model.GameConfig;
import hollowknight.matinkhorasani.github.io.model.Knight;

import java.util.ArrayList;

public class CrystalHunter extends Enemy{
    private Projectile currentProjectile;
    private float shootCooldownTimer;
    private final float spawnX;
    private float patrolDir = 1f; // 1 = راست, -1 = چپ

    public CrystalHunter(float x, float y) {
        super(x, y, GameConfig.CRYSTAL_HUNTER_WIDTH, GameConfig.CRYSTAL_HUNTER_HEIGHT,
            GameConfig.CRYSTAL_HUNTER_HP);
        currentProjectile = null;
        shootCooldownTimer = 0;
        state = EnemyState.IDLE;
        spawnX = x;
    }

    @Override
    public void updateAI(float delta, Knight knight) {
        if (shootCooldownTimer > 0) shootCooldownTimer -= delta;
        if (currentProjectile != null && currentProjectile.isActive()) currentProjectile.update(delta);
        updatePatrol(delta);
        switch (state) {
            case IDLE: updateIdle(knight); break;
            case CHASING: updateChase(delta, knight); break;
            case ATTACKING: updateAttack(delta, knight); break;
            default: break;
        }

    }

    private void updatePatrol(float delta) {
        if (state == EnemyState.DEAD) return;
        if (state == EnemyState.ATTACKING) return; // موقع نشونه‌گیری/شلیک ثابت می‌مونه

        position.x += patrolDir * GameConfig.CRYSTAL_HUNTER_PATROL_SPEED * delta;

        float leftBound  = spawnX - GameConfig.CRYSTAL_HUNTER_PATROL_RANGE;
        float rightBound = spawnX + GameConfig.CRYSTAL_HUNTER_PATROL_RANGE;

        if (position.x <= leftBound) {
            position.x = leftBound;
            patrolDir = 1f;
        } else if (position.x >= rightBound) {
            position.x = rightBound;
            patrolDir = -1f;
        }

        if (state == EnemyState.IDLE) {
            facingRight = patrolDir > 0;
        }
    }
    public void updateIdle(Knight knight) {
        if (distance(knight) < GameConfig.CRYSTAL_HUNTER_DETECTION_RANGE)
            state = EnemyState.CHASING;
    }
    private void updateChase(float delta, Knight knight) {
        facingRight = isKnightToTheRight(knight);
        if (shootCooldownTimer <= 0) {
            state = EnemyState.ATTACKING;
            stateTime = GameConfig.CRYSTAL_HUNTER_AIM_DURATION;
        }
    }
    private void updateAttack(float delta, Knight knight) {
        if (stateTime > 0) {
            stateTime -= delta;
            return;
        }
        shoot(knight);
        shootCooldownTimer = GameConfig.CRYSTAL_HUNTER_SHOOT_COOLDOWN;
        state = EnemyState.IDLE;
    }
    private void shoot(Knight knight) {
        currentProjectile = new Projectile(position.x, position.y + GameConfig.CRYSTAL_HUNTER_HEIGHT/2, new Vector2(knight.position));
    }

    public Projectile getCurrentProjectile() {
        return currentProjectile;
    }
}
