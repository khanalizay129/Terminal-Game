package game.grounds;

import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Abstract base class for all trees in the game.
 * Subclasses must implement fruit-dropping behaviours.
 */
public abstract class Tree extends Ground {

    /**
     * Tracks how many turns this tree has been in the game.
     */
    protected int turnCounter = 0;

    /**
     * Surrounding location that fruit can be dropped around the tree
     */
    protected final int RADIUS = 1;

    /**
     * Constructor for a Tree object
     *
     * @param displayChar character to display on the map
     * @param name name of the tree
     */
    public Tree(char displayChar, String name) {
        super(displayChar, name);
    }

    /**
     * Called every turn to try to drop fruit
     * Each subclass defines its own logic for what fruit to drop and when.
     *
     * @param location location of the tree
     */
    protected abstract void maybeDropFruit(Location location);

    /**
     * Called every turn and increments the turn counter and try to drop fruit.
     *
     * @param location location of the tree on the map
     */
    @Override
    public void tick(Location location) {
        turnCounter++;
        maybeDropFruit(location);
    }

}
