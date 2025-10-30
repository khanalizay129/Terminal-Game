package game.grounds;

import edu.monash.fit2099.engine.positions.Location;
import game.items.Apple;

import java.util.List;
import java.util.Random;

public class WildAppleSapling extends Tree {

    private int drop_rate = 2;
    private int grow_turns = 5;

    /**
     * Constructor for a Tree object
     */
    public WildAppleSapling() {
        super('t', "Wild Apple Sapling");
    }

//    /**
//     * Called every turn to try to drop fruit
//     * Each subclass defines its own logic for what fruit to drop and when.
//     *
//     * @param location location of the tree
//     */
//    @Override
//    protected void maybeDropFruit(Location location) {
//        Random rand = new Random();
//        if (turnCounter % drop_rate == 0) {
//            List<Location> surroundings = location.getNearbyLocations(RADIUS);
//            Location randomLoc = surroundings.get(rand.nextInt(surroundings.size()));
//            randomLoc.addItem(new Apple());
//        }
//    }
//
//    public String maybeGrow(Location location) {
//        if (turnCounter % grow_turns == 0) {
//            location.setGround(new WildAppleTree());
//            return this.toString() + " has grown into Wild Apple Tree!";
//        }
//        return "";
//    }



}
