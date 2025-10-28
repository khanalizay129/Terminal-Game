package game.actors;

import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;

import java.util.TreeMap;

/**
 * Abstract class for all NPCs.
 * Handles behaviour execution for all its subclasses
 */
public abstract class Npcs extends Actor {
    private final TreeMap<Integer, Behaviour> behaviours = new TreeMap<>();

    /**
     * Constructs NPC actor.
     *
     * @param name name of the NPC
     * @param displayChar character to display for this NPC
     * @param hitPoints starting hit points
     */
    public Npcs(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
    }

    /**
     * Executes NPCs behaviours each turn.
     *
     * @param actions list of possible actions
     * @param lastAction previous action performed
     * @param map current game map Npc is in
     * @param display display system
     * @return action this Npc chooses to perform
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        for (Behaviour behaviour : behaviours.values()) {
            Action action = behaviour.generateAction(this, map);
            if (action != null) {
                return action;
            }
        }
        return new DoNothingAction();
    }

    /**
     * Add a behaviour with priority ranking order
     * Lower number means higher priority
     */
    public void addBehaviour(int priority, Behaviour behaviour) {
        behaviours.put(priority, behaviour);
    }
}
