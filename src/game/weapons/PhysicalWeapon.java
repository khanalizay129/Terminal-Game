package game.weapons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.actions.AttackAction;

import java.util.Random;

public abstract class PhysicalWeapon extends Item implements Weapon {

    protected int damage;
    protected String verb;
    protected int hitRate;
    protected String name;
    protected char displayChar;


    public PhysicalWeapon(int damage, String verb, int hitRate, String name, char displayChar) {
        super(name, displayChar, true);
        this.damage = damage;
        this.verb = verb;
        this.hitRate = hitRate;
        this.name = name;
    }

    /**
     * This method is used to define how the weapon attacks its target
     * For example, some weapons deals fire damage when the target is attacked.
     * This method can also be used to determine whether the attack lands (e.g.
     * whether the chance to hit is met), the weapon's damage (e.g. Dragonslayer
     * greatsword deals 100 damage to its target), and the weapon's verb (e.g. slashes,
     * pierces, etc.)
     *
     * @param attacker the actor who performed the attack
     * @param target   the actor who is the target of the attack
     * @param map      the map on which the attack was executed
     * @return the description of what the weapon did when the attack was performed
     */


    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        Random rand = new Random();
        if (!(rand.nextInt(100) <= this.hitRate)) {
            return attacker + " misses " + target + ".";
        }
        target.hurt(damage);
        return String.format("%s %s %s for %d damage", attacker, verb, target, damage);

    }

    /**
     * @param otherActor The actor that can be attacked (the target)
     * @param location The location of the target actor
     * @return ActionList containing AttackAction against the target
     */
    public ActionList allowableActions(Actor otherActor, Location location) {
        ActionList actions = new ActionList();

        // The engine automatically prevents self-attack, so we don't need to check here
        // Add attack action with this weapon against the otherActor
        String direction = location.toString();
        actions.add(new AttackAction(otherActor, direction, this));

        return actions;
    }
}
