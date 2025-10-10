package game.actors.states;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.capabilities.StatefulAnimal;

/**
 * Interface for Dragon states (Fire, Wind, Ice).
 */
public interface AnimalStates {

    /**
     * Execute the state-specific effect.
     *
     */
    void executeEffect(StatefulAnimal animals, GameMap gameMap, Display display);

    /**
     * @return the next predetermined state
     */
    AnimalStates getNextState(Actor actor);

    /**
     * @return name of this state
     */
    String getName();
}
