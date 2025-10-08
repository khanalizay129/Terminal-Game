package game.grounds;

import edu.monash.fit2099.engine.positions.Location;
import game.actors.Animals;

import java.util.List;

/**
 * Spawner type Tundra
 */
public class Tundra extends Spawner{

    private final double SPAWN_CHANCE = 0.05;

    /**
     * Constructor for Spawner class
     *
     * @param spawnable instance of subclass of Animals
     */
    public Tundra(List<Class<? extends Animals>> spawnable) {
        super('_', "Tundra", spawnable);
    }

    /**
     * Tundra defines its own spawn conditions and animals
     */
    @Override
    protected void maybeSpawnAnimal(Location location) {
        List<Location> surroundings = location.getNearbyLocations(RADIUS);

        for (Location loc : surroundings) {
            if (!loc.containsAnActor() && random.nextDouble() < SPAWN_CHANCE) {
               //Gets a random class from list
                Class<? extends Animals> type = spawnable.get(random.nextInt(spawnable.size()));
                Animals newAnimal = createNewAnimal(type);
                if (newAnimal != null) {
                    //Increases hitpoints by 10 and makes animal cold resistant(no decrease in warmth) for tundra spawner
                    newAnimal.heal(10);
                    newAnimal.setColdResistant(true);
                    try {
                        loc.addActor(newAnimal);
                    }
                    catch (edu.monash.fit2099.engine.GameEngineException e){
                    }
                }
            }
        }

    }
}
