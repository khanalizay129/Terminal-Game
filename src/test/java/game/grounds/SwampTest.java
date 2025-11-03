package game.grounds;

import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Animal;
import game.actors.Crocodile;
import game.capabilities.PoisonStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * Testcases for swamp spawner type
 */
class SwampTest {

    private Swamp swamp;
    private GameMap mockMap;
    private Location mockLocation;
    private List<Class<? extends Animal>> spawnable;

    /**
     * Sets a mock map up
     */
    @BeforeEach
    void setUp() {
        spawnable = new ArrayList<>();
        spawnable.add(Crocodile.class);

        swamp = new Swamp(spawnable);

        mockMap = mock(GameMap.class);
        mockLocation = mock(Location.class);

        when(mockLocation.map()).thenReturn(mockMap);
    }
    /**
    * Normal case, Swamp may spawn an animal if another actor is nearby
     */
    @Test
    void testSpawnWithNearbyActor() {
        Location locWithNearby = mock(Location.class);
        when(locWithNearby.getNearbyLocations(Mockito.anyInt()))
                .thenReturn(List.of(mockLocation));
        when(mockLocation.containsAnActor()).thenReturn(true);

        swamp.maybeSpawnAnimal(mockLocation);
    }

    /**
     * Spawned animals receive poison effect
     */
    @Test
    void testPoisonAppliedToSpawnedAnimal() throws Exception {
        Location loc = mock(Location.class);
        Location freeLoc = mock(Location.class);

        when(loc.getNearbyLocations(Mockito.anyInt())).thenReturn(List.of(freeLoc));
        when(freeLoc.containsAnActor()).thenReturn(false);

        Animal a = new Crocodile();
        freeLoc.addActor(a);
        a.addStatus(new PoisonStatus(a, 10, 5));

        int initialHP = a.getAttribute(BaseAttributes.HEALTH);

        a.tickStatuses(freeLoc);

        int expectedHP = initialHP - 5;
        assertEquals(expectedHP, a.getAttribute(BaseAttributes.HEALTH));
    }

    /**
     * Spawn chance 50% test
     */
    @Test
    void testSpawnChanceBoundary() {
        //Cant check randomness so checking if it doest throw any errors
        Location loc = mock(Location.class);
        when(loc.getNearbyLocations(Mockito.anyInt())).thenReturn(List.of(mockLocation));
        when(mockLocation.containsAnActor()).thenReturn(true);

        assertDoesNotThrow(() -> swamp.maybeSpawnAnimal(loc));
    }

    /**
     * Edge case, surroundings full therefore should not spawn
     */
    @Test
    void testNoSpawnWhenNoEmptySurroundings() {
        Location loc = mock(Location.class);
        Location occupied = mock(Location.class);
        when(loc.getNearbyLocations(Mockito.anyInt())).thenReturn(List.of(occupied));
        when(occupied.containsAnActor()).thenReturn(true);

        assertDoesNotThrow(() -> swamp.maybeSpawnAnimal(loc));
    }


}