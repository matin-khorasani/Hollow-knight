package hollowknight.matinkhorasani.github.io.model;

import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import hollowknight.matinkhorasani.github.io.model.achievements.AchievementManager;
import hollowknight.matinkhorasani.github.io.model.enemies.*;
import hollowknight.matinkhorasani.github.io.utils.AudioManager;
import hollowknight.matinkhorasani.github.io.utils.CameraShake;
import hollowknight.matinkhorasani.github.io.utils.RoomLoader;

import java.util.HashSet;
import java.util.Set;

public class GameModel {
    private Knight knight;
    private Vector2 startGamePosition;
    private Room currentRoom;
    private GameState gameState;
    private VengefulSpirit vengefulSpirit;
    private HowlingWraiths howlingWraiths;
    private float playTime;
    private int deathCount;
    private int totalEnemiesKilled;
    private boolean bossDefeated;
    private boolean tookDamageDuringBossFight;
    private TiledMap currentTiledMap;
    float mapHeight = 1280;
    float tiledY    = 1066.67f;
    float libgdxY   = mapHeight - tiledY - 212;
    private final Set<Enemy> vengefulHitEnemies = new HashSet<>();

    public GameModel() {
        startGamePosition = new Vector2(200, 500);
        knight = new Knight(startGamePosition.x, startGamePosition.y);
        gameState = GameState.PLAYING;
        playTime = 0;
        deathCount = 0;
        bossDefeated = false;
        loadRoom(RoomType.FORGOTTEN_CROSSROADS);
    }

    public void update(float delta) {

        if (gameState != GameState.PLAYING) return;
        playTime += delta;
        currentRoom.update(delta, knight);

        if (knight.getState() == KnightState.DEAD) {
            gameState = GameState.DEAD;
        }
        checkSpikeCollisions();
        checkEnemyCollisions();
        checkProjectileCollisions();
        checkLaserCollisions();
        checkFalseKnightCollisions();
        checkBossArenaTrigger();
        checkBossDefeat();
        checkRoomTransition();
        updateSpells(delta);
    }

    private FalseKnight getFalseKnight() {
        for (Enemy enemy : currentRoom.getEnemies()) {
            if (enemy instanceof FalseKnight) return (FalseKnight) enemy;
        }
        return null;
    }

    private void checkFalseKnightCollisions() {
        if (knight.isInvincible()) return;
        FalseKnight falseKnight = getFalseKnight();
        if (falseKnight == null) return;
        if (falseKnight.isAttackHitboxActive() && knight.hitbox.overlaps(falseKnight.getAttackHitbox())) {
            damageKnight(new Vector2(falseKnight.position), falseKnight.getAttackHitboxDamage());
            return;
        }
        if (falseKnight.isShockwaveActive() && knight.hitbox.overlaps(falseKnight.getShockwaveHitbox())) {
            if (falseKnight.tryConsumeShockwaveHit()) {
                damageKnight(new Vector2(falseKnight.position), GameConfig.FALSE_KNIGHT_SHOCKWAVE_DAMAGE);
            }
        }
    }


    private boolean damageKnight(Vector2 damageSource) {
        boolean hit = knight.takeDamage(damageSource);
        if (hit && currentRoom.getType() == RoomType.BOSS_ARENA) {
            tookDamageDuringBossFight = true;
        }
        return hit;
    }

    private boolean damageKnight(Vector2 damageSource, int maskDamage) {
        boolean hit = knight.takeDamage(damageSource, maskDamage);
        if (hit && currentRoom.getType() == RoomType.BOSS_ARENA) {
            tookDamageDuringBossFight = true;
        }
        return hit;
    }

    private void checkBossArenaTrigger() {
        if (currentRoom.getType() != RoomType.BOSS_ARENA) return;
        if (currentRoom.isBossArenaTriggered()) return;
        Rectangle trigger = currentRoom.getBossTriggerZone();
        if (trigger == null || !knight.hitbox.overlaps(trigger)) return;
        currentRoom.sealBossGates();
        FalseKnight falseKnight = getFalseKnight();
        if (falseKnight != null) falseKnight.activate();
        tookDamageDuringBossFight = false;
    }

    private void checkBossDefeat() {
        if (bossDefeated) return;
        FalseKnight falseKnight = getFalseKnight();
        if (falseKnight == null) return;
        if (falseKnight.getPhase() != FalseKnightPhase.DEAD || !falseKnight.isDeathSequenceComplete()) return;
        currentRoom.openBossGates();
        onBossDefeated();
    }

    private void checkSpikeCollisions() {
        if (knight.isInvincible()) return;
        for (Rectangle spike : currentRoom.getSpikes()) {
            if (!knight.hitbox.overlaps(spike)) continue;
            damageKnight(new Vector2(spike.x + spike.width / 2f, spike.y + spike.height / 2f));
            if (knight.getState() != KnightState.DEAD) {
                knight.respawnAtLastSafe();
            }
            return;
        }
    }

