package game.grounds;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.behaviours.TreeBehaviour;
import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

public class DropFruitTreeBehaviour implements TreeBehaviour {

    private final int fruitDropRate;
    private final Supplier<Item> fruit;
    private boolean actorPresence;

    public DropFruitTreeBehaviour(int fruitDropRate, Supplier<Item> fruit) {
        this.fruitDropRate = fruitDropRate;
        this.fruit = fruit;
    }

    public DropFruitTreeBehaviour(boolean actorPresence, Supplier<Item> fruit) {
        this.actorPresence = actorPresence;
        this.fruit = fruit;
        this.fruitDropRate = 0;
    }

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
