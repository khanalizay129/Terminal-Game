package game.weapons;

import java.util.ArrayList;
import java.util.List;

/**
 * Registry for weapons
 */
public class WeaponRegistry {

    private static final List<Class<? extends PhysicalWeapon>> WEAPON_CLASSES = new ArrayList<>();

    /**
     * Adds a weapon to arraylist
     * @param weaponClass
     */
    public static void register(Class<? extends PhysicalWeapon> weaponClass) {
        WEAPON_CLASSES.add(weaponClass);
    }

    /**
     * Getter for weapon arraylist
     * @return arraylist of weapons
     */
    public static List<Class<? extends PhysicalWeapon>> getWeapons() {
        return WEAPON_CLASSES;
    }
}
