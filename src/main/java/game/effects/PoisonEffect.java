package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.FrostbiteStatus;
import game.capabilities.PoisonStatus;

/**
 * Adds the status poison through chest buff/debuff
 */
public class PoisonEffect implements ActorEffect{
    private final int DURATION = 5;
    private final int DAMAGE = 5;

    /**
     * Adds status effect poison when chest destroyed
     * @param actor player
     * @param location of player
     */
    @Override
    public void ActorEffect(Actor actor, Location location) {
        actor.addStatus(new PoisonStatus(actor, DURATION,DAMAGE));
    }
}
