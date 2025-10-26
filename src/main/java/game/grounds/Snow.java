package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.CoatAction;
import game.actors.attributes.Abilities;
import game.actors.attributes.WeaponEffect;
import game.capabilities.Coatable;

/**
 * A class representing snow on the ground.
 * Allows actors to coat items with snow if they have the ability to coat.
 */
public class Snow extends Ground implements Coatable {

    /**
     * Constructor for Snow.
     */
    public Snow() {
        super('.', "Snow");
    }

    /**
     * Applies snow coating to an item.
     *
     * @param actor the actor performing the coating
     * @param item the item to be coated
     * @return a message describing the result of the coating
     */
    public String coatBy(Actor actor, Item item) {
        if (item.hasAbility(Abilities.CAN_COAT)) {
            if (item.hasAbility(WeaponEffect.CAN_POISON)) {
                item.disableAbility(WeaponEffect.CAN_POISON);
            }
            item.enableAbility(WeaponEffect.CAN_FROSTBITE);
            return actor + " coats " + item + " with snow.";
        }

        return "Item cannot be coated.";

    }

    /**
     * Returns a list of actions allowed on this ground for the actor.
     * Only allows coating items if the actor is standing on the snow ground.
     *
     * @param owner the actor on this ground
     * @param location the location of the actor
     * @param direction the direction from the actor to this ground
     * @return list of allowable actions
     */
    public ActionList allowableActions(Actor owner, Location location, String direction) {
        ActionList actions = new ActionList();

        // Only allow coating if actor is standing ON this ground, not next to it
        if (!direction.isEmpty()) {
            return actions;
        }

        for (Item item : owner.getItemInventory()) {
            if (location.getGround().getDisplayChar() == '.') {
                if (item.hasAbility(Abilities.CAN_COAT)) {
                    actions.add(new CoatAction(item, this));
                }
            }

        }
        return actions;
    }



}
