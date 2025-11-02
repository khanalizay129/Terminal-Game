package game.effects;

import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Animal;
import game.items.Apple;

import java.util.List;
import java.util.Random;

/**
 * Logic for Deer's spawning effect.
 */
public class DeerSpawnEffect implements SpawnEffect{
    /**
     * Defines Deer's logic for spawning effects
     * @param location of spawner that animal spawned from
     */
    @Override
    public void spawnEffect(Location location) {
        Random random = new Random();

        List<Exit> exits = location.getExits();
        if (exits.isEmpty()) return;

        Location exitLocation = exits.get(random.nextInt(exits.size())).getDestination();
        if (!exitLocation.containsAnActor()) {
            exitLocation.addItem(new Apple());
        }
    }
}
