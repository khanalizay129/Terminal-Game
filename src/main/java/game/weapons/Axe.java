package game.weapons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;
import game.capabilities.Bleeding;
import game.capabilities.FrostbiteStatus;
import game.capabilities.PoisonStatus;
import game.actors.attributes.Abilities;
import game.actors.attributes.InflictionStatus;
import game.actors.attributes.WeaponEffect;

import java.util.List;
import java.util.Random;

/**
 * Physical weapon type/has logic for Axe weapon.
 */
public class Axe extends PhysicalWeapon {
    static {
        WeaponRegistry.register(Axe.class);
    }
    private double bleedRate;

    /**
     * Constructor for Axe class
     * @param damage damage done to the target
     * @param verb action word describing what was done
     * @param hitRate chance of hitting/missing
     * @param name of weapon
     * @param displayChar character the axe is displayed as
     */
    public Axe(int damage, String verb, int hitRate, String name, char displayChar) {
        super(damage, verb, hitRate, name, displayChar);
        this.bleedRate = 50;
        this.enableAbility(Abilities.CAN_COAT);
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
        String attackString = "";
        Random rand = new Random();
        if (!(rand.nextInt(100) <= this.hitRate)) {
            attackString = attacker + " misses " + target + ".";
            return attackString;
        }
        target.hurt(damage);
        attackString = String.format("%s %s %s for %d damage", attacker, verb, target, damage);

        //if weapon is coated
        if (this.hasAbility(WeaponEffect.CAN_POISON)) {
            target.enableAbility(InflictionStatus.POISON);
            target.addStatus(new PoisonStatus(target, 5, 4));
            System.out.println(target + " is poisoned by yew berry coating");
        }
        if (this.hasAbility(WeaponEffect.CAN_FROSTBITE)) {
            //add check to not affect animals FROM TUNDRA/ with COLD RESISTANCE
            if (!target.hasAbility(Abilities.COLD_RESISTANT)) {
            target.enableAbility(InflictionStatus.FROSTBITE);
            target.addStatus(new FrostbiteStatus(target, 3, 1));
            System.out.println(target + " is affected by Frostbite from the snow.");
        }
            System.out.println(target + " is immune to Frostbite.");

        }

        String bleedResult = "";
        Random random = new Random();
        if (!(random.nextInt(100) >= this.bleedRate)) {
            target.enableAbility(InflictionStatus.BLEED);
            target.addStatus(new Bleeding(target, 2, 10));
            bleedResult =  "Bleed has been inflicted onto " + target;
            return attackString + "\n" + bleedResult;

        }
        bleedResult =  "Bleed has not been inflicted onto "  + target;
        return attackString + "\n" + bleedResult;
    }

    /**
     * List of actions allowed by actor to do
     * @param owner the actor that owns the item
     * @param map the map where the actor is performing the action on
     * @return list of actions
     */
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = new ActionList();
        List<Location> locations = map.locationOf(owner).getNearbyLocations(1);
        for (Location location : locations) {
            if ((location.containsAnActor()) && (location.getActor() != owner)) {
                Actor otherActor = location.getActor();
                actions.add(new AttackAction(otherActor, location.toString(), this));
            }
        }
            return actions;
    }


}
