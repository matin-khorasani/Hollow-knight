package hollowknight.matinkhorasani.github.io.model.enemies;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import hollowknight.matinkhorasani.github.io.model.GameConfig;
import hollowknight.matinkhorasani.github.io.model.Knight;
import hollowknight.matinkhorasani.github.io.utils.CameraShake;

public class FalseKnight extends Enemy {

    private FalseKnightPhase phase = FalseKnightPhase.INACTIVE;
    private FalseKnightPhase lastMove = null;
    private FalseKnightPhase secondLastMove = null;
    private float phaseTimer = 0f;
    private float decisionPauseTimer = 0f;

    private final float groundY; // فرض: زمین اتاق باس صاف است و برابر با ارتفاع اسپان باس
    private float arenaMinX = -1_000_000f;
    private float arenaMaxX = 1_000_000f;

    private boolean phaseTwo = false;
    private boolean stunTriggered = false; // فقط یک بار در کل مبارزه فعال می‌شه
    private float stunTimer = 0f;

    private float recentHitWindowTimer = 0f;
    private int recentDamageSum = 0;
    private float defensiveLeapCooldownTimer = 0f;
    private float powerSlamCooldownTimer = 0f;

    private boolean leapLaunched = false;
    private float runChargeDir = 1f;

    private boolean deathSequenceStarted = false;
    private float deathAnimTimer = 0f;

    // هیت‌باکس فعال حمله (گرز / پرش تهاجمی / پاور اسلم)
    private final Rectangle attackHitbox = new Rectangle();
    private boolean attackHitboxActive = false;
    private int attackHitboxDamage = 0;

    // شاک‌ویو پاور اسلم (فقط فاز دوم)
    private final Rectangle shockwaveHitbox = new Rectangle();
    private boolean shockwaveActive = false;
    private boolean shockwaveHasHit = false;
    private float shockwaveX;
    private float shockwaveSpeed;
    private float shockwaveDir;
    private float shockwaveLifeTimer;
    private boolean stunFallInProgress = false;

    // هیت‌باکس آسیب‌پذیر داخلی (فقط در طول STUNNED فعال است)
    private final Rectangle vulnerableCoreHitbox = new Rectangle();

    public FalseKnight(float x, float y) {
        super(x, y, GameConfig.FALSE_KNIGHT_WIDTH, GameConfig.FALSE_KNIGHT_HEIGHT, GameConfig.FALSE_KNIGHT_HP);
        this.groundY = y;
    }

    public void setArenaBounds(float minX, float maxX) {
        this.arenaMinX = minX;
        this.arenaMaxX = maxX;
    }

    /** مبارزه را از حالت INACTIVE به INTRO می‌برد؛ توسط GameModel وقتی knight وارد arena می‌شود صدا زده می‌شود. */
    public void activate() {
        if (phase != FalseKnightPhase.INACTIVE) return;
        enterSubPhase(FalseKnightPhase.INTRO);
    }

    @Override
    public void update(float delta, Knight knight) {
        super.update(delta, knight);
        if (!isAlive()) {
            if (!deathSequenceStarted) {
                deathSequenceStarted = true;
                phase = FalseKnightPhase.DEAD;
                attackHitboxActive = false;
                shockwaveActive = false;
                deathAnimTimer = 0f;
            } else {
                deathAnimTimer += delta;
            }
        }
    }

