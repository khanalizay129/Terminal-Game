package game.grounds;

import edu.monash.fit2099.engine.positions.Location;
import game.items.Apple;

import java.util.List;
import java.util.Random;

/**
 * Represents a WildAppleTree on the ground in the game world.
 */
public class WildAppleTree extends Tree {

    private final int DROP_RATE = 3;

    /**
     * Constructs a Wild Apple Tree.
     */
    public WildAppleTree() {
        super('T', "Wild Apple Tree");
    }

    /**
     * After 3 turns drops 1 Apple to a random surrounding location
     *
     * @param location current location of the tree.
     */

//    protected void maybeDropFruit(Location location) {
//        Random rand = new Random();
//        if (turnCounter % DROP_RATE == 0) {
//            List<Location> surroundings = location.getNearbyLocations(RADIUS);
//            Location randomLoc = surroundings.get(rand.nextInt(surroundings.size()));
//            randomLoc.addItem(new Apple());
//        }
//    }
//
//    @Override
//    protected String maybeGrow(Location location) {
//        return "";
//    }
}
