package game.actors.states;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.StatefulAnimal;

import java.util.Random;

/**
 * Represents Wind state of a stateful animal
 * In Wind state, the animal blows all adjacent actors backwards by 1 tile,
 * if the space behind the target is available.
 */
public class WindState implements AnimalStates {

    private final float FIRE_STATE_RATE = 0.5f;
    private final float ICE_STATE_RATE = 0.75f;
    private static final Random RANDOM = new Random();

    /**
     * Executes the effect of Wind state
     * Blows all adjacent actors one tile back in the same direction
     * its facing the animal, if the new location available
     *
     * @param animal  animal in the Wind state
     * @param map     current game map
     * @param display display object for output
     */
    @Override
    public void executeEffect(StatefulAnimal animal, GameMap map, Display display) {
        Location here = animal.getLocation(map);

        for (Exit exit : here.getExits()) {
            Location destination = exit.getDestination();

            if (destination.containsAnActor()) {
                Actor target = destination.getActor();
                int xAxisDiff = destination.x() - here.x();
                int yAxisDiff = destination.y() - here.y();
                int newXAxis = destination.x() + xAxisDiff;
                int newYAxis = destination.y() + yAxisDiff;

                if (map.getXRange().contains(newXAxis) && map.getYRange().contains(newYAxis)) {
                    Location newLoc = map.at(newXAxis, newYAxis);

                    if (!newLoc.containsAnActor() && newLoc.canActorEnter(target)) {
                        map.moveActor(target, newLoc);
                        display.println(animal + " blows " + target + " back!");
                    }
                }
            }
        }
    }

    /**
     * Returns next state of the actor, based on fixed conditions.
     *   50% chance to transition to FireState
     *   25% chance to transition to IceState
     *   25% chance to remain in WindState
     *
     * @param actor actor changing states
     * @return next AnimalStates instance
     */
    @Override
    public AnimalStates getNextState(Actor actor) {
        float rand = RANDOM.nextFloat();
        if (rand < FIRE_STATE_RATE) {
            return new FireState();
        } else if (rand < ICE_STATE_RATE) {
            return new IceState();
        } else return this;
    }

    /**
     * Returns name of Wind state.
     *
     * @return string "WindState"
     */
    @Override
    public String getName() {
        return "WindState";
    }
}