    private void checkEnemyCollisions() {
        if (knight.isInvincible()) return;
        for (Enemy enemy : currentRoom.getEnemies()) {
            if (!enemy.isAlive()) continue;
            if (!knight.hitbox.overlaps(enemy.hitbox)) continue;

            // Sharp Shadow
            if (knight.hasSharpShadowPassThrough()) {
                float knockDir = knight.position.x < enemy.position.x ? 1f : -1f;
                int damage = Math.round(GameConfig.NAIL_DAMAGE * knight.getCharms().getNailDamageMultiplier());
                dealDamage(enemy, damage, knockDir, knight.getCharms().getKnockbackMultiplier());
                continue;
            }

            damageKnight(new Vector2(enemy.position));
            if (enemy instanceof HuskHornhead) {
                ((HuskHornhead) enemy).onHitKnight();
            }
            return;
        }
    }

    private void checkProjectileCollisions() {
        if (knight.isInvincible()) return;
        for (Enemy enemy : currentRoom.getEnemies()) {
            if (!(enemy instanceof CrystalHunter)) continue;
            Projectile p = ((CrystalHunter) enemy).getCurrentProjectile();
            if (p == null || !p.isActive()) continue;
            if (!knight.hitbox.overlaps(p.hitbox)) continue;
            damageKnight(new Vector2(p.position));
            p.deActive();
            return;
        }
    }
    public void cheatKillAllEnemies() {
        for (Enemy enemy : currentRoom.getEnemies()) {
            if (!enemy.isAlive()) continue;
            enemy.takeDamage(enemy.getHp());
            if (!enemy.isAlive()) totalEnemiesKilled++;
        }
    }

    private void checkLaserCollisions() {
        if (knight.isInvincible()) return;
        for (Enemy enemy : currentRoom.getEnemies()) {
            if (!(enemy instanceof CrystalGuardian)) continue;
            CrystalGuardian guardian = (CrystalGuardian) enemy;
            if (!guardian.isLaserActive()) continue;
            if (!knight.hitbox.overlaps(guardian.getLaserHitbox())) continue;
            damageKnight(new Vector2(guardian.position));
            return;
        }
    }
    //برای اینکه موقع استان کل هیت باکس اسیب پذیر نباشه
    private Rectangle getHittableBounds(Enemy enemy) {
        if (enemy instanceof FalseKnight) {
            FalseKnight falseKnight = (FalseKnight) enemy;
            if (falseKnight.getPhase() == FalseKnightPhase.INACTIVE
                || falseKnight.getPhase() == FalseKnightPhase.INTRO) return null;
            if (falseKnight.isVulnerableCore()) return falseKnight.getVulnerableCoreHitbox();
        }
        return enemy.hitbox;
    }

    private void dealDamage(Enemy enemy, int amount, float knockbackDir, float knockbackMultiplier) {
        boolean wasAlive = enemy.isAlive();
        enemy.takeDamage(amount, knockbackDir, knockbackMultiplier);
        if (wasAlive && !enemy.isAlive()) onEnemyDefeated(enemy);
    }

    private void dealDamage(Enemy enemy, int amount) {
        boolean wasAlive = enemy.isAlive();
        enemy.takeDamage(amount);
        if (wasAlive && !enemy.isAlive()) onEnemyDefeated(enemy);
    }

    private void onEnemyDefeated(Enemy enemy) {
        totalEnemiesKilled++;
        AchievementManager.getInstance().onEnemyKilled(enemy);
    }

    public void checkNailHits() {
        if (knight.getState() != KnightState.ATTACKING) return;
        Rectangle nailHitbox = getNailHitbox();
        // Unbreakable Strength
        int damage = Math.round(GameConfig.NAIL_DAMAGE * knight.getCharms().getNailDamageMultiplier());
        for (Enemy enemy : currentRoom.getEnemies()) {
            if (!enemy.isAlive()) continue;
            Rectangle hittableBounds = getHittableBounds(enemy);
            if (hittableBounds == null) continue;
            if (!nailHitbox.overlaps(hittableBounds)) continue;

            float knockDir = knight.position.x < enemy.position.x ? 1f : -1f;
            // Heavy Blow
            dealDamage(enemy, damage, knockDir, knight.getCharms().getKnockbackMultiplier());
            knight.gainSoul(GameConfig.SOUL_PER_HIT);
            if (!enemy.isAlive()) totalEnemiesKilled++;
            return;
        }
        checkNailHitsOnBreakableWalls(nailHitbox);
    }
    private void checkNailHitsOnBreakableWalls(Rectangle nailHitbox) {
        BreakableWall wall = currentRoom.getBreakableWall();
        if (wall == null) return;
        if (wall.isDestroyed()) return;
        if (!nailHitbox.overlaps(wall.getBounds())) return;
        boolean justBroke = wall.hit();
        if (justBroke) {
            currentRoom.getPlatforms().removeValue(wall.getBounds(), true);
            AudioManager.getInstance().playSfx(SfxType.WALL_BREAK);
            CameraShake.getInstance().trigger(0.3f, 6f);
        }
        else {
            AudioManager.getInstance().playSfx(SfxType.WALL_HIT);
        }

    }

