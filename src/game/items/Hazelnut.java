package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.ConsumeAction;
import game.actors.attributes.Abilities;
import game.capabilities.CanTame;
import game.capabilities.Consumable;
import game.capabilities.Tameable;

/**
 * Hazelnut item can be eaten to increase the actor's maximum health.
 * Also used as a taming item.
 */
public class Hazelnut extends Item implements Consumable, CanTame {

    private final int INCREASE_MAX_HEALTH = 1;

    private final int TAMED_INCREASE_MAX_HEALTH = 50;

    /**
     * Constructor for Hazelnut.
     * Adds CAN_TAME ability
     */
    public Hazelnut() {
        super("Hazelnut", 'n', true);
        this.enableAbility(Abilities.CAN_TAME);
        this.enableAbility(Abilities.CONSUMABLE);
    }

    /**
     * Returns a list of actions that can be executed with this item.
     *
     * @param owner actor holding the item
     * @param map current map
     * @return list of allowable actions
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map){
        ActionList actions = new ActionList();
        actions.add(new ConsumeAction(this));
        return actions;
    }

    /**
     * Logic for consuming the Hazelnut.
     * Increases the actor's maximum health and removes item from inventory.
     *
     * @param actor actor consuming it
     * @return description of the result
     */
    @Override
    public String consumeBy(Actor actor, GameMap map) {
        actor.modifyStatsMaximum(BaseAttributes.HEALTH,
                ActorAttributeOperation.INCREASE,  INCREASE_MAX_HEALTH);

        if (actor.getItemInventory().contains(this)) {
            actor.removeItemFromInventory(this);
        } else {
            map.locationOf(actor).removeItem(this);
        }

        return actor + " eats the " + this + " and increases their maximum health by "
                + INCREASE_MAX_HEALTH + ".";
    }

    /**
     * Logic for when the Hazelnut eaten by animal for taming
     * Restores animal health, then item is removed from actors inventory.
     *
     * @param tameable animal consuming the hazelnut
     * @return result string describing the effects
     */
    @Override
    public String canTame(Actor actor, Tameable tameable, GameMap map) {
        tameable.modifyStatsMaximum(BaseAttributes.HEALTH,
                ActorAttributeOperation.INCREASE,  TAMED_INCREASE_MAX_HEALTH);

        actor.removeItemFromInventory(this);

        return tameable + " eats the " + this + " from " +
                actor + " and increases their maximum health by "
                + TAMED_INCREASE_MAX_HEALTH + ".\n";
    }
}
