package game.capabilities;

import edu.monash.fit2099.engine.actors.Actor;

/**
 * Collectible interface for collecting fruits from
 * animals that can be collected by a Actor
 */
public interface Collectible {

    /**
     * Executes collectBy action when collecting
     * fruits from animal by specific actor.
     *
     * @param actor actor who collects from the animal.
     * @return string description of collect action
     */
    String collectBy(Actor actor);
}
