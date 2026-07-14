package hollowknight.matinkhorasani.github.io.screens;

import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import hollowknight.matinkhorasani.github.io.HollowKnightGame;
import hollowknight.matinkhorasani.github.io.model.GameSaveData;
import hollowknight.matinkhorasani.github.io.utils.LocalizationManager;
import hollowknight.matinkhorasani.github.io.utils.SaveManager;

public class StartGameScreen extends BaseMenuScreen {
    private static final int SAVE_SLOT_COUNT = 4;

    private final HollowKnightGame game;
    private final LocalizationManager loc = LocalizationManager.getInstance();

    public StartGameScreen(HollowKnightGame game) {
        this.game = game;
    }

    @Override
    protected void buildUi() {
        Table root = new Table();
        root.setFillParent(true);
        stage.addActor(root);

        Label title = new Label(loc.get("menu.start"), skin, "title");
        root.add(title).colspan(2).padBottom(40).row();

        TextButton newGame = new TextButton(loc.get("start.newGame"), skin);
        newGame.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.startNewGame();
            }
        });
        root.add(newGame).colspan(2).width(320).padBottom(30).row();

        for (int i = 1; i <= SAVE_SLOT_COUNT; i++) {
            final int slotId = i;
            GameSaveData saved = SaveManager.load(slotId);
            String label = saved == null
                ? loc.get("start.loadSlot") + " " + i + " (" + loc.get("start.empty") + ")"
                : loc.get("start.loadSlot") + " " + i + " — " + saved.roomType;

            TextButton slotButton = new TextButton(label, skin);
            if (saved == null) {
                slotButton.setDisabled(true);
                slotButton.setTouchable(Touchable.disabled);
            } else {
                slotButton.addListener(new ClickListener() {
                    @Override
                    public void clicked(InputEvent event, float x, float y) {
                        game.startGameFromSave(saved);
                    }
                });
            }
            root.add(slotButton).width(280).pad(6).row();
        }

        TextButton back = new TextButton(loc.get("start.back"), skin);
        back.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.showMainMenu();
            }
        });
        root.add(back).colspan(2).width(200).padTop(30).row();
    }
}
