package game.capabilities;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actions.Action;

import java.util.Random;

/**
 * Freezable interface for actors that can be frozen.
 */
public interface Freezable {

    /**
     * Freezes this entity, skipping its turn for a specific duration
     *
     * @param gameEntity entity to freeze
     * @return Action that does nothing and skips its turn
     */
    Action freeze(GameEntity gameEntity);

}
