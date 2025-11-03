package game.effects;

import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.grounds.WolfYewBerryTree;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests for wolf spawn effect
 */
class WolfSpawnEffectTest {

    private WolfSpawnEffect effect;
    private Location spawnerLoc;
    private Location destLoc;

    /**
     * Set up required for testcases
     */
    @BeforeEach
    void setUp() {
        effect = new WolfSpawnEffect();
        spawnerLoc = mock(Location.class);
        destLoc = mock(Location.class);
    }

    /**
     * Normal case, if there’s a valid exit and no actor, a WolfYewBerryTree should be set.
     */
    @Test
    void testSpawnCreatesWolfYewBerryTreeInOneExit() {
        Exit exit = mock(Exit.class);
        when(exit.getDestination()).thenReturn(destLoc);
        when(spawnerLoc.getExits()).thenReturn(List.of(exit));
        when(destLoc.containsAnActor()).thenReturn(false);

        effect.spawnEffect(spawnerLoc);

        //Verify WolfYewBerryTree created
        verify(destLoc).setGround(any(WolfYewBerryTree.class));
    }

    /**
     * Edge case, if there are no exits, nothing happens
     */
    @Test
    void testNoExitsDoesNothing() {
        when(spawnerLoc.getExits()).thenReturn(List.of());

        assertDoesNotThrow(() -> effect.spawnEffect(spawnerLoc));
        verify(spawnerLoc, never()).setGround(any());
    }

    /**
     * Edge case, if the destination contains an actor, tree should not spawn.
     */
    @Test
    void testNoTreeWhenExitHasActor() {
        Exit exit = mock(Exit.class);
        when(exit.getDestination()).thenReturn(destLoc);
        when(spawnerLoc.getExits()).thenReturn(List.of(exit));
        when(destLoc.containsAnActor()).thenReturn(true);

        effect.spawnEffect(spawnerLoc);

        // Tree should not be placed
        verify(destLoc, never()).setGround(any());
    }

    /**
     * Randomly picks one test
     */
    @Test
    void testOneTreeSpawnedAmongMultipleExits() {
        Location dest1 = mock(Location.class);
        Location dest2 = mock(Location.class);
        when(dest1.containsAnActor()).thenReturn(false);
        when(dest2.containsAnActor()).thenReturn(false);

        Exit e1 = mock(Exit.class);
        Exit e2 = mock(Exit.class);
        when(e1.getDestination()).thenReturn(dest1);
        when(e2.getDestination()).thenReturn(dest2);

        when(spawnerLoc.getExits()).thenReturn(List.of(e1, e2));

        effect.spawnEffect(spawnerLoc);

        //Should only replace ground once, on one of the exits
        verify(dest1, atMostOnce()).setGround(any(WolfYewBerryTree.class));
        verify(dest2, atMostOnce()).setGround(any(WolfYewBerryTree.class));
    }


}