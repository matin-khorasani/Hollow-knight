package hollowknight.matinkhorasani.github.io.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputProcessor;
import hollowknight.matinkhorasani.github.io.model.GameAction;
import hollowknight.matinkhorasani.github.io.utils.KeyBindings;
public class InputHandler implements InputProcessor {
    private final KeyBindings keyBindings = KeyBindings.getInstance();

    private boolean leftHeld;
    private boolean rightHeld;
    private boolean upHeld;
    private boolean downHeld;
    private boolean jumpHeld;
    private boolean focusHeld;

    private boolean jumpJustPressed;
    private boolean attackJustPressed;
    private boolean dashJustPressed;
    private boolean vengefulJustPressed;
    private boolean wraithsJustPressed;
    private boolean pauseJustPressed;
    private boolean jumpJustReleased;
    private boolean inventoryJustPressed;
    private boolean cheatTeleportBossJustPressed;
    private boolean cheatSoulRefillJustPressed;
    private boolean cheatEmergencyHealJustPressed;
    private boolean cheatKillAllJustPressed;

    @Override
    public boolean keyDown(int keycode) {
        if (keycode == keyBindings.getKey(GameAction.MOVE_LEFT)) {
            leftHeld = true;
        } else if (keycode == keyBindings.getKey(GameAction.MOVE_RIGHT)) {
            rightHeld = true;
        } else if (keycode == keyBindings.getKey(GameAction.MOVE_UP)) {
            upHeld = true;
        } else if (keycode == keyBindings.getKey(GameAction.MOVE_DOWN)) {
            downHeld = true;
        } else if (keycode == keyBindings.getKey(GameAction.JUMP)) {
            jumpHeld = true;
            jumpJustPressed = true;
        } else if (keycode == keyBindings.getKey(GameAction.ATTACK)) {
            attackJustPressed = true;
        } else if (keycode == keyBindings.getKey(GameAction.DASH)) {
            dashJustPressed = true;
        } else if (keycode == keyBindings.getKey(GameAction.FOCUS)) {
            focusHeld = true;
        } else if (keycode == keyBindings.getKey(GameAction.VENGEFUL_SPELL)) {
            vengefulJustPressed = true;
        } else if (keycode == keyBindings.getKey(GameAction.WRAITHS_SPELL)) {
            wraithsJustPressed = true;
        }else if (keycode == Input.Keys.P
            && (Gdx.input.isKeyPressed(Input.Keys.CONTROL_LEFT))) {
            cheatTeleportBossJustPressed = true;
        } else if (keycode == Input.Keys.H
            && (Gdx.input.isKeyPressed(Input.Keys.CONTROL_LEFT) || Gdx.input.isKeyPressed(Input.Keys.CONTROL_RIGHT))) {
            cheatEmergencyHealJustPressed = true;
        } else if (keycode == Input.Keys.K
            && (Gdx.input.isKeyPressed(Input.Keys.CONTROL_LEFT) || Gdx.input.isKeyPressed(Input.Keys.CONTROL_RIGHT))) {
            cheatKillAllJustPressed = true;
        }else if (keycode == Input.Keys.O
            && (Gdx.input.isKeyPressed(Input.Keys.CONTROL_LEFT))) {
            cheatSoulRefillJustPressed = true;
        }else if (keycode == keyBindings.getKey(GameAction.INVENTORY)) {
            inventoryJustPressed = true;
        }
        else if (keycode == Input.Keys.ESCAPE) {
            // پاز همیشه روی Escape ثابته و قابل بایند مجدد نیست
            pauseJustPressed = true;
        }
        return false;
    }

    @Override
    public boolean keyUp(int keycode) {
        if (keycode == keyBindings.getKey(GameAction.MOVE_LEFT)) {
            leftHeld = false;
        } else if (keycode == keyBindings.getKey(GameAction.MOVE_RIGHT)) {
            rightHeld = false;
        } else if (keycode == keyBindings.getKey(GameAction.MOVE_UP)) {
            upHeld = false;
        } else if (keycode == keyBindings.getKey(GameAction.MOVE_DOWN)) {
            downHeld = false;
        } else if (keycode == keyBindings.getKey(GameAction.JUMP)) {
            jumpHeld = false;
            jumpJustReleased = true;
        } else if (keycode == keyBindings.getKey(GameAction.FOCUS)) {
            focusHeld = false;
        }
        return false;
    }

    public void clearFrameInputs() {
        jumpJustPressed = false;
        jumpJustReleased = false;
        attackJustPressed = false;
        dashJustPressed = false;
        vengefulJustPressed = false;
        wraithsJustPressed = false;
        pauseJustPressed = false;
        inventoryJustPressed = false;
        cheatTeleportBossJustPressed = false;
        cheatSoulRefillJustPressed = false;
        cheatEmergencyHealJustPressed = false;
        cheatKillAllJustPressed = false;
    }

    public boolean isLeftPressed() {
        return leftHeld;
    }

    public boolean isRightPressed() {
        return rightHeld;
    }

    public boolean isUpPressed() {
        return upHeld;
    }

    public boolean isDownPressed() {
        return downHeld;
    }

    public boolean isJumpHeld() {
        return jumpHeld;
    }

    public boolean isJumpJustPressed() {
        return jumpJustPressed;
    }

    public boolean isJumpJustReleased() {
        return jumpJustReleased;
    }

    public boolean isAttackJustPressed() {
        return attackJustPressed;
    }

    public boolean isDashJustPressed() {
        return dashJustPressed;
    }

    public boolean isFocusHeld() {
        return focusHeld;
    }

    public boolean isVengefulJustPressed() {
        return vengefulJustPressed;
    }

    public boolean isWraithsJustPressed() {
        return wraithsJustPressed;
    }

    public boolean isPauseJustPressed() {
        return pauseJustPressed;
    }

    public boolean isInventoryJustPressed() {
        return inventoryJustPressed;
    }

    @Override
    public boolean keyTyped(char c) {
        return false;
    }

    @Override
    public boolean touchDown(int x, int y, int p, int b) {
        return false;
    }

    @Override
    public boolean touchUp(int x, int y, int p, int b) {
        return false;
    }

    @Override
    public boolean touchCancelled(int x, int y, int p, int b) {
        return false;
    }

    @Override
    public boolean touchDragged(int x, int y, int p) {
        return false;
    }

    @Override
    public boolean mouseMoved(int x, int y) {
        return false;
    }

    @Override
    public boolean scrolled(float ax, float ay) {
        return false;
    }
    public boolean isCheatTeleportBossJustPressed() {
        return cheatTeleportBossJustPressed;
    }
    public boolean isCheatSoulRefillJustPressed() {
        return cheatSoulRefillJustPressed;
    }
    public boolean isCheatEmergencyHealJustPressed() { return cheatEmergencyHealJustPressed; }
    public boolean isCheatKillAllJustPressed() { return cheatKillAllJustPressed; }

}
