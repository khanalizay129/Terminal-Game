package game.weapons;

import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;

/**
 * Class representing an intrinsic weapon called a Claw.
 * This intrinsic weapon deals 75 damage points with a 80% chance
 * to hit the target.
 */
public class Breath extends IntrinsicWeapon
{

    /**
     * Constructor for Claw.
     */
    public Breath() {
        super(1, "blows breath on", 85, "Breath");
    }
    // damage is 100, just for testing its 1
}
