package game.grounds;

import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.behaviours.TreeBehaviourRegistry;

import java.util.ArrayList;
import java.util.List;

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

    protected List<TreeBehaviour> behaviours = new ArrayList<>();

    protected String mapName;

    /**
     * Constructor for a Tree object
     *
     * @param displayChar character to display on the map
     * @param name name of the tree
     */
    public Tree(char displayChar, String name) {
        super(displayChar, name);
    }


//    protected void addBehaviour(TreeBehaviour behaviour){
//        behaviours.add(behaviour);
//    }

    /**
     * Called every turn and increments the turn counter and try to drop fruit.
     *
     * @param location location of the tree on the map
     */

//    protected abstract String maybeGrow(Location location);


    @Override
    public void tick(Location location) {
        turnCounter++;

        if (mapName == null) {
            mapName = location.map().toString();
            behaviours = TreeBehaviourRegistry.getBehaviour(mapName, this.getClass());
        }

        for (TreeBehaviour behaviour: behaviours) {
            behaviour.tick(this,location);
        }

    }

}
