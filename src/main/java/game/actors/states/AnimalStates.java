package game.actors.states;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.capabilities.StatefulAnimal;

/**
 * Represents a state in an animal that can change states
 * Each state implements effects and has predetermined conditions
 * for the next state.
 */
public interface AnimalStates {

    /**
     * Executes the effect for current state.
     *
     * @param animals   stateful animal in current state
     * @param gameMap  current game map
     * @param display  display object for output
     */
    void executeEffect(StatefulAnimal animals, GameMap gameMap, Display display);

    /**
     * Returns the next predetermined state for this animal.
     * The next state depends on the predetermined condition.
     *
     * @param actor actor state that is changing
     * @return next AnimalStates new state
     */
    AnimalStates getNextState(Actor actor);

    /**
     * Returns name of current state.
     *
     * @return string representing the name of the current state
     */
    String getName();
}
