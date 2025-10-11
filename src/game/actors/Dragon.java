package game.actors;

import edu.monash.fit2099.engine.actors.Actor;
import game.actors.attributes.Abilities;
import game.actors.attributes.Statistic;
import game.actors.states.FireState;
import game.behaviours.*;
import game.weapons.Breath;

/**
 * A Dragon is a creature that can switch between different states
 * and execute special attacks/effects for different states
 * Dragons start in the FireState, can be tamed, and has both standard and unique
 * behaviours like as shooting fireballs and wandering.
 */
public class Dragon extends Creatures {
    private final int SHOOT_BURN_DURATION = 3;
    private final int SHOOT_DAMAGE = 10;

    /**
     * Constructs a new Dragon with starting attributes, behaviours, and abilities.
     * Dragon starts with 300 hitpoints, have breath weapon and can attack,
     * wander around and shoot fireballs
     * The dragon starts in the FireState
     */
    public Dragon() {
        super("Dragon", '@', 300, 50,0.5f, new FireState());
        this.setIntrinsicWeapon(new Breath());
        this.enableAbility(Abilities.CAN_ATTACK);
        addBehaviour(5, new ShootFireballBehaviour(this, SHOOT_BURN_DURATION, SHOOT_DAMAGE));
        addBehaviour(0, new AttackBehaviour());
        addBehaviour(10, new WanderBehaviour());
    }

    /**
     * Tames this Dragon to the specified tamer
     * Clears all current behaviours and adds Follow and protect player behaviour.
     *
     * @param actor actor who tamed this dragon
     */
    @Override
    public void tameBy(Actor actor) {
        setTamed(true);
        setTamer(actor);
        this.enableAbility(Statistic.TAMED);
        clearBehaviours();
        addBehaviour(0, new ProtectPlayerBehaviour(this));
        addBehaviour(10, new FollowBehaviour(actor));
    }
}
