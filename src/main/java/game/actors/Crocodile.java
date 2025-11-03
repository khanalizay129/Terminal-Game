package game.actors;

import edu.monash.fit2099.demo.forest.Abilities;
import edu.monash.fit2099.demo.forest.WanderBehaviour;
import edu.monash.fit2099.engine.actors.Actor;
import game.actors.attributes.Statistic;
import game.behaviours.AttackBehaviour;
import game.behaviours.FetchBehaviour;
import game.behaviours.FollowBehaviour;
import game.weapons.Bite;

/**
 * Animal type, extends animal abstract class
 */
public class Crocodile extends Animal{
    /**
     * Constructor for Crocodile actor
     */
    public Crocodile() {
        super("Crocodile", '<', 300, 55, 0.3f);

        this.setIntrinsicWeapon(new Bite());
        this.enableAbility(Abilities.CAN_ATTACK);

        addBehaviour(0, new AttackBehaviour());
        addBehaviour(10, new WanderBehaviour());
    }

    /**
     * Tames this Crocodile to the specific actor tamer
     * Clear all current behaviours and adds Follow behaviour.
     *
     * @param actor actor who tamed this Deer
     */
    @Override
    public void tameBy(Actor actor) {
        setTamed(true);
        this.enableAbility(Statistic.TAMED);
        clearBehaviours();
        addBehaviour(10, new FollowBehaviour(actor));
    }
}
