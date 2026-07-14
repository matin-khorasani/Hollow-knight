package hollowknight.matinkhorasani.github.io.utils;

import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapProperties;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import hollowknight.matinkhorasani.github.io.model.BreakableWall;
import hollowknight.matinkhorasani.github.io.model.GameConfig;
import hollowknight.matinkhorasani.github.io.model.Room;
import hollowknight.matinkhorasani.github.io.model.RoomTransition;
import hollowknight.matinkhorasani.github.io.model.RoomType;
import hollowknight.matinkhorasani.github.io.model.enemies.*;

public class RoomLoader {
    public static String getMapPath(RoomType type) {
        switch (type) {
            case FORGOTTEN_CROSSROADS : return "maps/forgotten crossroads.tmx";
            case CRYSTAL_PEAKS: return "maps/crystal_peaks.tmx";
            case BOSS_ARENA: return "maps/boss_arena.tmx";
            default: return ",";
        }
    }
    public static String getMusicPath(RoomType type) {
        switch (type) {
            case FORGOTTEN_CROSSROADS : return "Still Got The Blues - Gary Moore.mp3";
            case CRYSTAL_PEAKS: return "Bohemian Rhapsody - Queen.mp3";
            case BOSS_ARENA: return "1_1 - Popular Monster - Falling in Reverse (320).mp3";
            default: return ",";
        }
    }
    public static TiledMap load(RoomType type, Room room) {
        TiledMap tiledMap = new TmxMapLoader().load(getMapPath(type));
        MapProperties properties = tiledMap.getProperties();
        int tileWidth = properties.get("tilewidth", Integer.class);
        int tileHeight = properties.get("tileheight", Integer.class);
        int mapWidth = properties.get("width", Integer.class);
        int mapHeight = properties.get("height", Integer.class);
        room.setSize(mapWidth * tileWidth, mapHeight * tileHeight);
        room.setMusicPath(getMusicPath(type));
        AudioManager.getInstance().changeBgm(room.getMusicPath());

        loadCollisions(tiledMap, room);
        loadTransitions(tiledMap, room);
        loadEnemies(tiledMap, room);
        loadBreakableWalls(tiledMap, room);
        loadBossGates(tiledMap, room);
        loadBossTrigger(tiledMap, room);
        loadDefaultSpawn(tiledMap, room);

        return tiledMap;
    }
    private static void loadBossGates(TiledMap tiledMap, Room room) {
        MapLayer layer = tiledMap.getLayers().get("BossGates");
        if (layer == null) return;
        for (MapObject object : layer.getObjects()) {
            if (!(object instanceof RectangleMapObject)) continue;
            Rectangle rect = ((RectangleMapObject) object).getRectangle();
            room.addBossGate(new Rectangle(rect));
        }
    }
    private static void loadBossTrigger(TiledMap tiledMap, Room room) {
        MapLayer layer = tiledMap.getLayers().get("BossTrigger");
        if (layer == null) return;
        for (MapObject object : layer.getObjects()) {
            if (!(object instanceof RectangleMapObject)) continue;
            Rectangle rect = ((RectangleMapObject) object).getRectangle();
            room.setBossTriggerZone(new Rectangle(rect));
            return;
        }
    }
    private static void loadCollisions(TiledMap tiledMap, Room room) {
        MapLayer layer = tiledMap.getLayers().get("collisions");
        if (layer == null) return;
        for (MapObject object : layer.getObjects()) {
            Rectangle rect = ((RectangleMapObject) object).getRectangle();
            String type = object.getProperties().get("type", String.class);
            if (type == null) continue;
            switch (type) {
                case "floor":
                case "wall":
                    room.addPlatform(new Rectangle(rect));
                    break;
                case "spike":
                    room.addSpike(new Rectangle(rect));
                    break;
                case "cliff":
                    room.addCliff(new Rectangle(rect));
                    break;
            }
        }
    }
    private static void loadTransitions(TiledMap tiledMap, Room room) {
        MapLayer layer = tiledMap.getLayers().get("Transitions");
        if (layer == null) return;
        float mapHeight = room.getHeight();
        for (MapObject object : layer.getObjects()) {
            if (!(object instanceof RectangleMapObject)) continue;
            Rectangle rect = ((RectangleMapObject) object).getRectangle();
            MapProperties properties = object.getProperties();
            String targetRoomStr = properties.get("targetRoom", String.class);
            float  spawnX = properties.get("spawnX", Float.class);
            float  spawnY = properties.get("spawnY", Float.class);
            //float libgdxY = mapHeight - rect.y - rect.height;
            RoomType targetRoom = RoomType.valueOf(targetRoomStr);
            room.addTransition(new RoomTransition(new Rectangle(rect.x, rect.y, rect.width, rect.height), targetRoom,
                new Vector2(spawnX, spawnY)));
        }
    }
    private static void loadBreakableWalls(TiledMap tiledMap, Room room) {
        MapLayer wallLayer = tiledMap.getLayers().get("BreakableWalls");
        if (wallLayer == null) return;
        MapLayer secretLayer = tiledMap.getLayers().get("SecretAreas");

        for (MapObject wallObj : wallLayer.getObjects()) {
            if (!(wallObj instanceof RectangleMapObject)) continue;
            Rectangle wallRect = new Rectangle(((RectangleMapObject) wallObj).getRectangle());
            String id = wallObj.getProperties().get("id", String.class);
            Rectangle secretRect = findSecretAreaById(secretLayer, id);
            Float rotation = wallObj.getProperties().get("rotation", Float.class);
            float rotationDegrees = rotation != null ? rotation : 0f;
            Boolean flip = wallObj.getProperties().get("flip", Boolean.class);
            boolean flipHorizontal = flip != null && flip;

            room.addPlatform(wallRect);
            room.setBreakableWall(new BreakableWall(wallRect, secretRect, rotationDegrees, flipHorizontal));
        }
    }
    private static Rectangle findSecretAreaById(MapLayer secretLayer, String id) {
        if (secretLayer == null || id == null) return null;
        for (MapObject secretObj : secretLayer.getObjects()) {
            if (!(secretObj instanceof RectangleMapObject)) continue;
            String secretId = secretObj.getProperties().get("id", String.class);
            if (id.equals(secretId)) {
                return new Rectangle(((RectangleMapObject) secretObj).getRectangle());
            }
        }
        return null;
    }
    private static void loadEnemies(TiledMap tiledMap, Room room) {
        MapLayer layer = tiledMap.getLayers().get("enemies");
        float mapHeight = room.getHeight();
        float mapWidth = room.getWidth();
        if (layer == null) return;
        for (MapObject obj : layer.getObjects()) {
            MapProperties properties = obj.getProperties();
            String type = properties.get("enemyType", String.class);
            float x = properties.get("x", Float.class);
            float y = properties.get("y", Float.class);
            float libgdxX = mapWidth - x;
            float libgdxY = mapHeight - y;
            if (type == null) continue;
            Enemy enemy = createEnemy(type, x, y);
//            if (enemy != null) {
//                System.out.println("After creation pos: " + enemy.position.x + ", " + enemy.position.y);
//            }
            if (enemy == null) continue;
            if (enemy instanceof FalseKnight) {
                float margin = GameConfig.FALSE_KNIGHT_ARENA_WALL_MARGIN;
                ((FalseKnight) enemy).setArenaBounds(margin, mapWidth - margin);
            }
            room.addEnemy(enemy);
        }
    }
    private static void loadDefaultSpawn(TiledMap tiledMap, Room room) {
        MapLayer layer = tiledMap.getLayers().get("enemies");
        if (layer == null) return;
        float mapHeight = room.getHeight();
        for (MapObject obj : layer.getObjects()) {
            if (!"DefaultSpawn".equals(obj.getName())) continue;
            MapProperties properties = obj.getProperties();
            float x = properties.get("x", Float.class);
            float y = properties.get("y", Float.class);
            room.setDefaultSpawnPoint(new Vector2(x, mapHeight - y));
            return;
        }
    }
    private static Enemy createEnemy(String type, float x, float y) {
        switch (type) {
            case "CRAWLID":       return new Crawlid(x, y);
            case "HUSK_HORNHEAD": return new HuskHornhead(x, y);
            case "CRYSTAL_HUNTER":return new CrystalHunter(x, y);
            case "CRYSTAL_GUARDIAN": return new CrystalGuardian(x, y);
            case "FALSE_KNIGHT": return new FalseKnight(x, y);
            default: return null;
        }
    }
}
