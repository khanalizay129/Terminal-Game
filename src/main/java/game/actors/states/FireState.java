package game.actors.states;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.attributes.Abilities;
import game.actors.attributes.Statistic;
import game.capabilities.Burning;
import game.capabilities.Flammable;
import game.capabilities.StatefulAnimal;

import java.util.Random;

/**
 * Represents Fire state of a stateful animal
 * In fire state, the animal gains the ability to shoot fireballs and burn
 * all flammable actors at adjacent locations. The burning effect deals
 * damage over random range of 2-7.
 */
public class FireState implements AnimalStates {

    private final int MIN_DURATION = 2;
    private final int MAX_DURATION = 7;
    private final float ICE_STATE_RATE = 0.5f;
    private final float WIND_STATE_RATE = 0.75f;
    private final int DAMAGE = 20;

    private static final Random RANDOM = new Random();

    /**
     * Executes the effect of Fire state.
     * This enables the ability to shoot fireballs and burns all flammable actors
     * in adjacent locations.
     * If tamed, the animal will not attack other tamed animals and its tamer
     *
     * @param animal animal in the Fire state
     * @param map    current game map
     * @param display display system for output
     */
    @Override
    public void executeEffect(StatefulAnimal animal, GameMap map, Display display) {
        animal.enableAbility(Abilities.CAN_SHOOT_FIREBALL);
        Location here = animal.getLocation(map);
        Random rand = new Random();
        int duration = rand.nextInt(MIN_DURATION,MAX_DURATION);

        for (Exit exit : here.getExits()) {
            Location destination = exit.getDestination();

            if (destination.containsAnActor()) {
                Flammable flammable = destination.getActorAs(Flammable.class);
                Actor target = destination.getActor();

                if (flammable != null && !animal.getTamed() &&
                        !target.hasStatus(Burning.class)) {
                    target.addStatus(new Burning(flammable, duration, DAMAGE));
                    display.println(animal + " burns " + target + " for " +
                            DAMAGE + " damage for " + duration + " turns.");
                } else if (flammable != null && animal.getTamed() &&
                        !target.hasAbility(Statistic.TAMED) &&
                        !target.equals(animal.getTamer()) &&
                        !target.hasStatus(Burning.class)) {
                    target.addStatus(new Burning(flammable, duration, DAMAGE));
                    display.println(animal + " burns " + target + " for " +
                            DAMAGE + " damage for " + duration + " turns.");
                }
            }
        }
    }

    /**
     * Returns next state of the actor based on fixed condition.
     *   50% chance to transition to IceState
     *   25% chance to transition to WindState
     *   25% chance to remain in FireState
     *   Once the state changes from fire state, actor will no longer
     *   be able to shoot fireballs
     *
     * @param actor actor changing states
     * @return next AnimalStates instance
     */
    @Override
    public AnimalStates getNextState(Actor actor) {
        float rand = RANDOM.nextFloat();

        if (rand < ICE_STATE_RATE) {
            actor.disableAbility(Abilities.CAN_SHOOT_FIREBALL);
            return new IceState();
        } else if (rand < WIND_STATE_RATE) {
            actor.disableAbility(Abilities.CAN_SHOOT_FIREBALL);
            return new WindState();
        } else return this;
    }

    /**
     * Returns name of Fire state.
     *
     * @return string "FireState"
     */
    @Override
    public String getName() {
        return "FireState";
    }
}
