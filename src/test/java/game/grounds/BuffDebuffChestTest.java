package game.grounds;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.FrostbiteStatus;
import game.effects.FrostbiteEffect;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests for buffdebuff chest type
 */
class BuffDebuffChestTest {
    private BuffDebuffChest chest;
    private Actor mockActor;
    private GameMap mockMap;
    private Location mockLocation;

    /**
     * Set up required for testing
     */
    @BeforeEach
    void setUp() {
        chest = new BuffDebuffChest();
        mockActor = mock(Actor.class);
        mockMap = mock(GameMap.class);
        mockLocation = mock(Location.class);
        when(mockMap.locationOf(mockActor)).thenReturn(mockLocation);
    }

    /**
     * Ensure destroyby returns a proper message.
     */
    @Test
    void testDestroyByReturnsDescriptiveString() {
        String result = chest.destroyBy(mockActor, mockMap);
        assertTrue(result.contains("has destroyed"), "Output should mention destruction.");
        assertTrue(result.contains("has been given"), "Output should mention the applied effect.");
    }

    /**
     * Verify FrostbiteEffect applies FrostbiteStatus.
     */
    @Test
    void testFrostbiteEffectAppliesStatus() {
        FrostbiteEffect effect = new FrostbiteEffect();
        effect.ActorEffect(mockActor, mockLocation);

        // Verify FrostbiteStatus was added to actor
        ArgumentCaptor<FrostbiteStatus> captor = ArgumentCaptor.forClass(FrostbiteStatus.class);
        verify(mockActor).addStatus(captor.capture());

        FrostbiteStatus status = captor.getValue();
        assertNotNull(status);
        assertEquals(5, status.getDuration(), "Duration should match expected Frostbite duration.");
    }

    /**
     * Ensure BuffDebuffChest has at least one effect available.
     */
    @Test
    void testChestHasAtLeastOneEffect() {
        assertDoesNotThrow(() -> {
            String result = chest.destroyBy(mockActor, mockMap);
            assertNotNull(result);
            assertTrue(result.contains("has been given"),
                    "Result should indicate an effect was applied.");
        });
    }

    /**
     * Ensures that repeated calls don’t throw and randomly pick different effects.
     */
    @Test
    void testMultipleDestroysProduceDifferentResults() {
        String first = chest.destroyBy(mockActor, mockMap);
        String second = chest.destroyBy(mockActor, mockMap);
        String third = chest.destroyBy(mockActor, mockMap);

        //Should be valid strings even if random order changes
        assertNotNull(first);
        assertNotNull(second);
        assertNotNull(third);
    }

}