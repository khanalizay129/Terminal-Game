package game.actors.states;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.attributes.Statistic;
import game.capabilities.*;

import java.util.Random;

public class IceState implements AnimalStates {

    private final int MIN_DURATION = 2;
    private final int MAX_DURATION = 10;
    private final float WIND_STATE_RATE = 0.5f;
    private final float FIRE_STATE_RATE = 0.75f;
    private static final Random RANDOM = new Random();


    @Override
    public void executeEffect(StatefulAnimal animal, GameMap map, Display display) {
        Location here = animal.getLocation(map);
        Random rand = new Random();
        int duration = rand.nextInt(MIN_DURATION,MAX_DURATION);

        for (Exit exit : here.getExits()) {
            Location destination = exit.getDestination();

            if (destination.containsAnActor()) {
                Freezable freezable = destination.getActorAs(Freezable.class);
                Actor target = destination.getActor();

                if (freezable != null && !animal.getTamed() &&
                        !target.hasStatus(Freezing.class)) {
                    target.addStatus(new Freezing(freezable, duration));
                    freezable.freeze(target);
                    display.println(animal + " freezes " + target + " for " + duration + " turns.");
                }
                else if (freezable != null && animal.getTamed() &&
                        !target.hasAbility(Statistic.TAMED) &&
                        !target.equals(animal.getTamer()) &&
                        !target.hasStatus(Freezing.class)) {
                    target.addStatus(new Freezing(freezable, duration));
                    freezable.freeze(target);
                    display.println(animal + " freezes " + target + " for " + duration + " turns.");
                }
            }
        }
    }

    @Override
    public AnimalStates getNextState(Actor actor) {
        float rand = RANDOM.nextFloat();
        if (rand < WIND_STATE_RATE) {return new WindState();}
        else if (rand < FIRE_STATE_RATE) {return new FireState();}
        else return this;
    }

    @Override
    public String getName()
    {
        return "IceState";
    }
}
