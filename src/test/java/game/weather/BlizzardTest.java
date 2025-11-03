package game.weather;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Animal;
import game.capabilities.Freezing;
import game.grounds.Dirt;
import game.grounds.Fire;
import game.grounds.Snow;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class BlizzardTest {

    @Test
    void testLocationEffect() {
        Location fakeLocation = mock(Location.class);
        Blizzard blizzard = new Blizzard();
        blizzard.setIntensity(999);

        /* Testing effect on fire ground */
        Fire fire = new Fire(10,10);
        when(fakeLocation.getGround()).thenReturn(fire);
        blizzard.effect(fakeLocation);

        /* Testing effect on snow ground */
        Snow snow = new Snow();
        when(fakeLocation.getGround()).thenReturn(snow);
        blizzard.effect(fakeLocation);

        /* Testing effect on dirt ground */
        Dirt dirt = new Dirt();
        when(fakeLocation.getGround()).thenReturn(dirt);
        blizzard.effect(fakeLocation);

        /* verifying only 2 of the grounds were updated */
        verify(fakeLocation, times(2)).setGround(any(Snow.class));
    }

    @Test
    void testEntityEffect() {
        Animal animal = mock(Animal.class);
        Blizzard blizzard = new Blizzard();
        blizzard.setIntensity(999);

        blizzard.effect(animal);

        verify(animal).addStatus(any(Freezing.class));
    }
}