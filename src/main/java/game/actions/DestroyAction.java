package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.Destroyable;

/**
 * Action that allows an actor to destroy a destroyable object.
 * Delegates the actual destruction logic to the Destroyable implementation.
 */

public class DestroyAction extends Action {

    /**
     * The object that can be destroyed.
     */
    private Destroyable destroyable;

    /**
     * Constructor for a DestroyAction.
     *
     * @param destroyable the destroyable object that will be acted upon
     */
    public DestroyAction(Destroyable destroyable) {
        this.destroyable = destroyable;
    }

    /**
     * Executes the destruction of the destroyable object.
     *
     * @param actor the actor performing the action
     * @param map the map on which the action takes place
     * @return a descriptive message of the destruction
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return destroyable.destroyBy(actor, map);
    }

    /**
     * Returns the text for the menu describing this action.
     *
     * @param actor the actor performing the action
     * @return a string describing the action for the menu
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " destroys " + destroyable;
    }
}
