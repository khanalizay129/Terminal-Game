package game.grounds;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;

import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

public class DropFruitTreeBehaviour implements TreeBehaviour {

    private final int fruitDropRate;
    private final boolean canDropFruit;
    private final Supplier<Item> fruit;

    public DropFruitTreeBehaviour(int fruitDropRate,
                                     boolean canDropFruit, Supplier<Item> fruit) {
        this.fruitDropRate = fruitDropRate;
        this.canDropFruit = canDropFruit;
        this.fruit = fruit;
    }

    public String tick(Tree tree, Location location) {
        Random random = new Random();
        if (fruitDropRate > 0 && tree.turnCounter % fruitDropRate == 0) {
            if (!canDropFruit) { return "";
            }
            else {
                List<Location> surroundings = location.getNearbyLocations(tree.RADIUS);
                if (!surroundings.isEmpty()) {
                    surroundings.get(random.nextInt(surroundings.size())).addItem(fruit.get());
                    return tree + " dropped " + fruit.get();
                }
            }

        } return "";
    }




}
