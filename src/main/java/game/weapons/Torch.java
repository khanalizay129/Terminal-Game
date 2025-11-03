package game.weapons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;
import game.actors.attributes.InflictionStatus;
import game.capabilities.Burning;
import game.capabilities.Flammable;
import game.grounds.Fire;

import java.util.List;
import java.util.Random;

/**
 * Physical weapon type/logic for torch weapon.
 */
public class Torch extends PhysicalWeapon  {
    static {
        WeaponRegistry.register(Axe.class);
    }

    private Flammable flammable;

    /**
     * Constructor for torch class
     * @param damage damage done by weapon
     * @param verb Action word describing action carried out
     * @param hitRate Chance of hitting/missing
     * @param name Name of weapon
     * @param displayChar Display character of weapon
     */
    public Torch(int damage, String verb, int hitRate, String name, char displayChar) {
        super(damage, verb, hitRate, name, displayChar);
    }

    /**
     * Logic for attacking with torch
     * @param attacker the actor who performed the attack
     * @param target   the actor who is the target of the attack
     * @param map      the map on which the attack was executed
     * @return String value of weapon and what happened
     */
    public String attack(Actor attacker, Actor target, GameMap map) {
        String attackString = "";
        Random rand = new Random();
        if (!(rand.nextInt(100) <= this.hitRate)) {
            attackString = attacker + " misses " + target + ".";
            return attackString;
        }
        target.hurt(damage);
        attackString = String.format("%s %s %s for %d damage", attacker, verb, target, damage);
        target.enableAbility(InflictionStatus.BURN);
        if (!target.hasStatus(Burning.class)) {
            target.addStatus(new Burning(flammable, 7, 3));
        }
        String burnResult = "Burn has been inflicted onto " + target;
        //Ground around in flames for 5 turns
        List<Location> burnedGround = map.locationOf(attacker).getNearbyLocations(1);
        for (Location location: burnedGround) {
            location.setGround(new Fire(5, 5));
        }
            return attackString + "\n" + burnResult;
        }

    /**
     * Allowable actions that can be done by actor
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

