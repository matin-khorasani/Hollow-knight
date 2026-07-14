package hollowknight.matinkhorasani.github.io.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.viewport.FitViewport;
import hollowknight.matinkhorasani.github.io.model.achievements.Achievement;
import hollowknight.matinkhorasani.github.io.model.achievements.AchievementObserver;
import hollowknight.matinkhorasani.github.io.utils.LocalizationManager;

import java.util.ArrayDeque;
import java.util.Deque;

public class AchievementPopupOverlay implements AchievementObserver {
    private static final float DISPLAY_SECONDS = 3.5f;
    private static final float FADE_SECONDS = 0.4f;
    private static final float ICON_SIZE = 48f;

    private final Stage stage;
    private final Skin skin;
    private final AchievementIcons icons;
    private final LocalizationManager loc = LocalizationManager.getInstance();

    private final Deque<Achievement> queue = new ArrayDeque<>();
    private Table currentCard;
    private float currentCardTimer;

    public AchievementPopupOverlay(Skin skin, float worldWidth, float worldHeight) {
        this.skin = skin;
        this.icons = new AchievementIcons();
        this.icons.load();
        this.stage = new Stage(new FitViewport(worldWidth, worldHeight), new SpriteBatch());
    }

    @Override
    public void onAchievementUnlocked(Achievement achievement) {
        queue.addLast(achievement);
    }

    public void update(float delta) {
        if (currentCard == null && !queue.isEmpty()) {
            showNext();
        }
        if (currentCard != null) {
            currentCardTimer -= delta;
            if (currentCardTimer <= 0) {
                Table toRemove = currentCard;
                currentCard = null;
                toRemove.addAction(Actions.sequence(
                    Actions.fadeOut(FADE_SECONDS),
                    Actions.removeActor()
                ));
            }
        }
        stage.act(delta);
    }

    public void render() {
        stage.draw();
    }

    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    private void showNext() {
        Achievement achievement = queue.pollFirst();
        currentCard = buildCard(achievement);
        currentCardTimer = DISPLAY_SECONDS;
        currentCard.getColor().a = 0f;
        currentCard.addAction(Actions.fadeIn(FADE_SECONDS));
        stage.addActor(currentCard);
    }

    private Table buildCard(Achievement achievement) {
        Table card = new Table();
        card.setBackground(skin.getDrawable("bgDark"));
        card.pad(10f);

        Image icon = new Image(icons.get(achievement.getId()));
        card.add(icon).size(ICON_SIZE).padRight(12f);

        Table textCol = new Table();
        Label header = new Label(loc.get("achievements.unlocked"), skin);
        header.setColor(Color.GOLD);
        Label title = new Label(loc.get(achievement.getTitleKey()), skin);
        textCol.add(header).left().row();
        textCol.add(title).left();
        card.add(textCol).left();

        card.pack();
        float worldWidth = stage.getViewport().getWorldWidth();
        float worldHeight = stage.getViewport().getWorldHeight();
        card.setPosition(worldWidth / 2f - card.getWidth() / 2f, worldHeight - card.getHeight() - 24f);
        return card;
    }

    public void dispose() {
        stage.dispose();
        icons.dispose();
    }
}
