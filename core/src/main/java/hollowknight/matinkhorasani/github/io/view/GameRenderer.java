package hollowknight.matinkhorasani.github.io.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.tiled.TiledMapImageLayer;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Rectangle;
import hollowknight.matinkhorasani.github.io.model.*;
import hollowknight.matinkhorasani.github.io.model.enemies.*;
import hollowknight.matinkhorasani.github.io.utils.AudioManager;
import hollowknight.matinkhorasani.github.io.utils.CameraShake;

public class GameRenderer {
    private GameModel model;
    private OrthographicCamera camera;
    private SpriteBatch batch;
    private OrthogonalTiledMapRenderer mapRenderer;

    private Animation<TextureRegion> idleAnim;
    private Animation<TextureRegion> runAnim;
    private Animation<TextureRegion> jumpAnim;
    private Animation<TextureRegion> doubleJumpAnim;
    private Animation<TextureRegion> fallAnim;
    private Animation<TextureRegion> dashAnim;
    private Animation<TextureRegion> attackAnim;
    private Animation<TextureRegion> focusAnim;
    private Animation<TextureRegion> hurtAnim;
    private Animation<TextureRegion> deadAnim;
    private Animation<TextureRegion> attackUpAnim;
    private Animation<TextureRegion> attackDownAnim;
    private Animation<TextureRegion> castVengefulAnim;
    private Animation<TextureRegion> castWraithsAnim;

    private Animation<TextureRegion> crawlidWalkAnim;
    private Animation<TextureRegion> crawlidTurnAnim;
    private Animation<TextureRegion> crawlidDeadAnim;
    private Animation<TextureRegion> hornheadWalkAnim;
    private Animation<TextureRegion> hornheadTurnAnim;
    private Animation<TextureRegion> hornheadChargeAnim;
    private Animation<TextureRegion> hornheadAttackAnim;
    private Animation<TextureRegion> hornheadDeadAnim;
    private Animation<TextureRegion> crystalHunterIdleAnim;
    private Animation<TextureRegion> crystalHunterTurnAnim;
    private Animation<TextureRegion> crystalHunterAttackAnim;
    private Animation<TextureRegion> crystalHunterDeadAnim;
    private Animation<TextureRegion> guardianIdleAnim;
    private Animation<TextureRegion> guardianTurnAnim;
    private Animation<TextureRegion> guardianLaserAnim;
    private Animation<TextureRegion> guardianEnrageAnim;
    private Animation<TextureRegion> guardianDeadAnim;
    private Texture projectileTexture;

    private Animation<TextureRegion> falseKnightIdleAnim;
    private Animation<TextureRegion> falseKnightAttackAnticAnim;
    private Animation<TextureRegion> falseKnightAttackAnim;
    private Animation<TextureRegion> falseKnightAttackRecoverAnim;
    private Animation<TextureRegion> falseKnightRunAnticAnim;
    private Animation<TextureRegion> falseKnightRunAnim;
    private Animation<TextureRegion> falseKnightJumpAnticAnim;
    private Animation<TextureRegion> falseKnightJumpAnim;
    private Animation<TextureRegion> falseKnightJumpAttackAnim;
    private Animation<TextureRegion> falseKnightLandAnim;
    private Animation<TextureRegion> falseKnightBodyAnim;
    private Animation<TextureRegion> falseKnightStunRecoverAnim;
    private Animation<TextureRegion> falseKnightDeathHitAnim;
    private Animation<TextureRegion> falseKnightDeathFallAnim;
    private Animation<TextureRegion> falseKnightDeathLandAnim;

    private Animation<TextureRegion> vengefulSpiritAnim;
    private Animation<TextureRegion> howlingWraithsAnim;

    private Animation<TextureRegion> slashEffectAnim;
    private Animation<TextureRegion> upSlashEffectAnim;
    private Animation<TextureRegion> downSlashEffectAnim;
    private Texture laserTexture;

    private TextureRegion breakableWallTexture;

    private float animationTime;
    private ShapeRenderer debugRenderer;

    private HUD hud;

    private Animation<TextureRegion> falseKnightShockwaveAnim;

    private Animation<TextureRegion> vengefulSpiritVoidAnim;
    private Animation<TextureRegion> howlingWraithsVoidAnim;


    public GameRenderer(GameModel model, OrthographicCamera camera, SpriteBatch batch) {
        this.model = model;
        this.camera = camera;
        this.batch = batch;
        loadKnightAnimations();
        loadEnemyAnimations();
        loadBossAnimations();
        loadSpellAnimations();
        setupMapRenderer();
        debugRenderer = new ShapeRenderer();
        hud = new HUD();
        loadBreakableWallAssets();
    }

    private void loadBreakableWallAssets() {
        Texture wallTexture = new Texture("mine_break_wall_trimmed.png");
        breakableWallTexture = new TextureRegion(wallTexture);
    }

