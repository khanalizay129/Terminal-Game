package game.weapons;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

/**
 * Registry for weapons
 */
public class WeaponRegistry {

    private static final List<Supplier<PhysicalWeapon>> WEAPON_FACTORIES = new ArrayList<>();

    /**
     * Static initializer of weapons
     * Registers all weapons with params
     */
    static {
        //Register weapons with their parameters
        WEAPON_FACTORIES.add(() -> new Axe(20, "slashes", 90, "Axe", 'p'));
        WEAPON_FACTORIES.add(() -> new Bow(20, "shoots", 90, "Bow", 'c'));
        WEAPON_FACTORIES.add(() -> new Torch(20,"hits",90,"Torch",'y'));
    }

    /**
     * Getter for weapons list
     * @return weapons list
     */
    public static List<Supplier<PhysicalWeapon>> getWeapons() {
        return WEAPON_FACTORIES;
    }

    /**
     * Adds a new weapon into the list
     * @param supplier list of weapons
     */
    public static void register(Supplier<PhysicalWeapon> supplier) {
        WEAPON_FACTORIES.add(supplier);
    }
}