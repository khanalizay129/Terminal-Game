package game.effects;

import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.items.YewBerry;

import java.util.Random;

/**
 *The effect of spawning Bears from spawners.
 */
public class BearSpawnEffect implements SpawnEffect{
    /**
     * Bears spawning effect from spawners
     * @param location of spawner that animal spawned from
     */
    @Override
    public void spawnEffect(Location location) {
        Random random = new Random();

        for(Exit exit: location.getExits()){
            if(random.nextDouble() < 0.5){
                Location loc = exit.getDestination();
                if(!loc.containsAnActor()){
                    loc.addItem(new YewBerry());
                }
            }
        }


    }
}
