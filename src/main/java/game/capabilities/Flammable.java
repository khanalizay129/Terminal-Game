package game.capabilities;

/**
 * Flammable interface for actors that can be burnt
 */
public interface Flammable {

    /**
     * Applies burning damage to this object.
     *
     * @param damage amount of damage to apply
     */
    void burn(int damage);
}
