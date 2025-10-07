package game.actors;

import edu.monash.fit2099.engine.actors.Actor;
import game.actors.attributes.Statistic;
import game.behaviours.AttackBehaviour;
import game.behaviours.FollowBehaviour;
import game.behaviours.ProtectPlayerBehaviour;
import game.behaviours.WanderBehaviour;
import game.actors.attributes.Abilities;
import game.weapons.Fangs;

/**
 * A Wolf is a tameable animal that can attack and wander around and can be tamed
 * Once tamed, it will protect and follow the player.
 */
public class Wolf extends Animals {

    private final double TAME_RATE = 0.7;

    /**
     * Constructs a Wolf with starting behaviours and statistics
     * Wolf starts with 100 hit points, have fangs weapon and can attack and wander around
     */
    public Wolf() {
        super("Wolf", 'e', 100, 25);
        this.setIntrinsicWeapon(new Fangs());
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
     * Tames this wolf to the specific actor tamer
     * Clear all current behaviours and adds Follow and protect player behaviour.
     *
     * @param actor player who tamed this wolf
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
