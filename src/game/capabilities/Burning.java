package game.capabilities;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Burning status effect applied to a flammable gameentity.
 * Applies damage each turn for a specific duration. The status is removed
 * once the duration reaches zero.
 */
public class Burning implements Status {

    private int duration;
    private final Flammable flammable;
    private int damage;

    /**
     * Constructs a new Burning status.
     *
     * @param flammable flammable entity burnt
     * @param duration  number of turns the effect lasts
     * @param damage    amount of damage per turn
     */
    public Burning(Flammable flammable, int duration, int damage) {
        this.flammable = flammable;
        this.duration = duration;
        this.damage = damage;
    }

    /**
     * Applies the burning effect to the entity each turn, reducing the duration by 1
     *
     * @param gameEntity entity affected by the status
     * @param location   location of the entity
     */
    @Override
    public void tickStatus(GameEntity gameEntity, Location location) {
        if (flammable != null) {
            flammable.burn(damage);
            duration--;
        }
    }

    /**
     * Returns if the burning status is still active.
     *
     * @return true if duration is greater than zero; else false
     */
    @Override
    public boolean isStatusActive() {
        return duration > 0;
    }

    /**
     * Returns string representation of burning status effect.
     *
     * @return string describing the effect, remaining damage, and turns
     */
    @Override
    public String toString() {
        return " Burning effect: -" + damage + " damage for " + duration + " turns";
    }
}
