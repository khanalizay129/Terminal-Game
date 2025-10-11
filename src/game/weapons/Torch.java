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

public class Torch extends PhysicalWeapon  {

    private Flammable flammable;


    public Torch(int damage, String verb, int hitRate, String name, char displayChar) {
        super(damage, verb, hitRate, name, displayChar);
    }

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

