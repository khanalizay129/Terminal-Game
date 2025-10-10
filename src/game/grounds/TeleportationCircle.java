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

    public static void addLocation(Location location) {locations.add(location);}
    public ArrayList<Location> getDestinations() {return new ArrayList<>(locations);}

    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = super.allowableActions(actor, location, direction);
        actions.add(teleportAction(location));
        return actions;
    }

    @Override
    public void effect(Location origin, Location destination) {
        List<Location> nearbyLocations = origin.getNearbyLocations(RADIUS);
        // chooses random tile near origin to set on fire
        Random random = new Random();
        int randomIndex = random.nextInt(nearbyLocations.size());
        Location randomNearbyLocation = nearbyLocations.get(randomIndex);
        randomNearbyLocation.setGround(new Fire(3, 1));
    }
}
