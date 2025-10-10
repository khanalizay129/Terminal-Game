package game.capabilities;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.TeleportAction;

import java.util.ArrayList;

public interface Teleport {
    public void effect(Location location);
    public ArrayList<Location> getLocations();

    default ArrayList<Action> teleportAction(Actor actor, Location origin) {
        ArrayList<Action> actions = new ArrayList<Action>();
        for (Location location : getLocations()) {
            actions.add(new TeleportAction(this, location, origin));
        }
        return actions;
    }

    default ArrayList<Action> teleportAction(Actor actor) {
        ArrayList<Action> actions = new ArrayList<Action>();
        for (Location location : getLocations()) {
            actions.add(new TeleportAction(this, location, null));
        }
        return actions;
    }

}
