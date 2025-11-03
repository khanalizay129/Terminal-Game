package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.DestroyAction;
import game.capabilities.Destroyable;

/**
 * Abstract base class for all chests in the game.
 * Chests are a type of ground that can be destroyed by actors.
 */

public abstract class Chest extends Ground implements Destroyable {

    /**
     * Constructor for a Chest object.
     *
     * @param displayChar the character to display on the map
     * @param name the name of the chest
     */
    public Chest(char displayChar, String name) {
        super(displayChar, name);
    }

    /**
     * Returns a list of allowable actions that an actor can perform on this chest.
     * This includes any actions from the superclass and a destroy action.
     *
     * @param actor the actor performing the actions
     * @param location the location of the chest
     * @param direction the direction from the actor to the chest
     * @return an ActionList containing all allowable actions for this chest
     */
    public ActionList allowableActions(Actor actor, Location location , String direction){
        ActionList actions = new ActionList();

        if (!direction.isEmpty()) {
            return actions;
        }

        actions.add(super.allowableActions(actor, location, direction));
        actions.add(new DestroyAction(this));
        return actions;
    }
}
