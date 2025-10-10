package game.capabilities;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;


public class Freezing implements Status {
    private int duration;

    private final Freezable freezable;

    public Freezing(Freezable freezable,  int duration) {
        this.freezable = freezable;
        this.duration = duration;
    }
    @Override
    public void tickStatus(GameEntity gameEntity, Location location) {
        if (freezable != null) {
            freezable.freeze(gameEntity);
            duration--;
        }
    }

    @Override
    public boolean isStatusActive() {
        return duration > 0;
    }

    @Override
    public String toString() {
        return " Freezing effect: " + "Frozen for " + duration + " turns";
    }
}
