package game.capabilities;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Represents a burning status effect applied to a Flammable object.
 * This effect deals damage over time for a specified duration.
 */
public class Burning implements Status {

    private int duration;
    private final Flammable flammable;
    private int damage;

    /**
     * Constructs a Burning effect.
     *
     * @param flammable the object that can be burned
     * @param duration  the number of turns the effect lasts
     * @param damage    the damage dealt per turn
     */
    public Burning(Flammable flammable, int duration, int damage) {
        this.flammable = flammable;
        this.duration = duration;
        this.damage = damage;
    }

    /**
     * Applies burning damage to the flammable object each turn and decreases duration.
     *
     * @param gameEntity the game entity affected (not used directly)
     * @param location   the location of the entity (not used directly)
     */
    @Override
    public void tickStatus(GameEntity gameEntity, Location location) {
        if (flammable != null) {
            flammable.burn(damage);
            duration--;
        }
    }

    /**
     * Checks if the burning effect is still active.
     *
     * @return true if duration is greater than 0, false otherwise
     */
    @Override
    public boolean isStatusActive() {
        return duration > 0;
    }

    /**
     * Returns a string representation of the burning effect.
     *
     * @return a string describing the damage and remaining duration
     */
    @Override
    public String toString() {
        return " Burning effect: -" + damage + " damage for " + duration + " turns";
    }
}
