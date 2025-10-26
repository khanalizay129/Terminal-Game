package game.capabilities;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.TeleportAction;

import java.util.ArrayList;

/**
 * An interface representing teleportation capability.
 * Allows objects to define teleport destinations and behaviors.
 */
public interface Teleport {
    /**
     * Returns a list of possible teleportation destinations.
     *
     * @return an ArrayList of destination {@link Location}s
     */
    public ArrayList<Location> getDestinations();

    /**
     * Defines the side effect of teleportation
     * Called before teleportation occurs.
     *
     * @param origin      the original location before teleportation
     * @param destination the location after teleportation
     */
    default void effect(Location origin, Location destination) {}

    /**
     * Defines how the teleportation target is selected.
     *
     * @param origin      the original location
     * @param destination the intended destination
     * @return the actual destination {@link Location}
     */
    default Location onActivation(Location origin, Location destination) {
        return destination;
    }

    /**
     * Generates all valid teleportation actions from a given origin.
     *
     * @param origin the current location of the actor
     * @return a list of {@link TeleportAction}s to possible destinations
     */
    default ArrayList<Action> teleportAction(Location origin) {
        ArrayList<Action> actions = new ArrayList<>();
        for (Location location : getDestinations()) {
            if (!location.containsAnActor()) {
                actions.add(new TeleportAction(this, location, origin));
            }
        }
        return actions;
    }
}
