package game.grounds;

import edu.monash.fit2099.engine.positions.Location;
import game.actors.Animal;
import game.actors.attributes.Abilities;

import java.util.List;
import java.util.Random;

/**
 * Spawner type Meadows
 */
public class Meadows extends Spawner{
    private static final int SPAWN_INTERVAL = 7;
    private static final double SPAWN_CHANCE = 0.5;

    /**
     * Constructor for Spawner class
     *
     * @param spawnable instance of subclass of Animals
     */
    public Meadows(List<Class<? extends Animal>> spawnable) {
        super('w', "Meadows", spawnable);
    }

    /**
     * Meadows defines its own spawn conditions and animals
     */
    @Override
    protected void maybeSpawnAnimal(Location location) {
        Random random = new Random();

        if (turnCounter % SPAWN_INTERVAL != 0) return;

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
                    newAnimal.enableAbility(Abilities.ANIMAL_CAN_EAT);
                    loc.addActor(newAnimal);
                    applySpawnEffect(type, location);

                }
            } catch (Exception e) {

            }
    }
}