    private void loadKnightAnimations() {
        Texture idleSheet = new Texture("Idle.png");
        TextureRegion[] idleFrames = TextureRegion.split(idleSheet, 349, 186)[0];
        idleAnim = new Animation<>(0.1f, idleFrames);
        idleAnim.setPlayMode(Animation.PlayMode.LOOP);

        Texture attackUpSheet = new Texture("UpSlash.png");
        TextureRegion[] attackUpFrames = TextureRegion.split(attackUpSheet, 349, 186)[0];
        attackUpAnim = new Animation<>(0.06f, attackUpFrames);
        attackUpAnim.setPlayMode(Animation.PlayMode.NORMAL);

        Texture attackDownSheet = new Texture("DownSlash.png");
        TextureRegion[] attackDownFrames = TextureRegion.split(attackDownSheet, 349, 186)[0];
        attackDownAnim = new Animation<>(0.06f, attackDownFrames);
        attackDownAnim.setPlayMode(Animation.PlayMode.NORMAL);

        Texture runSheet = new Texture("Run.png");
        TextureRegion[] runFrames = TextureRegion.split(runSheet, 349, 186)[0];
        runAnim = new Animation<>(0.08f, runFrames);
        runAnim.setPlayMode(Animation.PlayMode.LOOP);

        Texture jumpSheet = new Texture("Airborne.png");
        TextureRegion[] jumpFrames = TextureRegion.split(jumpSheet, 349, 186)[0];
        jumpAnim = new Animation<>(0.1f, jumpFrames);
        jumpAnim.setPlayMode(Animation.PlayMode.NORMAL);

        Texture djSheet = new Texture("Double Jump.png");
        TextureRegion[] djFrames = TextureRegion.split(djSheet, 349, 186)[0];
        doubleJumpAnim = new Animation<>(0.08f, djFrames);
        doubleJumpAnim.setPlayMode(Animation.PlayMode.NORMAL);

        int totalFallFrames = 6;
        TextureRegion[] fallFrames = new TextureRegion[totalFallFrames];
        for (int i = 0; i < totalFallFrames; i++) {
            Texture texture = new Texture("Fall_00" + i + ".png");
            fallFrames[i] = new TextureRegion(texture);
        }
        fallAnim = new Animation<>(0.1f, fallFrames);
        fallAnim.setPlayMode(Animation.PlayMode.LOOP);

        Texture dashSheet = new Texture("Dash.png");
        TextureRegion[] dashFrames = TextureRegion.split(dashSheet, 349, 186)[0];
        dashAnim = new Animation<>(0.06f, dashFrames);
        dashAnim.setPlayMode(Animation.PlayMode.NORMAL);

        Texture attackSheet = new Texture("Slash.png");
        TextureRegion[] attackFrames = TextureRegion.split(attackSheet, 349, 186)[0];
        attackAnim = new Animation<>(0.06f, attackFrames);
        attackAnim.setPlayMode(Animation.PlayMode.NORMAL);

        Texture castVengefulSheet = new Texture("Fireball Cast.png");
        TextureRegion[] castVengefulFrames = TextureRegion.split(castVengefulSheet, 349, 186)[0];
        castVengefulAnim = new Animation<>(0.06f, castVengefulFrames);
        castVengefulAnim.setPlayMode(Animation.PlayMode.NORMAL);

        Texture castWraithsSheet = new Texture("Scream.png");
        TextureRegion[] castWraithsFrames = TextureRegion.split(castWraithsSheet, 349, 186)[0];
        castWraithsAnim = new Animation<>(0.06f, castWraithsFrames);
        castWraithsAnim.setPlayMode(Animation.PlayMode.NORMAL);

        Texture startSheet = new Texture("Focus 1.png");
        Texture getSheet = new Texture("Focus 2.png");
        Texture endSheet = new Texture("Focus 3.png");
        TextureRegion[] frames1 = TextureRegion.split(startSheet, 349, 186)[0];
        TextureRegion[] frames2 = TextureRegion.split(getSheet, 349, 186)[0];
        TextureRegion[] frames3 = TextureRegion.split(endSheet, 349, 186)[0];
        TextureRegion[] combinedFrames = new TextureRegion[frames1.length + frames2.length + frames3.length];
        int index = 0;
        for (TextureRegion frame : frames1) {
            combinedFrames[index] = frame;
            index++;
        }
        for (TextureRegion frame : frames2) {
            combinedFrames[index] = frame;
            index++;
        }
        for (TextureRegion frame : frames3) {
            combinedFrames[index] = frame;
            index++;
        }
        focusAnim = new Animation<>(0.1f, combinedFrames);
        focusAnim.setPlayMode(Animation.PlayMode.NORMAL);

        Texture hurtSheet = new Texture("Idle Hurt.png");
        TextureRegion[] hurtFrames = TextureRegion.split(hurtSheet, 349, 186)[0];
        hurtAnim = new Animation<>(0.08f, hurtFrames);
        hurtAnim.setPlayMode(Animation.PlayMode.NORMAL);

        Texture deadSheet = new Texture("Death.png");
        TextureRegion[] deadFrames = TextureRegion.split(deadSheet, 349, 186)[0];
        deadAnim = new Animation<>(0.1f, deadFrames);
        deadAnim.setPlayMode(Animation.PlayMode.NORMAL);

        Texture slashEffectSheet = new Texture("slashEffect.png");
        TextureRegion[] slashEffectFrames = TextureRegion.split(slashEffectSheet, 325, 186)[0];
        slashEffectAnim = new Animation<>(0.2f, slashEffectFrames);
        slashEffectAnim.setPlayMode(Animation.PlayMode.NORMAL);

        Texture upSlashEffectSheet = new Texture("UpSlashEffect.png");
        TextureRegion[] upSlashEffectFrames = TextureRegion.split(upSlashEffectSheet, 175, 192)[0];
        upSlashEffectAnim = new Animation<>(0.2f, upSlashEffectFrames);
        upSlashEffectAnim.setPlayMode(Animation.PlayMode.NORMAL);

        Texture downSlashEffectSheet = new Texture("downSlashEffect.png");
        TextureRegion[] downSlashEffectFrames = TextureRegion.split(downSlashEffectSheet, 187, 209)[0];
        downSlashEffectAnim = new Animation<>(0.2f, downSlashEffectFrames);
        downSlashEffectAnim.setPlayMode(Animation.PlayMode.NORMAL);
    }

