package game.capabilities;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * CanTame interface for tameable animals that can be tamed by a Actor
 */
public interface CanTame {

    /**
     * Executes canTame action when tamed by specific actor.
     *
     * @param actor actor who tames the animal.
     * @return string description of taming action
     */
    String canTame(Actor actor, Tameable tameable, GameMap map);
}
