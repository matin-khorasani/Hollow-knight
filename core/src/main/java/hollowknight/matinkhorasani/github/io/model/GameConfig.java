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
    public static final float ATTACK_HEIGHT = 58f;

    public static float KNIGHT_RENDER_WIDTH  = 349f * 0.7f;
    public static float KNIGHT_RENDER_HEIGHT = 186f * 0.7f;

    //Enemies' detail
    public static float ENEMY_KNOCKBACK_X = 150f;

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

    public static final float CRYSTALGUARDIAN_WIDTH = 285f * 0.6f;
    public static final float CRYSTALGUARDIAN_HEIGHT = 189f * 0.6f;
    public static final int CRYSTALGUARDIAN_HP = 4;
    public static final float CRYSTALGUARDIAN_LASER_RANGE = 400f;
    public static final float CRYSTALGUARDIAN_ENRAGE_SPEED = 220f;
    public static final float CRYSTALGUARDIAN_ENRAGE_DURATION = 3.0f;
    public static final float CRYSTALGUARDIAN_LASER_COOLDOWN  = 4.0f;

    public static float PROJECTILE_SPEED             = 300f;
    public static float PROJECTILE_SIZE              = 10f;
    public static float PROJECTILE_ARRIVAL_THRESHOLD = 8f;

    public static float CRYSTAL_HUNTER_WIDTH = 22f;
    public static float CRYSTAL_HUNTER_HEIGHT = 22f;
    public static int CRYSTAL_HUNTER_HP = 2;
    public static float CRYSTAL_HUNTER_DETECTION_RANGE = 250f;
    public static float CRYSTAL_HUNTER_AIM_DURATION = 2f;
    public static float CRYSTAL_HUNTER_SHOOT_COOLDOWN = 0.5f;

    public static float VENGEFUL_SPIRIT_SPEED  = 400f;
    public static float VENGEFUL_SPIRIT_WIDTH  = 30f;
    public static float VENGEFUL_SPIRIT_HEIGHT = 18f;
    public static int   VENGEFUL_SPIRIT_DAMAGE = 2;

    public static float HOWLING_WRAITHS_WIDTH = 60f;
    public static float HOWLING_WRAITHS_HEIGHT = 80f;
    public static float HOWLING_WRAITHS_TICK_INTERVAL = 0.1f;
    public static int   HOWLING_WRAITHS_DAMAGE = 1;

    public static int SPELL_SOUL_COST = 33;

    public static float WORLD_WIDTH  = 1280f;
    public static float WORLD_HEIGHT = 720f;

    public static float DEATH_ANIM_DURATION = 2.0f;
}
