package game.grounds;

import edu.monash.fit2099.engine.positions.Location;
import game.actors.Animals;

import java.util.List;

/**
 * Spawner type Meadows
 */
public class Meadows extends Spawner{
    /**
     * Constructor for Spawner class
     *
     * @param displayChar Displays char of spawner
     * @param name        Name of spawner
     */
    public Meadows(List<Class<? extends Animals>> spawnable) {
        super('w', "Meadows", spawnable);
    }

    /**
     * Meadows defines its own spawn conditions and animals
     */
    @Override
    protected void maybeSpawnAnimal(Location location) {

    }
}
