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

public class FireState implements AnimalStates {

    private final int MIN_DURATION = 2;
    private final int MAX_DURATION = 5;
    private final float ICE_STATE_RATE = 0.5f;
    private final float WIND_STATE_RATE = 0.75f;
    private static final Random RANDOM = new Random();
    private final int DAMAGE = 5;

    @Override
    public void executeEffect(StatefulAnimal animal, GameMap map, Display display) {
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
                    animal.enableAbility(Abilities.CAN_SHOOT_FIREBALL);
                    display.println(animal + " burns " + target + " for " +
                            DAMAGE + " damage for " + duration + " turns.");
                }
                else if (flammable != null && animal.getTamed() &&
                        !target.hasAbility(Statistic.TAMED) &&
                        !target.equals(animal.getTamer()) &&
                        !target.hasStatus(Burning.class)) {
                    target.addStatus(new Burning(flammable, duration, DAMAGE));
                    animal.enableAbility(Abilities.CAN_SHOOT_FIREBALL);
                    display.println(animal + " burns " + target + " for " +
                            DAMAGE + " damage for " + duration + " turns.");
                }
            }
        }
    }

    @Override
    public AnimalStates getNextState(Actor actor) {
        float rand = RANDOM.nextFloat();
        if (rand < ICE_STATE_RATE) {
            actor.disableAbility(Abilities.CAN_SHOOT_FIREBALL);
            return new IceState();
        }
        else if (rand < WIND_STATE_RATE) {
            actor.disableAbility(Abilities.CAN_SHOOT_FIREBALL);
            return new WindState();
        }
        else return this;
    }

    @Override
    public String getName()
    {
        return "FireState";
    }
}
