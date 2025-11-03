package game.weapons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;
import game.capabilities.FrostbiteStatus;
import game.capabilities.PoisonStatus;
import game.actors.attributes.Abilities;
import game.actors.attributes.InflictionStatus;
import game.actors.attributes.WeaponEffect;

import java.util.List;
import java.util.Random;

/**
 * Type of physical weapon/logic for bow
 */
public class Bow extends PhysicalWeapon {
    static {
        WeaponRegistry.register(Bow.class);
    }
    /**
     * Gets nearby locations of up to 3 tiles
     */
    protected final int RADIUS = 3;

    /**
     * Constructor for bow weapon
     * @param damage done to target
     * @param verb actions word describing bow
     * @param hitRate chance of hitting/ missing
     * @param name of weapon
     * @param displayChar display character of weapon
     */
    public Bow(int damage, String verb, int hitRate, String name, char displayChar) {
        super(damage, verb, hitRate, name, displayChar);
        this.enableAbility(Abilities.CAN_COAT);
    }

    /**
     * Logic for attacking
     * @param attacker the actor who performed the attack
     * @param target   the actor who is the target of the attack
     * @param map      the map on which the attack was executed
     * @return String describing the attack
     */
    public String attack(Actor attacker, Actor target, GameMap map) {
        String attackString = "";
        Random rand = new Random();
        if (!(rand.nextInt(100) <= this.hitRate)) {
            attackString = attacker + " misses " + target + ".";
            return attackString;
        }

        else {
            target.hurt(damage);
            attackString = String.format("%s %s %s for %d damage", attacker, verb, target, damage);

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
        } return attackString;
    }

    /**
     * Allowable actions that player can perform
     * @param owner the actor that owns the item
     * @param map the map where the actor is performing the action on
     * @return list of actions
     */
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = new ActionList();
        //add a check within radius of 3 blocks
        List<Location> surroundings = map.locationOf(owner).getNearbyLocations(RADIUS);
        for (Location location : surroundings) {
            if (location.containsAnActor() && location.getActor() != owner) {
                actions.add(new AttackAction(location.getActor(), location.toString(), this));
            }

        } return actions;

    }


}
