package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.ConsumeAction;
import game.actors.attributes.Abilities;
import game.actors.attributes.Statistic;
import game.capabilities.CanTame;
import game.capabilities.Consumable;
import game.capabilities.Tameable;

/**
 * An Apple that restores health and hydration when consumed.
 * Also can be used to tame animals
 */
public class Apple extends Item implements Consumable, CanTame {

    private final int DECREASE_HYDRATION = 1;

    private final int RESTORE_HEALTH = 3;

    private final int TAMED_RESTORE_HEALTH = 50;

    /**
     * Constructs an Apple item and add
     * CAN_TAME ability to be used to tame animals
     */
    public Apple() {
        super("Apple", 'a', true);
        this.enableAbility(Abilities.CAN_TAME);
        this.enableAbility(Abilities.CONSUMABLE);
    }

    /**
     * Returns a list of allowable actions Apple can do.
     *
     * @param owner actor holding the apple
     * @param map game map
     * @return list of actions available to the actor
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = new ActionList();
        actions.add(new ConsumeAction(this));
        return actions;
    }

    /**
     * Logic for when the Apple is consumed.
     * Restores health and hydration, then is removed from actors inventory.
     *
     * @param actor actor consuming the apple
     * @return result string describing the effects
     */
    @Override
    public String consumeBy(Actor actor, GameMap map) {
        actor.heal(RESTORE_HEALTH);
        actor.modifyAttribute(Statistic.HYDRATION,
                ActorAttributeOperation.INCREASE, DECREASE_HYDRATION);

        if (actor.getItemInventory().contains(this)) {
            actor.removeItemFromInventory(this);
        } else {
            map.locationOf(actor).removeItem(this);
        }

        return actor + " eats the " + this + " and restores " +
                RESTORE_HEALTH + " health and " + DECREASE_HYDRATION
                + " hydration.";
    }

    /**
     * Logic for when the Apple eaten by animal for taming
     * Restores animal health, then item is removed from actors inventory.
     *
     * @param tameable animal consuming the apple
     * @return result string describing the effects
     */
    @Override
    public String canTame(Actor actor, Tameable tameable, GameMap map) {
        tameable.heal(TAMED_RESTORE_HEALTH);
        actor.removeItemFromInventory(this);

        return tameable + " eats the " + this + " from " + actor +
                " and restores " +
                TAMED_RESTORE_HEALTH + " health.\n";
    }
}
