package game.capabilities;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Consumable interface for drinkable items that can be drunk by a Actor
 */
public interface Consumable {

    /**
     * Executes consumeBy action when consumed by specific actor.
     *
     * @param actor actor who drinks the item.
     * @return string description of drinking action
     */
    String consumeBy(Actor actor, GameMap map);
}
