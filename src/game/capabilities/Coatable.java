package game.capabilities;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;

/**
 * Interface for stuff used as coating such as YewBerry and Snow
 */

public interface Coatable {

     String coatBy(Actor actor, Item item);

}
