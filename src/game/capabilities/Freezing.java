package game.capabilities;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.attributes.Statistic;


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
            if (duration <= 0) {
                gameEntity.disableAbility(Statistic.FROZEN);
            }
        }
    }

    @Override
    public boolean isStatusActive() {
        return duration > 0;
    }

    @Override
    public String toString() {
        return freezable + " Freeze effect: " + duration + " turns";
    }

}
