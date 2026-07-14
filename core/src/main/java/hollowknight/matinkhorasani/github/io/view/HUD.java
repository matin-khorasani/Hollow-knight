package hollowknight.matinkhorasani.github.io.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import hollowknight.matinkhorasani.github.io.model.GameConfig;
import hollowknight.matinkhorasani.github.io.model.Knight;

/**
 * رابط کاربری سلامت و روح شوالیه (بخش چهارم صورت تمرین).
 * دو المان اصلی را رندر می‌کند:
 *  - مخزن روح: گوشه‌ی سمت چپ صفحه، بزرگ. ظرف آن (انیمیشن HealthBar) فقط یک بار
 *    در شروع بازی پخش می‌شود و بعد ثابت می‌ماند؛ روی خودِ گلوله‌ی گرد آن (نه کل
 *    باکس با بال‌ها) یک دایره‌ی توپر سفید با ShapeRenderer رسم می‌شود که با
 *    glScissor فقط از پایین به بالا، دقیقا متناسب با نسبت Soul فعلی از ۹۹ پر
 *    می‌شود (هر ضربه‌ی موفق = ۱۱ روح = ۱/۹ دایره، هر جادو = ۳۳ روح خرج می‌شود).
 *  - ردیف ماسک ها: کمی سمت راست و پایین‌ترِ مخزن روح، بزرگ‌تر از قبل، با
 *    انیمیشن شکستن (BreakHealth)، پر شدن (HealthRefill) و شاین حالت سالم
 *    (FilledHealthShine).
 */
public class HUD {

    // رزولوشن مجازیِ ثابتی که کل چیدمان HUD (مخزن، ماسک‌ها، دایره‌ی سول) روی آن
    // طراحی شده. مهم: باید همون رزولوشن مجازی‌ای باشه که دوربین/ویوپورت اصلی
    // بازی (همونی که به GameRenderer پاس داده می‌شه) هم روش کار می‌کنه. اگه اون
    // یه عدد دیگه‌ست، همین دو مقدار رو با همون عوض کن.
    private static final float VIRTUAL_WIDTH = 1280f;
    private static final float VIRTUAL_HEIGHT = 720f;

    // ---- ابعاد فریم های اورجینال شیت ها ----
    private static final int MASK_FRAME_W = 126;
    private static final int MASK_FRAME_H = 167;
    private static final int ORB_FRAME_W  = 257;
    private static final int ORB_FRAME_H  = 164;

    // ---- ابعاد رندر روی صفحه ----
    // مخزن روح: گوشه‌ی چپ، به‌طور قابل‌توجهی بزرگ شده
    private static final float ORB_DRAW_W = 190f;
    private static final float ORB_DRAW_H = 121f;

    // ماسک ها: کمی راست‌تر و پایین‌تر از مخزن روح، بزرگ‌تر از قبل
    private static final float MASK_DRAW_W = 58f;
    private static final float MASK_DRAW_H = 77f;
    private static final float MASK_SPACING = 66f;
    private static final float MASK_OFFSET_X_FROM_VESSEL = 110f;
    private static final float MASK_OFFSET_Y_FROM_VESSEL = -50f;

    // مختصات دقیقِ خودِ «گلوله»ی گرد داخل فریم HealthBar.png (بدون بال‌ها)، با
    // اندازه‌گیری پیکسلی از فریم کامل (۲۵۷×۱۶۴) به دست آمده: گلوله تقریبا از
    // x:[11,129] و y:[21,156] (مبدا از بالای تصویر) اشغال می‌شود. این دو مقدار
    // زیر، همان مرکز گلوله را نسبت به گوشه‌ی پایین-چپِ مستطیل رندرشده‌ی ظرف
    // (vesselX, vesselY) می‌دهند و شعاع هم قدری بزرگ‌تر از اندازه‌ی واقعی گلوله
    // گرفته شده (طبق درخواست، «یک کمی بزرگ‌تر»).
    private static final float SOUL_CIRCLE_OFFSET_X = 55f;
    private static final float SOUL_CIRCLE_OFFSET_Y = 48f;
    private static final float SOUL_CIRCLE_RADIUS = 38f;

