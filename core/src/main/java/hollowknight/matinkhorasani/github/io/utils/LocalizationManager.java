package hollowknight.matinkhorasani.github.io.utils;

import com.badlogic.gdx.utils.ObjectMap;
import hollowknight.matinkhorasani.github.io.model.Language;

public class LocalizationManager {
    private static LocalizationManager instance;

    private final ObjectMap<String, String> en = new ObjectMap<>();
    private final ObjectMap<String, String> de = new ObjectMap<>();

    private LocalizationManager() {
        seedEnglish();
        seedGerman();
    }

    public static LocalizationManager getInstance() {
        if (instance == null) {
            instance = new LocalizationManager();
        }
        return instance;
    }

    public String get(String key) {
        Language lang = SettingsManager.getInstance().getLanguage();
        ObjectMap<String, String> table = (lang == Language.GERMAN) ? de : en;
        String value = table.get(key);
        return value != null ? value : key;
    }

    private void seedEnglish() {
        en.put("menu.title", "HOLLOW KNIGHT");
        en.put("menu.start", "Start Game");
        en.put("menu.settings", "Settings");
        en.put("menu.guide", "Guide");
        en.put("menu.achievements", "Achievements");
        en.put("menu.quit", "Quit Game");
        en.put("start.newGame", "New Game");
        en.put("start.loadSlot", "Slot");
        en.put("start.empty", "Empty");
        en.put("start.back", "Back");
        en.put("settings.title", "SETTINGS");
        en.put("settings.musicVolume", "Music Volume");
        en.put("settings.musicMute", "Mute Music");
        en.put("settings.sfxMute", "Mute SFX");
        en.put("settings.resetAudio", "Reset Sound Defaults");
        en.put("settings.controls", "Controls");
        en.put("settings.resetControls", "Reset Controls");
        en.put("settings.brightness", "Brightness");
        en.put("settings.language", "Language");
        en.put("settings.back", "Back");
        en.put("settings.pressKey", "Press any key...");
        en.put("guide.title", "GUIDE");
        en.put("guide.controls", "Controls");
        en.put("guide.abilities", "Abilities");
        en.put("guide.cheats", "Cheat Codes");
        en.put("guide.back", "Back");
        en.put("pause.title", "PAUSED");
        en.put("pause.continue", "Continue");
        en.put("pause.cheats", "Cheat Codes");
        en.put("pause.settings", "Settings");
        en.put("pause.saveQuit", "Save & Quit");
        en.put("pause.saveNotReady", "Save system coming soon (SQL not wired up yet)");
        en.put("achievements.unlocked", "Achievement Unlocked!");
        en.put("achievements.lockedTitle", "???");
        en.put("achievements.lockedDesc", "Locked achievement.");
        en.put("achievement.completion.title", "Game Complete");
        en.put("achievement.completion.desc", "Finished the whole game.");
        en.put("achievement.speedrun.title", "Speedrunner");
        en.put("achievement.speedrun.desc", "Finished the game within the time limit.");
        en.put("achievement.trueHunter.title", "True Hunter");
        en.put("achievement.trueHunter.desc", "Defeated every type of enemy.");
        en.put("achievement.defeatFalseKnight.title", "Knight's Fall");
        en.put("achievement.defeatFalseKnight.desc", "Defeated the False Knight.");
        en.put("achievement.flawlessVictory.title", "Flawless Victory");
        en.put("achievement.flawlessVictory.desc", "Beat the False Knight without taking a hit.");
        en.put("inventory.title", "CHARMS");
        en.put("inventory.notches", "Notches");
        en.put("inventory.close", "Close");
        en.put("inventory.equippedSuffix", "  [ON]");
        en.put("common.ok", "OK");
        en.put("common.cancel", "Cancel");
        en.put("pause.slotOverwrite", "(overwrite)");
        en.put("pause.slotEmpty", "(empty)");
        en.put("action.moveLeft", "Move Left");
        en.put("action.moveRight", "Move Right");
        en.put("action.moveUp", "Move Up");
        en.put("action.moveDown", "Move Down");
        en.put("action.jump", "Jump");
        en.put("action.attack", "Attack (Nail)");
        en.put("action.dash", "Dash");
        en.put("action.focus", "Focus");
        en.put("action.vengefulSpell", "Vengeful Spirit");
        en.put("action.wraithsSpell", "Wraiths");
        en.put("action.inventory", "Inventory");
        en.put("ability.nailAttack.name", "Nail Attack");
        en.put("ability.nailAttack.desc", "Main melee attack against enemies and breakable objects.");
        en.put("ability.dash.name", "Dash");
        en.put("ability.dash.desc", "Quick horizontal burst with a cooldown; used to escape or cross gaps.");
        en.put("ability.doubleJump.name", "Double Jump");
        en.put("ability.doubleJump.desc", "A second jump usable in mid-air after the first jump.");
        en.put("ability.focus.name", "Focus");
        en.put("ability.focus.desc", "Hold to spend Soul and heal one health mask.");
        en.put("ability.soul.name", "Soul");
        en.put("ability.soul.desc", "Fills up by hitting enemies with Nail; consumed by Focus and spells.");
        en.put("ability.pogo.name", "Pogo (Down Attack)");
        en.put("ability.pogo.desc", "Downward air attack that bounces the Knight upward on hit.");
        en.put("cheat.fillSoul.desc", "Fill Soul bar completely");
        en.put("cheat.emergencyHeal.desc", "Toggle Emergency Heal (never die, +1 masks on 0 HP)");
        en.put("cheat.killAll.desc", "Kill All Enemies in Room");
        en.put("cheat.spawnBoss.desc", "Spawn in boss room");
        en.put("charm.soulCatcher.name", "Soul Catcher");
        en.put("charm.soulCatcher.desc", "Gain more Soul from successful Nail strikes");
        en.put("charm.dashmaster.name", "Dashmaster");
        en.put("charm.dashmaster.desc", "Reduces dash cooldown");
        en.put("charm.unbreakableStrength.name", "Unbreakable Strength");
        en.put("charm.unbreakableStrength.desc", "Increases regular Nail attack damage");
        en.put("charm.quickSlash.name", "Quick Slash");
        en.put("charm.quickSlash.desc", "Increases attack speed and reduces cooldown after each strike");
        en.put("charm.quickFocus.name", "Quick Focus");
        en.put("charm.quickFocus.desc", "Increases Focus speed and shortens the healing duration");
        en.put("charm.heavyBlow.name", "Heavy Blow");
        en.put("charm.heavyBlow.desc", "Increases knockback force on enemies (bonus)");
        en.put("charm.sharpShadow.name", "Sharp Shadow");
        en.put("charm.sharpShadow.desc", "Pass through enemies while dashing, damaging them without taking damage (bonus)");
        en.put("charm.voidHeart.name", "Void Heart");
        en.put("charm.voidHeart.desc", "Increases ability damage by 50% + upgraded animation (bonus)");
    }

