package game.grounds;

import edu.monash.fit2099.engine.positions.Location;
import game.items.YewBerry;

import java.util.List;
import java.util.Random;

/**
 * Represents a YewBerryTree on the ground in the game world.
 */
public class YewBerryTree extends Tree {

    private final int DROP_RATE = 5;

    /**
     * Constructs a Yew Berry Tree.
     */
    public YewBerryTree() {
        super('Y', "Yew Berry Tree");
    }

    /**
     * After 5 turns drops a YewBerry to a surrounding location
     *
     * @param location current location of the tree.
     */
//    @Override
//    protected void maybeDropFruit(Location location) {
//        Random rand = new Random();
//        if (turnCounter % DROP_RATE == 0) {
//            List<Location> surroundings = location.getNearbyLocations(RADIUS);
//            Location randomLoc = surroundings.get(rand.nextInt(surroundings.size()));
//            randomLoc.addItem(new YewBerry());
//        }
//    }
//
//    @Override
//    protected String maybeGrow(Location location) {
//        return "";
//    }
}