    private static final float HUD_MARGIN_X = 30f;
    private static final float HUD_MARGIN_Y = 26f;

    // ---- سرعت انیمیشن ها ----
    private static final float BREAK_FRAME_DURATION  = 0.06f;
    private static final float REFILL_FRAME_DURATION = 0.09f;
    private static final float SHINE_FRAME_DURATION  = 0.18f;
    private static final float ORB_REVEAL_FRAME_DURATION = 0.12f; // انیمیشن یک‌باره‌ی ظاهر شدن ظرف در شروع بازی
    private static final float SOUL_FILL_SPEED = 70f; // واحد روح در ثانیه، برای انیمیشن پویای پر/خالی شدن دایره

    private enum MaskState { FULL, BREAKING, EMPTY, REFILLING }

    private Texture breakTexture;
    private Texture shineTexture;
    private Texture refillTexture;
    private Texture orbTexture;

    private Animation<TextureRegion> breakAnim;
    private Animation<TextureRegion> shineAnim;
    private Animation<TextureRegion> refillAnim;
    private Animation<TextureRegion> orbRevealAnim;

    private final OrthographicCamera hudCamera;
    private final Viewport hudViewport;
    private final ShapeRenderer shapeRenderer;

    private MaskState[] maskStates;
    private float[] maskTimers;
    private int previousMasks;

    private float displayedSoul;
    private float globalAnimTime;

    private float orbRevealTimer;
    private boolean orbRevealFinished;

    public HUD() {
        loadAssets();

        hudCamera = new OrthographicCamera();
        hudViewport = new FitViewport(VIRTUAL_WIDTH, VIRTUAL_HEIGHT, hudCamera);
        hudViewport.apply();
        shapeRenderer = new ShapeRenderer();

        int maxMasks = GameConfig.MAX_MASKS;
        maskStates = new MaskState[maxMasks];
        maskTimers = new float[maxMasks];
        for (int i = 0; i < maxMasks; i++) {
            maskStates[i] = MaskState.FULL;
        }
        previousMasks = maxMasks;
        displayedSoul = 0f;
    }

    private void loadAssets() {
        breakTexture = new Texture("BreakHealth.png");
        TextureRegion[] breakFrames = TextureRegion.split(breakTexture, MASK_FRAME_W, MASK_FRAME_H)[0];
        breakAnim = new Animation<>(BREAK_FRAME_DURATION, breakFrames);
        breakAnim.setPlayMode(Animation.PlayMode.NORMAL);

        shineTexture = new Texture("FilledHealthShine.png");
        TextureRegion[] shineFrames = TextureRegion.split(shineTexture, MASK_FRAME_W, MASK_FRAME_H)[0];
        shineAnim = new Animation<>(SHINE_FRAME_DURATION, shineFrames);
        shineAnim.setPlayMode(Animation.PlayMode.LOOP);

        refillTexture = new Texture("HealthRefill.png");
        TextureRegion[] refillFrames = TextureRegion.split(refillTexture, MASK_FRAME_W, MASK_FRAME_H)[0];
        refillAnim = new Animation<>(REFILL_FRAME_DURATION, refillFrames);
        refillAnim.setPlayMode(Animation.PlayMode.NORMAL);

        orbTexture = new Texture("HealthBar.png");
        TextureRegion[] orbFrames = TextureRegion.split(orbTexture, ORB_FRAME_W, ORB_FRAME_H)[0];
        orbRevealAnim = new Animation<>(ORB_REVEAL_FRAME_DURATION, orbFrames);
        orbRevealAnim.setPlayMode(Animation.PlayMode.NORMAL);
    }

    public void update(float delta, Knight knight) {
        globalAnimTime += delta;
        updateMasks(delta, knight);
        updateSoul(delta, knight);
        updateOrbReveal(delta);
    }

