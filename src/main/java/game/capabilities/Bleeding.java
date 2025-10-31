package game.capabilities;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.attributes.InflictionStatus;

/**
 * Logic for an actor bleeding
 */
public class Bleeding implements Status {
    private int duration;
    private final int damagePerTurn;
    private boolean active;
    private Actor actor;

    /**
     * Constructor for bleeding
     * @param actor target
     * @param duration how long attack lasted
     * @param damagePerTurn how much damage done every turn
     */
    public Bleeding(Actor actor, int duration, int damagePerTurn) {
        this.duration = duration;
        this.damagePerTurn = damagePerTurn;
        this.active = true;
        this.actor = actor;
    }

    /**
     * Runs every turn
     * @param entity the entity this status is attached to
     * @param location of actor
     */
    @Override
    public void tickStatus(GameEntity entity, Location location) {
        if (!active || duration <= 0) return;
        actor.hurt(damagePerTurn);
        System.out.println(actor + "bleeds for " + damagePerTurn + " damage");

        duration--;
        if (duration <= 0) {
            active = false;
            actor.disableAbility(InflictionStatus.BLEED);
        }
    }

    /**
     * Actor still alive or not
     * @return boolean value if alive or not
     */
    @Override
    public boolean isStatusActive() {
        return active && duration > 0;
    }

}
