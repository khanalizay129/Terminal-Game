package game.actors;

import edu.monash.fit2099.engine.actors.Actor;
import game.actors.attributes.Statistic;
import game.behaviours.AttackBehaviour;
import game.behaviours.FollowBehaviour;
import game.behaviours.ProtectPlayerBehaviour;
import game.behaviours.WanderBehaviour;
import game.actors.attributes.Abilities;
import game.weapons.Claw;

/**
 * A Bear is a tameable animal that can attack and wander around and can be tamed.
 * Once tamed, it will follow and protect the player.
 */
public class Bear extends Animals {

    private final double TAME_RATE = 0.5;

    /**
     * Constructs a Bear with starting behaviours and statistics
     * Bear starts with 200 hit points, have claw weapon and can attack and wander around
     */
    public Bear() {
        super("Bear", 'B', 200, 50);
        this.setIntrinsicWeapon(new Claw());
        this.enableAbility(Abilities.CAN_ATTACK);
        setTamed(false);
        addBehaviour(0, new AttackBehaviour());
        addBehaviour(10, new WanderBehaviour());
    }

    /**
     * Gets probability of taming this animal
     * @return probability of taming
     */
    @Override
    public double getTameProbability() {
        return TAME_RATE;
    }

    /**
     * Tames this bear to the specific actor tamer
     * Clear all current behaviours and adds Follow and protect player behaviour.
     *
     * @param actor player who tamed this bear
     */
    @Override
    public void tameBy(Actor actor) {
        setTamed(true);
        this.enableAbility(Statistic.TAMED);
        clearBehaviours();
        addBehaviour(0, new ProtectPlayerBehaviour(this));
        addBehaviour(10, new FollowBehaviour(actor));
    }
}