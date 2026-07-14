package hollowknight.matinkhorasani.github.io.screens;

import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import hollowknight.matinkhorasani.github.io.HollowKnightGame;
import hollowknight.matinkhorasani.github.io.model.achievements.Achievement;
import hollowknight.matinkhorasani.github.io.model.achievements.AchievementManager;
import hollowknight.matinkhorasani.github.io.utils.LocalizationManager;
import hollowknight.matinkhorasani.github.io.view.AchievementIcons;

public class AchievementsScreen extends BaseMenuScreen {
    private final HollowKnightGame game;
    private final LocalizationManager loc = LocalizationManager.getInstance();
    private final AchievementIcons icons = new AchievementIcons();

    public AchievementsScreen(HollowKnightGame game) {
        this.game = game;
    }

    @Override
    protected void buildUi() {
        icons.load();

        Table root = new Table();
        root.setFillParent(true);
        stage.addActor(root);

        root.add(new Label(loc.get("menu.achievements"), skin, "title")).padBottom(24).row();

        Table list = new Table();
        list.top();
        for (Achievement achievement : AchievementManager.getInstance().getAllAchievements()) {
            list.add(buildRow(achievement)).growX().padBottom(12f).row();
        }

        ScrollPane scrollPane = new ScrollPane(list, skin);
        scrollPane.setFadeScrollBars(false);
        scrollPane.setScrollingDisabled(true, false);
        root.add(scrollPane).width(760).height(420).padBottom(24).row();

        TextButton back = new TextButton(loc.get("start.back"), skin);
        back.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.showMainMenu();
            }
        });
        root.add(back).width(200).row();
    }

    private Table buildRow(Achievement achievement) {
        boolean unlocked = achievement.isUnlocked();

        Table row = new Table();
        row.pad(8f);

        Image icon = new Image(icons.get(achievement.getId()));
        if (!unlocked) {
            icon.setColor(0.35f, 0.35f, 0.35f, 0.55f);
        }
        row.add(icon).size(56f).padRight(16f);

        String titleText = loc.get(achievement.getTitleKey());
        String descText = loc.get(achievement.getDescriptionKey());

        Table textCol = new Table();
        Label title = new Label(titleText, skin);
        Label desc = new Label(descText, skin);
        desc.setWrap(true);
        if (!unlocked) {
            title.setColor(0.6f, 0.6f, 0.6f, 1f);
            desc.setColor(0.5f, 0.5f, 0.5f, 1f);
        }
        textCol.add(title).left().row();
        textCol.add(desc).left().width(560f);
        row.add(textCol).left().growX();

        return row;
    }

    @Override
    public void dispose() {
        super.dispose();
        icons.dispose();
    }
}
