package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.attributes.Status;
import java.util.Random;

public class Axe extends PhysicalWeapon {

    private double bleedRate;

    public Axe(int damage, String verb, int hitRate, String name, char displayChar) {
        super(damage, verb, hitRate, name, displayChar);
        this.bleedRate = 50;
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
        String attackString = super.attack(attacker, target, map);
        String bleedResult = "";
        Random random = new Random();
        if (!(random.nextInt(100) >= this.bleedRate)) {
            target.enableAbility(Status.BLEED);
            bleedResult =  "Bleed has been inflicted onto " + target;
            return attackString + "\n" + bleedResult;

        }
        bleedResult =  "Bleed has not been inflicted onto "  + target;
        return attackString + "\n" + bleedResult;
    }
}
