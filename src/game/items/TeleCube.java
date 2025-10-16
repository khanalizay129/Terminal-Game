package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.Teleport;

import java.util.ArrayList;
import java.util.Random;

/**
 * A portable teleportation device that allows an actor to attempt a teleport to a selected location.
 */
public class TeleCube extends Item implements Teleport {

    private static final ArrayList<Location> locations = new ArrayList<>();

    /**
     * Constructs a TeleCube.
     *
     * @param name         the name of the item
     * @param displayChar  character to represent the item
     * @param portable     whether the item can be picked up
     */
    public TeleCube(String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
    }

    /**
     * Adds a teleportation destination location.
     *
     * @param location the location to add
     */
    public static void addLocation(Location location) {
        locations.add(location);
    }

    /**
     * Returns a list of all teleport destinations.
     *
     * @return a copy of the destination list
     */
    @Override
    public ArrayList<Location> getDestinations() {
        return new ArrayList<>(locations);
    }

    /**
     * Returns the list of allowable actions for the actor carrying this item.
     * Includes teleportation options.
     *
     * @param owner the actor carrying the item
     * @param map   the current game map
     * @return an ActionList including teleportation actions
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = super.allowableActions(owner, map);
        actions.add(teleportAction(map.locationOf(owner)));
        return actions;
    }

    /**
     * Determines the destination when the TeleCube is activated.
     * Has a 50% chance to teleport to the selected destination,
     * and 50% chance to teleport to a random location on the map.
     *
     * @param origin      the starting location
     * @param destination the intended destination
     * @return the actual teleport destination
     */
    @Override
    public Location onActivation(Location origin, Location destination) {
        GameMap map = origin.map();
        Random random = new Random();

        int randomIndex = random.nextInt(2);
        if (randomIndex == 0) {
            return destination;
        }

        Location randomLocation;
        do {
            int x = random.nextInt(map.getXRange().max());
            int y = random.nextInt(map.getYRange().max());
            randomLocation = map.at(x, y);
        } while (randomLocation.containsAnActor()); // repeat until an available location is found

        return randomLocation;
    }
}
