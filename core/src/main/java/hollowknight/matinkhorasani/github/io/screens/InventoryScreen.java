package hollowknight.matinkhorasani.github.io.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.ImageTextButton;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import hollowknight.matinkhorasani.github.io.HollowKnightGame;
import hollowknight.matinkhorasani.github.io.model.CharmInventory;
import hollowknight.matinkhorasani.github.io.model.CharmType;
import hollowknight.matinkhorasani.github.io.model.Knight;
import hollowknight.matinkhorasani.github.io.utils.LocalizationManager;

import java.util.EnumMap;
import java.util.Map;


public class InventoryScreen extends BaseMenuScreen {
    private final HollowKnightGame game;
    private final GameScreen gameScreen;
    private final Knight knight;
    private final LocalizationManager loc = LocalizationManager.getInstance();

    private final Map<CharmType, ImageTextButton> charmButtons = new EnumMap<>(CharmType.class);
    private final Map<CharmType, Texture> iconTextures = new EnumMap<>(CharmType.class);
    private Label notchLabel;

    public InventoryScreen(HollowKnightGame game, GameScreen gameScreen, Knight knight) {
        this.game = game;
        this.gameScreen = gameScreen;
        this.knight = knight;
    }

    @Override
    protected void buildUi() {
        Image dim = new Image(skin.getDrawable("bgDark"));
        dim.setFillParent(true);
        stage.addActor(dim);

        Table root = new Table();
        root.setFillParent(true);
        stage.addActor(root);

        Label title = new Label(loc.get("inventory.title"), skin, "title");
        root.add(title).padBottom(32).row();

        Table grid = new Table();
        int columns = 4;
        int i = 0;
        for (CharmType type : CharmType.values()) {
            ImageTextButton button = charmButton(type);
            charmButtons.put(type, button);
            grid.add(button).size(160, 150).pad(10);
            i++;
            if (i % columns == 0) grid.row();
        }
        root.add(grid).padBottom(24).row();

        notchLabel = new Label("", skin);
        root.add(notchLabel).padBottom(32).row();

        root.add(menuButton(loc.get("inventory.close"), () -> game.resumeGame(gameScreen)))
            .width(320).row();

        refreshButtons();
    }

    private ImageTextButton charmButton(CharmType type) {
        Texture texture = new Texture(Gdx.files.internal(type.getIconPath()));
        iconTextures.put(type, texture);
        TextButton.TextButtonStyle base = skin.get(TextButton.TextButtonStyle.class);
        ImageTextButton.ImageTextButtonStyle style = new ImageTextButton.ImageTextButtonStyle(
            base.up, base.down, base.checked, base.font);
        style.imageUp = new TextureRegionDrawable(new TextureRegion(texture));

        ImageTextButton button = new ImageTextButton(type.getDisplayName(), style);
        button.getImageCell().size(64, 64).padBottom(6).row();
        button.getLabel().setFontScale(0.55f);
        button.getLabel().setWrap(true);
        button.getLabel().setAlignment(com.badlogic.gdx.utils.Align.center);
        button.getLabelCell().width(120).padTop(4);

        button.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                knight.getCharms().toggle(type);
                refreshButtons();
            }
        });
        return button;
    }

    private void refreshButtons() {
        CharmInventory charms = knight.getCharms();
        for (CharmType type : CharmType.values()) {
            ImageTextButton button = charmButtons.get(type);
            boolean equipped = charms.isEquipped(type);
            button.setText(equipped ? type.getDisplayName() + loc.get("inventory.equippedSuffix") : type.getDisplayName());
            boolean selectable = equipped || charms.canEquip(type);
            button.setDisabled(!selectable);
            button.getImage().setColor(equipped ? com.badlogic.gdx.graphics.Color.WHITE
                : new com.badlogic.gdx.graphics.Color(0.5f, 0.5f, 0.5f, 1f));
        }
        notchLabel.setText(loc.get("inventory.notches") + ": "
            + charms.getUsedNotches() + " / " + CharmInventory.MAX_NOTCHES);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        gameScreen.renderFrozenFrame();
        stage.act(delta);
        stage.draw();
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

    @Override
    public void dispose() {
        super.dispose();
        for (Texture t : iconTextures.values()) t.dispose();
    }
}
