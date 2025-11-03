package game.weapons;

import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;

/**
 * Class representing an intrinsic weapon called a Claw.
 * This intrinsic weapon deals 75 damage points with a 80% chance
 * to hit the target.
 */
public class Bite extends IntrinsicWeapon {
    /**
     * Constructor for bite weapon of crocodile
     */
    public Bite() {
        super(80, "bites", 75, "Bite");
    }
}