    @Override
    public void updateAI(float delta, Knight knight) {
        phaseTimer += delta;
        tickTimers(delta);
        tickShockwave(delta);

        boolean canBeStunChecked = phase != FalseKnightPhase.INACTIVE
            && phase != FalseKnightPhase.INTRO
            && phase != FalseKnightPhase.STUN_ENTER
            && phase != FalseKnightPhase.STUNNED
            && phase != FalseKnightPhase.STUN_RECOVER;
        if (canBeStunChecked) {
            checkStunThreshold();
            if (phase == FalseKnightPhase.STUN_ENTER) return;
        }

        switch (phase) {
            case INACTIVE:
                velocity.set(0, 0);
                break;
            case INTRO:
                handleIntro();
                break;
            case IDLE:
            case DECIDING:
                handleDecision(delta, knight);
                break;
            case MACE_SLAM:
                handleMaceSlam();
                break;
            case RUN_CHARGE:
                handleRunCharge(delta);
                break;
            case LEAP_OFFENSIVE:
                handleLeap(delta, true);
                break;
            case LEAP_DEFENSIVE:
                handleLeap(delta, false);
                break;
            case POWER_SLAM_ASCEND:
                handlePowerSlamAscend(delta);
                break;
            case POWER_SLAM_FALL:
                handlePowerSlamFall(delta);
                break;
            case POWER_SLAM_IMPACT:
                handlePowerSlamImpact();
                break;
            case STUN_ENTER:
                handleStunEnter(delta);;
                break;
            case STUNNED:
                handleStunned(delta);
                break;
            case STUN_RECOVER:
                handleStunRecover();
                break;
            default:
                break;
        }
    }

    private void tickTimers(float delta) {
        if (recentHitWindowTimer > 0) {
            recentHitWindowTimer -= delta;
            if (recentHitWindowTimer <= 0) recentDamageSum = 0;
        }
        if (defensiveLeapCooldownTimer > 0) defensiveLeapCooldownTimer -= delta;
        if (powerSlamCooldownTimer > 0) powerSlamCooldownTimer -= delta;
    }

    private void handleIntro() {
        velocity.set(0, 0);
        if (phaseTimer >= GameConfig.FALSE_KNIGHT_INTRO_DURATION) {
            enterDeciding();
        }
    }

    // ---------------- تصمیم‌گیری ----------------

    private void handleDecision(float delta, Knight knight) {
        velocity.x = 0;
        facingRight = isKnightToTheRight(knight);
        if (decisionPauseTimer > 0) {
            decisionPauseTimer -= delta;
            return;
        }
        FalseKnightPhase next = chooseNextMove(knight);
        startPhase(next, knight);
    }

    private FalseKnightPhase chooseNextMove(Knight knight) {
        float dist = Math.abs(knight.position.x - position.x);

        float wMace;
        float wCharge;
        float wLeapOff;
        if (dist <= GameConfig.FALSE_KNIGHT_CLOSE_RANGE) {
            wMace = 3.0f;
            wCharge = 0.4f;
            wLeapOff = 1.2f;
        } else if (dist >= GameConfig.FALSE_KNIGHT_FAR_RANGE) {
            wMace = 0.2f;
            wCharge = 3.0f;
            wLeapOff = 2.5f;
        } else {
            wMace = 1.5f;
            wCharge = 2.0f;
            wLeapOff = 3.0f;
        }

        boolean underPressure = recentDamageSum >= GameConfig.FALSE_KNIGHT_RECENT_HIT_THRESHOLD;
        float wLeapDef = (underPressure && defensiveLeapCooldownTimer <= 0) ? 4.0f : 0.3f;
        float wPowerSlam = (phaseTwo && powerSlamCooldownTimer <= 0) ? 1.8f : 0f;

        FalseKnightPhase[] moves = {
            FalseKnightPhase.MACE_SLAM, FalseKnightPhase.RUN_CHARGE,
            FalseKnightPhase.LEAP_OFFENSIVE, FalseKnightPhase.LEAP_DEFENSIVE,
            FalseKnightPhase.POWER_SLAM_ASCEND
        };
        float[] weights = {wMace, wCharge, wLeapOff, wLeapDef, wPowerSlam};

        for (int i = 0; i < weights.length; i++) {
            if (weights[i] <= 0f) continue;
            weights[i] *= MathUtils.random(0.7f, 1.3f);
            if (moves[i] == lastMove) weights[i] *= 0.12f; // ضد اسپم: تکرار مستقیم
            else if (moves[i] == secondLastMove) weights[i] *= 0.5f; // ضد اسپم: تکرار در پنجره‌ی کوتاه
        }

        int bestIdx = 0;
        for (int i = 1; i < weights.length; i++) {
            if (weights[i] > weights[bestIdx]) bestIdx = i;
        }
        if (weights[bestIdx] <= 0f) return FalseKnightPhase.MACE_SLAM;
        return moves[bestIdx];
    }

