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

public class ShootFireballBehaviour implements Behaviour {
    private final StatefulAnimal animal;
    private int duration;
    private int damage;

    public ShootFireballBehaviour (StatefulAnimal animal, int duration, int damage) {
        this.animal = animal;
        this.duration = duration;
        this.damage = damage;
    }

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
