package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.DestroyAction;
import game.capabilities.Teleport;

import java.util.ArrayList;
import java.util.Random;

public class TeleportChest extends Chest  {
    /**
     * Constructor.
     */
    public TeleportChest() {
        super('%', "Teleport Chest");

    }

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
