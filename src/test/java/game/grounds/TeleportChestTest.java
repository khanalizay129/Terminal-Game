package game.grounds;//package edu.monash.fit2099.game;

import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.NumberRange;
import game.actors.Player;
import game.grounds.TeleportChest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

/**
 * Tests for TeleportChest with dynamic map size.
 * Uses mocking and stubbing to handle map ranges safely.
 */
class TeleportChestTest {

    private TeleportChest teleportChest;
    private GameMap mockMap;
    private Location mockStartLocation;
    private Location mockRandomLocation;
    private Player mockPlayer;

    @BeforeEach
    void setUp() {
        teleportChest = new TeleportChest();

        // Mock core components
        mockMap = mock(GameMap.class);
        mockStartLocation = mock(Location.class);
        mockRandomLocation = mock(Location.class);
        mockPlayer = mock(Player.class);

        // Stub actor location
        when(mockMap.locationOf(mockPlayer)).thenReturn(mockStartLocation);

        // Stub range responses so Random has valid bounds
        // Suppose the map is 50x30
        when(mockMap.getXRange()).thenReturn(new NumberRange(0, 50)); // X: 0..49
        when(mockMap.getYRange()).thenReturn(new NumberRange(0, 30)); // Y: 0..29

        // Stub that map.at() always returns our random location
        when(mockMap.at(anyInt(), anyInt())).thenReturn(mockRandomLocation);

        // Ensure random location is unoccupied
        when(mockRandomLocation.containsAnActor()).thenReturn(false);
    }

    /**
     * Test that destroying the chest teleports the actor
     * and replaces the old ground with Dirt.
     */
    @Test
    void testActorTeleportedAndGroundReplaced() {
        teleportChest.destroyBy(mockPlayer, mockMap);

        // Verify ground changed at starting location
        verify(mockStartLocation, times(1)).setGround(Mockito.any(Dirt.class));

        // Verify player moved
        verify(mockMap, times(1)).moveActor(mockPlayer, mockRandomLocation);
    }

    /**
     * Test that if the first random location is occupied,
     * destroyBy retries until it finds a free one.
     */
    @Test
    void testRetryUntilFreeLocationFound() {
        Location occupiedLocation = mock(Location.class);
        Location freeLocation = mock(Location.class);

        when(occupiedLocation.containsAnActor()).thenReturn(true);
        when(freeLocation.containsAnActor()).thenReturn(false);

        // Return occupied first, then free
        when(mockMap.at(anyInt(), anyInt()))
                .thenReturn(occupiedLocation)
                .thenReturn(freeLocation);

        // Use the same valid ranges
        when(mockMap.getXRange()).thenReturn(new NumberRange(0, 10));
        when(mockMap.getYRange()).thenReturn(new NumberRange(0, 5));

        teleportChest.destroyBy(mockPlayer, mockMap);

        // Verify moveActor called with the free location
        verify(mockMap, times(1)).moveActor(mockPlayer, freeLocation);
    }

    /**
     * Test that the returned message includes both destruction and teleportation info.
     */
    @Test
    void testReturnMessageContent() {
        String message = teleportChest.destroyBy(mockPlayer, mockMap);

        assertNotNull(message);
        assertTrue(message.contains("destroyed"),
                "Message should mention destruction.");
        assertTrue(message.contains("teleported"),
                "Message should mention teleportation.");
    }
}
