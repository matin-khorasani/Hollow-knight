package hollowknight.matinkhorasani.github.io.model;
import java.util.EnumSet;
import java.util.Set;
public class CharmInventory {

    public static final int MAX_NOTCHES = 3;
    private static final float SOUL_CATCHER_MULTIPLIER = 1.5f;
    private static final float DASHMASTER_COOLDOWN_MULTIPLIER = 0.6f;
    private static final float UNBREAKABLE_STRENGTH_DAMAGE_MULTIPLIER = 2f;
    private static final float QUICK_SLASH_COOLDOWN_MULTIPLIER = 0.6f;
    private static final float QUICK_FOCUS_SPEED_MULTIPLIER = 5f;
    private static final float HEAVY_BLOW_KNOCKBACK_MULTIPLIER = 1.5f;
    private static final float SHARP_SHADOW_DASH_LENGTH_MULTIPLIER = 1.2f;
    private static final float VOID_HEART_ABILITY_DAMAGE_MULTIPLIER = 1.5f;

    private Set<CharmType> equipped = EnumSet.noneOf(CharmType.class);

    public boolean isEquipped(CharmType type) {
        return equipped.contains(type);
    }

    public int getUsedNotches() {
        return equipped.size() * CharmType.NOTCH_COST;
    }

    public int getFreeNotches() {
        return MAX_NOTCHES - getUsedNotches();
    }

    public boolean canEquip(CharmType type) {
        return !isEquipped(type) && getFreeNotches() >= CharmType.NOTCH_COST;
    }
    public boolean equip(CharmType type) {
        if (!canEquip(type)) return false;
        return equipped.add(type);
    }
    public boolean unequip(CharmType type) {
        return equipped.remove(type);
    }
    public boolean toggle(CharmType type) {
        if (isEquipped(type)) {
            unequip(type);
            return true;
        }
        return equip(type);
    }

    public Set<CharmType> getEquipped() {
        return EnumSet.copyOf(equipped);
    }
    public float getSoulGainMultiplier() {
        return isEquipped(CharmType.SOUL_CATCHER) ? SOUL_CATCHER_MULTIPLIER : 1f;
    }
    public float getDashCooldownMultiplier() {
        return isEquipped(CharmType.DASHMASTER) ? DASHMASTER_COOLDOWN_MULTIPLIER : 1f;
    }
    public float getNailDamageMultiplier() {
        return isEquipped(CharmType.UNBREAKABLE_STRENGTH) ? UNBREAKABLE_STRENGTH_DAMAGE_MULTIPLIER : 1f;
    }
    public float getAttackCooldownMultiplier() {
        return isEquipped(CharmType.QUICK_SLASH) ? QUICK_SLASH_COOLDOWN_MULTIPLIER : 1f;
    }
    public float getFocusSpeedMultiplier() {
        return isEquipped(CharmType.QUICK_FOCUS) ? QUICK_FOCUS_SPEED_MULTIPLIER : 1f;
    }
    public float getKnockbackMultiplier() {
        return isEquipped(CharmType.HEAVY_BLOW) ? HEAVY_BLOW_KNOCKBACK_MULTIPLIER : 1f;
    }
    public boolean hasSharpShadow() {
        return isEquipped(CharmType.SHARP_SHADOW);
    }
    public float getDashDurationMultiplier() {
        return isEquipped(CharmType.SHARP_SHADOW) ? SHARP_SHADOW_DASH_LENGTH_MULTIPLIER : 1f;
    }
    public float getAbilityDamageMultiplier() {
        return isEquipped(CharmType.VOID_HEART) ? VOID_HEART_ABILITY_DAMAGE_MULTIPLIER : 1f;
    }
    public boolean hasVoidHeart() {
        return isEquipped(CharmType.VOID_HEART);
    }
}
