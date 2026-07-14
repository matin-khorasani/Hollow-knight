package hollowknight.matinkhorasani.github.io.model;

public enum SfxType {
    SLASH_NAIL("hero_evade.wav"),
    DAMAGE("enemy_damage.wav"),
    SOUL_GAIN("soul_totem_awake.wav"),
    WALL_HIT("breakable_wall_hit_2.wav"),
    WALL_BREAK("breakable_wall_death.wav"),
    FOCUS("focus_health_heal.wav");
    private final String fileName;

    SfxType(String fileName) {
        this.fileName = fileName;
    }

    public String getFileName() {
        return fileName;
    }
}
