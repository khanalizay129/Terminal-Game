package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.capabilities.Burning;
import game.capabilities.Flammable;

public class ShootFireballAction extends Action {
    private Actor target;
    private int damage;
    private int duration;

    private Flammable flammable;

    public ShootFireballAction(Actor target, int duration, Flammable flammable, int damage) {
        this.target = target;
        this.duration = duration;
        this.flammable = flammable;
        this.damage = damage;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        target.hurt(damage);
        if (!target.hasStatus(Burning.class)) {
            target.addStatus(new Burning(flammable, duration, damage));
        }
        return actor + " shoots a fireball at " + target + " for " + damage + " damage!";
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " shoots at " + target;
    }
}
