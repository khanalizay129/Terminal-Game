package game.actions;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;

public class BurnStatus implements Status {
    private int duration;
    private final int damagePerTurn;
    private boolean active;

    public BurnStatus(int duration, int damagePerTurn) {
        this.duration = duration;
        this.damagePerTurn = damagePerTurn;
        this.active = true;
    }

    @Override
    public void tickStatus(GameEntity entity, Location location) {
        if (!active || duration <= 0) return;
//        entity.hurt(damagePerTurn);

        duration--;
        if (duration <= 0) {
            active = false;
        }
    }

    @Override
    public boolean isStatusActive() {
        return active && duration > 0;
    }

    public int getDamagePerTurn() {
        return damagePerTurn;
    }
}
