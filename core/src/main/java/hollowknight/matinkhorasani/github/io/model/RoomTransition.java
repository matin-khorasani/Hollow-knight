package hollowknight.matinkhorasani.github.io.model;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public class RoomTransition {
    private Rectangle triggerZone;
    private RoomType targetRoom;// هیت باکس برای اخر روم که میخوایم وارد روم بعد بشیم
    private Vector2 spawnPoint;

    public RoomTransition(Rectangle door, RoomType targetRoom, Vector2 spawnPoint) {
        this.triggerZone = door;
        this.targetRoom = targetRoom;
        this.spawnPoint = spawnPoint;
    }

    public Rectangle getTriggerZone() {
        return triggerZone;
    }

    public RoomType getTargetRoom() {
        return targetRoom;
    }

    public Vector2 getSpawnPoint() {
        return spawnPoint;
    }
}
