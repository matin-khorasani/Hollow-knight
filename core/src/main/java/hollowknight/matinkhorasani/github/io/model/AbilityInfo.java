package hollowknight.matinkhorasani.github.io.model;

import hollowknight.matinkhorasani.github.io.utils.LocalizationManager;
public class AbilityInfo {
    private final String nameKey;
    private final String descriptionKey;

    public AbilityInfo(String nameKey, String descriptionKey) {
        this.nameKey = nameKey;
        this.descriptionKey = descriptionKey;
    }

    public String getName() {
        return LocalizationManager.getInstance().get(nameKey);
    }

    public String getDescription() {
        return LocalizationManager.getInstance().get(descriptionKey);
    }
}