    private void loadEnemyAnimations() {
        Texture crawlidSheet = new Texture("enemies/Walk.png");
        TextureRegion[] crawlidFrames = TextureRegion.split(crawlidSheet, 301, 149)[0];
        crawlidWalkAnim = new Animation<>(0.1f, crawlidFrames);
        crawlidWalkAnim.setPlayMode(Animation.PlayMode.LOOP);

        Texture crawlidTurnSheet = new Texture("enemies/Turn.png");
        TextureRegion[] crawlidTurnFrames = TextureRegion.split(crawlidTurnSheet, 301, 149)[0];
        crawlidTurnAnim = new Animation<>(0.1f, crawlidTurnFrames);
        crawlidTurnAnim.setPlayMode(Animation.PlayMode.NORMAL);

        Texture crawlidDeadSheet = new Texture("enemies/Death Land.png");
        TextureRegion[] crawlidDeadFrames = TextureRegion.split(crawlidDeadSheet, 301, 149)[0];
        crawlidDeadAnim = new Animation<>(0.1f, crawlidDeadFrames);
        crawlidDeadAnim.setPlayMode(Animation.PlayMode.NORMAL);

        Texture hornheadSheet = new Texture("enemies/HWalk.png");
        TextureRegion[] hornheadFrames = TextureRegion.split(hornheadSheet, 239, 219)[0];
        hornheadWalkAnim = new Animation<>(0.1f, hornheadFrames);
        hornheadWalkAnim.setPlayMode(Animation.PlayMode.LOOP);

        Texture hornheadTurnSheet = new Texture("enemies/HTurn.png");
        TextureRegion[] hornheadTurnFrames = TextureRegion.split(hornheadTurnSheet, 239, 219)[0];
        hornheadTurnAnim = new Animation<>(0.1f, hornheadTurnFrames);
        hornheadTurnAnim.setPlayMode(Animation.PlayMode.NORMAL);

        Texture hornheadChargeSheet = new Texture("enemies/HCharge.png");
        TextureRegion[] hornheadChargeFrames = TextureRegion.split(hornheadChargeSheet, 239, 219)[0];
        hornheadChargeAnim = new Animation<>(0.06f, hornheadChargeFrames);
        hornheadChargeAnim.setPlayMode(Animation.PlayMode.LOOP);

        Texture hornheadAttackSheet = new Texture("enemies/HAttack.png");
        TextureRegion[] hornheadAttackFrames = TextureRegion.split(hornheadAttackSheet, 239, 219)[0];
        hornheadAttackAnim = new Animation<>(0.06f, hornheadAttackFrames);
        hornheadAttackAnim.setPlayMode(Animation.PlayMode.LOOP);

        Texture hornheadDeadSheet = new Texture("enemies/HDeath.png");
        TextureRegion[] hornheadDeadFrames = TextureRegion.split(hornheadDeadSheet, 239, 219)[0];
        hornheadDeadAnim = new Animation<>(0.1f, hornheadDeadFrames);
        hornheadDeadAnim.setPlayMode(Animation.PlayMode.NORMAL);

        Texture hunterSheet = new Texture("enemies/Fly.png");
        TextureRegion[] hunterFrames = TextureRegion.split(hunterSheet, 169, 220)[0];
        crystalHunterIdleAnim = new Animation<>(0.12f, hunterFrames);
        crystalHunterIdleAnim.setPlayMode(Animation.PlayMode.LOOP);

        Texture hunterTurnSheet = new Texture("enemies/Turn To Fly.png");
        TextureRegion[] hunterTurnFrames = TextureRegion.split(hunterTurnSheet, 169, 220)[0];
        crystalHunterTurnAnim = new Animation<>(0.12f, hunterTurnFrames);
        crystalHunterTurnAnim.setPlayMode(Animation.PlayMode.NORMAL);

        Texture hunterAttackSheet = new Texture("enemies/Attack.png");
        TextureRegion[] hunterAttackFrames = TextureRegion.split(hunterAttackSheet, 169, 220)[0];
        crystalHunterAttackAnim = new Animation<>(0.08f, hunterAttackFrames);
        crystalHunterAttackAnim.setPlayMode(Animation.PlayMode.NORMAL);

        Texture hunterDeadSheet = new Texture("enemies/Death Air.png");
        TextureRegion[] hunterDeadFrames = TextureRegion.split(hunterDeadSheet, 108, 112)[0];
        crystalHunterDeadAnim = new Animation<>(0.1f, hunterDeadFrames);
        crystalHunterDeadAnim.setPlayMode(Animation.PlayMode.NORMAL);

        Texture guardianSheet = new Texture("enemies/CIdle.png");
        TextureRegion[] guardianFrames = TextureRegion.split(guardianSheet, 285, 189)[0];
        guardianIdleAnim = new Animation<>(0.15f, guardianFrames);
        guardianIdleAnim.setPlayMode(Animation.PlayMode.LOOP);

        Texture guardianTurnSheet = new Texture("enemies/CTurn.png");
        TextureRegion[] guardianTurnFrames = TextureRegion.split(guardianTurnSheet, 285, 189)[0];
        guardianTurnAnim = new Animation<>(0.1f, guardianTurnFrames);
        guardianTurnAnim.setPlayMode(Animation.PlayMode.NORMAL);

        Texture guardianLaserSheet = new Texture("enemies/Shoot.png");
        TextureRegion[] guardianLaserFrames = TextureRegion.split(guardianLaserSheet, 285, 189)[0];
        guardianLaserAnim = new Animation<>(0.08f, guardianLaserFrames);
        guardianLaserAnim.setPlayMode(Animation.PlayMode.NORMAL);

        Texture guardianEnrageSheet = new Texture("enemies/Run.png");
        TextureRegion[] guardianEnrageFrames = TextureRegion.split(guardianEnrageSheet, 285, 189)[0];
        guardianEnrageAnim = new Animation<>(0.08f, guardianEnrageFrames);
        guardianEnrageAnim.setPlayMode(Animation.PlayMode.LOOP);

        Texture guardianDeadSheet = new Texture("enemies/CDeath.png");
        TextureRegion[] guardianDeadFrames = TextureRegion.split(guardianDeadSheet, 285, 189)[0];
        guardianDeadAnim = new Animation<>(0.1f, guardianDeadFrames);
        guardianDeadAnim.setPlayMode(Animation.PlayMode.NORMAL);

        laserTexture = new Texture("laser.png");
    }

