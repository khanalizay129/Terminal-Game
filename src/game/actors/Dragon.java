package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.attributes.Abilities;
import game.actors.attributes.Statistic;
import game.actors.states.AnimalStates;
import game.actors.states.FireState;
import game.behaviours.AttackBehaviour;
import game.behaviours.FollowBehaviour;
import game.behaviours.ProtectPlayerBehaviour;
import game.behaviours.WanderBehaviour;
import game.capabilities.StatefulAnimal;
import game.weapons.Breath;

public class Dragon extends Animals implements StatefulAnimal {
    private final double TAME_RATE = 0.5;
    private Actor tamer;
    private AnimalStates currentState;

    /**
     * Constructor for all animals.
     *
     */
    public Dragon() {
        super("Dragon", '@', 500);
        this.setIntrinsicWeapon(new Breath());
        this.enableAbility(Abilities.CAN_ATTACK);
        addBehaviour(0, new AttackBehaviour());
        addBehaviour(10, new WanderBehaviour());
        this.currentState = new FireState();
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        display.println("Dragon is in " + currentState.getName());
        currentState.executeEffect(this, map, display);
        currentState = currentState.getNextState();
        return super.playTurn(actions, lastAction, map, display);
    }

    @Override
    public void tameBy(Actor actor) {
        setTamed(true);
        setTamer(actor);
        this.enableAbility(Statistic.TAMED);
        clearBehaviours();
        addBehaviour(0, new ProtectPlayerBehaviour(this));
        addBehaviour(10, new FollowBehaviour(actor));
    }

    public Location getLocation(GameMap map) {
        return map.locationOf(this);
    }

    @Override
    public double getTameProbability() {
        return TAME_RATE;
    }

    @Override
    public Actor getTamer() {
        return tamer;
    }

    @Override
    public boolean getTamed() {
        return this.hasAbility(Statistic.TAMED);
    }

    @Override
    public void setTamer(Actor tamer) {
        this.tamer = tamer;
    }
}
