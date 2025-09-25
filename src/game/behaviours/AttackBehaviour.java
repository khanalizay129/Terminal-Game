package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;

/**
 * AttackBehaviour allows an actor to attack any adjacent target
 * It will scan all adjacent exits and attack the first actor found
 */
public class AttackBehaviour implements Behaviour {

    /**
     * Executes an AttackAction if adjacent actor is found
     *
     * @param attacker actor performing this behaviour
     * @param map map the actor is in
     * @return AttackAction if target found, else return null
     */
    @Override
    public Action generateAction(Actor attacker, GameMap map) {
        Location here = map.locationOf(attacker);

        for (Exit exit : here.getExits()) {
            Location destination = exit.getDestination();

            if (destination.containsAnActor()) {
                Actor target = destination.getActor();
                return new AttackAction(target, exit.getName());
            }
        }

        return null;
    }
}