    private void updateOrbReveal(float delta) {
        if (orbRevealFinished) return;
        orbRevealTimer += delta;
        if (orbRevealAnim.isAnimationFinished(orbRevealTimer)) {
            orbRevealFinished = true;
        }
    }

    private void updateMasks(float delta, Knight knight) {
        int currentMasks = knight.getMasks();

        if (currentMasks < previousMasks) {
            // ماسک های از دست رفته وارد انیمیشن شکستن می‌شوند
            for (int i = currentMasks; i < previousMasks; i++) {
                maskStates[i] = MaskState.BREAKING;
                maskTimers[i] = 0f;
            }
        } else if (currentMasks > previousMasks) {
            // ماسک های تازه بازیابی شده (مثلا با Focus) وارد انیمیشن پر شدن می‌شوند
            for (int i = previousMasks; i < currentMasks; i++) {
                maskStates[i] = MaskState.REFILLING;
                maskTimers[i] = 0f;
            }
        }
        previousMasks = currentMasks;

        for (int i = 0; i < maskStates.length; i++) {
            maskTimers[i] += delta;
            if (maskStates[i] == MaskState.BREAKING && breakAnim.isAnimationFinished(maskTimers[i])) {
                maskStates[i] = MaskState.EMPTY;
            } else if (maskStates[i] == MaskState.REFILLING && refillAnim.isAnimationFinished(maskTimers[i])) {
                maskStates[i] = MaskState.FULL;
            }
        }
    }

    private void updateSoul(float delta, Knight knight) {
        float targetSoul = knight.getSoul();
        if (displayedSoul < targetSoul) {
            displayedSoul = Math.min(targetSoul, displayedSoul + SOUL_FILL_SPEED * delta);
        } else if (displayedSoul > targetSoul) {
            displayedSoul = Math.max(targetSoul, displayedSoul - SOUL_FILL_SPEED * delta);
        }
    }

    /**
     * باید از resize(int,int) خودِ Screen/GameRenderer صدا زده شود تا اگه
     * پنجره تغییر سایز کرد یا فول‌اسکرین شد، HUD هم با نسبت درست خودش رو با
     * صفحه‌ی جدید هماهنگ کنه (نه اینکه اندازه‌ی واقعی پیکسلی صفحه رو مستقیم
     * جایگزین رزولوشن مجازی‌اش کنه).
     */
    public void resize(int width, int height) {
        hudViewport.update(width, height, true);
    }

    public void render(SpriteBatch batch, Knight knight) {
        // به صورت پیش‌فرض هر فریم هم آپدیت می‌کنیم تا حتی اگه resize() از
        // Screen/GameRenderer صدا زده نشه، باز خودش با اندازه‌ی فعلی صفحه (چه
        // پنجره‌ای چه فول‌اسکرین) هماهنگ بمونه؛ هزینه‌اش ناچیزه.
        hudViewport.update(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), true);

        float vesselX = HUD_MARGIN_X;
        float vesselY = VIRTUAL_HEIGHT - HUD_MARGIN_Y - ORB_DRAW_H;

        batch.setProjectionMatrix(hudCamera.combined);
        batch.begin();
        renderSoulVessel(batch, vesselX, vesselY);
        renderMasks(batch, vesselX, vesselY);
        batch.end();