    private void loadBossAnimations() {
        // همه‌ی sprite sheetهای assets/boss/*.png با فریم 1095x636 اسلایس می‌شوند
        falseKnightShockwaveAnim = loadShockwaveAnim("boss/Shockwave.png", 0.05f);
        falseKnightIdleAnim = loadBossAnim("boss/Idle.png", 0.12f, Animation.PlayMode.LOOP);
        falseKnightAttackAnticAnim = loadBossAnim("boss/Attack Antic.png", 0.08f, Animation.PlayMode.NORMAL);
        falseKnightAttackAnim = loadBossAnim("boss/Attack.png", 0.083f, Animation.PlayMode.NORMAL);
        falseKnightAttackRecoverAnim = loadBossAnim("boss/Attack Recover.png", 0.08f, Animation.PlayMode.NORMAL);
        falseKnightRunAnticAnim = loadBossAnim("boss/Run Antic.png", 0.175f, Animation.PlayMode.NORMAL);
        falseKnightRunAnim = loadBossAnim("boss/Run.png", 0.08f, Animation.PlayMode.LOOP);
        falseKnightJumpAnticAnim = loadBossAnim("boss/Jump Antic.png", 0.1f, Animation.PlayMode.NORMAL);
        falseKnightJumpAnim = loadBossAnim("boss/Jump.png", 0.1f, Animation.PlayMode.NORMAL);
        falseKnightJumpAttackAnim = loadBossAnim("boss/Jump Attack.png", 0.08f, Animation.PlayMode.NORMAL);
        falseKnightLandAnim = loadBossAnim("boss/Land.png", 0.08f, Animation.PlayMode.NORMAL);
        // Body.png asset اختصاصی برای Power Slam وجود ندارد؛ نزدیک‌ترین انیمیشن موجود reuse می‌شود
        falseKnightBodyAnim = loadBossAnim("boss/Body.png", 0.06f, Animation.PlayMode.LOOP);
        falseKnightStunRecoverAnim = loadBossAnim("boss/Stun Recover.png", 0.1f, Animation.PlayMode.NORMAL);
        falseKnightDeathHitAnim = loadBossAnim("boss/DeathHit.png", 0.13f, Animation.PlayMode.NORMAL);
        falseKnightDeathFallAnim = loadBossAnim("boss/DeathFall.png", 0.2f, Animation.PlayMode.NORMAL);
        falseKnightDeathLandAnim = loadBossAnim("boss/DeathLand.png", 0.13f, Animation.PlayMode.NORMAL);
    }
    private Animation<TextureRegion> loadShockwaveAnim(String path, float frameDuration) {
        Texture sheet = new Texture(path);
        TextureRegion[] frames = TextureRegion.split(sheet, 212, 217)[0];
        Animation<TextureRegion> anim = new Animation<>(frameDuration, frames);
        anim.setPlayMode(Animation.PlayMode.LOOP);
        return anim;
    }
    private Animation<TextureRegion> loadBossAnim(String path, float frameDuration, Animation.PlayMode mode) {
        Texture sheet = new Texture(path);
        TextureRegion[] frames = TextureRegion.split(sheet, 1095, 636)[0];
        Animation<TextureRegion> anim = new Animation<>(frameDuration, frames);
        anim.setPlayMode(mode);
        return anim;
    }