    private void startPhase(FalseKnightPhase next, Knight knight) {
        phase = next;
        secondLastMove = lastMove;
        lastMove = next;
        phaseTimer = 0f;
        facingRight = isKnightToTheRight(knight);
        leapLaunched = false;

        switch (next) {
            case RUN_CHARGE:
                runChargeDir = facingSign();
                velocity.set(0, 0);
                break;
            case LEAP_DEFENSIVE:
                defensiveLeapCooldownTimer = GameConfig.FALSE_KNIGHT_DEFENSIVE_LEAP_COOLDOWN;
                recentDamageSum = 0;
                recentHitWindowTimer = 0f;
                velocity.set(0, 0);
                break;
            case POWER_SLAM_ASCEND:
                powerSlamCooldownTimer = GameConfig.FALSE_KNIGHT_POWER_SLAM_COOLDOWN;
                velocity.set(0, GameConfig.FALSE_KNIGHT_POWER_SLAM_ASCEND_VY);
                break;
            default:
                velocity.set(0, 0);
                break;
        }
    }

    private float facingSign() {
        return facingRight ? 1f : -1f;
    }

    private float speedMultiplier() {
        return phaseTwo ? GameConfig.FALSE_KNIGHT_PHASE_TWO_MOVE_SPEED_MULTIPLIER : 1f;
    }

    private float attackAnimMultiplier() {
        return phaseTwo ? GameConfig.FALSE_KNIGHT_PHASE_TWO_ATTACK_ANIM_SPEED_MULTIPLIER : 1f;
    }

    private float recoverMultiplier() {
        return phaseTwo ? GameConfig.FALSE_KNIGHT_PHASE_TWO_RECOVER_MULTIPLIER : 1f;
    }

    private void clampToArena() {
        if (position.x < arenaMinX) position.x = arenaMinX;
        if (position.x + width > arenaMaxX) position.x = arenaMaxX - width;
        hitbox.setPosition(position.x, position.y);
    }

    // ---------------- حرکت ۱: کوبیدن گرز ----------------

    private void handleMaceSlam() {
        velocity.x = 0;
        float windup = GameConfig.FALSE_KNIGHT_MACE_WINDUP / attackAnimMultiplier();
        float active = GameConfig.FALSE_KNIGHT_MACE_ACTIVE;
        float recover = GameConfig.FALSE_KNIGHT_MACE_RECOVER * recoverMultiplier();

        if (phaseTimer < windup) {
            attackHitboxActive = false;
        } else if (phaseTimer < windup + active) {
            if (!attackHitboxActive) {
                attackHitboxActive = true;
                attackHitboxDamage = GameConfig.FALSE_KNIGHT_MACE_DAMAGE;
                CameraShake.getInstance().trigger(0.3f, GameConfig.FALSE_KNIGHT_MACE_SHAKE_MAGNITUDE);
            }
            float hx = facingRight ? position.x + width : position.x - GameConfig.FALSE_KNIGHT_MACE_HITBOX_WIDTH;
            attackHitbox.set(hx, position.y, GameConfig.FALSE_KNIGHT_MACE_HITBOX_WIDTH, GameConfig.FALSE_KNIGHT_MACE_HITBOX_HEIGHT);
        } else if (phaseTimer < windup + active + recover) {
            attackHitboxActive = false;
        } else {
            attackHitboxActive = false;
            enterDeciding();
        }
    }

