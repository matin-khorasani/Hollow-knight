package hollowknight.matinkhorasani.github.io.model.enemies;

import com.badlogic.gdx.math.Rectangle;
import hollowknight.matinkhorasani.github.io.model.GameConfig;
import hollowknight.matinkhorasani.github.io.model.Knight;

public class HuskHornhead extends GroundEnemy{
    private Rectangle visionBox;
    private float chargeCooldown = 0f;
    public HuskHornhead(float x, float y) {
        super(x, y, GameConfig.HORNHEAD_WIDTH/2f, GameConfig.HORNHEAD_HEIGHT*0.7f,
            GameConfig.HORNHEAD_HP, GameConfig.HORNHEAD_PATROL_SPEED);
        visionBox = new Rectangle(x, y, GameConfig.HORNHEAD_VISION_WIDTH, GameConfig.HORNHEAD_VISION_HEIGHT);
        stateTime = GameConfig.HORNHEAD_WALK_DURATION;
        state = EnemyState.PATROLLING;
    }
    private void updateVisionBox() {
        float x;
        if (facingRight) x = position.x + GameConfig.HORNHEAD_WIDTH;
        else x = position.x - GameConfig.HORNHEAD_VISION_WIDTH;
        visionBox.setPosition(x, position.y);
    }
    private void updatePatrol(float delta, Knight knight) {
        if (visionBox.overlaps(knight.hitbox)) {
            state = EnemyState.CHARGING;
            this.setWallAhead(false);
            this.setCliffAhead(false);
            if (facingRight) velocity.x = GameConfig.HORNHEAD_CHARGE_SPEED;
            else velocity.x = -GameConfig.HORNHEAD_CHARGE_SPEED;
            return;
        }
        if (stateTime <= 0) {
            state = EnemyState.RESTING;
            stateTime = GameConfig.HORNHEAD_REST_DURATION;
            velocity.x = 0;
            return;
        }
        stateTime -= delta;
        super.patrol(delta);
    }
    private void updateRest(float delta, Knight knight) {
        if (visionBox.overlaps(knight.hitbox)) {
            state = EnemyState.CHARGING;
            if (facingRight) velocity.x = GameConfig.HORNHEAD_CHARGE_SPEED;
            else velocity.x = -GameConfig.HORNHEAD_CHARGE_SPEED;
            return;
        }
        if (stateTime <= 0) {
            state = EnemyState.PATROLLING;
            stateTime = GameConfig.HORNHEAD_WALK_DURATION;
        }
    }
    private void updateCharge(float delta) {
        if (chargeCooldown > 0) {
            chargeCooldown -= delta;
            if (chargeCooldown <= 0) {
                state = EnemyState.PATROLLING;
                velocity.x = 0;
            }
            return;
        }
        if (isWallAhead() || isCliffAhead()) {
            state = EnemyState.PATROLLING;
            stateTime = GameConfig.HORNHEAD_WALK_DURATION;
            velocity.x = 0;
            flip();
            return;
        }
        position.x += velocity.x * delta;
    }
    @Override
    public void updateAI(float delta, Knight knight) {
        updateVisionBox();
//        System.out.println("HuskHornhead state: " + state +
//            " stateTime: " + stateTime +
//            " visionOverlap: " + visionBox.overlaps(knight.hitbox));
        switch (state) {
            case PATROLLING : updatePatrol(delta, knight); break;
            case CHARGING : updateCharge(delta); break;
            case RESTING : updateRest(delta, knight); break;
            default: break;
        }
    }
    public void onHitKnight() {
        chargeCooldown = 1.0f;
        velocity.x = 0;
    }
}
