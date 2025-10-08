package game.grounds;

import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Animals;

import java.util.List;
import java.util.Random;

/**
 * Base class for Spawner types
 */
public abstract class Spawner extends Ground {

    /**
     * Turn counter increments each turn
     */
    protected int turnCounter = 0;
    /**
     * Random instance to spawn animals
     */
    protected static final Random random = new Random();
    /**
     * Surrounding location that animal can be spawned around the spawner
     */
    protected final int RADIUS = 1;
    /**
     * List of spawnable animals as classes
     */
    protected final List<Class<? extends Animals>> spawnable;


    /**
     * Constructor for Spawner class
     * @param displayChar Displays char of spawner
     * @param name Name of spawner
     */
    public Spawner(char displayChar, String name, List<Class<? extends Animals>> spawnable) {
        super(displayChar, name);
        this.spawnable = spawnable;
    }

    /**
     * Called every turn and increments counter
     * Spawns animals maybe
     */
    @Override
    public void tick(Location location) {
        turnCounter++;
        maybeSpawnAnimal(location);
    }

    /**
     * Each subclass defines its own spawn conditions and animals
     */
    protected abstract void maybeSpawnAnimal(Location location);

    /**
     * Creates new animal instance
     * @param animal Subclass of animals abstract class
     * @return instance of subclass of Animals
     */
    protected Animals createNewAnimal(Class<? extends Animals> animal) {
        try {
            return animal.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            return null;
        }

    }
}
