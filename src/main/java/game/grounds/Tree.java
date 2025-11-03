package game.grounds;

import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.behaviours.TreeBehaviour;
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

    /**
     * List of behaviours associated with this tree.
     * Behaviours are executed every turn.
     */
    protected List<TreeBehaviour> behaviours = new ArrayList<>();

    /**
     * The name of the map this tree belongs to.
     * Used to fetch the behaviours from the TreeBehaviourRegistry.
     */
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

    /**
     * Called once per turn.
     * Increments the turn counter and executes all behaviours associated with this tree.
     * If the tree has not yet fetched behaviours for its map, it retrieves them from the TreeBehaviourRegistry.
     *
     * @param location the location of this tree on the map
     */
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
