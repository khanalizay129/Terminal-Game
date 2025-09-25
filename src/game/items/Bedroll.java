package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.SleepAction;
import game.actors.attributes.Abilities;
import game.capabilities.Sleepable;

import java.util.Random;

/**
 * Bedroll item that allows the actor to sleep and skip turns.
 * Must be dropped before using
 */
public class Bedroll extends Item implements Sleepable {

    private final int MIN_SLEEP = 6;

    private final int MAX_SLEEP = 10;

    /**
     * Constructs a Bedroll.
     *
     * @param name name of the bedroll
     * @param displayChar character used to represent the bedroll
     * @param portable whether the bedroll can be picked up
     */
    public Bedroll(String name, char displayChar, boolean portable)
    {
        super(name, displayChar, portable);
    }

    /**
     * Get random sleep duration between 6 and 10 turns.
     *
     * @return number of turns to sleep
     */
    public int getSleepDuration(){
        return new Random().nextInt(MIN_SLEEP,MAX_SLEEP);
    }

    /**
     * Returns a list of allowable actions if the actor
     * is standing on a dropped Bedroll and has the SLEEP ability.
     *
     * @param actor actor interacting with the bedroll
     * @param location location of the bedroll
     * @return ActionList containing the SleepAction
     */
    @Override
    public ActionList allowableActions(Actor actor, Location location) {
        ActionList actions = new ActionList();
        if (actor.hasAbility(Abilities.SLEEP) && location.getItems().contains(this)) {
            actions.add(new SleepAction(getSleepDuration(), this));
        }
        return actions;
    }

    /**
     * Returns a description of the actor sleeping.
     *
     * @param actor sleeping actor
     * @param sleepDuration duration of the sleep in turns
     * @return status string describing how many more turns to sleep
     */
    @Override
    public String sleepBy(Actor actor, int sleepDuration) {
        return  actor + " is sleeping for " + sleepDuration + " more turns.";
    }
}
