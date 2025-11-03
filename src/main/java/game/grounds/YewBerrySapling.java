package game.grounds;

/**
 * Represents a YewBerry Sapling in the game world.
 * This is a young stage of the YewBerry tree. As a subclass of {@link Tree},
 * it inherits the tree's general behaviour such as ticking and fruit-dropping logic,
 * which are managed through the {@link game.behaviours.TreeBehaviour} system.
 */

public class YewBerrySapling extends Tree {

    /**
     * Constructor for a YewBerry Sapling object
     */
    public YewBerrySapling() {
        super('b', "YewBerry Sapling");
    }

}
