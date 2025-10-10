package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.Teleport;

import java.util.ArrayList;
import java.util.List;

/**
 * A teleportation ground that allows actors to teleport to added Teledoors locations.
 *
 * On teleportation, it creates fire in a radius around the destination.
 */
public class Teledoor extends Ground implements Teleport {

    private static final int RADIUS = 1;
    private static final ArrayList<Location> locations = new ArrayList<>();

    /**
     * Constructs a Teledoor ground.
     */
    public Teledoor() {
        super('#', "Tele-door");
    }

    /**
     * Adds a location to the list of teleport destinations.
     *
     * @param location the location to add
     */
    public static void addLocation(Location location) {
        locations.add(location);
    }

    /**
     * Returns a list of all teleport destinations.
     *
     * @return a copy of the destination locations
     */
    @Override
    public ArrayList<Location> getDestinations() {
        return new ArrayList<>(locations);
    }

    /**
     * Adds teleportation actions to the actor's available actions.
     *
     * @param actor     the actor standing near the Teledoor
     * @param location  the location of the Teledoor
     * @param direction the direction of the Teledoor
     * @return a list of allowable actions, including teleport options
     */
    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = super.allowableActions(actor, location, direction);
        actions.add(teleportAction(location));
        return actions;
    }

    /**
     * Triggers an effect at the destination after teleportation.
     * Creates fire in a radius around the destination.
     *
     * @param origin      the original location before teleporting
     * @param destination the destination location after teleporting
     */
    @Override
    public void effect(Location origin, Location destination) {
        List<Location> nearbyLocations = destination.getNearbyLocations(RADIUS);
        for (Location nearbyLocation : nearbyLocations) {
            nearbyLocation.setGround(new Fire(3, 1));
        }
    }
}
