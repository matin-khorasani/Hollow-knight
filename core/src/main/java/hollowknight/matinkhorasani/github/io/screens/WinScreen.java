package hollowknight.matinkhorasani.github.io.screens;

import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import hollowknight.matinkhorasani.github.io.HollowKnightGame;
import hollowknight.matinkhorasani.github.io.model.GameModel;
import hollowknight.matinkhorasani.github.io.utils.AudioManager;
import hollowknight.matinkhorasani.github.io.utils.LocalizationManager;

public class WinScreen extends BaseMenuScreen {
    private final HollowKnightGame game;
    private final GameModel model;
    private final LocalizationManager loc = LocalizationManager.getInstance();

    public WinScreen(HollowKnightGame game, GameModel model) {
        this.game = game;
        this.model = model;
    }

    @Override
    public void show() {
        super.show();
        AudioManager.getInstance().changeBgm("Micheal Buble - Feeling Good.mp3");
    }

    @Override
    protected void buildUi() {
        Table root = new Table();
        root.setFillParent(true);
        stage.addActor(root);

        Label title = new Label(loc.get("Victory"), skin, "title");
        root.add(title).padBottom(40).row();

        root.add(new Label(loc.get("deathCount  ") + model.getDeathCount(), skin)).padBottom(12).row();
        root.add(new Label(loc.get("enemiesKilled  ") + model.getTotalEnemiesKilled(), skin)).padBottom(12).row();
        root.add(new Label(loc.get("playTime  ") + formatTime(model.getPlayTime()), skin)).padBottom(40).row();

        root.add(menuButton(loc.get("restart"), game::startNewGame)).width(320).padBottom(16).row();
        root.add(menuButton(loc.get("mainMenu"), game::showMainMenu)).width(320).row();
    }

    private String formatTime(float totalSeconds) {
        int minutes = (int) (totalSeconds / 60);
        int seconds = (int) (totalSeconds % 60);
        return String.format("%02d:%02d", minutes, seconds);
    }

    private TextButton menuButton(String text, Runnable onClick) {
        TextButton button = new TextButton(text, skin);
        button.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                onClick.run();
            }
        });
        return button;
    }
}
