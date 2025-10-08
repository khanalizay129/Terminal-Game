package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.CollectAction;
import game.actors.attributes.Abilities;
import game.actors.attributes.Statistic;
import game.behaviours.FetchBehaviour;
import game.behaviours.FollowBehaviour;
import game.behaviours.WanderBehaviour;
import game.capabilities.Collectible;

import java.util.ArrayList;
import java.util.List;

/**
 * A Deer is a tameable actor that wanders around
 * Once tamed, it will follow the player and
 * fetch fruit items from the surrounding ground.
 */
public class Deer extends Animals implements Collectible {

    private final double TAME_RATE = 0.8;

    private int counter = 0;

    /**
     * Constructs a Deer actor.
     * Deers start with 50 hit points and start with WanderBehaviour
     */
    public Deer() {
        super("Deer", 'd', 50, 10);
        this.setTamed(false);
        addBehaviour(0, new WanderBehaviour());
    }

    /**
     * Gets probability of taming this animal
     *
     * @return probability of taming
     */
    @Override
    public double getTameProbability() {
        return TAME_RATE;
    }

    /**
     * Tames this Deer to the specific actor tamer
     * Clear all current behaviours and adds Follow and fetch behaviour.
     *
     * @param actor player who tamed this Deer
     */
    @Override
    public void tameBy(Actor actor) {
        setTamed(true);
        this.enableAbility(Statistic.TAMED);
        this.enableAbility(Abilities.CAN_FETCH);
        clearBehaviours();
        addBehaviour(0, new FetchBehaviour(this));
        addBehaviour(10, new FollowBehaviour(actor));
    }

    /**
     * Returns list of allowable actions from another actor against animal.
     *
     * @param otherActor actor interacting with animal
     * @param direction  direction of the interaction
     * @param map the game map
     * @return list of available actions
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);
        if (this.getTamed()) {
            actions.add(new CollectAction(this));
        }
        return actions;
    }

    /**
     * Logic for collecting fruits from animal
     * inventory into actors inventory
     *
     * @param actor actor collecting from animal
     * @return string description of the result
     */
    @Override
    public String collectBy(Actor actor) {
        List<Item> items = new ArrayList<>(this.getItemInventory());

        if (items.isEmpty()) {
            return this + " has no items to give.";
        }

        for (Item item : items) {
            counter++;
            this.removeItemFromInventory(item);
            actor.addItemToInventory(item);
        }
        return actor + " took " + counter + " items from " + this + ".";

    }
}
