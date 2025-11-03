package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.DestroyAction;
import game.capabilities.Teleport;

import java.util.ArrayList;
import java.util.Random;

/**
 * A special type of {@link Chest} that teleports the actor who destroys it
 * to a random unoccupied location on the map.
 * <p>
 * Once destroyed, the chest is replaced with {@link Dirt}, and the actor
 * is instantly moved to a random, valid coordinate that does not contain another actor.
 * </p>
 */

public class TeleportChest extends Chest  {
    /**
     * Constructor.
     */
    public TeleportChest() {
        super('%', "Teleport Chest");

    }

    /**
     * Destroys the teleport chest and teleports the given actor to a random, unoccupied location.

     * This method:
     *     Finds the actor’s current location.
     *     Chooses random coordinates within the map’s X and Y bounds.
     *     Ensures the target location does not already contain another actor.
     *     Replaces the chest’s ground with {@link Dirt}.
     *     Moves the actor to the new random location.
     *
     * @param actor the actor who destroyed the chest
     * @param map the current game map where the chest and actor exist
     * @return a message describing the destruction and teleportation event
     */

    @Override
    public String destroyBy(Actor actor, GameMap map) {
        Location currentlocation = map.locationOf(actor);
        Location randomLocation;
        do {
            Random random = new Random();
            int x_co = random.nextInt(0, map.getXRange().max());
            int y_co = random.nextInt(0, map.getYRange().max());
            randomLocation = map.at(x_co, y_co);
        } while (randomLocation.containsAnActor());
        currentlocation.setGround(new Dirt());
        map.moveActor(actor, randomLocation);
        return actor + " has destroyed " + this + ".\n" +
                actor + " has been teleported to " + randomLocation;

    }

}
