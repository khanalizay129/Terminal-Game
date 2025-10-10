package game.actors;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.displays.Menu;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.attributes.Abilities;
import game.capabilities.Flammable;
import game.capabilities.Freezable;
import game.capabilities.Freezing;
import game.items.Bedroll;
import game.items.TeleCube;
import game.weapons.BareFist;
import game.actors.attributes.Statistic;
import game.items.Bottle;

/**
 * Player is the character controlled by the player.
 * Tracking hydration, warmth, and sleep status attributes
 * and manages actions each turn including sleeping and drinking.
 */
public class Player extends Actor implements Freezable, Flammable {

    private final int DECREASE_LEVEL = 1;

    private final int STARTING_HYDRATION = 20;

    private final int STARTING_WARMTH = 30;


    /**
     * Constructs the player with starting items and statistics
     *
     * @param name        name to call the player in the UI
     * @param displayChar character to represent the player in the UI
     * @param hitPoints   players starting number of hitpoints
     */
    public Player(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        this.setIntrinsicWeapon(new BareFist());
        this.addNewStatistic(Statistic.HYDRATION, new BaseActorAttribute(STARTING_HYDRATION));
        this.addNewStatistic(Statistic.WARMTH, new BaseActorAttribute(STARTING_WARMTH));
        this.addItemToInventory(new Bedroll("Bedroll", '=', true));
        this.addItemToInventory(new Bottle("Bottle", 'o', true));
        this.enableAbility(Abilities.SLEEP);
        this.enableAbility(Abilities.CAN_ATTACK);

        this.addItemToInventory(new TeleCube("TeleCube", '□', true));
    }

    /**
     * Check if the player is conscious due to dehydration or freezing.
     *
     * @return true if hydration or warmth is less than or equal to 0
     */
    public Action isPlayerConscious(Display display, GameMap map) {
        if (this.getAttribute(Statistic.HYDRATION) <= 0 ||
                this.getAttribute(Statistic.WARMTH) <= 0) {
            display.println(this.unconscious(map));
            return new DoNothingAction();
        }
        return null;
    }

    /**
     * Decreases hydration and warmth by 1 unless the player is sleeping
     *
     * @param lastAction last action performed
     */
    public void decreaseAttributes(Action lastAction) {
        if (lastAction.getNextAction() == null) {
            this.modifyAttribute(Statistic.HYDRATION,
                    ActorAttributeOperation.DECREASE, DECREASE_LEVEL);
            this.modifyAttribute(Statistic.WARMTH,
                    ActorAttributeOperation.DECREASE, DECREASE_LEVEL);
        }
    }

    /**
     * Get all actions from the ground under the player
     * that he can execute to the action list.
     *
     * @param actions players available actions
     * @param map     current game map
     */
    public void getLocationItems(ActionList actions, GameMap map) {
        Location here = map.locationOf(this);
        for (Item item : here.getItems()) {
            actions.add(item.allowableActions(this, here));
        }
    }

    /**
     * Returns toString of current status of the player
     *
     * @return hydration and warmth values included
     */
    public String statusString() {
        return super.toString() + "\nHYDRATION: " + this.getAttribute(Statistic.HYDRATION) +
                "\nWARMTH: " + this.getAttribute(Statistic.WARMTH);
    }

    /**
     * Executes player actions each turn.
     *
     * @param actions    list of possible actions
     * @param lastAction the previous action performed
     * @param map        the current game map player is in
     * @param display    the display system
     * @return action this player chooses to perform
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        Action unconscious = isPlayerConscious(display, map);
        if (unconscious != null) {
            return unconscious;
        }

        for (Status status : this.statuses()) {
            display.println(this + status.toString());
        }
        display.println(this.statusString());


        if (this.hasStatus(Freezing.class)){
            display.println(this + " is frozen!");
            return this.freeze(this);
        }

        decreaseAttributes(lastAction);

        getLocationItems(actions, map);

        // Handle multi-turn Actions
        if (lastAction.getNextAction() != null) {
            return lastAction.getNextAction();
        }

        // return/print the console menu
        Menu menu = new Menu(actions);
        return menu.showMenu(this, display);
    }

    /**
     * Deals burn damage to this player.
     *
     * @param damage amount of damage to burn
     */
    @Override
    public void burn(int damage) {
        this.hurt(damage);
    }

    /**
     * Freezes this player, do nothing action for the current turn.
     * Returns a DoNothingAction,
     * so that the player is unable to do anything while frozen.
     *
     * @param gameEntity entity being frozen
     * @return Action representing the freeze effect
     */
    @Override
    public Action freeze(GameEntity gameEntity) {
        return new DoNothingAction();
    }
}