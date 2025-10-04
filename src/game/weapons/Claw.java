package game.weapons;

import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;

/**
 * Class representing an intrinsic weapon called a Claw.
 * This intrinsic weapon deals 75 damage points with a 80% chance
 * to hit the target.
 */
public class Claw extends IntrinsicWeapon
{

    /**
     * Constructor for Claw.
     */
    public Claw() {
        super(1, "claws", 80, "Claw");
    }
    // damage is 75, just for testing its 1
}
