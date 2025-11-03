package game.grounds;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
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
     */
    public WeaponChest() {
        super('$', "WeaponChest");
    }

    /**
     * Implemented by subclasses of chest, decides on what action to carry out
     * @param actor player
     * @param map location of chest
     */
    @Override
    public String destroyBy(Actor actor, GameMap map) {
        Random random = new Random();

        try {
            if (!PhysicalWeapon.getAllPhysicalWeapons().isEmpty()) {
                List<PhysicalWeapon> weapons = PhysicalWeapon.getAllPhysicalWeapons();
                PhysicalWeapon randomWeapon = weapons.get(random.nextInt(weapons.size()));
                PhysicalWeapon newWeapon = randomWeapon.getClass().getDeclaredConstructor().newInstance();

                actor.addItemToInventory(newWeapon);
                return "You just got a " + newWeapon + " from the chest!";
            }
        }catch(Exception e){

        }

        return "The chest is empty!";
    }
}
