package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.Teleport;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TeleportationCircle extends Ground implements Teleport {

    private final static int RADIUS = 1;
    private static final ArrayList<Location> locations = new ArrayList<Location>();

    public TeleportationCircle() {super('O', "Teleportation Circle");}

    public static void addLocation(Location location) {
        locations.add(location);
    }

    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = super.allowableActions(actor, location, direction);
        List<Location> nearbyLocations = location.getNearbyLocations(RADIUS);

        for (Location loc : nearbyLocations) {
            if (loc.containsAnActor()) {
                actions.add(teleportAction(actor, location));
                break;
            }
        }
        return actions;
    }

    @Override
    public void effect(Location location) {
        List<Location> nearbyLocations = location.getNearbyLocations(RADIUS);
        // chooses random tile near origin to set on fire
        Random random = new Random();
        int randomIndex = random.nextInt(nearbyLocations.size());
        Location randomNearbyLocation = nearbyLocations.get(randomIndex);
        randomNearbyLocation.setGround(new Fire(3));
    }

    @Override
    public ArrayList<Location> getLocations() {
        return locations;
    }
}
