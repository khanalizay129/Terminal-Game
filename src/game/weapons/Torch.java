package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.attributes.Status;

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
        target.enableAbility(Status.BURN);
        String burnResult = "Burn has been inflicted onto " + target;
        return attackString + burnResult;
    }
}
