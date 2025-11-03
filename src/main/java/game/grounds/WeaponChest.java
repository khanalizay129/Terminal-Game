package game.grounds;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.weapons.PhysicalWeapon;
import game.weapons.WeaponRegistry;

import java.util.*;
import java.util.Random;
import java.util.function.Supplier;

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
        Location location = map.locationOf(actor);

        List<Supplier<PhysicalWeapon>> weaponClasses = WeaponRegistry.getWeapons();

        if (weaponClasses.isEmpty()) {
            return "The chest is empty!";
        }

        try {
            //Pick a random weapon from the list
            Supplier<PhysicalWeapon> weaponClass = weaponClasses.get(random.nextInt(weaponClasses.size()));

            PhysicalWeapon newWeapon = weaponClass.get();

            actor.addItemToInventory(newWeapon);
            location.setGround(new Dirt());

            return "You just got a " + newWeapon + " from the chest!";
        } catch (Exception e) {
            location.setGround(new Dirt());
            return "The chest is empty!";
        }
    }

    /**
     * For testing purposes, creates a test weapon
     */
    static class TestWeapon extends PhysicalWeapon {
        public TestWeapon() {
            super(10, "slashes", 80, "Test Sword", '!');
            System.out.println("TestWeapon instantiated");
        }
    }
}
