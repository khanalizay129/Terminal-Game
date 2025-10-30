package game.grounds;

import edu.monash.fit2099.engine.positions.Location;
import game.items.Apple;

import java.util.List;
import java.util.Random;

public class WildAppleSprout extends Tree {

    private int grow_turns = 3;
    private int drop_rate = 1;

    /**
     * Constructor for a Tree object
     *
     */
    public WildAppleSprout() {
        super(',', "Wild Apple Sprout");
    }

    /**
     * Called every turn to try to drop fruit
     * Each subclass defines its own logic for what fruit to drop and when.
     *
     * @param location location of the tree
     */
//    @Override
//    protected void maybeDropFruit(Location location) {
//        if (location.map().toString() == "Plains") {
//            Random rand = new Random();
//            if (turnCounter % drop_rate == 0) {
//                List<Location> surroundings = location.getNearbyLocations(RADIUS);
//                Location randomLoc = surroundings.get(rand.nextInt(surroundings.size()));
//                randomLoc.addItem(new Apple());
//            }
//        }
//    }
//
//    public String maybeGrow(Location location){
//        if (turnCounter % grow_turns == 0) {
//            if (location.map().toString() == "Plains") {
//                location.setGround(new WildAppleTree());
//                return this.toString() + " has grown into Wild Apple Tree!";
//            }
//            if (location.map().toString() == "Forest") {
//                location.setGround(new WildAppleSapling());
//                return this.toString() + " has grown into Wild Apple Sapling!";
//            }
//        }
//        return "";
//    }


}
