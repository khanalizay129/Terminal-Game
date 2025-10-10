package game.actors;

import edu.monash.fit2099.engine.actors.Actor;
import game.actors.attributes.Abilities;
import game.actors.attributes.Statistic;
import game.actors.states.FireState;
import game.behaviours.*;
import game.weapons.Breath;

public class Dragon extends Creatures
{
    private final int SHOOT_BURN_DURATION = 3;
    private final int SHOOT_DAMAGE = 1; //real dmg 10

    /**
     * Constructor for all animals.
     */
    public Dragon()
    {
        super("Dragon", '@', 300, 0.5f, new FireState());
        this.setIntrinsicWeapon(new Breath());
        this.enableAbility(Abilities.CAN_ATTACK);
        addBehaviour(5, new ShootFireballBehaviour(this, SHOOT_BURN_DURATION, SHOOT_DAMAGE));
        addBehaviour(0, new AttackBehaviour());
        addBehaviour(10, new WanderBehaviour());
    }

    @Override
    public void tameBy(Actor actor)
    {
        setTamed(true);
        setTamer(actor);
        this.enableAbility(Statistic.TAMED);
        clearBehaviours();
        addBehaviour(0, new ProtectPlayerBehaviour(this));
        addBehaviour(10, new FollowBehaviour(actor));
    }
}
