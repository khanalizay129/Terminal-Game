package game.weather;

import edu.monash.fit2099.engine.positions.Location;
import game.grounds.Dirt;
import game.grounds.Fire;
import game.grounds.Snow;
import org.junit.jupiter.api.Test;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;

class ThunderStormTest {

    @Test
    void testLocationEffect() {
        Location fakeLocation = mock(Location.class);
        ThunderStorm storm = new ThunderStorm();
        storm.setIntensity(999);

        /* Testing effect on fire ground */
        Fire fire = new Fire(10,10);
        when(fakeLocation.getGround()).thenReturn(fire);
        storm.effect(fakeLocation);

        /* Testing effect on snow ground */
        Snow snow = new Snow();
        when(fakeLocation.getGround()).thenReturn(snow);
        storm.effect(fakeLocation);

        /* Testing effect on dirt ground */
        Dirt dirt = new Dirt();
        when(fakeLocation.getGround()).thenReturn(dirt);
        storm.effect(fakeLocation);

        /* verifying only 2 of the grounds were updated */
        verify(fakeLocation, times(3)).setGround(any(Fire.class));
    }
}