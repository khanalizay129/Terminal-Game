package game.weather;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.Burning;
import game.capabilities.Freezing;
import game.grounds.Dirt;
import game.grounds.Fire;
import game.grounds.Snow;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;

class SunnyTest {

    @Test
    void testLocationEffect() {
        Location fakeLocation = mock(Location.class);
        Sunny sunny = new Sunny();
        sunny.setIntensity(999);

        /* Testing effect on fire ground */
        Fire fire = new Fire(10,10);
        when(fakeLocation.getGround()).thenReturn(fire);
        sunny.effect(fakeLocation);

        /* Testing effect on snow ground */
        Snow snow = new Snow();
        when(fakeLocation.getGround()).thenReturn(snow);
        sunny.effect(fakeLocation);

        /* Testing effect on dirt ground */
        Dirt dirt = new Dirt();
        when(fakeLocation.getGround()).thenReturn(dirt);
        sunny.effect(fakeLocation);

        /* verifying only 2 of the grounds were updated */
        verify(fakeLocation).setGround(any(Dirt.class));

    }

    @Test
    void testEntityEffect() {
        GameEntity gameEntity = mock(GameEntity.class);
        Freezing freezing = mock(Freezing.class);
        when(gameEntity.hasStatus(Freezing.class)).thenReturn(true);
        when(gameEntity.statusesOf(Freezing.class)).thenReturn(Arrays.asList(freezing));

        Sunny sunny = new Sunny();
        sunny.effect(gameEntity);

        verify(gameEntity).removeStatus(freezing);
    }
}