package hollowknight.matinkhorasani.github.io.screens;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.CheckBox;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Slider;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import hollowknight.matinkhorasani.github.io.HollowKnightGame;
import hollowknight.matinkhorasani.github.io.model.GameAction;
import hollowknight.matinkhorasani.github.io.model.Language;
import hollowknight.matinkhorasani.github.io.utils.KeyBindings;
import hollowknight.matinkhorasani.github.io.utils.LocalizationManager;
import hollowknight.matinkhorasani.github.io.utils.SettingsManager;

import java.util.function.Consumer;

public class SettingsScreen extends BaseMenuScreen {
    private final HollowKnightGame game;
    private final Screen returnTo;
    private final SettingsManager settings = SettingsManager.getInstance();
    private final KeyBindings keyBindings = KeyBindings.getInstance();
    private final LocalizationManager loc = LocalizationManager.getInstance();

    public SettingsScreen(HollowKnightGame game, Screen returnTo) {
        this.game = game;
        this.returnTo = returnTo;
    }

    @Override
    protected void buildUi() {
        Table root = new Table();
        root.setFillParent(true);
        root.top().pad(20);
        stage.addActor(root);

        root.add(new Label(loc.get("settings.title"), skin, "title")).padBottom(16).row();

        Table content = buildContent();
        ScrollPane scrollPane = new ScrollPane(content, skin);
        scrollPane.setFadeScrollBars(false);
        scrollPane.setScrollingDisabled(true, false);
        stage.setScrollFocus(scrollPane);
        root.add(scrollPane).width(900).height(560).padBottom(16).row();

        TextButton back = simpleButton(loc.get("settings.back"), () -> game.setScreen(returnTo));
        root.add(back).width(200).row();
    }

    private Table buildContent() {
        Table content = new Table();
        content.top().pad(10);
        content.defaults().pad(4);
        content.add(new Label(loc.get("settings.musicVolume"), skin)).left();
        Slider volumeSlider = new Slider(0f, 1f, 0.01f, false, skin);
        volumeSlider.setValue(settings.getMusicVolume());
        volumeSlider.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                settings.setMusicVolume(volumeSlider.getValue());
            }
        });
        content.add(volumeSlider).width(300).colspan(2).padBottom(10).row();

        addToggleRow(content, loc.get("settings.musicMute"), settings.isMusicMuted(), settings::setMusicMuted);
        addToggleRow(content, loc.get("settings.sfxMute"), settings.isSfxMuted(), settings::setSfxMuted);

        TextButton resetAudio = simpleButton(loc.get("settings.resetAudio"), () -> {
            settings.resetAudioDefaults();
            game.showSettings(returnTo);
        });
        content.add(resetAudio).colspan(3).width(320).padTop(8).padBottom(20).row();
        content.add(new Label(loc.get("settings.controls"), skin, "title")).colspan(3).padBottom(10).row();
        for (GameAction action : GameAction.values()) {
            content.add(new Label(action.getDisplayName(), skin)).left().padRight(20);
            TextButton rebindButton = new TextButton(Input.Keys.toString(keyBindings.getKey(action)), skin);
            rebindButton.addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    startRebind(action, rebindButton);
                }
            });
            content.add(rebindButton).colspan(2).width(200).row();
        }
        TextButton resetControls = simpleButton(loc.get("settings.resetControls"), () -> {
            keyBindings.resetToDefaults();
            game.showSettings(returnTo);
        });
        content.add(resetControls).colspan(3).width(320).padTop(8).padBottom(20).row();
        content.add(new Label(loc.get("settings.brightness"), skin)).left();
        Slider brightnessSlider = new Slider(0f, 1f, 0.01f, false, skin);
        brightnessSlider.setValue(settings.getBrightness());
        brightnessSlider.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                settings.setBrightness(brightnessSlider.getValue());
            }
        });
        content.add(brightnessSlider).width(300).colspan(2).padBottom(20).row();

        // --- زبان (امتیازی) ---
        content.add(new Label(loc.get("settings.language"), skin)).left();
        TextButton languageButton = new TextButton(settings.getLanguage().getLabel(), skin);
        languageButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                settings.setLanguage(settings.getLanguage().next());
                game.showSettings(returnTo); // رفرش کامل تا متن همه‌ی عناصر آپدیت بشه
            }
        });
        content.add(languageButton).colspan(2).width(200).padBottom(10).row();

        return content;
    }

    private void addToggleRow(Table content, String label, boolean initial, Consumer<Boolean> onChange) {
        content.add(new Label(label, skin)).left();
        CheckBox checkBox = new CheckBox("", skin);
        checkBox.setChecked(initial);
        checkBox.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                onChange.accept(checkBox.isChecked());
            }
        });
        content.add(checkBox).colspan(2).left().padBottom(10).row();
    }

    private TextButton simpleButton(String text, Runnable onClick) {
        TextButton button = new TextButton(text, skin);
        button.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                onClick.run();
            }
        });
        return button;
    }
    private void startRebind(GameAction action, TextButton button) {
        button.setText(loc.get("settings.pressKey"));
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean keyDown(int keycode) {
                if (keycode != Input.Keys.ESCAPE) {
                    keyBindings.rebind(action, keycode);
                }
                button.setText(Input.Keys.toString(keyBindings.getKey(action)));
                Gdx.input.setInputProcessor(stage);
                return true;
            }
        });
    }
}
