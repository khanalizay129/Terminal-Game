package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.capabilities.Burning;
import game.capabilities.Flammable;

/**
 * An action that allows actor to shoot a fireball at a target, dealing
 * damage and applying a burning effect for a specific duration.
 * The target takes damage and if not currently burning, it will get a
 * Burning status that deal additional damage overtime.
 */
public class ShootFireballAction extends Action {
    private Actor target;
    private int damage;
    private int duration;
    private Flammable flammable;

    /**
     * Constructs a ShootFireballAction.
     *
     * @param target    actor that will be shot at
     * @param duration  number of turns the burning status will last for
     * @param flammable flammable object used for burning
     * @param damage    fireball damage
     */
    public ShootFireballAction(Actor target, int duration, Flammable flammable, int damage) {
        this.target = target;
        this.duration = duration;
        this.flammable = flammable;
        this.damage = damage;
    }

    /**
     * Executes on the target fireball attack and deals damage and
     * applies burning effect if not already burning,
     *
     * @param actor actor performing the action
     * @param map   game map the action is in
     * @return string description of the result
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        target.hurt(damage);
        if (!target.hasStatus(Burning.class)) {
            target.addStatus(new Burning(flammable, duration, damage));
        }

        return actor + " shoots a fireball at " + target + " for " + damage + " damage!";
    }

    /**
     * Return a menu description of this action.
     *
     * @param actor actor performing the action
     * @return string for menu description
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " shoots at " + target;
    }
}
