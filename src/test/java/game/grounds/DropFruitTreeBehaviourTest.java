package game.grounds;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for DropFruitTreeBehaviour.
 * Uses Mockito to simulate tree growth and item dropping without real engine dependencies.
 */
class DropFruitTreeBehaviourTest {

    private DropFruitTreeBehaviour dropFruitBehaviour;
    private Tree mockTree;
    private Location mockLocation;
    private Location mockNearbyLocation;
    private Item mockFruit;

    @BeforeEach
    void setUp() {
        mockTree = mock(Tree.class);
        mockLocation = mock(Location.class);
        mockNearbyLocation = mock(Location.class);
        mockFruit = mock(Item.class);

        mockTree.turnCounter = 6;
    }

    /** Normal case: tree drops fruit successfully */
    @Test
    void testTreeDropsFruitSuccessfully() {
        dropFruitBehaviour = new DropFruitTreeBehaviour(3, () -> mockFruit);

        // Mock surrounding locations (non-empty list)
        when(mockLocation.getNearbyLocations(mockTree.RADIUS))
                .thenReturn(List.of(mockNearbyLocation));

        String message = dropFruitBehaviour.tick(mockTree, mockLocation);

        // Verify an item was added to a nearby location
        verify(mockNearbyLocation, atLeastOnce()).addItem(mockFruit);

        // It should return a non-empty message describing the drop
        assertTrue(message.contains("dropped"));
    }

    /** Edge case: fruitDropRate = 0 → no drops */
    @Test
    void testZeroDropRateSkipsDrop() {
        dropFruitBehaviour = new DropFruitTreeBehaviour(0, () -> mockFruit);

        String message = dropFruitBehaviour.tick(mockTree, mockLocation);

        verify(mockLocation, never()).getNearbyLocations(anyInt());
        assertEquals("", message);
    }


    /** Boundary case: turnCounter not multiple of fruitDropRate, skip drop */
    @Test
    void testTurnCounterNotMultipleSkipsDrop() {
        mockTree.turnCounter = 5;
        dropFruitBehaviour = new DropFruitTreeBehaviour(3, () -> mockFruit);

        String message = dropFruitBehaviour.tick(mockTree, mockLocation);

        verify(mockLocation, never()).getNearbyLocations(anyInt());
        assertEquals("", message);
    }

    /** Boundary case: surroundings list empty, no items dropped */
    @Test
    void testEmptySurroundingsDoesNotDropFruit() {
        dropFruitBehaviour = new DropFruitTreeBehaviour(3, () -> mockFruit);

        when(mockLocation.getNearbyLocations(mockTree.RADIUS)).thenReturn(List.of());

        String message = dropFruitBehaviour.tick(mockTree, mockLocation);

        verify(mockLocation, atLeastOnce()).getNearbyLocations(mockTree.RADIUS);
        verify(mockNearbyLocation, never()).addItem(any());
        assertEquals("", message);
    }

    /** Boundary case: fruit supplier returns null, should not crash */
    @Test
    void testNullFruitSupplierDoesNotCrash() {
        dropFruitBehaviour = new DropFruitTreeBehaviour(3, () -> null);

        when(mockLocation.getNearbyLocations(mockTree.RADIUS))
                .thenReturn(List.of(mockNearbyLocation));

        String message = dropFruitBehaviour.tick(mockTree, mockLocation);

        // Even if fruit is null, should not throw errors
        verify(mockNearbyLocation, never()).addItem(any());
        assertEquals("", message);
    }
}
