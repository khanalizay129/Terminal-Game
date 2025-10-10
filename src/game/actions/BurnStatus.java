package game.actions;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.attributes.Abilities;
import game.actors.attributes.InflictionStatus;

public class BurnStatus implements Status {
    private int duration;
    private int damagePerTurn;
    private boolean active;
    private Actor actor;
    private Ground ground;

    public BurnStatus(Actor actor, int duration, int damagePerTurn) {
        this.duration = duration;
        this.damagePerTurn = damagePerTurn;
        this.active = true;
        this.actor = actor;
    }

    public BurnStatus(Ground ground, int duration) {
        this.ground = ground;
        this.duration = duration;
    }

    @Override
    public void tickStatus(GameEntity entity, Location location) {
        if (!active || duration <= 0) return;
        actor.hurt(damagePerTurn);
        System.out.println(actor + " is burned, losing "  + damagePerTurn + " HP");

        duration--;
        if (duration <= 0) {
            active = false;
            actor.disableAbility(InflictionStatus.BURN);
        }
    }

    @Override
    public boolean isStatusActive() {
        return active && duration > 0;
    }


}
