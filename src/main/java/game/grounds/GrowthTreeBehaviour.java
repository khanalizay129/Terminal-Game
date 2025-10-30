package game.grounds;

import edu.monash.fit2099.engine.positions.Location;

import java.util.Random;
import java.util.function.Supplier;

public class GrowthTreeBehaviour implements TreeBehaviour{

    private final int growthRate;
    private final int growthChance;
    private final Supplier<Tree> nextGrowthTree;

    public GrowthTreeBehaviour(int growthRate, int growthChance, Supplier<Tree> nextGrowthTree) {
        this.growthRate = growthRate;
        this.growthChance = growthChance; //100 for those that just grow w/o growth chances, 50 for yew berry sapling
        this.nextGrowthTree = nextGrowthTree;
    }

    public String tick(Tree tree, Location location) {
        Random random = new Random();

        if (tree.turnCounter % growthRate == 0) {
            if (growthRate > 0 && (random.nextInt(0,100) <= growthChance)) {
                Tree nextStageTree = nextGrowthTree.get();
                if (nextStageTree != null) {
                    location.setGround(nextStageTree);
                    System.out.println(tree + " has grown into " + nextStageTree + " at " + location.map().toString());

                }
            }

        }
        return "";
    }

}
