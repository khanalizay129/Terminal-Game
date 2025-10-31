package game.grounds;

import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.Burning;
import game.capabilities.Flammable;

/**
 * Represents a patch of fire on the ground.
 *
 * Fire deals damage to actors standing on it over a certain duration,
 * and then turns into dirt when the duration ends.
 */
public class Fire extends Ground {

    private int duration;
    private int damage;

    /**
     * Constructs a Fire ground with specified duration and damage.
     *
     * @param duration the number of turns the fire lasts
     * @param damage   the damage dealt to flammable actors per turn
     */
    public Fire(int duration, int damage) {
        super('^', "Fire");
        this.duration = duration;
        this.damage = damage;
    }

    /**
     * Updates the fire each turn:
     * - Reduces its duration.
     * - Applies burning effect to flammable actors on the fire.
     * - Replaces itself with Dirt when the duration ends.
     *
     * @param location the location of this Fire
     */
    @Override
    public void tick(Location location) {
        if (duration == 0) {
            location.setGround(new Dirt());
        }
        duration--;
        if (location.containsAnActor()) {
            Flammable flammable = location.getActorAs(Flammable.class);
            if (flammable != null) {
                location.getActor().addStatus(new Burning(flammable, duration, damage));
            }
        }
    }
}
