package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Interface for all effects applied to actor by chest buff/debuff
 */
public interface ActorEffect {
    /**
     * Different effects applied to actor
     * @param actor player
     * @param location of player
     */
    void ActorEffect(Actor actor, Location location);
}
