package game.capabilities;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.attributes.InflictionStatus;
import game.actors.attributes.Statistic;

/**
 * Status effect that decreases an actor's warmth over time, representing frostbite.
 */
public class FrostbiteStatus implements Status {
    /**
     * Number of turns the frostbite lasts.
     */
    private int duration;
    /**
     * Damage (warmth reduction) applied each turn.
     */
    private int damagePerTurn;
    /**
     * Whether the status is currently active.
     */
    private boolean active;
    /**
     * The actor affected by frostbite.
     */
    private Actor actor;

    /**
     * Constructor for FrostbiteStatus.
     *
     * @param actor         the actor affected by frostbite
     * @param duration      number of turns the effect lasts
     * @param damagePerTurn amount of warmth decreased per turn
     */
    public FrostbiteStatus(Actor actor, int duration, int damagePerTurn) {
        this.duration = duration;
        this.damagePerTurn = damagePerTurn;
        this.active = true;
        this.actor = actor;
    }


    /**
     * Applies the frostbite effect for one turn.
     * <p>
     * Decreases the actor's warmth and disables the FROSTBITE ability when the duration ends.
     * </p>
     *
     * @param entity   the game entity (ignored, effect is applied to actor)
     * @param location the location of the entity
     */
    @Override
    public void tickStatus(GameEntity entity, Location location) {
        if (!active || duration <= 0) return;
        actor.modifyAttribute(Statistic.WARMTH, ActorAttributeOperation.DECREASE, damagePerTurn);
        System.out.println(actor + " feels cold");

        duration--;
        if (duration <= 0) {
            active = false;
            actor.disableAbility(InflictionStatus.FROSTBITE);
        }
    }

    /**
     * Checks if the frostbite status is still active.
     *
     * @return true if the status is active and duration remains, false otherwise
     */
    @Override
    public boolean isStatusActive() {
        return active && duration > 0;
    }

    /**
     * Getter for duration
     * @return duration int value
     */
    public int getDuration() {
        return duration;
    }

}
