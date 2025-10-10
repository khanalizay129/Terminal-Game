package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.Teleport;

public class TeleportAction extends Action {

    private final Teleport teleport;
    private final Location origin;
    private Location destination;

    public TeleportAction(Teleport teleport, Location destination, Location origin) {
        this.teleport = teleport;
        this.destination = destination;
        this.origin = origin;
    }

    /**
     * Perform the Action.
     *
     * @param actor The actor performing the action.
     * @param map   The map the actor is on.
     * @return a description of what happened (the result of the action being performed) that can be displayed to the user.
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        teleport.effect(origin, destination); // trigger the consequence of using
        destination = teleport.onActivation(destination); // use teleportation device
        destination.getMoveAction(actor, destination.map().toString(), null).execute(actor, map); // update location
        return "";
    }

    /**
     * Describe what action will be performed if this Action is chosen in the menu.
     *
     * @param actor The actor performing the action.
     * @return the action description to be displayed on the menu
     */
    @Override
    public String menuDescription(Actor actor) {
        return "Teleport to " + destination.map().toString() + " with " + teleport.toString();
    }
}
