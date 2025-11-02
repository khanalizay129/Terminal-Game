package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.PoisonStatus;

/**
 * Effects of crocodile spawning from a spawner
 */
public class CrocodileSpawnEffect implements SpawnEffect {
    private static final int POISON_DAMAGE = 10;
    private static final int POISON_DURATION = 3;

    /**
     * Effect of crocodile spawning from any spawner
     * @param location of spawner that animal spawned from
     */
    @Override
    public void spawnEffect(Location location) {
        for (Exit exit : location.getExits()) {
            Location loc = exit.getDestination();

            if (loc.containsAnActor()) {
                Actor actor = loc.getActor();
                actor.addStatus(new PoisonStatus(actor, POISON_DURATION, POISON_DAMAGE));
            }
        }
    }
}
