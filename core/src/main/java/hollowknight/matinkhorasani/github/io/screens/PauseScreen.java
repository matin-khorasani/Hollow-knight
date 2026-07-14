package hollowknight.matinkhorasani.github.io.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Dialog;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import hollowknight.matinkhorasani.github.io.HollowKnightGame;
import hollowknight.matinkhorasani.github.io.model.CheatCode;
import hollowknight.matinkhorasani.github.io.model.GameModel;
import hollowknight.matinkhorasani.github.io.model.GuideData;
import hollowknight.matinkhorasani.github.io.utils.LocalizationManager;
import hollowknight.matinkhorasani.github.io.utils.SaveManager;

public class PauseScreen extends BaseMenuScreen {
    private final HollowKnightGame game;
    private final GameScreen gameScreen;
    private final LocalizationManager loc = LocalizationManager.getInstance();

    public PauseScreen(HollowKnightGame game, GameScreen gameScreen) {
        this.game = game;
        this.gameScreen = gameScreen;
    }

    @Override
    protected void buildUi() {
        Image dim = new Image(skin.getDrawable("bgDark"));
        dim.setFillParent(true);
        stage.addActor(dim);

        Table root = new Table();
        root.setFillParent(true);
        stage.addActor(root);

        Label title = new Label(loc.get("pause.title"), skin, "title");
        root.add(title).padBottom(40).row();

        root.add(menuButton(loc.get("pause.continue"), () -> game.resumeGame(gameScreen))).width(320).padBottom(16).row();
        root.add(menuButton(loc.get("pause.cheats"), this::showCheatsDialog)).width(320).padBottom(16).row();
        root.add(menuButton(loc.get("pause.settings"), () -> game.showSettings(this))).width(320).padBottom(16).row();
        root.add(menuButton(loc.get("pause.saveQuit"), this::showSaveSlotDialog)).width(320).padTop(16).row();
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        gameScreen.renderFrozenFrame();

        stage.act(delta);
        stage.draw();
    }

    private void showCheatsDialog() {
        Dialog dialog = new Dialog(loc.get("guide.cheats"), skin);
        StringBuilder sb = new StringBuilder();
        for (CheatCode cheat : GuideData.getCheatCodes()) {
            sb.append(cheat.getCode()).append("  -  ").append(cheat.getDescription()).append("\n");
        }
        Label label = new Label(sb.toString(), skin);
        label.setWrap(true);
        dialog.getContentTable().add(label).width(500).pad(20);
        dialog.button(loc.get("common.ok"));
        dialog.show(stage);
    }

    private void showSaveSlotDialog() {
        Dialog dialog = new Dialog(loc.get("pause.saveQuit"), skin);
        Table content = dialog.getContentTable();
        for (int i = 1; i <= SaveManager.SAVE_SLOT_COUNT; i++) {
            final int slotId = i;
            boolean used = SaveManager.isSlotUsed(slotId);
            TextButton slotBtn = new TextButton(
                loc.get("start.loadSlot") + " " + i + (used ? " " + loc.get("pause.slotOverwrite") : " " + loc.get("pause.slotEmpty")), skin);
            slotBtn.addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    GameModel model = gameScreen.getModel();
                    SaveManager.save(slotId, model.toSaveData(slotId));
                    dialog.hide();
                    game.showMainMenu();
                }
            });
            content.add(slotBtn).width(280).pad(6).row();
        }
        dialog.button(loc.get("common.cancel"));
        dialog.show(stage);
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
