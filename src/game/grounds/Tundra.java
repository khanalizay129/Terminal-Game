package game.grounds;

import edu.monash.fit2099.engine.positions.Location;
import game.actors.Animals;

import java.util.List;

/**
 * Spawner type Tundra
 */
public class Tundra extends Spawner{

    private static final double SPAWN_CHANCE = 0.05;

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
        List<Location> surroundings = location.getNearbyLocations(RADIUS)
                .stream()
                .filter(loc -> !loc.containsAnActor())
                .toList();

        if (surroundings.isEmpty() || random.nextDouble() >= SPAWN_CHANCE)
            return;

        Location loc = surroundings.get(random.nextInt(surroundings.size()));
        Class<? extends Animals> type = spawnable.get(random.nextInt(spawnable.size()));

            try {
                Animals newAnimal = createNewAnimal(type);
                if (newAnimal != null) {
                    newAnimal.heal(10);
                    newAnimal.setColdResistant(true);
                    loc.addActor(newAnimal);
                }
            } catch (Exception e) {

            }
        }

    }
