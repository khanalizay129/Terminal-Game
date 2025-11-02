package game.capabilities;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;

/**
 * Interface for objects that can be used to coat items, such as YewBerry or Snow.
 */
public interface Coatable {

     /**
      * Applies this coating to an item.
      *
      * @param actor the actor performing the coating
      * @param item  the item to be coated
      * @return a description of the result, or a message if the item cannot be coated
      */
     String coatBy(Actor actor, Item item);

}
