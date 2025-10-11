package game.capabilities;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.attributes.InflictionStatus;

/**
 * Status effect that deals damage to an actor over time, representing poison.
 */
public class PoisonStatus implements Status {
    /**
     * Number of turns the poison lasts.
     */
    private int duration;
    /**
     * Damage dealt to the actor each turn.
     */
    private int damagePerTurn;
    /**
     * Whether the status is currently active.
     */
    private boolean active;
    /**
     * The actor affected by poison.
     */
    private Actor actor;

    /**
     * Constructor for PoisonStatus.
     *
     * @param actor         the actor affected by poison
     * @param duration      number of turns the effect lasts
     * @param damagePerTurn damage applied each turn
     */
    public PoisonStatus(Actor actor, int duration, int damagePerTurn) {
        this.duration = duration;
        this.damagePerTurn = damagePerTurn;
        this.active = true;
        this.actor = actor;
    }

    /**
     * Applies the poison effect for one turn.
     * <p>
     * Reduces the actor's health and disables the POISON ability when the duration ends.
     * </p>
     *
     * @param entity   the game entity (ignored, effect is applied to actor)
     * @param location the location of the entity
     */
    @Override
    public void tickStatus(GameEntity entity, Location location) {
        if (!active || duration <= 0) return;
        actor.hurt(damagePerTurn);
        System.out.println(actor + " suffers "  + damagePerTurn + " poison damage");

        duration--;
        if (duration <= 0) {
            active = false;
            actor.disableAbility(InflictionStatus.POISON);
        }
    }
    /**
     * Checks if the poison status is still active.
     *
     * @return true if the status is active and duration remains, false otherwise
     */
    @Override
    public boolean isStatusActive() {
        return active && duration > 0;
    }

}
