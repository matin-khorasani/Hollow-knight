package hollowknight.matinkhorasani.github.io.model.enemies;

import hollowknight.matinkhorasani.github.io.model.GameConfig;
import hollowknight.matinkhorasani.github.io.model.Knight;

public class Crawlid extends GroundEnemy{

    public Crawlid(float x, float y) {
        super(x, y, GameConfig.CRAWLID_WIDTH/3.5f,
            GameConfig.CRAWLID_HEIGHT/2f, GameConfig.CRAWLID_HP, GameConfig.CRAWLID_SPEED);
    }
    @Override
    public void updateAI(float delta, Knight knight) {
        super.updateAI(delta, knight);
    }
}
