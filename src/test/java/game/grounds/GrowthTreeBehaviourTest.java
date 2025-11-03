package game.grounds;

import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for GrowthTreeBehaviour.
 */
class GrowthTreeBehaviourTest {

    private GrowthTreeBehaviour growthBehaviour;
    private Tree mockTree;
    private Location mockLocation;
    private GameMap mockMap;

    @BeforeEach
    void setUp() {
        mockTree = mock(Tree.class);
        mockMap = mock(GameMap.class);
        mockLocation = mock(Location.class);
        mockTree.turnCounter = 6; // default multiple of growthRate

        when(mockLocation.map()).thenReturn(mockMap);
    }

    /** Normal case: grows into next stage when chance succeeds */
    @Test
    void testTreeGrowsSuccessfully() {
        growthBehaviour = new GrowthTreeBehaviour(3, 100, WildAppleTree::new);

        String message = growthBehaviour.tick(mockTree, mockLocation);

        verify(mockLocation, atLeastOnce()).setGround(any(WildAppleTree.class));
        assertEquals("", message); // method prints to stdout, returns empty
    }

    /** Edge case: growth rate = 0 (should never grow) */
    @Test
    void testZeroGrowthRateSkipsGrowth() {
        growthBehaviour = new GrowthTreeBehaviour(0, 100, WildAppleTree::new);

        String message = growthBehaviour.tick(mockTree, mockLocation);

        verify(mockLocation, never()).setGround(any());
        assertEquals("", message);
    }

    /** Edge case: random chance fails (growthChance too low) */
    @Test
    void testRandomChancePreventsGrowth() {
        // Make random fail by setting chance < random threshold
        growthBehaviour = new GrowthTreeBehaviour(3, 0, WildAppleTree::new);

        String message = growthBehaviour.tick(mockTree, mockLocation);

        verify(mockLocation, never()).setGround(any());
        assertEquals("", message);
    }

    /** Boundary case: turnCounter not multiple of growthRate, checks growth at non-multiple turn */
    @Test
    void testTurnCounterNotMultipleSkipsGrowth() {
        mockTree.turnCounter = 5;
        growthBehaviour = new GrowthTreeBehaviour(3, 100, WildAppleTree::new);

        String message = growthBehaviour.tick(mockTree, mockLocation);

        verify(mockLocation, never()).setGround(any());
        assertEquals("", message);
    }

    /** Boundary case: nextGrowthTree supplier returns null */
    @Test
    void testNullNextGrowthTreeDoesNotCrash() {
        growthBehaviour = new GrowthTreeBehaviour(3, 100, () -> null);

        String message = growthBehaviour.tick(mockTree, mockLocation);

        verify(mockLocation, never()).setGround(any());
        assertEquals("", message);
    }
}
