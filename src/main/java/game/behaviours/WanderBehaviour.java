package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.ArrayList;
import java.util.Random;

/**
 * WanderBehaviour allows an Actor to wander randomly to a random allowed location.
 * If no possible exits are found, the actor will do nothing.
 *
 * Created by: Riordan D. Alfredo
 * Modified by: David Xu
 */
public class WanderBehaviour implements Behaviour {

    private final Random random = new Random();

    /**
     * If possible, return MoveAction to wander to a random location
     * If no movement is possible, returns null.
     *
     * @param actor the Actor enacting the behaviour
     * @param map the map that actor is currently on
     * @return an Action, or null if no MoveAction is possible
     */
    @Override
    public Action generateAction(Actor actor, GameMap map) {
        Location loc = map.locationOf(actor);
        if (loc == null) {
            return null;
        }

        ArrayList<Action> actions = new ArrayList<>();

        for (Exit exit : map.locationOf(actor).getExits()) {
            Location destination = exit.getDestination();
            if (destination.canActorEnter(actor)) {
                actions.add(exit.getDestination().getMoveAction(actor, "around", exit.getHotKey()));
            }
        }

        if (!actions.isEmpty()) {
            return actions.get(random.nextInt(actions.size()));
        } else {
            return null;
        }
    }
}

