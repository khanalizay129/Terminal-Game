package game.weather;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.Burning;
import game.grounds.Dirt;
import game.grounds.Fire;
import game.grounds.Snow;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RainTest {

    @Test
    void testLocationEffect() {
        Location fakeLocation = mock(Location.class);
        Rain rain = new Rain();
        rain.setIntensity(999);

        /* Testing effect on fire ground */
        Fire fire = new Fire(10,10);
        when(fakeLocation.getGround()).thenReturn(fire);
        rain.effect(fakeLocation);

        /* Testing effect on snow ground */
        Snow snow = new Snow();
        when(fakeLocation.getGround()).thenReturn(snow);
        rain.effect(fakeLocation);

        /* Testing effect on dirt ground */
        Dirt dirt = new Dirt();
        when(fakeLocation.getGround()).thenReturn(dirt);
        rain.effect(fakeLocation);

        /* verifying only 2 of the grounds were updated */
        verify(fakeLocation, times(2)).setGround(any(Dirt.class));

    }

    @Test
    void testEntityEffect() {

        GameEntity gameEntity = mock(GameEntity.class);
        Burning burning = mock(Burning.class);
        when(gameEntity.hasStatus(Burning.class)).thenReturn(true);
        when(gameEntity.statusesOf(Burning.class)).thenReturn(Arrays.asList(burning));

        Rain rain = new Rain();
        rain.effect(gameEntity);

        verify(gameEntity).removeStatus(burning);
    }
}