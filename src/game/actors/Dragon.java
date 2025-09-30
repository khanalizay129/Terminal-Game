package game.actors;

import edu.monash.fit2099.engine.actors.Actor;
import game.actors.attributes.Abilities;
import game.actors.attributes.Statistic;
import game.behaviours.AttackBehaviour;
import game.behaviours.FollowBehaviour;
import game.behaviours.ProtectPlayerBehaviour;
import game.behaviours.WanderBehaviour;
import game.weapons.Breath;

public class Dragon extends Animals {
    private final double TAME_RATE = 0.7;

    /**
     * Constructor for all animals.
     *
     */
    public Dragon() {
        super("Dragon", 'D', 500);
        this.setIntrinsicWeapon(new Breath());
        this.enableAbility(Abilities.CAN_ATTACK);
        addBehaviour(0, new AttackBehaviour());
        addBehaviour(10, new WanderBehaviour());
    }

    @Override
    public void tameBy(Actor actor) {
        setTamed(true);
        this.enableAbility(Statistic.TAMED);
        clearBehaviours();
        addBehaviour(0, new ProtectPlayerBehaviour(this));
        addBehaviour(10, new FollowBehaviour(actor));
    }

    @Override
    public double getTameProbability() {
        return TAME_RATE;
    }
}