    private Rectangle getNailHitbox() {
        float x, y, w, h;
        y = knight.position.y + GameConfig.KNIGHT_HEIGHT * 0.3f;
        h = 20f;
        switch (knight.getAttackDirection()) {
            case UP:
                x = knight.position.x;
                y = knight.position.y + GameConfig.KNIGHT_HEIGHT;
                w = GameConfig.ATTACK_HEIGHT;
                h = 30f;
                break;
            case DOWN:
                x = knight.position.x;
                y = knight.position.y - 30f;
                w = GameConfig.ATTACK_HEIGHT;
                h = 30f;
                break;
            default: // SIDE
                x = knight.isFacingRight()
                    ? knight.position.x + GameConfig.KNIGHT_WIDTH
                    : knight.position.x - 30f;
                w = GameConfig.ATTACK_WIDTH;
                break;
        }
        return new Rectangle(x, y, w, h);
    }

    public void checkPogoHit() {
        if (knight.isOnGround()) return;
        Rectangle pogoHitbox = new Rectangle(knight.position.x + 4f, knight.position.y - 80f,
            GameConfig.KNIGHT_WIDTH - 8f, 150f);
        // پوگو روی دشمن
        for (Enemy enemy : currentRoom.getEnemies()) {
            if (!enemy.isAlive()) continue;
            Rectangle hittableBounds = getHittableBounds(enemy);
            if (hittableBounds == null) continue;
            if (!pogoHitbox.overlaps(hittableBounds)) continue;

            float knockDir = knight.position.x < enemy.position.x ? 1f : -1f;
            int damage = Math.round(GameConfig.NAIL_DAMAGE * knight.getCharms().getNailDamageMultiplier());
            dealDamage(enemy, damage, knockDir, knight.getCharms().getKnockbackMultiplier());
            knight.gainSoul(GameConfig.SOUL_PER_HIT);
            knight.onPogoSuccess();
            if (!enemy.isAlive()) totalEnemiesKilled++;
            return;
        }
        // پوگو روی تیغ
        for (Rectangle spike : currentRoom.getSpikes()) {
            if (!pogoHitbox.overlaps(spike)) continue;
            knight.onPogoSuccess();
            return;
        }
    }

    private void updateSpells(float delta) {
        // Void Heart
        float abilityDamageMultiplier = knight.getCharms().getAbilityDamageMultiplier();

        if (vengefulSpirit != null && vengefulSpirit.isActive()) {
            vengefulSpirit.update(delta);
            for (Rectangle platform : currentRoom.getPlatforms()) {
                if (vengefulSpirit.hitbox.overlaps(platform)) {
                    vengefulSpirit.deactivate();
                    break;
                }
            }
            for (Enemy enemy : currentRoom.getEnemies()) {
                if (!enemy.isAlive()) continue;
                if (vengefulSpirit.hitbox.overlaps(enemy.hitbox)) {
                    if (vengefulHitEnemies.contains(enemy)) continue; // قبلاً بهش خورده، دوباره دمیج نزن
                    enemy.takeDamage(Math.round(GameConfig.VENGEFUL_SPIRIT_DAMAGE * abilityDamageMultiplier));
                    vengefulHitEnemies.add(enemy);
                }
            }
        }

        if (howlingWraiths != null && howlingWraiths.isActive()) {
            howlingWraiths.update(delta);

            if (howlingWraiths.shouldDealDamage()) {
                for (Enemy enemy : currentRoom.getEnemies()) {
                    if (!enemy.isAlive()) continue;
                    if (howlingWraiths.hitbox.overlaps(enemy.hitbox)) {
                        dealDamage(enemy, Math.round(GameConfig.HOWLING_WRAITHS_DAMAGE * abilityDamageMultiplier));
                    }
                }
            }
        }
    }

    public boolean castVengefulSpirit() {
        if (knight.getSoul() < GameConfig.SPELL_SOUL_COST) return false;
        if (vengefulSpirit != null && vengefulSpirit.isActive()) return false;

        knight.gainSoul(-GameConfig.SPELL_SOUL_COST);
        knight.setState(KnightState.CASTING_VENGEFUL);
        vengefulSpirit = new VengefulSpirit(knight.position.x + GameConfig.KNIGHT_WIDTH / 2f,
            knight.position.y + GameConfig.KNIGHT_HEIGHT / 2f, knight.isFacingRight());
        CameraShake.getInstance().shakeOnSpell();
        return true;
    }

