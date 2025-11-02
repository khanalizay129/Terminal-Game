package game.capabilities;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Stateful interface for animals that can have multiple states and can change their state
 * based on predetermined conditions.
 */
public interface StatefulAnimal {

    /**
     * Returns Actor who tamed this animal, or null if animal is not tamed.
     *
     * @return current tamer of this animal
     */
    Actor getTamer();

    /**
     * Checks if this animal is currently tamed.
     *
     * @return true if tamed, else false
     */
    boolean getTamed();

    /**
     * Sets tamer for this animal.
     *
     * @param tamer Actor who tamed this animal
     */
    void setTamer(Actor tamer);

    /**
     * Get animal current location on the game map.
     *
     * @param map game map the animal is in
     * @return current location of the animal
     */
    Location getLocation(GameMap map);

    /**
     * Enables specific ability to the animal.
     *
     * @param ability enum representing the ability  to add
     */
    void enableAbility(Enum<?> ability);

    /**
     * Removes specific ability from the animal.
     *
     * @param ability enum representing the ability to remove
     */
    void disableAbility(Enum<?> ability);
}
