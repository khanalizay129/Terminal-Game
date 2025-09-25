package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.capabilities.Collectible;

/**
 * CollectAction that allows animal to fetch fruits on the ground. Extending Action class.
 */
public class CollectAction extends Action {

    private Collectible collectible;

    /**
     * Constructor for CollectAction.
     *
     * @param collectible animal that will collect the fruit
     */
    public CollectAction(Collectible collectible) {
        this.collectible = collectible;
    }

    /**
     * Executes the collect action by calling collectible collectBy method.
     *
     * @param actor actor performing the collect action
     * @param map game map the actor is in
     * @return result of the action in String
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return collectible.collectBy(actor);
    }

    /**
     * Returns a description of this action to show in menu.
     *
     * @param actor actor performing the action
     * @return string description of the collect action
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " collects fruits from " + collectible;
    }
}
