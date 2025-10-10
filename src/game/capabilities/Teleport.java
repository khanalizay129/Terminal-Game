package game.capabilities;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.TeleportAction;

import java.util.ArrayList;

public interface Teleport {
    public ArrayList<Location> getDestinations();

    // consequence of using a teleport device
    default void effect(Location origin, Location destination){}

    // how the device will function
    default Location onActivation(Location location) {return location;}

    // generating all teleport actions
    default ArrayList<Action> teleportAction(Location origin) {
        ArrayList<Action> actions = new ArrayList<Action>();
        for (Location location : getDestinations()) {
            actions.add(new TeleportAction(this, location, origin));
        }
        return actions;
    }
}
