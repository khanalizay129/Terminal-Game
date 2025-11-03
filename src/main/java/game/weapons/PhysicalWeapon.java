package game.weapons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.actions.AttackAction;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Abstract class defining a physical weapon/
 */
public abstract class PhysicalWeapon extends Item implements Weapon {
    /**
     * Damage done to target
     */
    protected int damage;
    /**
     * Action word describing the actions carried out by weapon
     */
    protected String verb;
    /**
     * Chance of hitting/missing
     */
    protected int hitRate;
    /**
     * Name of weapon
     */
    protected String name;
    /**
     * Display character of weapon
     */
    protected char displayChar;
    private static final List<PhysicalWeapon> allPhysicalWeapons = new ArrayList<>();

    /**
     * Constructor of physical weapon
     * @param damage Damage done to target
     * @param verb Action word describing the actions carried out by weapon
     * @param hitRate Chance of hitting/missing
     * @param name Name of weapon
     * @param displayChar Display character of weapon
     */
    public PhysicalWeapon(int damage, String verb, int hitRate, String name, char displayChar) {
        super(name, displayChar, true);
        this.damage = damage;
        this.verb = verb;
        this.hitRate = hitRate;
        this.name = name;
        allPhysicalWeapons.add(this);
    }

    /**
     * Getter for all physical weapons arraylist
     * @return all physical weapons arraylist
     */
    public static List<PhysicalWeapon> getAllPhysicalWeapons() {
        return allPhysicalWeapons;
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
     * Getter for all physical weapons arraylist
     * @return all physical weapons arraylist
     */
    public static List<PhysicalWeapon> getAllPhysicalWeapons() {
        return allPhysicalWeapons;
    }



}
