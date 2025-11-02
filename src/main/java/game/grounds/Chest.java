package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Implementation for common chest, chest types extend from it.
 */
public abstract class Chest extends Ground {
    /**
     * Constructor.
     *
     * @param displayChar character to display for this type of terrain
     * @param name of ground type
     */
    public Chest(char displayChar, String name) {
        super('%', "Chest");
    }

    /**
     * Implemented by subclasses of chest, decides on what action to carry out
     * @param actor player
     * @param location location of chest
     */
    protected abstract void chestEffect(Actor actor, Location location);

    /**
     *
     * @param actor the Actor acting
     * @param location the current Location
     * @param direction the direction of the Ground from the Actor
     * @return
     */
    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        return super.allowableActions(actor, location, direction);
    }
}
