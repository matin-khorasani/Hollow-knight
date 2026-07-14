package hollowknight.matinkhorasani.github.io.model.achievements;

public class Achievement {
    private final AchievementId id;
    private final String titleKey;
    private final String descriptionKey;
    private boolean unlocked;

    Achievement(AchievementId id, String titleKey, String descriptionKey, boolean bonus) {
        this.id = id;
        this.titleKey = titleKey;
        this.descriptionKey = descriptionKey;
        this.unlocked = false;
    }

    public AchievementId getId() {
        return id;
    }
    public String getTitleKey() {
        return titleKey;
    }

    public String getDescriptionKey() {
        return descriptionKey;
    }



    public boolean isUnlocked() {
        return unlocked;
    }

    void setUnlocked(boolean unlocked) {
        this.unlocked = unlocked;
    }
}
