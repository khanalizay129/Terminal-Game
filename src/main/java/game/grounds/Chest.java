package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.DestroyAction;
import game.capabilities.Destroyable;

public abstract class Chest extends Ground implements Destroyable {
    /**
     * Constructor.
     */
    public Chest(char displayChar, String name) {
        super(displayChar, name);
    }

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
