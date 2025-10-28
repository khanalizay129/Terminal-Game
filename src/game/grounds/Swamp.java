package game.grounds;

import edu.monash.fit2099.engine.positions.Location;
import game.actors.Animal;
import game.capabilities.PoisonStatus;

import java.util.List;
import java.util.Random;

/**
 * Type of spawner
 * 50% chance of spawning if another actor is nearby
 * Poisons spawned animals for ten turns, five damage per turn
 */
public class Swamp extends Spawner{
    private static final double SPAWN_CHANCE = 0.5;
    private static final int POISON_DURATION = 10;
    private static final int POISON_DAMAGE = 5;
    /**
     * Constructor for Spawner class
     * @param spawnable list of animals that can be spawned
     */
    public Swamp(List<Class<? extends Animal>> spawnable) {
        super('~', "Swamp", spawnable);
    }

    /**
     * Swamp defines its own spawn conditions and animal spawning
     * @param location of spawner
     */
    @Override
    protected void maybeSpawnAnimal(Location location) {
        Random random = new Random();

        boolean hasActorNearby = location.getNearbyLocations(RADIUS).stream()
                .anyMatch(Location::containsAnActor);

        if (!hasActorNearby || random.nextDouble() >= SPAWN_CHANCE) return;

        List<Location> surroundings = location.getNearbyLocations(RADIUS)
                .stream()
                .filter(loc -> !loc.containsAnActor())
                .toList();

        if (surroundings.isEmpty()) return;

        Location loc = surroundings.get(random.nextInt(surroundings.size()));
        Class<? extends Animal> type = spawnable.get(random.nextInt(spawnable.size()));

        try {
            Animal newAnimal = createNewAnimal(type);
            if (newAnimal != null) {
                loc.addActor(newAnimal);
                newAnimal.addStatus(new PoisonStatus(newAnimal,POISON_DURATION,POISON_DAMAGE));
                applySpawnEffect(type, location);

            }
        } catch (Exception e) {

        }


    }
}
