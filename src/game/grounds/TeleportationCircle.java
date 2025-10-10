package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.Teleport;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * A teleportation ground that allows actors to teleport between teleportation locations.
 *
 * Upon teleportation, a random nearby tile from the origin is set on fire.
 */
public class TeleportationCircle extends Ground implements Teleport {

    private static final int RADIUS = 1;
    private static final ArrayList<Location> locations = new ArrayList<>();

    /**
     * Constructs a Teleportation Circle ground.
     */
    public TeleportationCircle() {
        super('O', "Teleportation Circle");
    }

    /**
     * Adds a location to the list of available teleportation destinations.
     *
     * @param location the location to add
     */
    public static void addLocation(Location location) {
        locations.add(location);
    }

    /**
     * Returns a list of all teleportation destinations.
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
     * @param actor     the actor interacting with this ground
     * @param location  the location of this ground
     * @param direction direction to this ground
     * @return a list of allowable actions including teleportation
     */
    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = super.allowableActions(actor, location, direction);
        actions.add(teleportAction(location));
        return actions;
    }

    /**
     * Triggers a teleportation side effect.
     * Sets a random nearby tile at the origin location on fire.
     *
     * @param origin      the original location before teleporting
     * @param destination the destination location after teleporting
     */
    @Override
    public void effect(Location origin, Location destination) {
        List<Location> nearbyLocations = origin.getNearbyLocations(RADIUS);
        Random random = new Random();
        int randomIndex = random.nextInt(nearbyLocations.size());
        Location randomNearbyLocation = nearbyLocations.get(randomIndex);
        randomNearbyLocation.setGround(new Fire(3, 1));
    }
}
