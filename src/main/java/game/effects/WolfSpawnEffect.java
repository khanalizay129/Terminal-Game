package game.effects;

import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.grounds.WolfYewBerryTree;
import game.grounds.YewBerryTree;

import java.util.List;
import java.util.Random;

/**
 * Effects of wolf being spawned from a spawner
 */
public class WolfSpawnEffect implements SpawnEffect{
    /**
     * Effects of wolf spawning
     * @param location of spawner that animal spawned from
     */
    @Override
    public void spawnEffect(Location location) {
        Random random = new Random();

        List<Exit> exits = location.getExits();
        if (exits.isEmpty()) return;

        Location exitLocation = exits.get(random.nextInt(exits.size())).getDestination();
        if (!exitLocation.containsAnActor()) {
            exitLocation.setGround(new WolfYewBerryTree());
        }
    }
}
