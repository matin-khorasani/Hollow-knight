package hollowknight.matinkhorasani.github.io.screens;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import hollowknight.matinkhorasani.github.io.HollowKnightGame;
import hollowknight.matinkhorasani.github.io.model.AbilityInfo;
import hollowknight.matinkhorasani.github.io.model.CheatCode;
import hollowknight.matinkhorasani.github.io.model.GameAction;
import hollowknight.matinkhorasani.github.io.model.GuideData;
import hollowknight.matinkhorasani.github.io.utils.KeyBindings;
import hollowknight.matinkhorasani.github.io.utils.LocalizationManager;

public class GuideScreen extends BaseMenuScreen {
    private final HollowKnightGame game;
    private final Screen returnTo;
    private final LocalizationManager loc = LocalizationManager.getInstance();

    public GuideScreen(HollowKnightGame game, Screen returnTo) {
        this.game = game;
        this.returnTo = returnTo;
    }

    @Override
    protected void buildUi() {
        Table root = new Table();
        root.setFillParent(true);
        root.top().pad(30);
        stage.addActor(root);

        root.add(new Label(loc.get("guide.title"), skin, "title")).padBottom(20).row();

        Table content = new Table();
        content.top();

        content.add(new Label(loc.get("guide.controls"), skin, "title")).left().padBottom(8).row();
        KeyBindings keyBindings = KeyBindings.getInstance();
        for (GameAction action : GameAction.values()) {
            String line = action.getDisplayName() + "  —  " + Input.Keys.toString(keyBindings.getKey(action));
            content.add(new Label(line, skin)).left().padBottom(4).row();
        }

        content.add(new Label(loc.get("guide.abilities"), skin, "title")).left().padTop(20).padBottom(8).row();
        for (AbilityInfo ability : GuideData.getAbilities()) {
            Label label = new Label(ability.getName() + ": " + ability.getDescription(), skin);
            label.setWrap(true);
            content.add(label).left().width(700).padBottom(6).row();
        }

        content.add(new Label(loc.get("guide.cheats"), skin, "title")).left().padTop(20).padBottom(8).row();
        for (CheatCode cheat : GuideData.getCheatCodes()) {
            Label label = new Label(cheat.getCode() + "  —  " + cheat.getDescription(), skin);
            label.setWrap(true);
            content.add(label).left().width(700).padBottom(6).row();
        }

        ScrollPane scrollPane = new ScrollPane(content, skin);
        scrollPane.setFadeScrollBars(false);
        root.add(scrollPane).width(800).height(500).padBottom(20).row();

        TextButton back = new TextButton(loc.get("guide.back"), skin);
        back.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(returnTo);
            }
        });
        root.add(back).width(200).row();
    }
}
