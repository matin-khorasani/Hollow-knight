package hollowknight.matinkhorasani.github.io.model;

import com.badlogic.gdx.Input;
import hollowknight.matinkhorasani.github.io.utils.LocalizationManager;


public enum GameAction {
    MOVE_LEFT("action.moveLeft", Input.Keys.LEFT),
    MOVE_RIGHT("action.moveRight", Input.Keys.RIGHT),
    MOVE_UP("action.moveUp", Input.Keys.UP),
    MOVE_DOWN("action.moveDown", Input.Keys.DOWN),
    JUMP("action.jump", Input.Keys.Z),
    ATTACK("action.attack", Input.Keys.X),
    DASH("action.dash", Input.Keys.C),
    FOCUS("action.focus", Input.Keys.A),
    VENGEFUL_SPELL("action.vengefulSpell", Input.Keys.Q),
    WRAITHS_SPELL("action.wraithsSpell", Input.Keys.E),
    INVENTORY("action.inventory", Input.Keys.I);

    private final String displayNameKey;
    private final int defaultKey;

    GameAction(String displayNameKey, int defaultKey) {
        this.displayNameKey = displayNameKey;
        this.defaultKey = defaultKey;
    }

    public String getDisplayName() {
        return LocalizationManager.getInstance().get(displayNameKey);
    }

    public int getDefaultKey() {
        return defaultKey;
    }
}
