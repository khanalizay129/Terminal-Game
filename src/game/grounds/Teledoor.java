package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.Teleport;

import java.util.ArrayList;
import java.util.List;

public class Teledoor extends Ground implements Teleport {

    private final static int RADIUS = 1;
    private static final ArrayList<Location> locations = new ArrayList<Location>();

    public Teledoor() {super('#', "Tele-door");}

    public static void addLocation(Location location) {
        locations.add(location);
    }
    public ArrayList<Location> getDestinations() {
        return locations;
    }

    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction){
        ActionList actions = super.allowableActions(actor, location, direction);
        actions.add(teleportAction(location)); // (List<Action> actions) version of add method
        return actions;
    }

    @Override
    public void effect(Location origin, Location destination) {
        List<Location> nearbyLocations = destination.getNearbyLocations(RADIUS);
        for (Location nearbyLocation : nearbyLocations) {
            nearbyLocation.setGround(new Fire(3, 1));
        }
    }
}
