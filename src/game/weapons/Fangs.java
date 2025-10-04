package game.weapons;

import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;

/**
 * Class representing an intrinsic weapon called a Fangs.
 * This intrinsic weapon deals 50 damage points with a 50% chance
 * to hit the target.
 */
public class Fangs extends IntrinsicWeapon
{

    /**
     * Constructor for Fangs.
     */
    public Fangs() {
        super(1, "bites", 50, "Fangs");
    }
    // damage is 50, just for testing its 1
}
