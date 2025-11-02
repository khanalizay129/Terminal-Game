package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Adds healing effect when chest buff/debuff is picked
 */
public class HealEffect implements ActorEffect{
    private final int HEAL = 5;

    /**
     * Effect of picking heal effect from chest
     * @param actor player
     * @param location of player
     */
    @Override
    public void ActorEffect(Actor actor, Location location) {
        actor.heal(HEAL);
    }
}
