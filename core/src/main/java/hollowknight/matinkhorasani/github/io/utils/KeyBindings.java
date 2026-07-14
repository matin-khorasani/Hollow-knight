package hollowknight.matinkhorasani.github.io.utils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.utils.ObjectMap;
import hollowknight.matinkhorasani.github.io.model.GameAction;
public class KeyBindings {
    private static final String PREFS_NAME = "hollowknight-keybindings";
    private static KeyBindings instance;

    private final Preferences prefs;
    private final ObjectMap<GameAction, Integer> bindings = new ObjectMap<>();

    private KeyBindings() {
        prefs = Gdx.app.getPreferences(PREFS_NAME);
        load();
    }

    public static KeyBindings getInstance() {
        if (instance == null) {
            instance = new KeyBindings();
        }
        return instance;
    }

    public int getKey(GameAction action) {
        return bindings.get(action, action.getDefaultKey());
    }

    public boolean rebind(GameAction action, int newKeycode) {
        for (ObjectMap.Entry<GameAction, Integer> entry : bindings) {
            if (!entry.key.equals(action) && entry.value == newKeycode) {
                return false;
            }
        }
        bindings.put(action, newKeycode);
        save();
        return true;
    }

    public void resetToDefaults() {
        bindings.clear();
        for (GameAction action : GameAction.values()) {
            bindings.put(action, action.getDefaultKey());
        }
        save();
    }

    private void load() {
        for (GameAction action : GameAction.values()) {
            int key = prefs.getInteger(action.name(), action.getDefaultKey());
            bindings.put(action, key);
        }
    }

    private void save() {
        for (ObjectMap.Entry<GameAction, Integer> entry : bindings) {
            prefs.putInteger(entry.key.name(), entry.value);
        }
        prefs.flush();
    }
}
