package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.weapons.PhysicalWeapon;

/**
 * Class representing an action to attack Note that the attacker must have a
 * weapon, e.g., an intrinsic weapon or a weapon item. Otherwise, the execute
 * method will throw an error.
 *
 * @author Adrian Kristanto
 */
public class AttackAction extends Action {

    /**
     * The Actor that is to be attacked
     */
    private Actor target;

    /**
     * The direction of incoming attack.
     */
    private String direction;

    /**
     * Weapon used for the attack
     */
    private Weapon weapon;

    /**
     * Constructor an AttackAction using the actor's intrinsic weapon.
     *
     * @param target the actor to attack
     * @param direction the direction where the attack should be performed (only
     * used for display purposes)
     */
    public AttackAction(Actor target, String direction) {
        this.target = target;
        this.direction = direction;
        this.weapon = null;
    }

    /**
     * Constructor an AttackAction using the actor's intrinsic weapon.
     *
     * @param target the actor to attack
     * @param direction the direction where the attack should be performed (only
     * used for display purposes)
     * @param weapon physical weapon used to attack
     */
    public AttackAction(Actor target, String direction, PhysicalWeapon weapon) {
        this.target= target;
        this.direction = direction;
        this.weapon = weapon;
    }

    /**
     * Executes attack action using specific or intrinsic weapon.
     * If target becomes unconscious, call unconscious method.
     *
     * @param actor Actor performing the attack
     * @param map GameMap the actor is in
     * @return result of performing the Action
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        if (weapon == null) {
            weapon = actor.getIntrinsicWeapon();
        }
        String result = weapon.attack(actor, target, map);
        if (!target.isConscious()) {
            result += "\n" + target.unconscious(actor, map);
        }

        return result;
    }

    /**
     * Returns description of this action to show in menu.
     *
     * @param actor Actor performing the action
     * @return a string description of the attack
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " attacks " + target + " at " + direction +
                " with " + (weapon != null ? weapon : "Intrinsic Weapon");
    }
}
