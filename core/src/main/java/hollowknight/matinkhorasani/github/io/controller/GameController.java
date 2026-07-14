package hollowknight.matinkhorasani.github.io.controller;

import com.badlogic.gdx.Gdx;
import hollowknight.matinkhorasani.github.io.model.*;

public class GameController {
    private GameModel model;
    private InputHandler inputHandler;
    private PhysicsController physicsController;
    public GameController(GameModel model) {
        this.model = model;
        this.inputHandler = new InputHandler();
        this.physicsController = new PhysicsController(model);
        Gdx.input.setInputProcessor(inputHandler);
    }
    public InputHandler getInputHandler() {
        return inputHandler;
    }

    public void update(float delta) {
        if (model.getGameState() == GameState.DEAD) {
            handleDeadState(delta);
            inputHandler.clearFrameInputs();
            return;
        }

        if (model.getGameState() == GameState.WIN) return;
        Knight knight = model.getKnight();
        handleCheats();
        handleInput(knight, delta);
        physicsController.update(delta);
        knight.tickStateAnimTime(delta);
        knight.update(delta);
        inputHandler.clearFrameInputs();
        model.update(delta);
    }
    private void handleInput(Knight knight, float delta) {
        handleMovement(knight);
        handleJump(knight, delta);
        handleDash(knight);
        handleAttack(knight);
        handleFocus(knight, delta);
        handleSpells(knight);
    }
    private void handleMovement(Knight knight) {
        if (inputHandler.isLeftPressed() && !inputHandler.isRightPressed()) {
            knight.moveLeft();
        }
        else if (inputHandler.isRightPressed() && !inputHandler.isLeftPressed()) {
            knight.moveRight();
        }
        else {
            knight.stopHorizontal();
        }
    }
    private void handleJump(Knight knight, float delta) {
        if (inputHandler.isJumpJustPressed()) {
            if (knight.isOnGround()) { // برای اینکه ببینیم جامپ داریم یا دابل جامپ
                knight.jump();
            }
            else {
                knight.doubleJump();
            }
        }
        if (inputHandler.isJumpHeld()) {
            knight.applyJumpHold(delta);
        }
        if (inputHandler.isJumpJustReleased()) {
            knight.cutJump();
        }
    }
    private void handleDash(Knight knight) {
        if (inputHandler.isDashJustPressed()) {
            knight.dash();
        }
    }
    private void handleAttack(Knight knight) {
        if (!inputHandler.isAttackJustPressed()) return;
        if (!knight.isOnGround() && inputHandler.isDownPressed()) { // for pogo attack
            if (knight.attack(AttackDirection.DOWN)) {
                model.checkPogoHit();
            }
        }
        else if (inputHandler.isUpPressed()) { // حمله به بالا
            knight.attack(AttackDirection.UP);
            model.checkNailHits();
        }
        else {
            // حمله‌ی معمولی
            knight.attack(AttackDirection.SIDE);
            model.checkNailHits();
        }
    }
    private void handleFocus(Knight knight, float delta) {
        if (inputHandler.isFocusHeld()) {
            if (!knight.isFocusing()) {
                knight.startFocus();
            }
            else {
                knight.updateFocus();
            }
        }
        else {
            knight.cancelFocus();
        }

    }
    private void handleSpells(Knight knight) {
        if (inputHandler.isVengefulJustPressed()) {
            model.castVengefulSpirit();
        }
        if (inputHandler.isWraithsJustPressed()) {
            model.castHowlingWraiths();
        }
    }
    private void handleDeadState(float delta) {
        Knight knight = model.getKnight();
        knight.tickStateAnimTime(delta);
        if (knight.getStateAnimTime() > GameConfig.DEATH_ANIM_DURATION) {
            model.respawnAfterDeath();
        }
    }
    private void handleCheats() {
        if (inputHandler.isCheatTeleportBossJustPressed()) {
            model.cheatTeleportToBossArena();
        }
        if (inputHandler.isCheatSoulRefillJustPressed()) {
            model.cheatRefillSoul();
        }
        if (inputHandler.isCheatEmergencyHealJustPressed()) {
            model.getKnight().toggleEmergencyHealCheat();
        }
        if (inputHandler.isCheatKillAllJustPressed()) {
            model.cheatKillAllEnemies();
        }
    }
}
