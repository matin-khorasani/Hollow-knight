package hollowknight.matinkhorasani.github.io.model;

import hollowknight.matinkhorasani.github.io.utils.LocalizationManager;
public enum CharmType {
    SOUL_CATCHER(1, "charm.soulCatcher.name", "charm.soulCatcher.desc", "Soul Catcher - _0001_charm_more_soul"),
    DASHMASTER(2, "charm.dashmaster.name", "charm.dashmaster.desc", "Dashmaster - _0011_charm_generic_03"),
    UNBREAKABLE_STRENGTH(3, "charm.unbreakableStrength.name", "charm.unbreakableStrength.desc", "Unbreakable Strength_0002_charm_glass_attack_up_full"),
    QUICK_SLASH(4, "charm.quickSlash.name", "charm.quickSlash.desc", "Quick Slash - _0003_charm_nail_slash_speed_up"),
    QUICK_FOCUS(5, "charm.quickFocus.name", "charm.quickFocus.desc", "Quick Focus - _0005_charm_fast_focus"),
    HEAVY_BLOW(6, "charm.heavyBlow.name", "charm.heavyBlow.desc", "Heavy Blow - _0008_charm_nail_damage_up"),
    SHARP_SHADOW(7, "charm.sharpShadow.name", "charm.sharpShadow.desc", "Sharp Shadow - charm_shade_impact"),
    VOID_HEART(8, "charm.voidHeart.name", "charm.voidHeart.desc", "Void Heart - charm_black");

    public static final int NOTCH_COST = 1;

    public final int id;
    private final String displayNameKey;
    private final String descriptionKey;

    public final String iconFile;

    CharmType(int id, String displayNameKey, String descriptionKey, String iconFile) {
        this.id = id;
        this.displayNameKey = displayNameKey;
        this.descriptionKey = descriptionKey;
        this.iconFile = iconFile;
    }

    public String getDisplayName() {
        return LocalizationManager.getInstance().get(displayNameKey);
    }

    public String getDescription() {
        return LocalizationManager.getInstance().get(descriptionKey);
    }

    public String getIconPath() {
        return iconFile + ".png";
    }

    public static CharmType fromId(int id) {
        for (CharmType t : values()) {
            if (t.id == id) return t;
        }
        return null;
    }
}
