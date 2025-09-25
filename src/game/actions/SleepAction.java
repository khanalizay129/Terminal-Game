package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.capabilities.Sleepable;

/**
 * An action that allows actor to sleep for multiple turns.
 * During sleep the warmth and hydration attribute do not decrease.
 */
public class SleepAction extends Action {

    private int sleepTurn;

    private Sleepable sleepable;

    /**
     * Constructs a SleepAction.
     *
     * @param sleepTurn number of turns the actor should sleep for
     * @param sleepable sleepable object doing the sleep action
     */
    public SleepAction(int sleepTurn, Sleepable sleepable) {
        this.sleepable = sleepable;
        this.sleepTurn = sleepTurn;
    }

    /**
     * Executes the sleep action for a single turn and decrement the total sleep turns.
     *
     * @param actor actor performing the sleep action
     * @param map game map actor is in
     * @return string description of the result
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        sleepTurn--;
        return sleepable.sleepBy(actor, sleepTurn);
    }

    /**
     * Provides description of this action in the menu.
     *
     * @param actor actor performing the action
     * @return string for menu description
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor.toString() + " sleeps for " +
                sleepTurn + " turns";
    }

    /**
     * Returns this action again if there are still turns left to sleep.
     *
     * @return this action, if there are still turns
     * left to sleep, else return null
     */
    @Override
    public Action getNextAction() {
        if (sleepTurn > 0) {
            return this;
        }
        return null;
    }
}
