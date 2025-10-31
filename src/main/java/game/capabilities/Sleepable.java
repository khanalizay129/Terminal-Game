package game.capabilities;

import edu.monash.fit2099.engine.actors.Actor;

/**
 * Sleepable interface for sleepable object that can be slept on
 */
public interface Sleepable {

    /**
     * Get duration of sleep /number of turns to skip
     *
     * @return sleep duration in turns.
     */
    int getSleepDuration();

    /**
     * Executes sleeping action when Actor sleep on sleepable object.
     *
     * @param actor actor sleeping
     * @param sleepDuration duration of sleeping turns
     * @return string describing the outcome of sleeping
     */
    String sleepBy(Actor actor, int sleepDuration);
}
