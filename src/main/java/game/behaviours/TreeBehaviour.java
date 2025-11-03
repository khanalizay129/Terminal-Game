package game.behaviours;

import edu.monash.fit2099.engine.positions.Location;
import game.grounds.Tree;

/**
 * Interface representing a behaviour of a tree.
 * Implementations define what happens to a tree on each turn.
 */

public interface TreeBehaviour {

     /**
      * Called each turn to perform this behaviour on the given tree at a location.
      *
      * @param tree the tree on which the behaviour acts
      * @param location the location of the tree
      * @return a descriptive message of what happened, or an empty string if nothing occurred
      */
     String tick(Tree tree, Location location);
}
