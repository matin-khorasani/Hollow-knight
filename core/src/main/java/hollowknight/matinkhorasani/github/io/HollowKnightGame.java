package hollowknight.matinkhorasani.github.io;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import hollowknight.matinkhorasani.github.io.controller.GameController;
import hollowknight.matinkhorasani.github.io.model.GameModel;
import hollowknight.matinkhorasani.github.io.model.GameSaveData;
import hollowknight.matinkhorasani.github.io.screens.AchievementsScreen;
import hollowknight.matinkhorasani.github.io.screens.GameScreen;
import hollowknight.matinkhorasani.github.io.screens.GuideScreen;
import hollowknight.matinkhorasani.github.io.screens.InventoryScreen;
import hollowknight.matinkhorasani.github.io.screens.MainMenuScreen;
import hollowknight.matinkhorasani.github.io.screens.PauseScreen;
import hollowknight.matinkhorasani.github.io.screens.SettingsScreen;
import hollowknight.matinkhorasani.github.io.screens.StartGameScreen;
import hollowknight.matinkhorasani.github.io.screens.WinScreen;
import hollowknight.matinkhorasani.github.io.utils.AudioManager;
import hollowknight.matinkhorasani.github.io.utils.SettingsManager;

public class HollowKnightGame extends Game {

    @Override
    public void create() {
        SettingsManager.getInstance(); // لود اولیه‌ی تنظیمات ذخیره‌شده
        showMainMenu();
    }

    @Override
    public void render() {
        AudioManager.getInstance().update(Gdx.graphics.getDeltaTime());
        super.render();
    }

    public void showMainMenu() {
        setScreen(new MainMenuScreen(this));
    }

    public void showStartGame() {
        setScreen(new StartGameScreen(this));
    }

    public void showSettings(Screen returnTo) {
        setScreen(new SettingsScreen(this, returnTo));
    }

    public void showGuide(Screen returnTo) {
        setScreen(new GuideScreen(this, returnTo));
    }

    public void showAchievements() {
        setScreen(new AchievementsScreen(this));
    }

    public void startNewGame() {
        GameModel model = new GameModel();
        GameController controller = new GameController(model);
        GameScreen gameScreen = new GameScreen(model, controller, this);
        setScreen(gameScreen);
    }

    public void showPause(GameScreen gameScreen) {
        setScreen(new PauseScreen(this, gameScreen));
    }

    public void showInventory(GameScreen gameScreen) {
        setScreen(new InventoryScreen(this, gameScreen, gameScreen.getKnight()));
    }

    public void resumeGame(GameScreen gameScreen) {
        setScreen(gameScreen);
    }

    public void showWinScreen(GameModel model) {
        setScreen(new WinScreen(this, model));
    }
    public void startGameFromSave(GameSaveData data) {
        GameModel model = GameModel.fromSaveData(data);
        GameController controller = new GameController(model);
        GameScreen gameScreen = new GameScreen(model, controller, this);
        setScreen(gameScreen);
    }

    @Override
    public void dispose() {
        Screen current = getScreen();
        if (current != null) current.dispose();
        super.dispose();
    }
}
