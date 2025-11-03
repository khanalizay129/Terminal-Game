package game.capabilities;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Capability for objects that can be destroyed by an actor.
 * Implementing classes must define how they are destroyed.
 */

public interface Destroyable {

    /**
     * Defines the destruction behavior when an actor destroys this object.
     *
     * @param actor the actor performing the destruction
     * @param map the map containing this object
     * @return a descriptive message of the destruction action
     */
    String destroyBy(Actor actor, GameMap map);
}
