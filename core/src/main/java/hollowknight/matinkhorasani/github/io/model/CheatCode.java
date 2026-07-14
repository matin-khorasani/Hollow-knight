package hollowknight.matinkhorasani.github.io.model;

import hollowknight.matinkhorasani.github.io.utils.LocalizationManager;

public class CheatCode {
    private final String code;
    private final String descriptionKey;

    public CheatCode(String code, String descriptionKey) {
        this.code = code;
        this.descriptionKey = descriptionKey;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return LocalizationManager.getInstance().get(descriptionKey);
    }
}
