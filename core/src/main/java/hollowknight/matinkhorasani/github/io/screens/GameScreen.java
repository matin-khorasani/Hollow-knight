package hollowknight.matinkhorasani.github.io.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.FitViewport;
import hollowknight.matinkhorasani.github.io.HollowKnightGame;
import hollowknight.matinkhorasani.github.io.controller.GameController;
import hollowknight.matinkhorasani.github.io.model.GameAction;
import hollowknight.matinkhorasani.github.io.model.GameConfig;
import hollowknight.matinkhorasani.github.io.model.GameModel;
import hollowknight.matinkhorasani.github.io.model.GameState;
import hollowknight.matinkhorasani.github.io.model.Knight;
import hollowknight.matinkhorasani.github.io.model.achievements.AchievementManager;
import hollowknight.matinkhorasani.github.io.utils.KeyBindings;
import hollowknight.matinkhorasani.github.io.utils.SettingsManager;
import hollowknight.matinkhorasani.github.io.utils.UiSkinFactory;
import hollowknight.matinkhorasani.github.io.view.AchievementPopupOverlay;
import hollowknight.matinkhorasani.github.io.view.GameRenderer;
import hollowknight.matinkhorasani.github.io.view.HUD;

public class GameScreen extends ScreenAdapter {
    public static final float WORLD_WIDTH = 1280f;
    public static final float WORLD_HEIGHT = 720f;

    private final GameModel model;
    private final GameController controller;
    private final HollowKnightGame game;

    private boolean initialized = false;

    private OrthographicCamera camera;
    private FitViewport viewport;
    private SpriteBatch batch;
    private GameRenderer gameRenderer;
    private HUD hud;
    private Texture brightnessOverlayTexture;
    private AchievementPopupOverlay achievementPopup;

    public GameScreen(GameModel model, GameController controller, HollowKnightGame game) {
        this.model = model;
        this.controller = controller;
        this.game = game;
    }

    @Override
    public void show() {
        if (!initialized) {
            camera = new OrthographicCamera();
            viewport = new FitViewport(WORLD_WIDTH, WORLD_HEIGHT, camera);
            batch = new SpriteBatch();
            gameRenderer = new GameRenderer(model, camera, batch);
            //hud  = new HUD(model, batch);

            Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
            pixmap.setColor(Color.BLACK);
            pixmap.fill();
            brightnessOverlayTexture = new Texture(pixmap);
            pixmap.dispose();

            achievementPopup = new AchievementPopupOverlay(UiSkinFactory.create(), WORLD_WIDTH, WORLD_HEIGHT);
            AchievementManager.getInstance().addObserver(achievementPopup);

            initialized = true;
        }
        Gdx.input.setInputProcessor(controller.getInputHandler());
    }
    public void renderFrozenFrame() {
        updateCamera();
        viewport.apply();
        gameRenderer.render(0f);
    }

    @Override
    public void render(float delta) {
        if (model.getGameState() == GameState.WIN) {
            game.showWinScreen(model);
            return;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            game.showPause(this);
            return;
        }
        if (Gdx.input.isKeyJustPressed(KeyBindings.getInstance().getKey(GameAction.INVENTORY))) {
            game.showInventory(this);
            return;
        }

        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        controller.update(delta);
        updateCamera();
        gameRenderer.render(delta);
        //hud.render();

        renderBrightnessOverlay();

        achievementPopup.update(delta);
        achievementPopup.render();
    }

    private void renderBrightnessOverlay() {
        float brightness = SettingsManager.getInstance().getBrightness(); // 1 = عادی، 0 = تاریک کامل
        float darkenAlpha = 1f - brightness;
        if (darkenAlpha <= 0f) return;

        Gdx.gl.glEnable(GL20.GL_BLEND);
        batch.begin();
        batch.setColor(0f, 0f, 0f, darkenAlpha);
        batch.draw(brightnessOverlayTexture, 0, 0, viewport.getWorldWidth(), viewport.getWorldHeight());
        batch.setColor(Color.WHITE);
        batch.end();
    }

    private void updateCamera() {
        float knightX = model.getKnight().position.x;
        float knightY = model.getKnight().position.y;
        float camX = knightX + GameConfig.KNIGHT_WIDTH / 2f;
        float camY = knightY + GameConfig.KNIGHT_HEIGHT / 2f;
        float roomWidth = model.getCurrentRoom().getWidth();
        float roomHeight = model.getCurrentRoom().getHeight();
        camX = Math.max(camX, WORLD_WIDTH / 2f);
        camY = Math.max(camY, WORLD_HEIGHT / 2f);
        if (roomWidth > WORLD_WIDTH) camX = Math.min(camX, roomWidth - WORLD_WIDTH / 2f);
        if (roomHeight > WORLD_HEIGHT) camY = Math.min(camY, roomHeight - WORLD_HEIGHT / 2f);
        camera.position.set(camX, camY, 0);
        camera.update();
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, false);
        if (achievementPopup != null) achievementPopup.resize(width, height);
    }


    public Knight getKnight() {
        return model.getKnight();
    }
    public GameModel getModel() {
        return model;
    }

    public void dispose() {
        if (batch != null) batch.dispose();
        if (gameRenderer != null) gameRenderer.dispose();
        if (brightnessOverlayTexture != null) brightnessOverlayTexture.dispose();
        if (achievementPopup != null) {
            AchievementManager.getInstance().removeObserver(achievementPopup);
            achievementPopup.dispose();
        }
        //hud.dispose();
    }
}