        // دایره‌ی سول باید روی ظرف (که کاملا توپر است) رسم شود، پس بعد از
        // batch.end() و به عنوان یک پاس رندر جدا با ShapeRenderer می‌آید.
        renderSoulCircle(vesselX, vesselY);
    }

    private void renderSoulVessel(SpriteBatch batch, float vesselX, float vesselY) {
        // ظرف: انیمیشن ظاهر شدنش فقط یک بار در شروع بازی پخش می‌شود، بعد از آن
        // همیشه روی فریم آخر (گوی کامل با بال) ثابت می‌ماند.
        TextureRegion vesselFrame = orbRevealFinished
            ? orbRevealAnim.getKeyFrame(orbRevealAnim.getAnimationDuration(), false)
            : orbRevealAnim.getKeyFrame(orbRevealTimer, false);

        batch.draw(vesselFrame, vesselX, vesselY, ORB_DRAW_W, ORB_DRAW_H);
    }

    /**
     * دایره‌ی توپر سفید سول: دقیقا روی خودِ گلوله‌ی گرد ظرف (نه کل باکس با
     * بال‌ها) قرار می‌گیرد و با یک glScissor فقط پایین‌ترین بخشِ متناسب با نسبت
     * Soul از دایره‌ی کامل نمایش داده می‌شود (مثل مایعی که از پایین بالا می‌آید).
     * نکته‌ی مهم: glScissor مختصات را در پیکسلِ واقعیِ صفحه می‌خواهد، نه در
     * واحدهای دوربین مجازی؛ پس باید با مقیاس/آفستِ خودِ hudViewport (که فرق
     * می‌کند وقتی پنجره تغییر سایز یا فول‌اسکرین می‌شود) تبدیل شود.
     */
    private void renderSoulCircle(float vesselX, float vesselY) {
        float ratio = displayedSoul / GameConfig.MAX_SOUL;
        ratio = Math.max(0f, Math.min(1f, ratio));
        if (ratio <= 0f) return;

        float centerX = vesselX + SOUL_CIRCLE_OFFSET_X;
        float centerY = vesselY + SOUL_CIRCLE_OFFSET_Y;
        float radius = SOUL_CIRCLE_RADIUS;

        // مستطیل کلیپ در فضای مجازی (VIRTUAL_WIDTH/HEIGHT)
        float virtualScissorX = centerX - radius;
        float virtualScissorY = centerY - radius;
        float virtualScissorW = radius * 2f;
        float virtualScissorH = radius * 2f * ratio;

        // تبدیل به پیکسل واقعی صفحه با مقیاس و آفست خودِ ویوپورت
        float scale = hudViewport.getScreenWidth() / VIRTUAL_WIDTH;
        int screenScissorX = hudViewport.getScreenX() + Math.round(virtualScissorX * scale);
        int screenScissorY = hudViewport.getScreenY() + Math.round(virtualScissorY * scale);
        int screenScissorW = Math.round(virtualScissorW * scale);
        int screenScissorH = Math.round(virtualScissorH * scale);

        Gdx.gl.glEnable(GL20.GL_SCISSOR_TEST);
        Gdx.gl.glScissor(screenScissorX, screenScissorY, screenScissorW, screenScissorH);

        shapeRenderer.setProjectionMatrix(hudCamera.combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.WHITE);
        shapeRenderer.circle(centerX, centerY, radius, 64);
        shapeRenderer.end();

        Gdx.gl.glDisable(GL20.GL_SCISSOR_TEST);
    }

    private void renderMasks(SpriteBatch batch, float vesselX, float vesselY) {
        float x = vesselX + MASK_OFFSET_X_FROM_VESSEL;
        float y = vesselY + MASK_OFFSET_Y_FROM_VESSEL;
        for (int i = 0; i < maskStates.length; i++) {
            TextureRegion frame = getMaskFrame(i);
            batch.draw(frame, x + i * MASK_SPACING, y, MASK_DRAW_W, MASK_DRAW_H);
        }
    }

    private TextureRegion getMaskFrame(int index) {
        switch (maskStates[index]) {
            case BREAKING:
                return breakAnim.getKeyFrame(maskTimers[index]);
            case REFILLING:
                return refillAnim.getKeyFrame(maskTimers[index]);
            case EMPTY:
                // اولین فریم انیمیشن رفیل، جای خالیِ تیره‌ی ماسک را نشان می‌دهد
                return refillAnim.getKeyFrame(0f);
            case FULL:
            default:
                // یک آفست کوچک بین ماسک ها تا شاین کاملا هم زمان نباشد
                return shineAnim.getKeyFrame(globalAnimTime + index * 0.05f);
        }
    }

    public void dispose() {
        breakTexture.dispose();
        shineTexture.dispose();
        refillTexture.dispose();
        orbTexture.dispose();
        shapeRenderer.dispose();
    }
}
