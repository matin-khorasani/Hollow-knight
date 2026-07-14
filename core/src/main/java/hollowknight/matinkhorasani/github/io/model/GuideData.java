package hollowknight.matinkhorasani.github.io.model;

import com.badlogic.gdx.utils.Array;
public class GuideData {

    private GuideData() {
    }

    public static Array<AbilityInfo> getAbilities() {
        Array<AbilityInfo> list = new Array<>();
        list.add(new AbilityInfo("ability.nailAttack.name", "ability.nailAttack.desc"));
        list.add(new AbilityInfo("ability.dash.name", "ability.dash.desc"));
        list.add(new AbilityInfo("ability.doubleJump.name", "ability.doubleJump.desc"));
        list.add(new AbilityInfo("ability.focus.name", "ability.focus.desc"));
        list.add(new AbilityInfo("ability.soul.name", "ability.soul.desc"));
        list.add(new AbilityInfo("ability.pogo.name", "ability.pogo.desc"));
        return list;
    }

    public static Array<CheatCode> getCheatCodes() {
        Array<CheatCode> list = new Array<>();
        list.add(new CheatCode("Ctrl+O", "cheat.fillSoul.desc"));
        list.add(new CheatCode("Ctrl+H", "cheat.emergencyHeal.desc"));
        list.add(new CheatCode("Ctrl+K", "cheat.killAll.desc"));
        list.add(new CheatCode("Ctrl+P", "cheat.spawnBoss.desc"));
        return list;
    }
}
