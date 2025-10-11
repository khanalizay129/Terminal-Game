package game.actors;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actions.*;
import edu.monash.fit2099.engine.actors.*;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;
import game.actions.TameAction;
import game.actors.attributes.Abilities;
import game.actors.attributes.Statistic;
import game.capabilities.*;

import java.util.List;
import java.util.Random;
import java.util.TreeMap;

/**
 * Abstract base class for tameable animals
 * Handles logic for taming, actions, and behaviour execution for all
 * subclass that extends Animals class
 * Implements Flameable and Freezable as it can be burnt and frozen.
 */
public abstract class Animals extends Actor implements Tameable, Flammable, Freezable {

    private boolean tamed;
    protected float tameRate;

    private final TreeMap<Integer, Behaviour> behaviours = new TreeMap<>();
    private boolean coldResistant = false;

    /**
     * Constructor for all animals.
     *
     * @param name name of the animal
     * @param displayChar character display of animal
     * @param hitPoints starting health points
     */
    public Animals(String name, char displayChar, int hitPoints, int warmth, float tameRate) {
        super(name, displayChar, hitPoints);
        this.addNewStatistic(Statistic.WARMTH, new BaseActorAttribute(warmth));
        this.tameRate = tameRate;
    }

    /**
     * Add a behaviour with priority ranking order
     * Lower number means higher priority
     */
    public void addBehaviour(int priority, Behaviour behaviour) {
        behaviours.put(priority, behaviour);
    }

    /**
     * Clear all behaviours.
     */
    public void clearBehaviours() {
        behaviours.clear();
    }

    /**
     * Deals burn damage to this animal.
     * When called, this animal takes a specific amount of
     * damage and reduce its health by that amount
     *
     * @param damage amount of damage to hurt by
     */
    @Override
    public void burn(int damage) {
        this.hurt(damage);
    }

    /**
     * Freezes this animal, and skips its turn, doing nothing.
     * @param gameEntity entity being frozen
     * @return DoNothingAction to skip turn
     */
    @Override
    public Action freeze(GameEntity gameEntity) {
        return new DoNothingAction();
    }

    /**
     * Returns whether this animal has been tamed.
     *
     * @return true if tamed, else false
     */
    @Override
    public boolean getTamed() {
        return tamed;
    }

    /**
     * Sets the tamed status of this animal.
     *
     * @param tamed true if set as tamed, else false
     */
    @Override
    public void setTamed(boolean tamed) {
        this.tamed = tamed;
    }

    /**
     * Executes animals behaviours each turn.
     *
     * @param actions list of possible actions
     * @param lastAction the previous action performed
     * @param map the current game map animal is in
     * @param display the display system
     * @return action this animal chooses to perform
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        display.println(super.toString());
        display.println("WARMTH: " + this.getAttribute(Statistic.WARMTH));
        Location here = map.locationOf(this);
        if (here == null) {
            return new DoNothingAction();
        }

        tickStatuses(here);

        decreaseWarmth();

        if (this.getAttribute(Statistic.WARMTH) <= 0) {
            display.println(this + " has frozen and died!");
            map.removeActor(this);
            return new DoNothingAction();
        }

        for (Status status : this.statuses()) {
            display.println(this + status.toString());
        }

        if (hasStatus(Freezing.class)){
            display.println(this + " is frozen!");
            return this.freeze(this);
        }

        for (Behaviour behaviour : behaviours.values()) {
            Action action = behaviour.generateAction(this, map);
            if (action != null) {
                return action;
            }
        }
            return new DoNothingAction();
    }

    /**
     * Runs every turn
     * Checks if animal have ability to eat, then allow eating of consumables
     *
     * @param location location of place animal is standing
     */
    @Override
    public void tickStatuses(Location location) {
        super.tickStatuses(location);

        if (this.hasAbility(Abilities.ANIMAL_CAN_EAT)) {
            for (Item item : location.getItems()) {
                if (!item.hasAbility(Abilities.CONSUMABLE)) continue;

                try {
                    item.getClass()
                            .getMethod("consumeBy", Actor.class, GameMap.class)
                            .invoke(item, this, location.map());
                    break;
                } catch (Exception e) {

                }
            }
        }
    }

    /**
     * Decreases warmth level of animal
     */
    public void decreaseWarmth() {
        if (!coldResistant) {
            this.modifyAttribute(Statistic.WARMTH, ActorAttributeOperation.DECREASE, 1);
        }
    }

    /**
     * Setter for cold resistance
     *
     * @param coldResistant Boolean value of clod resistance
     */
    public void setColdResistant(boolean coldResistant) {
        this.coldResistant = coldResistant;
    }


    /**
     * Returns list of allowable actions from another actor against animal.
     *
     * @param otherActor actor interacting with animal
     * @param direction direction of the interaction
     * @param map the game map
     * @return list of available actions
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList();

        if (otherActor.hasAbility(Abilities.CAN_ATTACK) && !this.hasAbility(Statistic.TAMED)) {
            actions.add(new AttackAction(this, direction));
        }
        if (!getTamed()) {
            for (CanTame consumable : otherActor.getItemInventoryAs(CanTame.class)) {
                actions.add(new TameAction(consumable, this));
            }
        }
        return actions;
    }

    /**
     * Specific taming logic that is implemented by each subclass.
     *
     * @param actor the player who tames this animal
     */
    @Override
    public abstract void tameBy(Actor actor);

    /**
     * Using super class method in Animal class for Tameable animals to use
     * Used to heal animals
     * @param amount the health points that the actor receives
     */
    @Override
    public void heal(int amount) {
        super.heal(amount);
    }

    /**
     * Using super class method in Animal class for Tameable animals to use
     * Used to remove items from animals inventory
     * @param item The Item to remove.
     */
    @Override
    public void removeItemFromInventory(Item item) {
        super.removeItemFromInventory(item);
    }

    /**
     * Using super class method in Animal class for Tameable animals to use
     * Used to modify animals attributes
     * @param attributes attribute to modify
     * @param operation increase, decrease or update attribute
     * @param amount amount to modify by
     */
    @Override
    public void modifyStatsMaximum(BaseAttributes attributes,
                                   ActorAttributeOperation operation, int amount) {
        super.modifyStatsMaximum(attributes, operation, amount);
    }

    /**
     * Using super class method in Animal class for Tameable animals to use
     * Used to remove animal from map
     */
    @Override
    public String unconscious(GameMap map) {
        return super.unconscious(map);
    }

    /**
     * Using super class method in Animal class for Tameable animals to use
     * Used to check if animal is conscious
     * @return True if animal health is less than 0, else False
     */
    @Override
    public boolean isConscious() {
        return super.isConscious();
    }

    /**
     * Using super class method in Animal class for Tameable animals to use
     * Used to attempt to tame animal based on its probability of taming rate
     * @return boolean if taming is successful or not
     */
    @Override
    public boolean attemptTame() {
        Random rand = new Random();
        return rand.nextDouble() < tameRate;
    }

    /**
     * Using super class method in Animal class for Tameable animals to use
     * Used to get items from animals inventory and return as a list
     */
    @Override
    public List<Item> getItemInventory() {
        return super.getItemInventory();
    }
}
