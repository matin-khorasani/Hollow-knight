package hollowknight.matinkhorasani.github.io.model.enemies;

import hollowknight.matinkhorasani.github.io.model.Knight;

public abstract class GroundEnemy extends Enemy {
    private float moveSpeed;
    private boolean wallAhead;
    private boolean cliffAhead;
    private boolean onGround;

    public GroundEnemy(float x, float y, float width, float height, int hp, float moveSpeed) {
        super(x, y, width, height, hp);
        this.moveSpeed = moveSpeed;
        this.state = EnemyState.PATROLLING;
    }

    @Override
    public void updateAI(float delta, Knight knight) {
        if (isInKnockback()) return;
        patrol(delta);
    }
    public void flip() {
        facingRight = !facingRight;
    }
    public void patrol(float delta) {
        if ((wallAhead || cliffAhead)){
            flip();
        }
        if (facingRight) velocity.x = moveSpeed;
        else velocity.x = -moveSpeed;
        //position.x += velocity.x * delta;
    }

    public boolean isWallAhead() {
        return wallAhead;
    }

    public void setWallAhead(boolean wallAhead) {
        this.wallAhead = wallAhead;
    }

    public boolean isCliffAhead() {
        return cliffAhead;
    }

    public void setCliffAhead(boolean cliffAhead) {
        this.cliffAhead = cliffAhead;
    }

    public boolean isOnGround() {
        return onGround;
    }

    public void setOnGround(boolean onGround) {
        this.onGround = onGround;
    }
}
