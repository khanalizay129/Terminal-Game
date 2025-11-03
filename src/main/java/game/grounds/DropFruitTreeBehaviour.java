package game.grounds;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.behaviours.TreeBehaviour;
import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

/**
 * A tree behaviour that allows trees to drop fruit either periodically
 * or when an actor is nearby.
 */

public class DropFruitTreeBehaviour implements TreeBehaviour {

    /** The rate (in turns) at which the tree drops fruit. */
    private final int fruitDropRate;

    /** The type of fruit the tree produces. */
    private final Supplier<Item> fruit;

    /** Whether the tree drops fruit when an actor is nearby. */
    private boolean actorPresence;

    /**
     * Constructor for periodic fruit dropping.
     *
     * @param fruitDropRate number of turns between each fruit drop
     * @param fruit supplier function that produces a new fruit item
     */
    public DropFruitTreeBehaviour(int fruitDropRate, Supplier<Item> fruit) {
        this.fruitDropRate = fruitDropRate;
        this.fruit = fruit;
    }

    /**
     * Constructor for fruit dropping based on actor presence.
     *
     * @param actorPresence true if fruit should drop when an actor is nearby
     * @param fruit supplier function that produces a new fruit item
     */
    public DropFruitTreeBehaviour(boolean actorPresence, Supplier<Item> fruit) {
        this.actorPresence = actorPresence;
        this.fruit = fruit;
        this.fruitDropRate = 0;
    }

    /**
     * Called each turn to update the behaviour.
     * Drops fruit if conditions are met, either periodically
     * or when an actor is within one tile of the tree.
     *
     * @param tree the tree executing this behaviour
     * @param location the current location of the tree
     * @return a message describing the fruit drop event, or an empty string if nothing happened
     */
    public String tick(Tree tree, Location location) {
        Random random = new Random();

        if (actorPresence) {
            for (Location nearby : location.getNearbyLocations(1)) {
                if (nearby.containsAnActor()) {
                    List<Location> surroundings = location.getNearbyLocations(tree.RADIUS);
                    if (!surroundings.isEmpty()) {
                        Item fruitDropped = fruit.get();
                        if (fruitDropped != null) {
                            surroundings.get(random.nextInt(surroundings.size())).addItem(fruitDropped);
                            return tree + " dropped " + fruitDropped;
                        }
                    }
                }
            }
        }

        if (fruitDropRate > 0 && tree.turnCounter % fruitDropRate == 0 && fruit != null) {
                List<Location> surroundings = location.getNearbyLocations(tree.RADIUS);
                if (!surroundings.isEmpty()) {
                    Item fruitDropped = fruit.get();
                    if (fruitDropped != null) {
                        surroundings.get(random.nextInt(surroundings.size())).addItem(fruitDropped);
                        return tree + " dropped " + fruitDropped;
                    }
                }

        }

        return "";
    }




}
