package game.actions;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.attributes.InflictionStatus;

public class BleedStatus implements Status {
    private int duration;
    private final int damagePerTurn;
    private boolean active;
    private Actor actor;

    public BleedStatus(Actor actor, int duration, int damagePerTurn) {
        this.duration = duration;
        this.damagePerTurn = damagePerTurn;
        this.active = true;
        this.actor = actor;
    }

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

    @Override
    public boolean isStatusActive() {
        return active && duration > 0;
    }

}
