package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.attributes.Statistic;
import game.actors.states.AnimalStates;
import game.capabilities.StatefulAnimal;

import java.util.TreeMap;

public abstract class Creatures extends Animals implements StatefulAnimal {
    private final TreeMap<Integer, Behaviour> behaviours = new TreeMap<>();
    private Actor tamer;
    protected AnimalStates currentState;

    /**
     * The constructor of the Actor class.
     *
     * @param name        the name of the Actor
     * @param displayChar the character that will represent the Actor in the
     *                    display
     * @param hitPoints   the Actor's starting hit points
     */
    public Creatures(String name, char displayChar, int hitPoints, float tameRate, AnimalStates currentState) {
        super(name, displayChar, hitPoints, tameRate);
        this.currentState = currentState;
    }

    /**
     * Add a behaviour with priority ranking order
     * Lower number means higher priority
     */
    public void addBehaviour(int priority, Behaviour behaviour) {
        behaviours.put(priority, behaviour);
    }

    /**
     * Attach ability/status to the instance
     *
     * @param ability enum
     */
    public void enableAbility(Enum<?> ability) {
        super.enableAbility(ability);
    }

    /**
     * Detach ability from the instance
     *
     * @param ability enum
     */
    public void disableAbility(Enum<?> ability) {
        super.disableAbility(ability);
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display)
    {
        display.println(this + " is in " + currentState.getName());
        currentState.executeEffect(this, map, display);
        currentState = currentState.getNextState(this);
        return super.playTurn(actions, lastAction, map, display);    }

    @Override
    public Location getLocation(GameMap map)
    {
        return map.locationOf(this);
    }

    @Override
    public Actor getTamer()
    {
        return tamer;
    }

    @Override
    public boolean getTamed()
    {
        return this.hasAbility(Statistic.TAMED);
    }

    @Override
    public void setTamer(Actor tamer)
    {
        this.tamer = tamer;
    }
}
