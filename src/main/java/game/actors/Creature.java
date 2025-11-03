package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.attributes.Statistic;
import game.actors.states.AnimalStates;
import game.capabilities.StatefulAnimal;

/**
 * Abstract base class for all stateful creatures, that can switch between
 * multiple states.
 * Handles logic for playturn for all subclasses that extends Creatures class
 */
<<<<<<<< HEAD:src/main/java/game/actors/Creatures.java
public abstract class Creatures extends Animal implements StatefulAnimal {
========
public abstract class Creature extends Animal implements StatefulAnimal {
>>>>>>>> Ass3-REQ3-Alizay:src/main/java/game/actors/Creature.java
    private Actor tamer;
    protected AnimalStates currentState;

    /**
     * Constructor for all stateful creature.
     * Re use super class Animals for most of the initialisation
     * but set the initial state of the creature
     *
     * @param name        name of the creature
     * @param displayChar character display of the creature
     * @param hitPoints   creature starting hit points
     * @param tameRate    probability of taming creature
     * @param currentState initial state of the creature
     */
    public Creature(String name, char displayChar, int hitPoints, int warmth, float tameRate, AnimalStates currentState) {
        super(name, displayChar, hitPoints, warmth, tameRate);
        this.currentState = currentState;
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

    /**
     * Executes creatures states each turn, displaying the current state,
     * executing state effects, then executing normal behaviour, finally
     * updating the creatures state after the turn based on the conditions
     *
     * @param actions    list of possible actions
     * @param lastAction previous action performed
     * @param map        current game map
     * @param display    display to output status/effects
     * @return action chosen for this turn
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        display.println(this + " is in " + currentState.getName());
        currentState.executeEffect(this, map, display);
        Action action = super.playTurn(actions, lastAction, map, display);
        currentState = currentState.getNextState(this);
        return action;
    }

    /**
     * Get this creatures current location on the map.
     *
     * @param map game map to search for creature
     * @return current location of the creature
     */
    @Override
    public Location getLocation(GameMap map) {
        return map.locationOf(this);
    }

    /**
     * Get the actor who tamed this creature
     *
     * @return tamer of this creature, or null if not tamed
     */
    @Override
    public Actor getTamer() {
        return tamer;
    }

    /**
     * Returns if this creature is tamed
     *
     * @return if tamed return true, else false
     */
    @Override
    public boolean getTamed() {
        return this.hasAbility(Statistic.TAMED);
    }

    /**
     * Sets the actor who has tamed this creature.
     *
     * @param tamer actor who tamed this creature
     */
    @Override
    public void setTamer(Actor tamer) {
        this.tamer = tamer;
    }
}
