package hollowknight.matinkhorasani.github.io.model;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import hollowknight.matinkhorasani.github.io.model.enemies.Enemy;

public class Room {
    private RoomType type;
    private float width;
    private float height;
    private Vector2 defaultSpawnPoint;
    private Array<Rectangle> platforms;
    private Array<Rectangle> spikes;
    private Array<Rectangle> cliffs;
    private Array<Enemy> enemies;
    private Array<RoomTransition> transitions;
    private String musicPath;
    private BreakableWall breakableWall;
    private Array<Rectangle> bossGates;
    private Rectangle bossTriggerZone;
    private boolean bossArenaTriggered;

    public Room(RoomType type) {
        this.type = type;
        this.platforms = new Array<>();
        this.spikes = new Array<>();
        this.cliffs = new Array<>();
        this.enemies = new Array<>();
        this.transitions = new Array<>();
        this.breakableWall = null;
        this.bossGates = new Array<>();
        this.bossTriggerZone = null;
        this.bossArenaTriggered = false;
    }

    public void update(float delta, Knight knight) {
        for (Enemy enemy : enemies) {
            if (enemy.isAlive()) {
                enemy.update(delta, knight);
            }
            else if (!enemy.isLanded()) {
                enemy.update(delta, knight);
                enemy.resolveGroundCollision(platforms);
            }
        }
        if (breakableWall != null) breakableWall.update(delta);

    }

    public RoomTransition checkTransition(Rectangle knightHitbox) {
        for (RoomTransition t : transitions) {
            if (knightHitbox.overlaps(t.getTriggerZone()))
                return t;
        }
        return null;
    }

    public void setSize(int width, int height) {
        this.width = width;
        this.height = height;
    }


    public void setMusicPath(String musicPath) {
        this.musicPath = musicPath;
    }

    public void addPlatform(Rectangle rectangle) {
        platforms.add(rectangle);
    }

    public void addSpike(Rectangle rectangle) {
        spikes.add(rectangle);
    }

    public void addCliff(Rectangle rectangle) {
        cliffs.add(rectangle);
    }

    public void addTransition(RoomTransition roomTransition) {
        transitions.add(roomTransition);
    }

    public void addEnemy(Enemy enemy) {
        enemies.add(enemy);
    }


    public void setDefaultSpawnPoint(Vector2 spawn) {
        this.defaultSpawnPoint = spawn;
    }

    public float getWidth() {
        return width;
    }

    public float getHeight() {
        return height;
    }

    public Array<Enemy> getEnemies() {
        return enemies;
    }

    public Array<Rectangle> getPlatforms() {
        return platforms;
    }

    public Array<Rectangle> getCliffs() {
        return cliffs;
    }

    public RoomType getType() {
        return type;
    }

    public Vector2 getDefaultSpawnPoint() {
        return defaultSpawnPoint;
    }

    public Array<Rectangle> getSpikes() {
        return spikes;
    }

    public Array<RoomTransition> getTransitions() {
        return transitions;
    }

    public String getMusicPath() {
        return musicPath;
    }

    public void setBreakableWall(BreakableWall breakableWall) {
        this.breakableWall = breakableWall;
    }

    public BreakableWall getBreakableWall() {
        return breakableWall;
    }

    public void addBossGate(Rectangle gate) {
        bossGates.add(gate);
    }

    public Array<Rectangle> getBossGates() {
        return bossGates;
    }

    public void setBossTriggerZone(Rectangle zone) {
        this.bossTriggerZone = zone;
    }

    public Rectangle getBossTriggerZone() {
        return bossTriggerZone;
    }

    public boolean isBossArenaTriggered() {
        return bossArenaTriggered;
    }

    /** دروازه‌های arena را می‌بندد (به لیست platforms اضافه می‌کند) و فقط یک‌بار قابل اجراست. */
    public void sealBossGates() {
        if (bossArenaTriggered) return;
        bossArenaTriggered = true;
        for (Rectangle gate : bossGates) {
            platforms.add(gate);
        }
    }

    /** دروازه‌ها را برای همیشه باز می‌کند (بعد از شکست باس). */
    public void openBossGates() {
        for (Rectangle gate : bossGates) {
            platforms.removeValue(gate, true);
        }
    }
}
