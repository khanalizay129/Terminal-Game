package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.capabilities.CanTame;
import game.capabilities.Tameable;

/**
 * An action that allows an actor to tame a Tameable
 * animal by feeding it a consumable item
 * Once tamed, the animal might have new behaviours.
 * The taming item is then removed from the actors inventory when this action executes.
 */
public class TameAction extends Action {

    private CanTame consumable;

    private Tameable tameable;

    /**
     * Constructs a TameAction.
     *
     * @param consumable item to feed the animal
     * @param tameable animal being tamed
     */
    public TameAction(CanTame consumable, Tameable tameable) {
        this.consumable = consumable;
        this.tameable = tameable;
    }

    /**
     * Executes the taming action by feeding the animal and removing the item
     * from the actors inventory. The creature then gained a TAMED attribute.
     *
     * @param actor actor performing the taming
     * @param map game map the actor is in
     * @return string description of the result
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        String effectDescription = consumable.canTame(actor, tameable, map);

        if (!tameable.isConscious()) {
            return effectDescription + "\n" + tameable + " could not be tamed and died after consuming " + consumable + ".";
        }

        if (tameable.attemptTame()) {
            tameable.tameBy(actor);
            return effectDescription + "\n" + tameable + " has been tamed by " + actor + " with " + consumable + ".";
        } else {
            return effectDescription + "\n" + actor + " tried to tame " + tameable + " with " + consumable + ", but failed.";
        }
    }

    /**
     * Provides a description of this action for in menu
     *
     * @param actor actor performing the action
     * @return string for menu description
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " feeds " + consumable + " to " + tameable;
    }
}