    public boolean castHowlingWraiths() {
        if (knight.getSoul() < GameConfig.SPELL_SOUL_COST) return false;
        if (howlingWraiths != null && howlingWraiths.isActive()) return false;
        knight.gainSoul(-GameConfig.SPELL_SOUL_COST);
        knight.setState(KnightState.CASTING_WRAITHS);
        howlingWraiths = new HowlingWraiths(knight.position.x, knight.position.y);
        CameraShake.getInstance().shakeOnSpell();
        return true;
    }
    public GameSaveData toSaveData(int slotId) {
        GameSaveData data = new GameSaveData();
        data.slotId = slotId;
        data.masks = knight.getMasks();
        data.soul = knight.getSoul();
        data.roomType = currentRoom.getType().name();
        data.knightX = knight.position.x;
        data.knightY = knight.position.y;
        data.deathCount = deathCount;
        data.totalEnemiesKilled = totalEnemiesKilled;
        data.playTime = playTime;
        data.bossDefeated = bossDefeated;

        StringBuilder sb = new StringBuilder();
        for (CharmType charm : knight.getCharms().getEquipped()) {
            if (sb.length() > 0) sb.append(",");
            sb.append(charm.name());
        }
        data.equippedCharms = sb.toString();
        return data;
    }

    public static GameModel fromSaveData(GameSaveData data) {
        GameModel model = new GameModel();
        RoomType roomType = RoomType.valueOf(data.roomType);
        model.loadRoom(roomType);

        model.knight.position.set(data.knightX, data.knightY);
        model.knight.hitbox.setPosition(data.knightX, data.knightY);
        model.knight.restoreState(data.masks, data.soul);

        if (data.equippedCharms != null && !data.equippedCharms.isEmpty()) {
            for (String name : data.equippedCharms.split(",")) {
                model.knight.getCharms().equip(CharmType.valueOf(name));
            }
        }
        model.deathCount = data.deathCount;
        model.totalEnemiesKilled = data.totalEnemiesKilled;
        model.playTime = data.playTime;
        model.bossDefeated = data.bossDefeated;
        return model;
    }

    private void checkRoomTransition() {
        RoomTransition transition = currentRoom.checkTransition(knight.hitbox);
        if (transition == null) return;
        changeRoom(transition.getTargetRoom(), transition.getSpawnPoint());
    }

    private void loadRoom(RoomType type) {
        currentRoom = new Room(type);
        currentTiledMap = RoomLoader.load(type, currentRoom);
    }

    public void changeRoom(RoomType targetType, Vector2 spawnPoint) {
        currentTiledMap.dispose();
        loadRoom(targetType);
        knight.onRoomChange(spawnPoint);
    }

    public void respawnAfterDeath() {
        currentTiledMap.dispose();
        loadRoom(RoomType.FORGOTTEN_CROSSROADS);
        knight.onDeath(startGamePosition);
        gameState = GameState.PLAYING;
        deathCount++;
    }

    public void onBossDefeated() {
        bossDefeated = true;
        gameState = GameState.WIN;
        AchievementManager.getInstance().onGameWon(playTime, !tookDamageDuringBossFight);
    }

    public Knight getKnight() {
        return knight;
    }

    public CharmInventory getCharmInventory() {
        return knight.getCharms();
    }

    public Room getCurrentRoom() {
        return currentRoom;
    }

    public TiledMap getCurrentTiledMap() {
        return currentTiledMap;
    }

    public VengefulSpirit getVengefulSpirit() {
        return vengefulSpirit;
    }

    public HowlingWraiths getHowlingWraiths() {
        return howlingWraiths;
    }

    public GameState getGameState() {
        return gameState;
    }

    public Vector2 getStartGamePosition() {
        return startGamePosition;
    }

    public float getPlayTime() {
        return playTime;
    }

    public int getDeathCount() {
        return deathCount;
    }

    public int getTotalEnemiesKilled() {
        return totalEnemiesKilled;
    }

    public boolean isBossDefeated() {
        return bossDefeated;
    }

    public void cheatTeleportToBossArena() {
        currentTiledMap.dispose();
        loadRoom(RoomType.BOSS_ARENA);
        Vector2 spawn = currentRoom.getDefaultSpawnPoint();
        if (spawn == null) spawn = new Vector2(200, 500);
        knight.onRoomChange(spawn);
    }
    public void cheatRefillSoul() {
        knight.cheatFillSoul();
    }
}
