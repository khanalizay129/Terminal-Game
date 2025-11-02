package game.effects;

import edu.monash.fit2099.engine.positions.Location;
import game.actors.Animal;

/**
 * Interface for all spawn effects on animals
 */
public interface SpawnEffect {
    /**
     * Defines logic for different animals spawning
     * @param location of spawner that animal spawned from
     */
    void spawnEffect(Location location);
}
