package game.capabilities;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.List;

/**
 * Tameable interface for tameable animals that can be tamed by another Actor
 */
public interface Tameable {

    /**
     * Tames tameable animal by tamer actor
     *
     * @param actor actor who is taming.
     */
    void tameBy(Actor actor);

    /**
     * Sets tamed status of animal.
     *
     * @param tamed true if the object is tamed, else false
     */
    void setTamed(boolean tamed);

    /**
     * Checks tameable object is tamed.
     *
     * @return true if tamed, else false
     */
    boolean getTamed();

    /**
     * Heals tameable object by amount
     * @param amount to increase health by
     */
    void heal(int amount);

    /**
     * Removes specific item from tameable object inventory
     * @param item to remove from inventory
     */
    void removeItemFromInventory(Item item);

    /**
     * Modify tameable object attribute
     * @param attribute attribute to modify
     * @param operation increase, decrease or update attribute
     * @param amount amount to modify by
     */
    void modifyStatsMaximum(BaseAttributes attribute,
                            ActorAttributeOperation operation, int amount);

    /**
     * Remove tameable object from map and
     * return string when tameable object is unconscious
     * @param map current tameable object is in
     * @return String description of being unconscious
     */
    String unconscious(GameMap map);

    /**
     * Checks if tameable object is
     * conscious if health is less than 0
     * @return true if tameable object is conscious, else false
     */
    boolean isConscious();

    /**
     * Called trying to tame tameable object. Returns true if taming succeeds.
     * @return whether the animal is successfully tamed
     */
    boolean attemptTame();

    /**
     * Returns the probability between 0.0 and 1.0 that tameable object can be tamed.
     */
    double getTameProbability();

    /**
     * Get List of items from tameable object inventory
     */
    List<Item> getItemInventory();
}
