package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.items.PickUpAction;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.attributes.Abilities;
import game.capabilities.Tameable;

import java.util.ArrayList;

/**
 * FetchBehaviour for tamed animals to fetch nearby items with CAN_TAME ability
 * and give them to their tamer.
 *
 * Only executes if the animal is tamed and has a tamer
 */
public class FetchBehaviour implements Behaviour {

    private final Tameable tameable;

    /**
     * Constructor for FetchBehaviour.
     *
     * @param tameable tameable animal this behaviour belongs to
     */
    public FetchBehaviour(Tameable tameable) {
        this.tameable = tameable;
    }

    /**
     * Executes FetchAction if a nearby item has the CAN_TAME ability.
     * The animal deliver it to the tamer
     *
     * @param actor tameable animal performing this behaviour
     * @param map game map the actor is in
     * @return FetchAction if fetchable item is nearby, else return null
     */
    @Override
    public Action generateAction(Actor actor, GameMap map) {
        if (!tameable.getTamed()) {
            return null;
        }
        Location here = map.locationOf(actor);
            for (Item item : new ArrayList<>(here.getItems())) {
                if (item.hasAbility(Abilities.CAN_TAME)) {
                    return new PickUpAction(item);
                }
            }
        return null;
    }
}
