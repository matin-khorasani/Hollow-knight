package hollowknight.matinkhorasani.github.io.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import hollowknight.matinkhorasani.github.io.HollowKnightGame;
import hollowknight.matinkhorasani.github.io.utils.LocalizationManager;

public class MainMenuScreen extends BaseMenuScreen {
    private final HollowKnightGame game;
    private final LocalizationManager loc = LocalizationManager.getInstance();

    public MainMenuScreen(HollowKnightGame game) {
        this.game = game;
    }

    @Override
    protected void buildUi() {
        Table root = new Table();
        root.setFillParent(true);
        stage.addActor(root);

        Label title = new Label(loc.get("menu.title"), skin, "title");
        root.add(title).padBottom(60).row();

        root.add(menuButton(loc.get("menu.start"), game::showStartGame)).width(320).padBottom(16).row();
        root.add(menuButton(loc.get("menu.settings"), () -> game.showSettings(this))).width(320).padBottom(16).row();
        root.add(menuButton(loc.get("menu.guide"), () -> game.showGuide(this))).width(320).padBottom(16).row();
        root.add(menuButton(loc.get("menu.achievements"), game::showAchievements)).width(320).padBottom(16).row();
        root.add(menuButton(loc.get("menu.quit"), Gdx.app::exit)).width(320).padTop(24).row();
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
