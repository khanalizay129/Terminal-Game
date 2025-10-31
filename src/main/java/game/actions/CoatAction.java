package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.capabilities.Coatable;

/**
 * Action that allows an actor to coat a weapon or item with a Coatable substance.
 */

public class CoatAction extends Action {

    /**
     * The item to be coated.
     */
    private Item item;

    /**
     * The coating substance.
     */
    private Coatable coating;

    /**
     * Constructor for CoatAction.
     *
     * @param item the item to coat
     * @param coating the coating to apply
     */
    public CoatAction(Item item, Coatable coating) {
        this.item = item;
        this.coating = coating;
    }

    /**
     * Applies the coating to the item.
     *
     * @param actor the actor performing the action
     * @param map the game map
     * @return a description of the action result
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return coating.coatBy(actor, item);
    }

    /**
     * Describes the action in the menu.
     *
     * @param actor the actor performing the action
     * @return the menu description
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " coats " + item + " with " + coating;
    }
}
