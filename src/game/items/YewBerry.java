package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import game.actions.CoatAction;
import game.actions.ConsumeAction;
import game.actors.attributes.Abilities;
import game.actors.attributes.WeaponEffect;
import game.capabilities.*;

/**
 * YewBerry item causes the actor to be unconscious when consumed.
 * Also used as a taming item.
 */
public class YewBerry extends Item implements Consumable, CanTame, Coatable {

    private final int KILL_ANIMAL = 0;

    /**
     * Constructor for YewBerry.
     * Adds CAN_TAME ability
     */
    public YewBerry() {
        super("YewBerry", 'x', true);
        this.enableAbility(Abilities.CAN_TAME);
        this.enableAbility(Abilities.CONSUMABLE);
    }

    /**
     * Returns a list of actions that can be executed with this item.
     *
     * @param owner actor holding the item
     * @param map   current game map
     * @return list of allowable actions
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = new ActionList();
        actions.add(new ConsumeAction(this));
        for (Item item: owner.getItemInventory()) {
            if (item.hasAbility(Abilities.CAN_COAT)) {
                actions.add(new CoatAction(item, this));
            }
        }

        return actions;
    }

    /**
     * Logic for consuming the YewBerry.
     * Causes the actor to be unconscious and removes the item from inventory.
     *
     * @param actor actor consuming the berry
     * @param map   game map the actor is in
     * @return description of the result
     */
    @Override
    public String consumeBy(Actor actor, GameMap map) {
        if (actor.getItemInventory().contains(this)) {
            actor.removeItemFromInventory(this);
        } else {
            map.locationOf(actor).removeItem(this);
        }
        return actor + " eats the " + this + " and fell unconscious.\n" + actor.unconscious(map);
    }

    /**
     * Logic for when the Yewberry eaten by animal for taming
     * Restores animal health, then item is removed from actors inventory.
     *
     * @param tameable animal consuming the yewberry
     * @return result string describing the effects
     */
    @Override
    public String canTame(Actor actor, Tameable tameable, GameMap map) {
        actor.removeItemFromInventory(this);
        tameable.modifyStatsMaximum(BaseAttributes.HEALTH,
                ActorAttributeOperation.UPDATE, KILL_ANIMAL);

        return tameable + " eats " + this + " from " + actor +
                " and fell unconscious.\n" +
                tameable.unconscious(map);
    }

    /**
     * Applies a yew berry coating to an item.
     * <p>
     * If the item has the CAN_COAT ability, the method removes any existing frostbite effect,
     * enables the poison effect on the item, and removes the YewBerry from the actor's inventory.
     * </p>
     *
     * @param actor the actor performing the coating
     * @param item  the item to be coated
     * @return a description of the result, or a message if the item cannot be coated
     */
    public String coatBy(Actor actor, Item item) {
        if (item.hasAbility(Abilities.CAN_COAT)) {
            if (item.hasAbility(WeaponEffect.CAN_FROSTBITE)) {
                item.disableAbility(WeaponEffect.CAN_FROSTBITE);
            }
            actor.removeItemFromInventory(this);
            item.enableAbility(WeaponEffect.CAN_POISON);
            return actor + " coats " + item + " with yew berry coating.";
        }

        return "Item cannot be coated.";

    }
}
