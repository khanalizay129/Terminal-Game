package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;
import game.actors.attributes.Statistic;

/**
 * ProtectPlayerBehaviour makes a tamed animal protect its tamer by attacking
 * nearby non-tamed actors excluding its tamer
 */
public class ProtectPlayerBehaviour implements Behaviour {
    private Actor tamer;

    /**
     * Constructor for ProtectPlayerBehaviour.
     *
     * @param tamer actor that the tamed creature will defend
     */
    public ProtectPlayerBehaviour(Actor tamer) {
        this.tamer = tamer;
    }

    /**
     * Checks adjacent exits for other untamed actors,
     * and attacks the first one found.
     *
     * @param actor tamed creature performing the protection
     * @param map game map
     * @return AttackAction if a hostile is adjacent, else return null
     */
    @Override
    public Action generateAction(Actor actor, GameMap map) {
        Location here = map.locationOf(actor);

        for (Exit exit : here.getExits()) {
            Location destination = exit.getDestination();

            if (destination.containsAnActor()) {
                Actor target = destination.getActor();

                if (!target.hasAbility(Statistic.TAMED) && !target.equals(tamer)) {
                    return new AttackAction(target, exit.getName());
                }
            }
        }

        return null;
    }
}
