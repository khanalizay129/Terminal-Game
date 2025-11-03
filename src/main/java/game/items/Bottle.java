package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.ConsumeAction;
import game.actors.attributes.Abilities;
import game.capabilities.Consumable;
import game.actors.attributes.Statistic;

/**
 * A Bottle that can be drunk to restore hydration.
 * Only can be used 5 times.
 */
public class Bottle extends Item implements Consumable {

    private int usesLeft = 5;

    private final int INCREASE_HYDRATION = 4;

    /**
     * Constructs Bottle with a fixed number of uses and hydration gain.
     * Add DRINK ability
     *
     * @param name name of the item
     * @param displayChar character used to represent the item
     * @param portable whether the item can be picked up
     */
    public Bottle(String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
        this.enableAbility(Abilities.DRINK);
    }

    /**
     * Checks if the bottle has any uses left.
     *
     * @return true if the bottle can still be used, else false
     */
    public boolean canDrink() {
        return usesLeft > 0;
    }

    /**
     * Returns the actions that can be done with this bottle
     * if the bottle has uses left and the actor has the DRINK ability
     *
     * @param owner actor holding the bottle
     * @param map game map
     * @return list of allowable actions
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = new ActionList();
        if (this.canDrink() && (owner.hasAbility(Abilities.DRINK))) {
            actions.add(new ConsumeAction(this));
        }
        return actions;
    }

    /**
     * Logic for drinking from the bottle
     * Increments hydration and decrements useLeft.
     *
     * @param actor actor drinking from the bottle
     * @return string description of the result
     */
    @Override
    public String consumeBy(Actor actor, GameMap map) {
        usesLeft --;
        actor.modifyAttribute(Statistic.HYDRATION,
                ActorAttributeOperation.INCREASE, INCREASE_HYDRATION);

        return this + " is drunk by " + actor.getDisplayChar() +
                " and increase hydration by " +  INCREASE_HYDRATION + ".\n" + "(Warmth: " +
                actor.getAttribute(Statistic.WARMTH) + ", Hydration: " +
                actor.getAttribute(Statistic.HYDRATION) + ")";
    }
}
