package game.grounds;

import edu.monash.fit2099.engine.positions.Location;
import game.items.Apple;
import game.items.YewBerry;

import java.util.List;
import java.util.Random;


public class YewBerrySapling extends Tree {

    private int drop_rate = 2;
    private int grow_rate = 50;
    private int grow_turns = 3;

    /**
     * Constructor for a YewBerry Sapling object
     */
    public YewBerrySapling() {
        super('b', "YewBerry Sapling");
    }

    /**
     * Called every turn to try to drop fruit
     * Each subclass defines its own logic for what fruit to drop and when.
     *
     * @param location location of the tree
     */
//    @Override
//    protected void maybeDropFruit(Location location) {
//        if (location.map().toString() == "Forest") {
//            System.out.println("Sapling drops no fruit in Forest");
//        }
//        if (location.map().toString() == "Plains") {
//            Random rand = new Random();
//            if (turnCounter % drop_rate == 0) {
//                List<Location> surroundings = location.getNearbyLocations(RADIUS);
//                Location randomLoc = surroundings.get(rand.nextInt(surroundings.size()));
//                randomLoc.addItem(new YewBerry());
//            }
//        }
//    }
//
//    public String maybeGrow(Location location) {
//        if (turnCounter % grow_turns == 0) {
//            Random rand = new Random();
//            if (rand.nextInt(100) > grow_rate) {
//                location.setGround(new YewBerryTree());
//                return this.toString() + "has grown into YewBerry Tree!";
//            }
//            return this.toString() + " refused to grow.";
//        }
//        return null;
//    }
}
