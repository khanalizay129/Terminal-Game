package game.grounds;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.weapons.PhysicalWeapon;

import java.util.*;
import java.util.Random;

/**
 * Gives players an item once chest is destroyed by player
 */
public class WeaponChest extends Chest{
    /**
     * Constructor.
     *
     * @param displayChar character to display for this type of terrain
     * @param name        of ground type
     */
    public WeaponChest(char displayChar, String name) {
        super(displayChar, name);
    }

    /**
     * Implemented by subclasses of chest, decides on what action to carry out
     * @param actor player
     * @param location location of chest
     */
    @Override
    protected void chestEffect(Actor actor, Location location) {
        Random random = new Random();

        try {
            if (!PhysicalWeapon.getAllPhysicalWeapons().isEmpty()) {
                List<PhysicalWeapon> weapons = PhysicalWeapon.getAllPhysicalWeapons();
                PhysicalWeapon randomWeapon = weapons.get(random.nextInt(weapons.size()));
                PhysicalWeapon newWeapon = randomWeapon.getClass().getDeclaredConstructor().newInstance();

                actor.addItemToInventory(newWeapon);
                System.out.println("You just got a " + newWeapon + " from the chest!");
            }
        }catch(Exception e){

        }
    }
}