    // ---------------- حرکت ۲: دویدن/هجوم ----------------

    private void handleRunCharge(float delta) {
        float antic = GameConfig.FALSE_KNIGHT_RUN_ANTIC_DURATION;
        if (phaseTimer < antic) {
            velocity.x = 0;
            return;
        }
        if (velocity.x == 0f) {
            velocity.x = runChargeDir * GameConfig.FALSE_KNIGHT_RUN_CHARGE_SPEED * speedMultiplier();
        }
        position.x += velocity.x * delta;

        boolean hitWall = false;
        if (position.x < arenaMinX) {
            position.x = arenaMinX;
            hitWall = true;
        }
        if (position.x + width > arenaMaxX) {
            position.x = arenaMaxX - width;
            hitWall = true;
        }
        hitbox.setPosition(position.x, position.y);

        boolean timeUp = phaseTimer >= antic + GameConfig.FALSE_KNIGHT_RUN_CHARGE_DURATION;
        if (hitWall || timeUp) {
            velocity.x = 0;
            if (hitWall) {
                CameraShake.getInstance().trigger(0.25f, GameConfig.FALSE_KNIGHT_RUN_WALL_SHAKE_MAGNITUDE);
            }
            enterDeciding();
        }
    }

    // ---------------- حرکت ۳ و ۴: پرش تهاجمی/دفاعی ----------------

    private void handleLeap(float delta, boolean offensive) {
        float antic = GameConfig.FALSE_KNIGHT_LEAP_ANTIC_DURATION;
        if (phaseTimer < antic) {
            velocity.set(0, 0);
            return;
        }
        if (!leapLaunched) {
            leapLaunched = true;
            float vx = offensive ? GameConfig.FALSE_KNIGHT_LEAP_OFFENSIVE_VX : GameConfig.FALSE_KNIGHT_LEAP_DEFENSIVE_VX;
            float vy = offensive ? GameConfig.FALSE_KNIGHT_LEAP_OFFENSIVE_VY : GameConfig.FALSE_KNIGHT_LEAP_DEFENSIVE_VY;
            float dir = offensive ? facingSign() : -facingSign();
            velocity.set(dir * vx * speedMultiplier(), vy);
            if (offensive) {
                attackHitboxActive = true;
                attackHitboxDamage = GameConfig.FALSE_KNIGHT_LEAP_OFFENSIVE_DAMAGE;
            }
        }

        velocity.y += GameConfig.GRAVITY * delta;
        if (velocity.y < GameConfig.MAX_FALL_SPEED) velocity.y = GameConfig.MAX_FALL_SPEED;
        position.x += velocity.x * delta;
        position.y += velocity.y * delta;
        clampToArena();

        if (offensive && attackHitboxActive) {
            float hw = width * 0.9f;
            attackHitbox.set(position.x - (hw - width) / 2f, position.y, hw, height * 0.6f);
        }

        if (position.y <= groundY && velocity.y < 0) {
            position.y = groundY;
            velocity.set(0, 0);
            attackHitboxActive = false;
            leapLaunched = false;
            CameraShake.getInstance().trigger(0.25f, GameConfig.FALSE_KNIGHT_LEAP_LANDING_SHAKE_MAGNITUDE);
            enterDeciding();
        }
    }

    // ---------------- حرکت ۵: پاور اسلم (فقط فاز دوم) ----------------

    private void handlePowerSlamAscend(float delta) {
        velocity.y += GameConfig.GRAVITY * delta;
        position.y += velocity.y * delta;
        if (velocity.y <= 0) {
            velocity.y = -GameConfig.FALSE_KNIGHT_POWER_SLAM_FALL_SPEED;
            enterSubPhase(FalseKnightPhase.POWER_SLAM_FALL);
        }
    }