    private void loadSpellAnimations() {
        Texture vsSheet = new Texture("spells/SoulBall.png");
        TextureRegion[] vsFrames = TextureRegion.split(vsSheet, 317, 143)[0];
        vengefulSpiritAnim = new Animation<>(0.03f, vsFrames);
        vengefulSpiritAnim.setPlayMode(Animation.PlayMode.NORMAL);

        Texture hwSheet = new Texture("spells/SoulScream.png");
        TextureRegion[] hwFrames = TextureRegion.split(hwSheet, 332, 306)[0];
        howlingWraithsAnim = new Animation<>(0.06f, hwFrames);
        howlingWraithsAnim.setPlayMode(Animation.PlayMode.NORMAL);

        Texture vsVoidSheet = new Texture("spells/ShadowBall.png");
        TextureRegion[] vsVoidFrames = TextureRegion.split(vsVoidSheet, 504, 157)[0];
        vengefulSpiritVoidAnim = new Animation<>(0.03f, vsVoidFrames);
        vengefulSpiritVoidAnim.setPlayMode(Animation.PlayMode.NORMAL);

        Texture hwVoidSheet = new Texture("spells/ShadowScream.png");
        TextureRegion[] hwVoidFrames = TextureRegion.split(hwVoidSheet, 357, 292)[0];
        howlingWraithsVoidAnim = new Animation<>(0.06f, hwVoidFrames);
        howlingWraithsVoidAnim.setPlayMode(Animation.PlayMode.NORMAL);

        projectileTexture = new Texture("enemies/Crystal.png");

    }

    private void setupMapRenderer() {
        mapRenderer = new OrthogonalTiledMapRenderer(model.getCurrentTiledMap(), 1f, batch);
    }

    public void render(float delta) {
        animationTime += delta; // برای اون کوئستی که داشتیم
        mapRenderer.setMap(model.getCurrentTiledMap());
        AudioManager.getInstance().update(delta);
        CameraShake.getInstance().update(delta);
        camera.position.add(CameraShake.getInstance().getOffsetX(), CameraShake.getInstance().getOffsetY(), 0);
        camera.update();
        mapRenderer.setView(camera);
        batch.begin();
        renderLayerByName("Image Layer 1");
        renderLayerByName("back background");
        renderLayerByName("background");
        renderLayerByName("main");
        renderBreakableWalls();
        renderEnemies();
        renderSpells();
        renderKnight();
        renderSlashEffect();
        renderLayerByName("foreground");
        renderLayerByName("Tile Layer 5");
        batch.end();
        debugRenderer.setProjectionMatrix(camera.combined);
        debugRenderer.begin(ShapeRenderer.ShapeType.Filled);
        renderSecretAreaOverlays();
        debugRenderer.end();
        debugRenderer.begin(ShapeRenderer.ShapeType.Line);
        debugRenderer.end();
        hud.update(delta, model.getKnight());
        hud.render(batch, model.getKnight());
    }

    private void renderLayerByName(String name) {
        MapLayer layer = model.getCurrentTiledMap().getLayers().get(name);
        if (layer == null) return;

        if (layer instanceof TiledMapTileLayer) {
            mapRenderer.renderTileLayer((TiledMapTileLayer) layer);
        } else if (layer instanceof TiledMapImageLayer) {
            mapRenderer.renderImageLayer((TiledMapImageLayer) layer);
        }
    }

    //    private void renderLayer(int index) {
//        MapLayer layer = model.getCurrentTiledMap().getLayers().get(index);
//        if (layer instanceof TiledMapImageLayer) {
//            mapRenderer.renderImageLayer((TiledMapImageLayer) layer);
//        }
//        else
//            mapRenderer.renderTileLayer((TiledMapTileLayer) model.getCurrentTiledMap().getLayers().get(index));
//    }
    private void renderKnight() {
        Knight knight = model.getKnight();
        TextureRegion frame = getKnightFrame(knight);
        boolean shouldFlip = !knight.isFacingRight();
        frame.flip(knight.isFacingRight() != frame.isFlipX(), false);
        if (knight.isInvincible()) {
            if ((int) (animationTime * 10) % 2 == 0) return;
        }
        float renderX = knight.position.x - (GameConfig.KNIGHT_RENDER_WIDTH - GameConfig.KNIGHT_WIDTH) / 2f;
        float renderY = knight.position.y;

        batch.draw(frame, renderX, renderY,
            GameConfig.KNIGHT_RENDER_WIDTH,
            GameConfig.KNIGHT_RENDER_HEIGHT);

    }

