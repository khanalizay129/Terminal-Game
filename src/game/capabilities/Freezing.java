package game.capabilities;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Freezing status effect applied to an freezable gameentity.
 * While frozen, the entity will do nothing for the set duration.
 */
public class Freezing implements Status {
    private int duration;
    private final Freezable freezable;

    /**
     * Constructs a new freezing status.
     *
     * @param freezable entity being frozen
     * @param duration  number of turns the entity remains frozen
     */
    public Freezing(Freezable freezable,  int duration) {
        this.freezable = freezable;
        this.duration = duration;
    }

    /**
     * Applies the freezing effect to the entity each turn, reducing duration by 1
     *
     * @param gameEntity entity to apply the effect to
     * @param location location of the entity
     */
    @Override
    public void tickStatus(GameEntity gameEntity, Location location) {
        if (freezable != null) {
            freezable.freeze(gameEntity);
            duration--;
        }
    }

    /**
     * Returns if the freezing effect is still active.
     *
     * @return true if duration is greater than 0,else false
     */
    @Override
    public boolean isStatusActive() {
        return duration > 0;
    }

    /**
     * Returns string description of the freezing status effect
     *
     * @return string describing the freezing effect
     */
    @Override
    public String toString() {
        return " Freezing effect: " + "Frozen for " + duration + " turns";
    }
}