    private void handlePowerSlamFall(float delta) {
        position.y += velocity.y * delta;
        if (position.y <= groundY) {
            position.y = groundY;
            velocity.set(0, 0);
            attackHitboxActive = true;
            attackHitboxDamage = GameConfig.FALSE_KNIGHT_POWER_SLAM_DAMAGE;
            float hw = width * 1.1f;
            attackHitbox.set(position.x - (hw - width) / 2f, position.y, hw, height * 0.5f);
            CameraShake.getInstance().trigger(0.4f, GameConfig.FALSE_KNIGHT_POWER_SLAM_SHAKE_MAGNITUDE);
            startShockwave();
            enterSubPhase(FalseKnightPhase.POWER_SLAM_IMPACT);
        }
    }

    private void handlePowerSlamImpact() {
        if (phaseTimer >= GameConfig.FALSE_KNIGHT_POWER_SLAM_RECOVER_DURATION * recoverMultiplier()) {
            attackHitboxActive = false;
            enterDeciding();
        }
    }

    private void startShockwave() {
        shockwaveActive = true;
        shockwaveHasHit = false;
        shockwaveX = position.x + (facingRight ? width : 0);
        shockwaveSpeed = GameConfig.FALSE_KNIGHT_SHOCKWAVE_BASE_SPEED;
        shockwaveDir = facingSign();
        shockwaveLifeTimer = 0f;
    }

    private void tickShockwave(float delta) {
        if (!shockwaveActive) return;
        shockwaveLifeTimer += delta;
        shockwaveSpeed += GameConfig.FALSE_KNIGHT_SHOCKWAVE_ACCEL * delta;
        shockwaveX += shockwaveSpeed * shockwaveDir * delta;
        shockwaveHitbox.set(shockwaveX - GameConfig.FALSE_KNIGHT_SHOCKWAVE_WIDTH / 2f, groundY,
            GameConfig.FALSE_KNIGHT_SHOCKWAVE_WIDTH, GameConfig.FALSE_KNIGHT_SHOCKWAVE_HEIGHT);

        boolean outOfArena = shockwaveX < arenaMinX - GameConfig.FALSE_KNIGHT_SHOCKWAVE_WIDTH
            || shockwaveX > arenaMaxX + GameConfig.FALSE_KNIGHT_SHOCKWAVE_WIDTH;
        if (shockwaveLifeTimer >= GameConfig.FALSE_KNIGHT_SHOCKWAVE_MAX_LIFE || outOfArena) {
            shockwaveActive = false;
        }
    }

    /** یک‌بارمصرف: اولین باری که true برمی‌گرداند دمیج اعمال شود، دفعات بعد در همین شاک‌ویو false است. */
    public boolean tryConsumeShockwaveHit() {
        if (!shockwaveActive || shockwaveHasHit) return false;
        shockwaveHasHit = true;
        return true;
    }

    // ---------------- استان و فاز دوم ----------------

    private void checkStunThreshold() {
        if (!phaseTwo && !stunTriggered && getHp() <= getMaxHp() / 2) {
            stunTriggered = true;
            velocity.x = 0;
            attackHitboxActive = false;
            shockwaveActive = false;
            stunFallInProgress = position.y > groundY;
            enterSubPhase(FalseKnightPhase.STUN_ENTER);
        }
    }

    private void handleStunEnter(float delta) {
        if (stunFallInProgress) {
            velocity.y += GameConfig.GRAVITY * delta;
            if (velocity.y < GameConfig.MAX_FALL_SPEED) velocity.y = GameConfig.MAX_FALL_SPEED;
            position.y += velocity.y * delta;
            if (position.y <= groundY) {
                position.y = groundY;
                velocity.set(0, 0);
                stunFallInProgress = false;
                phaseTimer = 0f; // تا انیمیشن واقعی STUN_ENTER از لحظه‌ی فرود شروع بشه
                CameraShake.getInstance().trigger(0.3f, GameConfig.FALSE_KNIGHT_LEAP_LANDING_SHAKE_MAGNITUDE);
            }
            return; // تا فرود نیومده، تایمر انیمیشن STUN_ENTER پیش نره
        }
        if (phaseTimer >= GameConfig.FALSE_KNIGHT_STUN_ENTER_DURATION) {
            stunTimer = GameConfig.FALSE_KNIGHT_STUN_DURATION;
            enterSubPhase(FalseKnightPhase.STUNNED);
        }
    }

