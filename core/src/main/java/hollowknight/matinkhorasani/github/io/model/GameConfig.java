package hollowknight.matinkhorasani.github.io.model;

public class GameConfig {
    public static float GRAVITY = -900f;
    public static float MAX_FALL_SPEED = -1000f;

    public static float MOVE_SPEED = 180f;
    public static float JUMP_FORCE = 420f;
    public static float JUMP_HOLD_FORCE = 800f;
    public static float JUMP_HOLD_DURATION = 0.2f;  // حداکثر مدت نگه داشتن
    public static float MAX_JUMP_VELOCITY = 520f;  // سقف سرعت عمودی
    public static float JUMP_CUT_MULTIPLIER = 0.4f; //ضریب کاهش وقتی دکمه ی پرش رو رها میکنیم

    public static float DASH_SPEED    = 500f;
    public static float DASH_DURATION = 0.18f;
    public static float DASH_COOLDOWN = 0.6f;
    public static float ATTACK_COOLDOWN = 0.35f;
    public static float FOCUS_DURATION = 1.5f;
    public static float INVINCIBILITY_DURATION = 1.0f;
    public static float HURT_LOCK_DURATION = 0.3f;
    public static float KNOCKBACK_X = 280f;
    public static float KNOCKBACK_Y = 180f;
    public static int NAIL_DAMAGE = 1;

    public static int MAX_MASKS = 5;
    public static int MAX_SOUL = 99;
    public static int SOUL_PER_HIT = 11;
    public static int SOUL_COST_FOCUS = 33;

    public static float KNIGHT_WIDTH  = 60f;
    public static float KNIGHT_HEIGHT = 80f;
    public static final float ATTACK_WIDTH = 105f;
    public static final float ATTACK_HEIGHT = 105f;

    public static float KNIGHT_RENDER_WIDTH  = 349f * 0.7f;
    public static float KNIGHT_RENDER_HEIGHT = 186f * 0.7f;

    //Enemies' detail
    public static float ENEMY_KNOCKBACK_X = 1200f;
    public static float ENEMY_DEATH_KNOCKBACK_X = 350f;

    public static int   CRAWLID_HP = 2;
    public static float CRAWLID_SPEED = 60f;
    public static float CRAWLID_WIDTH = 301f * 0.6f;
    public static float CRAWLID_HEIGHT = 149f * 0.6f;

    public static int   HORNHEAD_HP = 3;
    public static float HORNHEAD_PATROL_SPEED = 70f;
    public static float HORNHEAD_CHARGE_SPEED = 280f;
    public static float HORNHEAD_WIDTH = 239f * 0.6f;
    public static float HORNHEAD_HEIGHT =219f * 0.6f;
    public static float HORNHEAD_WALK_DURATION = 3.0f;
    public static float HORNHEAD_REST_DURATION = 1.5f;
    public static float HORNHEAD_VISION_WIDTH = 380f;
    public static float HORNHEAD_VISION_HEIGHT = 40f;

    public static final float CRYSTALGUARDIAN_WIDTH = 285f * 0.5f;
    public static final float CRYSTALGUARDIAN_HEIGHT = 189f * 0.6f;
    public static final int CRYSTALGUARDIAN_HP = 4;
    public static final float CRYSTALGUARDIAN_LASER_RANGE = 400f;
    public static final float CRYSTALGUARDIAN_ENRAGE_SPEED = 220f;
    public static final float CRYSTALGUARDIAN_ENRAGE_DURATION = 3.0f;
    public static final float CRYSTALGUARDIAN_LASER_COOLDOWN  = 4.0f;

    public static float PROJECTILE_SPEED             = 300f;
    public static float PROJECTILE_SIZE              = 100f;
    public static float PROJECTILE_HITBOX_X = 30;
    public static float PROJECTILE_HITBOX_Y = 60;
    public static float PROJECTILE_ARRIVAL_THRESHOLD = 8f;

    public static float CRYSTAL_HUNTER_WIDTH = 169f * 0.5f;
    public static float CRYSTAL_HUNTER_HEIGHT = 220f * 0.4f;
    public static int CRYSTAL_HUNTER_HP = 2;
    public static float CRYSTAL_HUNTER_DETECTION_RANGE = 250f;
    public static float CRYSTAL_HUNTER_AIM_DURATION = 4f;
    public static float CRYSTAL_HUNTER_SHOOT_COOLDOWN = 1f;
    public static float CRYSTAL_HUNTER_PATROL_SPEED = 40f;
    public static float CRYSTAL_HUNTER_PATROL_RANGE = 90f;

    public static float VENGEFUL_SPIRIT_SPEED  = 800f;
    public static float VENGEFUL_SPIRIT_WIDTH  = 317f;
    public static float VENGEFUL_SPIRIT_HEIGHT = 143f;
    public static int VENGEFUL_SPIRIT_DAMAGE = 2;

    public static float HOWLING_WRAITHS_WIDTH = 332f;
    public static float HOWLING_WRAITHS_HEIGHT = 306f;
    public static float HOWLING_WRAITHS_TICK_INTERVAL = 0.1f;
    public static int HOWLING_WRAITHS_DAMAGE = 1;

    public static int SPELL_SOUL_COST = 33;

    public static float WORLD_WIDTH  = 1280f;
    public static float WORLD_HEIGHT = 720f;

    public static float DEATH_ANIM_DURATION = 2.0f;