    private void renderSlashEffect() {
        Knight knight = model.getKnight();
        if (knight.getState() != KnightState.ATTACKING) return;

        TextureRegion frame;
        float x, y, w, h;

        switch (knight.getAttackDirection()) {
            case UP:
                frame = upSlashEffectAnim.getKeyFrame(knight.getStateAnimTime());
                x = knight.position.x;
                y = knight.position.y + GameConfig.KNIGHT_HEIGHT;
                w = GameConfig.KNIGHT_WIDTH;
                h = 30f;
                break;
            case DOWN:
                frame = downSlashEffectAnim.getKeyFrame(knight.getStateAnimTime());
                x = knight.position.x;
                y = knight.position.y - 30f;
                w = GameConfig.KNIGHT_WIDTH;
                h = 30f;
                break;
            default: // SIDE
                frame = slashEffectAnim.getKeyFrame(knight.getStateAnimTime());
                x = knight.isFacingRight()
                    ? knight.position.x + GameConfig.KNIGHT_WIDTH
                    : knight.position.x - 30f;
                y = knight.position.y + GameConfig.KNIGHT_HEIGHT * 0.3f;
                w = 30f;
                h = 20f;

                boolean shouldFlip = !knight.isFacingRight();
                if (frame.isFlipX() != shouldFlip) {
                    frame.flip(true, false);
                }
                break;
        }

        batch.draw(frame, x - w, y - h, w * 3f, h * 3f);
    }

    private TextureRegion getKnightFrame(Knight knight) {
        switch (knight.getState()) {
            case IDLE:
                return idleAnim.getKeyFrame(knight.getStateAnimTime());
            case RUNNING:
                return runAnim.getKeyFrame(knight.getStateAnimTime());
            case JUMPING:
                return jumpAnim.getKeyFrame(knight.getStateAnimTime());
            case DOUBLE_JUMPING:
                return doubleJumpAnim.getKeyFrame(knight.getStateAnimTime());
            case FALLING:
                return fallAnim.getKeyFrame(knight.getStateAnimTime());
            case DASHING:
                return dashAnim.getKeyFrame(knight.getStateAnimTime());
            case FOCUSING:
                return focusAnim.getKeyFrame(knight.getStateAnimTime());
            case HURT:
                return hurtAnim.getKeyFrame(knight.getStateAnimTime());
            case DEAD:
                return deadAnim.getKeyFrame(knight.getStateAnimTime());
            case CASTING_VENGEFUL:
                return castVengefulAnim.getKeyFrame(knight.getStateAnimTime());
            case CASTING_WRAITHS:
                return castWraithsAnim.getKeyFrame(knight.getStateAnimTime());
            case ATTACKING:
                switch (knight.getAttackDirection()) {
                    case UP:
                        return attackUpAnim.getKeyFrame(knight.getStateAnimTime());
                    case DOWN:
                        return attackDownAnim.getKeyFrame(knight.getStateAnimTime());
                    default:
                        return attackAnim.getKeyFrame(knight.getStateAnimTime());
                }
            default:
                return idleAnim.getKeyFrame(knight.getStateAnimTime());
        }
    }

    private void renderEnemies() {
        for (Enemy enemy : model.getCurrentRoom().getEnemies()) {
            renderEnemy(enemy);
        }
    }

    private void renderEnemy(Enemy enemy) {
        TextureRegion frame = getEnemyFrame(enemy);
        if (frame == null) return;
        boolean shouldFlip = !enemy.facingRight;
        frame.flip(enemy.facingRight != frame.isFlipX(), false);
        if (enemy instanceof Crawlid) {
            float rw = 301f * 0.6f;
            float rh = 149f * 0.6f;
            float rx = enemy.position.x - (rw - enemy.hitbox.width) / 2f;
            float ry = enemy.position.y;
            batch.draw(frame, rx, ry, rw, rh);
        } else if (enemy instanceof HuskHornhead) {
            float rw = 239f * 0.6f;
            float rh = 219f * 0.6f;
            float rx = enemy.position.x - (rw - enemy.hitbox.width) / 2f;
            float ry = enemy.position.y;
            batch.draw(frame, rx, ry, rw, rh);
        } else if (enemy instanceof CrystalHunter) {
            float rw = 169f * 0.6f;
            float rh = 220f * 0.6f;
            float rx = enemy.position.x - (rw - enemy.hitbox.width) / 2f;
            float ry = enemy.position.y;
            batch.draw(frame, rx, ry, rw, rh);
        } else if (enemy instanceof CrystalGuardian) {
            float rw = 285f * 0.6f;
            float rh = 189f * 0.6f;
            float rx = enemy.position.x - (rw - enemy.hitbox.width) / 2f;
            float ry = enemy.position.y;
            batch.draw(frame, rx, ry, rw, rh);
//            CrystalGuardian guardian = (CrystalGuardian) enemy;
//            if (guardian.isLaserActive()) {
//                Rectangle laserBox = guardian.getLaserHitbox();
//                batch.draw(
//                    laserTexture,
//                    laserBox.x,
//                    laserBox.y,
//                    laserBox.width,
//                    laserBox.height
//                );
//            }
        } else if (enemy instanceof FalseKnight) {
            float rw = GameConfig.FALSE_KNIGHT_RENDER_WIDTH;
            float rh = GameConfig.FALSE_KNIGHT_RENDER_HEIGHT;
            float rx = enemy.position.x - (rw - enemy.hitbox.width) / 2f;
            float ry = enemy.position.y;
            batch.draw(frame, rx, ry, rw, rh);
        }
        if (enemy instanceof FalseKnight) {
            FalseKnight falseKnight = (FalseKnight) enemy;
            if (falseKnight.isShockwaveActive()) {
                renderShockwave(falseKnight);
            }
        }
        if (enemy instanceof CrystalHunter) {
            Projectile p = ((CrystalHunter) enemy).getCurrentProjectile();
            if (p != null && p.isActive()) {
                batch.draw(projectileTexture, p.hitbox.x, p.hitbox.y,
                    GameConfig.PROJECTILE_SIZE, GameConfig.PROJECTILE_SIZE);
            }
        }
        if (enemy instanceof CrystalGuardian) {
            CrystalGuardian guardian = (CrystalGuardian) enemy;
            if (guardian.isLaserActive()) {
                renderLaser(guardian);
            }
        }
    }

