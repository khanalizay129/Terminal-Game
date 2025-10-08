package game.grounds;

import edu.monash.fit2099.engine.positions.Location;
import game.actors.Animals;

import java.util.List;

/**
 * Spawner type Caves
 */
public class Caves extends Spawner{
    private final int SPAWN_INTERVAL = 5;
    /**
     * Constructor for Spawner class
     *
     * @param spawnable
     */
    public Caves(List<Class<? extends Animals>> spawnable) {
        super('C', "Caves", spawnable);
    }

    /**
     * Caves defines its own spawn conditions and animals
     */
    @Override
    protected void maybeSpawnAnimal(Location location) {
        if (turnCounter % SPAWN_INTERVAL != 0) return;



    }
}
