package hollowknight.matinkhorasani.github.io.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import hollowknight.matinkhorasani.github.io.model.achievements.AchievementId;

public class AchievementIcons {
    private Texture completion;
    private Texture speedrun;
    private Texture trueHunter;
    private Texture defeatFalseKnight;
    private Texture flawlessVictory;
    private boolean loaded;

    public void load() {
        if (loaded) return; // جلوگیری از لود دوباره اگه load() دوبار صدا زده بشه
        completion = new Texture(Gdx.files.internal("achievements/completion.png"));
        speedrun = new Texture(Gdx.files.internal("achievements/speedrun.png"));
        trueHunter = new Texture(Gdx.files.internal("achievements/true_hunter.png"));
        defeatFalseKnight = new Texture(Gdx.files.internal("achievements/defeat_false_knight.png"));
        flawlessVictory = new Texture(Gdx.files.internal("achievements/flawless_victory.png"));
        loaded = true;
    }

    public Texture get(AchievementId id) {
        switch (id) {
            case COMPLETION:
                return completion;
            case SPEEDRUN:
                return speedrun;
            case TRUE_HUNTER:
                return trueHunter;
            case DEFEAT_FALSE_KNIGHT:
                return defeatFalseKnight;
            case FLAWLESS_VICTORY:
                return flawlessVictory;
            default:
                return null;
        }
    }

    public void dispose() {
        if (completion != null) completion.dispose();
        if (speedrun != null) speedrun.dispose();
        if (trueHunter != null) trueHunter.dispose();
        if (defeatFalseKnight != null) defeatFalseKnight.dispose();
        if (flawlessVictory != null) flawlessVictory.dispose();
        loaded = false;
    }
}
