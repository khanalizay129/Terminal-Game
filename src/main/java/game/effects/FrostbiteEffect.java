package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.FrostbiteStatus;

/**
 * Adds effect frostbite to actor through buff/debuff chest
 */
public class FrostbiteEffect implements ActorEffect{
    private final int DURATION = 5;
    private final int DAMAGE = 5;

    /**
     * Effect when chest assigns frostbite effect
     * @param actor player
     * @param location of player
     */
    @Override
    public void ActorEffect(Actor actor, Location location) {
        actor.addStatus(new FrostbiteStatus(actor, DURATION,DAMAGE));
    }
}