    private void handleStunned(float delta) {
        stunTimer -= delta;
        if (stunTimer <= 0) {
            enterSubPhase(FalseKnightPhase.STUN_RECOVER);
        }
    }

    private void handleStunRecover() {
        if (phaseTimer >= GameConfig.FALSE_KNIGHT_STUN_RECOVER_DURATION) {
            phaseTwo = true;
            enterDeciding();
        }
    }

    private void enterSubPhase(FalseKnightPhase next) {
        phase = next;
        phaseTimer = 0f;
    }

    private void enterDeciding() {
        phase = FalseKnightPhase.DECIDING;
        phaseTimer = 0f;
        decisionPauseTimer = GameConfig.FALSE_KNIGHT_DECISION_PAUSE
            * (phaseTwo ? GameConfig.FALSE_KNIGHT_PHASE_TWO_DECISION_COOLDOWN_MULTIPLIER : 1f);
    }

    // ---------------- دریافت ضربه (برای تشخیص فشار بازیکن) ----------------

    @Override
    public void takeDamage(int amount, float knockbackDir, float knockbackMultiplier) {
        super.takeDamage(amount, knockbackDir, knockbackMultiplier);
        if (!isAlive()) return;
        recentDamageSum += amount;
        recentHitWindowTimer = GameConfig.FALSE_KNIGHT_RECENT_HIT_WINDOW;
    }

    // ---------------- گترهای مورد نیاز GameModel / GameRenderer ----------------

    public FalseKnightPhase getPhase() {
        return phase;
    }

    /** زمان سپری‌شده از ورود به phase فعلی؛ برای انتخاب فریم انیمیشن در View استفاده می‌شود. */
    public float getPhaseTimer() {
        return phaseTimer;
    }

    public boolean isPhaseTwo() {
        return phaseTwo;
    }

    public boolean isVulnerableCore() {
        return phase == FalseKnightPhase.STUNNED;
    }

    public Rectangle getVulnerableCoreHitbox() {
        float cw = width * GameConfig.FALSE_KNIGHT_VULNERABLE_CORE_WIDTH_RATIO;
        float ch = height * GameConfig.FALSE_KNIGHT_VULNERABLE_CORE_HEIGHT_RATIO;
        vulnerableCoreHitbox.set(position.x + (width - cw) / 2f, position.y, cw, ch);
        return vulnerableCoreHitbox;
    }

    public boolean isAttackHitboxActive() {
        return attackHitboxActive;
    }

    public Rectangle getAttackHitbox() {
        return attackHitbox;
    }

    public int getAttackHitboxDamage() {
        return attackHitboxDamage;
    }

    public boolean isShockwaveActive() {
        return shockwaveActive;
    }

    public Rectangle getShockwaveHitbox() {
        return shockwaveHitbox;
    }

    public boolean isDeathSequenceComplete() {
        return deathSequenceStarted && deathAnimTimer >= GameConfig.FALSE_KNIGHT_DEATH_ANIM_DURATION;
    }

    public float getDeathAnimTime() {
        return deathAnimTimer;
    }
    public float getShockwaveLifeTime() {
        return shockwaveLifeTimer;
    }

    public boolean isShockwaveMovingLeft() {
        return shockwaveDir < 0;
    }
    @Override
    public boolean isLanded() {
        if (!isAlive() && !isDeathSequenceComplete()) return false;
        return super.isLanded();
    }
}
