package game.grounds;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.weapons.PhysicalWeapon;
import game.weapons.WeaponRegistry;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Testing for weapon chest type
 */
class WeaponChestTest {

    private WeaponChest chest;
    private Actor mockActor;
    private GameMap mockMap;
    private Location mockLocation;

    /**
     * Set up required for testing
     */
    @BeforeEach
    void setUp() {
        chest = new WeaponChest();
        mockActor = mock(Actor.class);
        mockMap = mock(GameMap.class);
        mockLocation = mock(Location.class);

        when(mockMap.locationOf(mockActor)).thenReturn(mockLocation);
    }


    /**
     * When no weapons are registered, chest returns empty message.
     */
    @Test
    void testChestEmptyRegistry() {
        WeaponRegistry.getWeapons().clear();

        String result = chest.destroyBy(mockActor, mockMap);

        verify(mockActor, never()).addItemToInventory(any());
        verify(mockLocation, never()).setGround(any());
        assertEquals("The chest is empty!", result);
    }

    /**
     * Handles reflection exceptions gracefully.
     */
    @Test
    void testChestHandlesWeaponException() {
        class BrokenWeapon extends PhysicalWeapon {
            public BrokenWeapon() throws Exception {
                super(5, "hits", 100, "Broken Weapon", '?');
                throw new Exception("Weapon fail");
            }
        }

        WeaponRegistry.getWeapons().clear();
        WeaponRegistry.getWeapons().add(BrokenWeapon.class);

        assertDoesNotThrow(() -> {
            String result = chest.destroyBy(mockActor, mockMap);
            verify(mockActor, never()).addItemToInventory(any());
            verify(mockLocation, never()).setGround(any());
            assertEquals("The chest is empty!", result);
        });
    }

    /**
     * Weapon given to player
     */
    @Test
    void testChestGivesWeaponSuccessfully() {
        WeaponRegistry.getWeapons().clear();
        WeaponRegistry.getWeapons().add(WeaponChest.TestWeapon.class);

        String result = chest.destroyBy(mockActor, mockMap);

        verify(mockActor).addItemToInventory(any());
        verify(mockLocation).setGround(any(Dirt.class));
        assertTrue(result.contains("Test Sword"));
    }


}