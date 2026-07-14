package hollowknight.matinkhorasani.github.io.model.achievements;

import hollowknight.matinkhorasani.github.io.model.enemies.Crawlid;
import hollowknight.matinkhorasani.github.io.model.enemies.CrystalGuardian;
import hollowknight.matinkhorasani.github.io.model.enemies.CrystalHunter;
import hollowknight.matinkhorasani.github.io.model.enemies.Enemy;
import hollowknight.matinkhorasani.github.io.model.enemies.HuskHornhead;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
public class AchievementManager {
    public static final float SPEEDRUN_TARGET_SECONDS = 5 * 60f; // 5 دقیقه
    private static final Set<Class<? extends Enemy>> ALL_ENEMY_TYPES = new HashSet<>();
    static {
        ALL_ENEMY_TYPES.add(Crawlid.class);
        ALL_ENEMY_TYPES.add(HuskHornhead.class);
        ALL_ENEMY_TYPES.add(CrystalHunter.class);
        ALL_ENEMY_TYPES.add(CrystalGuardian.class);
    }

    private static AchievementManager instance;

    public static synchronized AchievementManager getInstance() {
        if (instance == null) instance = new AchievementManager();
        return instance;
    }

    private final Map<AchievementId, Achievement> achievements = new LinkedHashMap<>();
    private final List<AchievementObserver> observers = new java.util.ArrayList<>();
    private final Set<Class<? extends Enemy>> killedEnemyTypes = new HashSet<>();

    private AchievementManager() {
        registerAchievements();
    }

    private void registerAchievements() {
        register(AchievementId.COMPLETION,
            "achievement.completion.title", "achievement.completion.desc", false);
        register(AchievementId.SPEEDRUN,
            "achievement.speedrun.title", "achievement.speedrun.desc", false);
        register(AchievementId.TRUE_HUNTER,
            "achievement.trueHunter.title", "achievement.trueHunter.desc", false);
        register(AchievementId.DEFEAT_FALSE_KNIGHT,
            "achievement.defeatFalseKnight.title", "achievement.defeatFalseKnight.desc", false);
        register(AchievementId.FLAWLESS_VICTORY,
            "achievement.flawlessVictory.title", "achievement.flawlessVictory.desc", true);
    }

    private void register(AchievementId id, String titleKey, String descKey, boolean bonus) {
        achievements.put(id, new Achievement(id, titleKey, descKey, bonus));
    }
    public void addObserver(AchievementObserver observer) {
        if (!observers.contains(observer)) observers.add(observer);
    }

    public void removeObserver(AchievementObserver observer) {
        observers.remove(observer);
    }

    private void notifyUnlocked(Achievement achievement) {
        for (AchievementObserver observer : observers.toArray(new AchievementObserver[0])) {
            observer.onAchievementUnlocked(achievement);
        }
    }

    private void unlock(AchievementId id) {
        Achievement achievement = achievements.get(id);
        if (achievement == null || achievement.isUnlocked()) return;
        achievement.setUnlocked(true);
        notifyUnlocked(achievement);
    }

    public void onEnemyKilled(Enemy enemy) {
        killedEnemyTypes.add(enemy.getClass());
        if (killedEnemyTypes.containsAll(ALL_ENEMY_TYPES)) {
            unlock(AchievementId.TRUE_HUNTER);
        }
    }
    public void onGameWon(float playTimeSeconds, boolean flawless) {
        unlock(AchievementId.DEFEAT_FALSE_KNIGHT);
        unlock(AchievementId.COMPLETION);
        if (playTimeSeconds <= SPEEDRUN_TARGET_SECONDS) {
            unlock(AchievementId.SPEEDRUN);
        }
        if (flawless) {
            unlock(AchievementId.FLAWLESS_VICTORY);
        }
    }
    public Collection<Achievement> getAllAchievements() {
        return achievements.values();
    }

    public boolean isUnlocked(AchievementId id) {
        Achievement achievement = achievements.get(id);
        return achievement != null && achievement.isUnlocked();
    }

    public void resetAll() {
        killedEnemyTypes.clear();
        for (Achievement achievement : achievements.values()) {
            achievement.setUnlocked(false);
        }
    }
}