    private void renderLaser(CrystalGuardian guardian) {
        Rectangle laserBox = guardian.getLaserHitbox();
        float alpha = guardian.getLaserAlpha();
        batch.setColor(1f, 1f, 1f, alpha);
        batch.draw(laserTexture, laserBox.x, laserBox.y,
            laserBox.width, laserBox.height);
        batch.setColor(1f, 1f, 1f, 1f);
    }

    private void renderShockwave(FalseKnight falseKnight) {
        Rectangle box = falseKnight.getShockwaveHitbox();
        TextureRegion frame = falseKnightShockwaveAnim.getKeyFrame(falseKnight.getShockwaveLifeTime());

        boolean movingLeft = falseKnight.isShockwaveMovingLeft();
        frame.flip(frame.isFlipX() != movingLeft, false);

        float visualWidth = box.width * GameConfig.FALSE_KNIGHT_SHOCKWAVE_VISUAL_SCALE;
        float visualHeight = box.height * GameConfig.FALSE_KNIGHT_SHOCKWAVE_VISUAL_SCALE;
        float rx = box.x - (visualWidth - box.width) / 2f;

        batch.draw(frame, rx, box.y, visualWidth, visualHeight);
    }

    private TextureRegion getEnemyFrame(Enemy enemy) {
        EnemyState state = enemy.getState();
        float t = enemy.getStateAnimTime();
        if (enemy instanceof Crawlid) {
            if (state == EnemyState.DEAD) return crawlidDeadAnim.getKeyFrame(t);
            return crawlidWalkAnim.getKeyFrame(t);
        }
        if (enemy instanceof HuskHornhead) {
            if (state == EnemyState.DEAD) return hornheadDeadAnim.getKeyFrame(t);
            if (state == EnemyState.CHARGING) return hornheadChargeAnim.getKeyFrame(t);
            if (state == EnemyState.RESTING) return hornheadWalkAnim.getKeyFrame(0f);
            return hornheadWalkAnim.getKeyFrame(t);
        }
        if (enemy instanceof CrystalHunter) {
            if (state == EnemyState.DEAD) return crystalHunterDeadAnim.getKeyFrame(t);
            if (state == EnemyState.ATTACKING) return crystalHunterAttackAnim.getKeyFrame(t);
            return crystalHunterIdleAnim.getKeyFrame(t);
        }

        if (enemy instanceof CrystalGuardian) {
            if (state == EnemyState.DEAD) return guardianDeadAnim.getKeyFrame(t);
            if (state == EnemyState.ATTACKING) return guardianLaserAnim.getKeyFrame(t);
            if (state == EnemyState.ENRAGED) return guardianEnrageAnim.getKeyFrame(t);
            return guardianIdleAnim.getKeyFrame(t);
        }
        if (enemy instanceof FalseKnight) {
            return getFalseKnightFrame((FalseKnight) enemy);
        }
        return null;
    }

