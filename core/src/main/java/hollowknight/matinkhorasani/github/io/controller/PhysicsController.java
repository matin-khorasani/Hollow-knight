package hollowknight.matinkhorasani.github.io.controller;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
import hollowknight.matinkhorasani.github.io.model.GameConfig;
import hollowknight.matinkhorasani.github.io.model.GameModel;
import hollowknight.matinkhorasani.github.io.model.Knight;
import hollowknight.matinkhorasani.github.io.model.Room;
import hollowknight.matinkhorasani.github.io.model.enemies.Enemy;
import hollowknight.matinkhorasani.github.io.model.enemies.GroundEnemy;

public class PhysicsController {
    private GameModel model;

    public PhysicsController(GameModel model) {
        this.model = model;
    }
    private void applyGravity(Knight knight, float delta) {
        if (knight.isDashing()) return;
        knight.velocity.y += GameConfig.GRAVITY * delta;
        if (knight.velocity.y < GameConfig.MAX_FALL_SPEED) {
            knight.velocity.y = GameConfig.MAX_FALL_SPEED;
        }
    }
    public void update(float delta) {
        Knight knight = model.getKnight();
        Room room = model.getCurrentRoom();
        moveAndCollide(knight, room, delta);
        applyGravity(knight, delta);
        updateEnemyPhysics(room, delta);
    }
    private void moveAndCollide(Knight knight, Room room, float delta) {
        knight.position.x += knight.velocity.x * delta;
        knight.hitbox.setPosition(knight.position.x, knight.position.y);
        resolveHorizontalCollisions(knight, room.getPlatforms());
        knight.setOnGround(false); // قبل حرکت عمودی فالسش میکنیم اگه روی زمین باشیم خودش ترو میشه
        knight.position.y += knight.velocity.y * delta;
        knight.hitbox.setPosition(knight.position.x, knight.position.y);
        resolveVerticalCollisions(knight, room.getPlatforms());
    }
    private void resolveHorizontalCollisions(Knight knight, Array<Rectangle> platforms) {
        for (Rectangle platform : platforms) {
            if (!knight.hitbox.overlaps(platform)) continue;
            float overlapRight = (knight.hitbox.x + knight.hitbox.width) - platform.x;
            float overlapLeft  = (platform.x + platform.width) - knight.hitbox.x;
            if (knight.velocity.x > 0) {
                knight.position.x -= overlapRight;
            }
            else if (knight.velocity.x < 0) {
                knight.position.x += overlapLeft;
            }
            knight.velocity.x = 0;
            knight.hitbox.setPosition(knight.position.x, knight.position.y);
        }
    }
    private void resolveVerticalCollisions(Knight knight, Array<Rectangle> platforms) {
        for (Rectangle platform : platforms) {
            if (!knight.hitbox.overlaps(platform)) continue;
            float overlapTop    = (platform.y + platform.height) - knight.hitbox.y;
            float overlapBottom = (knight.hitbox.y + knight.hitbox.height) - platform.y;
            if (knight.velocity.y < 0 && overlapTop < overlapBottom) {
                knight.position.y = platform.y + platform.height;
                knight.velocity.y = 0;
                knight.land();
            }
            else if (knight.velocity.y > 0 && overlapBottom < overlapTop) {
                knight.position.y = platform.y - knight.hitbox.height;
                knight.velocity.y = 0;
            }
            knight.hitbox.setPosition(knight.position.x, knight.position.y);
        }
    }
    private void updateEnemyPhysics(Room room, float delta) {
        for (Enemy enemy : room.getEnemies()) {
            if (!enemy.isAlive()) continue;
            if (enemy instanceof GroundEnemy) { //پرنده ها گرانش ندارن خودشون سرعت رو مدیریت میکنن
                updateGroundEnemyPhysics((GroundEnemy) enemy, room, delta);
            }
            else {
                if (enemy.isInKnockback()) {
                    enemy.position.x += enemy.velocity.x * delta;
                    enemy.hitbox.setPosition(enemy.position.x, enemy.position.y);
                    enemy.velocity.x *= 0.85f;
                    if (Math.abs(enemy.velocity.x) < 5f) enemy.velocity.x = 0;
                }
            }
        }
    }
    private void updateGroundEnemyPhysics(GroundEnemy enemy, Room room, float delta) {
        Rectangle wallCheck;
        float offsetY = enemy.hitbox.height * 0.5f;

        if (enemy.facingRight) {
            wallCheck = new Rectangle(
                enemy.hitbox.x + enemy.hitbox.width,
                enemy.hitbox.y + offsetY,
                4f,
                enemy.hitbox.height - offsetY
            );
        } else {
            wallCheck = new Rectangle(
                enemy.hitbox.x - 4f,
                enemy.hitbox.y + offsetY,
                4f,
                enemy.hitbox.height - offsetY
            );
        }
        boolean wallAhead = false;
        for (Rectangle platform : room.getPlatforms()) {
            if (wallCheck.overlaps(platform)) {
                wallAhead = true;
                break;
            }
        }
        enemy.setWallAhead(wallAhead);

        Rectangle cliffCheck;
        if (enemy.facingRight) {
            cliffCheck = new Rectangle(enemy.hitbox.x + enemy.hitbox.width, enemy.hitbox.y - 4f, 4f, 4f);
        }
        else cliffCheck = new Rectangle(enemy.hitbox.x -4f, enemy.hitbox.y - 4f, 4f, 4f);
        boolean cliffAhead = true;
        for (Rectangle platform : room.getPlatforms()) {
            if (cliffCheck.overlaps(platform)) {
                cliffAhead = false;
                break;
            }
        }
        for (Rectangle cliff : room.getCliffs()) {
            if (cliffCheck.overlaps(cliff)) {
                cliffAhead = true;
                break;
            }
        }
        enemy.setCliffAhead(cliffAhead);
        if (enemy.isInKnockback()) {
            enemy.position.x += enemy.velocity.x * delta;
            enemy.hitbox.setPosition(enemy.position.x, enemy.position.y);
            enemy.velocity.x *= 0.85f;
            if (Math.abs(enemy.velocity.x) < 5f) {
                enemy.velocity.x = 0;
            }
        } else {
            enemy.position.x += enemy.velocity.x * delta;
            enemy.hitbox.setPosition(enemy.position.x, enemy.position.y);
        }
    }

}