    //False Knight
    public static int   FALSE_KNIGHT_HP = 60;
    public static float FALSE_KNIGHT_WIDTH  = 1095f * 0.15f;
    public static float FALSE_KNIGHT_HEIGHT = 636f * 0.3f;
    public static float FALSE_KNIGHT_RENDER_WIDTH  = 1095f * 0.6f;
    public static float FALSE_KNIGHT_RENDER_HEIGHT = 636f * 0.6f;

    public static float FALSE_KNIGHT_CLOSE_RANGE = 180f;
    public static float FALSE_KNIGHT_FAR_RANGE   = 420f;
    public static float FALSE_KNIGHT_DECISION_PAUSE = 0.4f;
    public static float FALSE_KNIGHT_ARENA_WALL_MARGIN = 40f;

    public static int   FALSE_KNIGHT_MACE_DAMAGE      = 1;
    public static float FALSE_KNIGHT_MACE_WINDUP       = 0.5f;
    public static float FALSE_KNIGHT_MACE_ACTIVE       = 0.25f;
    public static float FALSE_KNIGHT_MACE_RECOVER      = 0.4f;
    public static float FALSE_KNIGHT_MACE_HITBOX_WIDTH  = 130f;
    public static float FALSE_KNIGHT_MACE_HITBOX_HEIGHT = 70f;
    public static float FALSE_KNIGHT_MACE_SHAKE_MAGNITUDE = 7f;

    public static float FALSE_KNIGHT_RUN_ANTIC_DURATION = 0.35f;
    public static float FALSE_KNIGHT_RUN_CHARGE_SPEED    = 280f;
    public static float FALSE_KNIGHT_RUN_CHARGE_DURATION = 1.3f;
    public static float FALSE_KNIGHT_RUN_RECOVER_DURATION = 0.35f;
    public static float FALSE_KNIGHT_RUN_WALL_SHAKE_MAGNITUDE = 6f;

    public static float FALSE_KNIGHT_LEAP_ANTIC_DURATION = 0.3f;
    public static float FALSE_KNIGHT_LEAP_OFFENSIVE_VX = 260f;
    public static float FALSE_KNIGHT_LEAP_OFFENSIVE_VY = 520f;
    public static int   FALSE_KNIGHT_LEAP_OFFENSIVE_DAMAGE = 1;
    public static float FALSE_KNIGHT_LEAP_DEFENSIVE_VX = 320f;
    public static float FALSE_KNIGHT_LEAP_DEFENSIVE_VY = 460f;
    public static float FALSE_KNIGHT_LEAP_RECOVER_DURATION = 0.3f;
    public static float FALSE_KNIGHT_LEAP_LANDING_SHAKE_MAGNITUDE = 6f;

    public static float FALSE_KNIGHT_DEFENSIVE_LEAP_COOLDOWN = 6f;
    public static float FALSE_KNIGHT_RECENT_HIT_WINDOW    = 3.0f;
    public static int   FALSE_KNIGHT_RECENT_HIT_THRESHOLD = 3;

    public static float FALSE_KNIGHT_POWER_SLAM_ASCEND_VY  = 620f;
    public static float FALSE_KNIGHT_POWER_SLAM_FALL_SPEED = 900f;
    public static int   FALSE_KNIGHT_POWER_SLAM_DAMAGE     = 2;
    public static float FALSE_KNIGHT_POWER_SLAM_RECOVER_DURATION = 0.4f;
    public static float FALSE_KNIGHT_POWER_SLAM_COOLDOWN   = 5f;
    public static float FALSE_KNIGHT_POWER_SLAM_SHAKE_MAGNITUDE = 16f;

    public static float FALSE_KNIGHT_SHOCKWAVE_BASE_SPEED = 260f;
    public static float FALSE_KNIGHT_SHOCKWAVE_ACCEL      = 200f;
    public static float FALSE_KNIGHT_SHOCKWAVE_WIDTH      = 60f;
    public static float FALSE_KNIGHT_SHOCKWAVE_HEIGHT     = 80f;
    public static float FALSE_KNIGHT_SHOCKWAVE_MAX_LIFE   = 1.8f;
    public static int   FALSE_KNIGHT_SHOCKWAVE_DAMAGE     = FALSE_KNIGHT_MACE_DAMAGE * 2;

    public static float FALSE_KNIGHT_STUN_ENTER_DURATION   = 0.6f;
    public static float FALSE_KNIGHT_STUN_DURATION         = 8.5f;
    public static float FALSE_KNIGHT_STUN_RECOVER_DURATION = 0.8f;
    public static float FALSE_KNIGHT_VULNERABLE_CORE_WIDTH_RATIO  = 0.35f;
    public static float FALSE_KNIGHT_VULNERABLE_CORE_HEIGHT_RATIO = 0.5f;

    public static float FALSE_KNIGHT_PHASE_TWO_MOVE_SPEED_MULTIPLIER      = 1.35f;
    public static float FALSE_KNIGHT_PHASE_TWO_ATTACK_ANIM_SPEED_MULTIPLIER = 1.25f;
    public static float FALSE_KNIGHT_PHASE_TWO_DECISION_COOLDOWN_MULTIPLIER = 0.6f;
    public static float FALSE_KNIGHT_PHASE_TWO_RECOVER_MULTIPLIER = 0.7f;

    public static float FALSE_KNIGHT_DEATH_ANIM_DURATION = 2.4f;
    public static float FALSE_KNIGHT_DEATH_HIT_STAGE_DURATION  = 0.4f;
    public static float FALSE_KNIGHT_DEATH_FALL_STAGE_DURATION = 0.6f;
    public static float FALSE_KNIGHT_INTRO_DURATION = 1.0f;
    public static final float FALSE_KNIGHT_SHOCKWAVE_VISUAL_SCALE = 2.5f;
}
