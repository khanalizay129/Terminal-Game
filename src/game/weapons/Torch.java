package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.BurnStatus;
import game.actors.attributes.InflictionStatus;
import game.grounds.Dirt;
import game.grounds.Fire;

import java.util.List;
import java.util.Random;

public class Torch extends PhysicalWeapon {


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
        target.addStatus(new BurnStatus(target, 7, 3));
        String burnResult = "Burn has been inflicted onto " + target;
        //Ground around in flames for 5 turns
        List<Location> burnedGround = map.locationOf(attacker).getNearbyLocations(1);
        for (Location location: burnedGround) {
//            map.at(location.x(), location.y()).setGround(new Dirt());
//            Ground ground = map.at(location.x(), location.y()).getGround();
//            ground.addStatus(new BurnStatus(ground, 5));
//            if (!ground.hasStatus(BurnStatus.class)) {
            location.setGround(new Fire(5,5));
            }
//            if (map.getActorAt(location) == attacker && ground.hasStatus(BurnStatus.class)) {
//                attacker.addStatus(new BurnStatus(attacker, 5, 5));
//            }
            return attackString + "\n" + burnResult;
        }


    }

