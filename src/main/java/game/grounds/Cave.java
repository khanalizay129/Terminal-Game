package game.grounds;

import edu.monash.fit2099.engine.positions.Location;
import game.actors.Animal;

import java.util.List;
import java.util.Random;

/**
 * Spawner type Caves
 */
public class Cave extends Spawner{
    private static final int SPAWN_INTERVAL = 5;
    /**
     * Constructor for Spawner class
     *
     * @param spawnable instance of subclass of Animals
     */
<<<<<<<< HEAD:src/main/java/game/grounds/Caves.java
    public Caves(List<Class<? extends Animal>> spawnable) {
========
    public Cave(List<Class<? extends Animal>> spawnable) {
>>>>>>>> Ass3-REQ3-Alizay:src/main/java/game/grounds/Cave.java
        super('C', "Caves", spawnable);
    }

    /**
     * Caves defines its own spawn conditions and animals
     */
    @Override
    protected void maybeSpawnAnimal(Location location) {
        Random random = new Random();

        if (turnCounter % SPAWN_INTERVAL != 0) return;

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
                    applySpawnEffect(type, location);
                }
            } catch (Exception e) {

            }
        }
    }
