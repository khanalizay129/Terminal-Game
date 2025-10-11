package game.behaviours;

import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.NumberRange;
import game.actions.ShootFireballAction;
import game.actors.attributes.Abilities;
import game.actors.attributes.Statistic;
import game.capabilities.Flammable;
import game.capabilities.StatefulAnimal;

/**
 * ShootFireballBehaviour makes a stateful animal shoot a fireball at a target actor
 * anywhere in line of sight.
 * After shooting it will deal damage and if actor does not have burning effect,
 * it will add burning effect for 3 turns to actor
 * Only actors with the CAN_SHOOT_FIREBALL ability can have this behaviour.
 * Tamed creatures cannot target their tamer or other tamed animals.
 */
public class ShootFireballBehaviour implements Behaviour {
    private final StatefulAnimal animal;
    private int duration;
    private int damage;

    /**
     * Constructs a ShootFireballBehaviour for stateful animal.
     *
     * @param animal   stateful animal that will use this behaviour
     * @param duration number of turns the burning effect lasts on the target
     * @param damage   damage dealt to the target
     */
    public ShootFireballBehaviour (StatefulAnimal animal, int duration, int damage) {
        this.animal = animal;
        this.duration = duration;
        this.damage = damage;
    }

    /**
     * Checks if a valid target is found in the same row or column,
     * and not blocked by obstacles.
     *
     * @param actor actor performing the behaviour
     * @param map   game map
     * @return ShootFireballAction if a valid target is found, otherwise null
     */
    @Override
    public Action generateAction(Actor actor, GameMap map) {
        if (!actor.hasAbility(Abilities.CAN_SHOOT_FIREBALL)) {return null;}
        Location here = map.locationOf(actor);

        for (int x : map.getXRange()) {
            for (int y : map.getYRange()) {
                Location potentialTargetLocation = map.at(x, y);
                if (potentialTargetLocation.containsAnActor()) {
                    Actor target = potentialTargetLocation.getActor();

                    if (target == actor) continue;
                    if (animal.getTamed()) {
                        if (target.equals(animal.getTamer()) || target.hasAbility(Statistic.TAMED)) continue;
                    }
                    if (isInLineOfSight(here, potentialTargetLocation, map)) {
                        Flammable flammable = potentialTargetLocation.getActorAs(Flammable.class);
                        if (flammable != null) {
                            return new ShootFireballAction(target, duration, flammable, damage);
                        }
                    }
                }
            }
        }
        return null;
    }

    /**
     * Checks if two locations has a direct line of sight
     * either horizontally or vertically, and not blocked by objects
     *
     * @param here  source location
     * @param there target location
     * @param map   game map
     * @return true if there is a clear line of sight, else false
     */
    private boolean isInLineOfSight(Location here, Location there, GameMap map) {
        if (here.x() == there.x() || here.y() == there.y()) {
            NumberRange xRange = new NumberRange(Math.min(here.x(), there.x()), Math.abs(here.x() - there.x()) + 1);
            NumberRange yRange = new NumberRange(Math.min(here.y(), there.y()), Math.abs(here.y() - there.y()) + 1);
            for (int x : xRange) {
                for (int y : yRange) {
                    if (map.at(x, y).getGround().blocksThrownObjects())
                        return false;
                }
            }
            return true;
        }
        return false;
    }
}