    private void seedGerman() {
        de.put("menu.title", "HOLLOW KNIGHT");
        de.put("menu.start", "Spiel starten");
        de.put("menu.settings", "Einstellungen");
        de.put("menu.guide", "Anleitung");
        de.put("menu.achievements", "Erfolge");
        de.put("menu.quit", "Spiel beenden");
        de.put("start.newGame", "Neues Spiel");
        de.put("start.loadSlot", "Slot");
        de.put("start.empty", "Leer");
        de.put("start.back", "Zurueck");
        de.put("settings.title", "EINSTELLUNGEN");
        de.put("settings.musicVolume", "Musik-Lautstaerke");
        de.put("settings.musicMute", "Musik stumm");
        de.put("settings.sfxMute", "Sound stumm");
        de.put("settings.resetAudio", "Sound zuruecksetzen");
        de.put("settings.controls", "Steuerung");
        de.put("settings.resetControls", "Steuerung zuruecksetzen");
        de.put("settings.brightness", "Helligkeit");
        de.put("settings.language", "Sprache");
        de.put("settings.back", "Zurueck");
        de.put("settings.pressKey", "Taste druecken...");
        de.put("guide.title", "ANLEITUNG");
        de.put("guide.controls", "Steuerung");
        de.put("guide.abilities", "Faehigkeiten");
        de.put("guide.cheats", "Cheat-Codes");
        de.put("guide.back", "Zurueck");
        de.put("pause.title", "PAUSE");
        de.put("pause.continue", "Weiter");
        de.put("pause.cheats", "Cheat-Codes");
        de.put("pause.settings", "Einstellungen");
        de.put("pause.saveQuit", "Speichern & Beenden");
        de.put("pause.saveNotReady", "Speichersystem kommt bald (SQL noch nicht fertig)");
        de.put("achievements.unlocked", "Erfolg freigeschaltet!");
        de.put("achievements.lockedTitle", "???");
        de.put("achievements.lockedDesc", "Gesperrter Erfolg.");
        de.put("achievement.completion.title", "Spiel abgeschlossen");
        de.put("achievement.completion.desc", "Das gesamte Spiel abgeschlossen.");
        de.put("achievement.speedrun.title", "Speedrunner");
        de.put("achievement.speedrun.desc", "Spiel innerhalb der Zeitgrenze abgeschlossen.");
        de.put("achievement.trueHunter.title", "Wahrer Jaeger");
        de.put("achievement.trueHunter.desc", "Jede Gegnerart besiegt.");
        de.put("achievement.defeatFalseKnight.title", "Falscher Ritter besiegt");
        de.put("achievement.defeatFalseKnight.desc", "Den Falschen Ritter besiegt.");
        de.put("achievement.flawlessVictory.title", "Makelloser Sieg");
        de.put("achievement.flawlessVictory.desc", "Falschen Ritter ohne Treffer besiegt.");
        de.put("inventory.title", "TALISMANE");
        de.put("inventory.notches", "Kerben");
        de.put("inventory.close", "Schliessen");
        de.put("inventory.equippedSuffix", "  [AN]");
        de.put("common.ok", "OK");
        de.put("common.cancel", "Abbrechen");
        de.put("pause.slotOverwrite", "(ueberschreiben)");
        de.put("pause.slotEmpty", "(leer)");
        de.put("action.moveLeft", "Nach links");
        de.put("action.moveRight", "Nach rechts");
        de.put("action.moveUp", "Nach oben");
        de.put("action.moveDown", "Nach unten");
        de.put("action.jump", "Springen");
        de.put("action.attack", "Angriff (Nagel)");
        de.put("action.dash", "Dash");
        de.put("action.focus", "Fokus");
        de.put("action.vengefulSpell", "Rachegeist");
        de.put("action.wraithsSpell", "Geister");
        de.put("action.inventory", "Inventar");
        de.put("ability.nailAttack.name", "Nagelangriff");
        de.put("ability.nailAttack.desc", "Hauptangriff im Nahkampf gegen Gegner und zerbrechliche Objekte.");
        de.put("ability.dash.name", "Dash");
        de.put("ability.dash.desc", "Schneller horizontaler Sprint mit Abklingzeit; zum Fliehen oder Ueberqueren von Luecken.");
        de.put("ability.doubleJump.name", "Doppelsprung");
        de.put("ability.doubleJump.desc", "Ein zweiter Sprung, in der Luft nach dem ersten Sprung nutzbar.");
        de.put("ability.focus.name", "Fokus");
        de.put("ability.focus.desc", "Halten, um Seele zu verbrauchen und eine Lebensmaske zu heilen.");
        de.put("ability.soul.name", "Seele");
        de.put("ability.soul.desc", "Fuellt sich durch Treffer mit dem Nagel; wird durch Fokus und Zauber verbraucht.");
        de.put("ability.pogo.name", "Pogo (Abwaertsangriff)");
        de.put("ability.pogo.desc", "Abwaertsangriff in der Luft, der den Ritter beim Treffer nach oben abfedern laesst.");
        de.put("cheat.fillSoul.desc", "Seelenleiste komplett fuellen");
        de.put("cheat.emergencyHeal.desc", "Notheilung umschalten (nie sterben, +1 Maske bei 0 HP)");
        de.put("cheat.killAll.desc", "Alle Gegner im Raum toeten");
        de.put("cheat.spawnBoss.desc", "Im Bossraum spawnen");
        de.put("charm.soulCatcher.name", "Seelenfaenger");
        de.put("charm.soulCatcher.desc", "Mehr Seele durch erfolgreiche Nagelschlaege");
        de.put("charm.dashmaster.name", "Dashmeister");
        de.put("charm.dashmaster.desc", "Verkuerzt die Dash-Abklingzeit");
        de.put("charm.unbreakableStrength.name", "Unzerbrechliche Staerke");
        de.put("charm.unbreakableStrength.desc", "Erhoeht den normalen Nagelschaden");
        de.put("charm.quickSlash.name", "Schneller Hieb");
        de.put("charm.quickSlash.desc", "Erhoeht die Angriffsgeschwindigkeit und verkuerzt die Abklingzeit nach jedem Schlag");
        de.put("charm.quickFocus.name", "Schneller Fokus");
        de.put("charm.quickFocus.desc", "Erhoeht die Fokusgeschwindigkeit und verkuerzt die Heildauer");
        de.put("charm.heavyBlow.name", "Schwerer Schlag");
        de.put("charm.heavyBlow.desc", "Erhoeht die Rueckstosskraft gegen Gegner (Bonus)");
        de.put("charm.sharpShadow.name", "Scharfer Schatten");
        de.put("charm.sharpShadow.desc", "Beim Dash durch Gegner hindurchgehen und sie beschaedigen, ohne selbst Schaden zu nehmen (Bonus)");
        de.put("charm.voidHeart.name", "Leerenherz");
        de.put("charm.voidHeart.desc", "Erhoeht den Zauberschaden um 50% + verbesserte Animation (Bonus)");
    }
}
