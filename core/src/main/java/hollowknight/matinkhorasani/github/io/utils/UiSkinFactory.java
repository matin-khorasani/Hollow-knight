package hollowknight.matinkhorasani.github.io.utils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.ui.CheckBox;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

public class UiSkinFactory {

    private static final String ATLAS_PATH = "ui/Hollow Knight skin.atlas";
    private static final String JSON_PATH = "ui/Hollow Knight skin.json";

    private UiSkinFactory() {
    }

    public static Skin create() {
        TextureAtlas atlas = new TextureAtlas(Gdx.files.internal(ATLAS_PATH));
        Skin skin = new Skin(Gdx.files.internal(JSON_PATH), atlas);
        addCheckBoxStyle(skin);
        return skin;
    }

    private static void addCheckBoxStyle(Skin skin) {
        CheckBox.CheckBoxStyle checkBoxStyle = new CheckBox.CheckBoxStyle();
        Texture offTexture = buildCheckboxTexture(false);
        Texture onTexture = buildCheckboxTexture(true);
        skin.add("checkboxOffTexture", offTexture);
        skin.add("checkboxOnTexture", onTexture);

        checkBoxStyle.checkboxOff = new TextureRegionDrawable(new TextureRegion(offTexture));
        checkBoxStyle.checkboxOn = new TextureRegionDrawable(new TextureRegion(onTexture));
        checkBoxStyle.font = skin.getFont("default");
        checkBoxStyle.fontColor = skin.getColor("white");
        skin.add("default", checkBoxStyle);
    }

    private static Texture buildCheckboxTexture(boolean checked) {
        int size = 28;
        Pixmap pixmap = new Pixmap(size, size, Pixmap.Format.RGBA8888);
        pixmap.setColor(0f, 0f, 0f, 0f);
        pixmap.fill();

        pixmap.setColor(Color.LIGHT_GRAY);
        pixmap.drawRectangle(0, 0, size, size);
        pixmap.drawRectangle(1, 1, size - 2, size - 2);

        if (checked) {
            pixmap.setColor(Color.GOLD);
            int pad = 6;
            pixmap.fillRectangle(pad, pad, size - pad * 2, size - pad * 2);
        }

        Texture texture = new Texture(pixmap);
        pixmap.dispose();
        return texture;
    }
}
