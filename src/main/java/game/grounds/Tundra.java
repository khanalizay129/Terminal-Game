package game.grounds;

import edu.monash.fit2099.engine.positions.Location;
import game.actors.Animal;
import game.actors.attributes.Abilities;

import java.util.List;
import java.util.Random;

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
    public Tundra(List<Class<? extends Animal>> spawnable) {
        super('_', "Tundra", spawnable);
    }

    /**
     * Tundra defines its own spawn conditions and animals
     */
    @Override
    protected void maybeSpawnAnimal(Location location) {
        Random random = new Random();

        List<Location> surroundings = location.getNearbyLocations(RADIUS)
                .stream()
                .filter(loc -> !loc.containsAnActor())
                .toList();

        if (surroundings.isEmpty() || random.nextDouble() >= SPAWN_CHANCE)
            return;

        Location loc = surroundings.get(random.nextInt(surroundings.size()));
        Class<? extends Animal> type = spawnable.get(random.nextInt(spawnable.size()));

            try {
                Animal newAnimal = createNewAnimal(type);
                if (newAnimal != null) {
                    newAnimal.heal(10);
                    newAnimal.enableAbility(Abilities.COLD_RESISTANT);
                    loc.addActor(newAnimal);
                    applySpawnEffect(type, location);
                }
            } catch (Exception e) {

            }
        }

    }
