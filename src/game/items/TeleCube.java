package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.NumberRange;
import game.capabilities.Teleport;

import java.util.ArrayList;
import java.util.Random;


public class TeleCube extends Item implements Teleport {
    private static final ArrayList<Location> locations = new ArrayList<Location>();

    /***
     * Constructor.
     *  @param name the name of this Item
     * @param displayChar the character to use to represent this item if it is on the ground
     * @param portable true if and only if the Item can be picked up
     */
    public TeleCube(String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
    }

    public static void addLocation(Location location) {locations.add(location);}
    public ArrayList<Location> getDestinations() {return new ArrayList<>(locations);}

    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = super.allowableActions(owner, map);
        actions.add(teleportAction(map.locationOf(owner)));
        return actions;
    }

    @Override
    public Location onActivation(Location destination){
        GameMap map = destination.map();
        Random random = new Random();

        int randomIndex = random.nextInt(2);
        if (randomIndex == 0){return destination;}

        int x = random.nextInt(map.getXRange().max());
        int y = random.nextInt(map.getYRange().max());
        return map.at(x, y);

    }


}
