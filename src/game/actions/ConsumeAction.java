package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.capabilities.Consumable;

/**
 * An action that allows actor to consume from a Consumable object. Extending Action class.
 * The actual effect is implemented in the Consumable objects.
 */
public class ConsumeAction extends Action {

    private Consumable consumable;

    /**
     * Constructor for ConsumeAction.
     *
     * @param consumable consumable object the actor will consume from
     */
    public ConsumeAction(Consumable consumable) {
        this.consumable = consumable;
    }

    /**
     * Executes the consume action by calling consumable consumeBy method.
     *
     * @param actor actor performing the consumable action
     * @param map game map the actor is in
     * @return result of the action in String
     */
    @Override
    public String execute(Actor actor, GameMap map)
    {
        return consumable.consumeBy(actor, map);
    }

    /**
     * Returns a description of this action to show in menu.
     *
     * @param actor actor performing the action
     * @return string description of the consume action
     */
    @Override
    public String menuDescription(Actor actor)
    {
        return actor + " consumes " + consumable.getClass().getSimpleName();
    }
}
