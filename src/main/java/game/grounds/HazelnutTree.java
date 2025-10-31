package game.grounds;

import edu.monash.fit2099.engine.positions.Location;
import game.items.Hazelnut;

import java.util.List;
import java.util.Random;

/**
 * Represents a Hazelnut Tree on the ground in the game world.
 */
public class HazelnutTree extends Tree {

    private final int DROP_RATE = 10;

    /**
     * Constructor for HazelnutTree.
     */
    public HazelnutTree() {
        super('A', "Hazelnut Tree");
    }

    /**
     * After 10 turns drops a Hazelnut to a surrounding location
     *
     * @param location current location of the tree.
     */

//    protected void maybeDropFruit(Location location) {
//        Random rand = new Random();
//        if (turnCounter % DROP_RATE == 0) {
//            List<Location> surroundings = location.getNearbyLocations(RADIUS);
//            Location randomLoc = surroundings.get(rand.nextInt(surroundings.size()));
//            randomLoc.addItem(new Hazelnut());
//        }
//    }
//
//    protected String maybeGrow(Location location) {
//        return "";
//    }


}
