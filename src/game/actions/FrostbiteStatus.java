package game.actions;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.attributes.InflictionStatus;
import game.actors.attributes.Statistic;

import static edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation.DECREASE;

public class FrostbiteStatus implements Status {
    private int duration;
    private int damagePerTurn;
    private boolean active;
    private Actor actor;
//    private Ground ground;

    public FrostbiteStatus(Actor actor, int duration, int damagePerTurn) {
        this.duration = duration;
        this.damagePerTurn = damagePerTurn;
        this.active = true;
        this.actor = actor;
    }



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

    @Override
    public boolean isStatusActive() {
        return active && duration > 0;
    }

}