    private TextureRegion getFalseKnightFrame(FalseKnight falseKnight) {
        FalseKnightPhase phase = falseKnight.getPhase();
        float t = falseKnight.getPhaseTimer();
        switch (phase) {
            case INACTIVE:
            case INTRO:
            case IDLE:
            case DECIDING:
                return falseKnightIdleAnim.getKeyFrame(t);
            case MACE_SLAM:
                if (t < GameConfig.FALSE_KNIGHT_MACE_WINDUP) return falseKnightAttackAnticAnim.getKeyFrame(t);
                if (t < GameConfig.FALSE_KNIGHT_MACE_WINDUP + GameConfig.FALSE_KNIGHT_MACE_ACTIVE)
                    return falseKnightAttackAnim.getKeyFrame(t - GameConfig.FALSE_KNIGHT_MACE_WINDUP);
                return falseKnightAttackRecoverAnim.getKeyFrame(t);
            case RUN_CHARGE:
                if (t < GameConfig.FALSE_KNIGHT_RUN_ANTIC_DURATION) return falseKnightRunAnticAnim.getKeyFrame(t);
                return falseKnightRunAnim.getKeyFrame(t);
            case LEAP_OFFENSIVE:
                if (t < GameConfig.FALSE_KNIGHT_LEAP_ANTIC_DURATION) return falseKnightJumpAnticAnim.getKeyFrame(t);
                return falseKnightJumpAttackAnim.getKeyFrame(t);
            case LEAP_DEFENSIVE:
                if (t < GameConfig.FALSE_KNIGHT_LEAP_ANTIC_DURATION) return falseKnightJumpAnticAnim.getKeyFrame(t);
                return falseKnightJumpAnim.getKeyFrame(t);
            case POWER_SLAM_ASCEND:
                return falseKnightJumpAnim.getKeyFrame(t);
            case POWER_SLAM_FALL:
                return falseKnightBodyAnim.getKeyFrame(t);
            case POWER_SLAM_IMPACT:
                return falseKnightLandAnim.getKeyFrame(t);
            case STUN_ENTER:
                return falseKnightLandAnim.getKeyFrame(t);
            case STUNNED:
                return falseKnightStunRecoverAnim.getKeyFrame(0f);
            case STUN_RECOVER:
                return falseKnightStunRecoverAnim.getKeyFrame(t);
            case DEAD:
                float dt = falseKnight.getDeathAnimTime();
                if (dt < GameConfig.FALSE_KNIGHT_DEATH_HIT_STAGE_DURATION) {
                    return falseKnightDeathHitAnim.getKeyFrame(dt);
                }
                if (dt < GameConfig.FALSE_KNIGHT_DEATH_HIT_STAGE_DURATION + GameConfig.FALSE_KNIGHT_DEATH_FALL_STAGE_DURATION) {
                    return falseKnightDeathFallAnim.getKeyFrame(dt - GameConfig.FALSE_KNIGHT_DEATH_HIT_STAGE_DURATION);
                }
                return falseKnightDeathLandAnim.getKeyFrame(dt
                    - GameConfig.FALSE_KNIGHT_DEATH_HIT_STAGE_DURATION
                    - GameConfig.FALSE_KNIGHT_DEATH_FALL_STAGE_DURATION);
            default:
                return falseKnightIdleAnim.getKeyFrame(t);
        }
    }

    private void renderSpells() {
        boolean voidHeart = model.getKnight().getCharms().hasVoidHeart();
        VengefulSpirit vs = model.getVengefulSpirit();
        if (vs != null && vs.isActive()) {
            Animation<TextureRegion> anim = voidHeart ? vengefulSpiritVoidAnim : vengefulSpiritAnim;
            TextureRegion frame = anim.getKeyFrame(vs.getElapsedTime());
            boolean shouldBeFlipped = vs.velocity.x < 0;
            if (shouldBeFlipped != frame.isFlipX()) {
                frame.flip(true, false);
            }

            batch.draw(frame, vs.position.x, vs.position.y,
                GameConfig.VENGEFUL_SPIRIT_WIDTH, GameConfig.VENGEFUL_SPIRIT_HEIGHT);
        }
        HowlingWraiths hw = model.getHowlingWraiths();
        if (hw != null && hw.isActive()) {
            Animation<TextureRegion> anim = voidHeart ? howlingWraithsVoidAnim : howlingWraithsAnim;
            TextureRegion frame = anim.getKeyFrame(hw.getElapsedTime());
            batch.draw(frame, hw.hitbox.x, hw.hitbox.y,
                GameConfig.HOWLING_WRAITHS_WIDTH, GameConfig.HOWLING_WRAITHS_HEIGHT);
        }
    }

    private void renderBreakableWalls() {
        BreakableWall wall = model.getCurrentRoom().getBreakableWall();
        if (wall == null) return;
        if (wall.isCrumbleAnimDone()) return;
        Rectangle b = wall.getBounds();
        float alpha = 1f;
        if (wall.isDestroyed()) {
            alpha = Math.max(0f, 1f - wall.getCrumbleAnimTimer() / BreakableWall.CRUMBLE_ANIM_DURATION);
        }
        if (wall.isShowingHitFlash() && !wall.isDestroyed()) {
            batch.setColor(1f, 0.7f, 0.7f, alpha);
        } else {
            batch.setColor(1f, 1f, 1f, alpha);
        }
        float naturalHeight = breakableWallTexture.getTexture().getHeight();
        boolean flip = wall.isFlippedHorizontally();
        float u1 = flip ? 1f : 0f;
        float u2 = flip ? 0f : 1f;

        float remaining = b.height;
        float drawY = b.y;
        while (remaining > 0.01f) {
            float segmentHeight = Math.min(naturalHeight, remaining);
            float vFraction = segmentHeight / naturalHeight;
            breakableWallTexture.setRegion(u1, 0f, u2, vFraction);
            batch.draw(breakableWallTexture, b.x, drawY, b.width, segmentHeight);
            drawY += segmentHeight;
            remaining -= segmentHeight;
        }
        batch.setColor(1f, 1f, 1f, 1f);
    }

    private void renderSecretAreaOverlays() {
        debugRenderer.setColor(Color.BLACK);
        BreakableWall wall = model.getCurrentRoom().getBreakableWall();
        if (wall == null) return;
        if (wall.isDestroyed()) return;
        Rectangle area = wall.getSecretAreaBounds();
        if (area == null) return;
        debugRenderer.rect(area.x, area.y, area.width, area.height);
    }

    public void dispose() {
        mapRenderer.dispose();
        AudioManager.getInstance().dispose();
    }

}
