package game.grounds;

import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.behaviours.TreeBehaviour;

import java.util.Random;
import java.util.function.Supplier;

/**
 * A tree behaviour that handles the growth of trees into their next stage
 * after a certain number of turns and based on a chance percentage.
 */

public class GrowthTreeBehaviour implements TreeBehaviour {

    /** The number of turns required before the tree can attempt to grow. */
    private final int growthRate;

    /** The percentage chance that the tree will successfully grow when eligible. */
    private final int growthChance;

    /** A supplier that provides the next stage of the tree. */
    private final Supplier<Tree> nextGrowthTree;

    /**
     * Constructor for a GrowthTreeBehaviour.
     *
     * @param growthRate number of turns between growth attempts
     * @param growthChance chance (0–100) of successful growth when the rate is met
     * @param nextGrowthTree supplier that provides the next tree stage
     */
    public GrowthTreeBehaviour(int growthRate, int growthChance, Supplier<Tree> nextGrowthTree) {
        this.growthRate = growthRate;
        this.growthChance = growthChance; //100 for those that just grow w/o growth chances, 50 for yew berry sapling
        this.nextGrowthTree = nextGrowthTree;
    }

    /**
     * Called each turn to check whether the tree should grow into its next stage.
     * If the turn count meets the growth rate and a random chance succeeds,
     * the current tree is replaced with the next stage tree.
     *
     * @param tree the current tree
     * @param location the location of the tree on the map
     * @return an empty string or a message about growth if logging is added
     */
    public String tick(Tree tree, Location location) {
        Random random = new Random();
        GameMap currentMap = location.map();

        if (growthRate > 0 && tree.turnCounter % growthRate == 0) {
            if ((random.nextInt(0,100) <= growthChance)) {
                Tree nextStageTree = nextGrowthTree.get();
                if (nextStageTree != null) {
                    location.setGround(nextStageTree);
                    System.out.println(tree + " has grown into " + nextStageTree + " at " + currentMap.toString());

                }
            }

        }
        return "";
    }

}
