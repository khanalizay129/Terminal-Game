package game.weather;

import edu.monash.fit2099.engine.GameEngineException;
import edu.monash.fit2099.engine.positions.DefaultGroundCreator;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;

class ManageWeatherTest {

    @Test
    void testTickWeatherStatus() throws GameEngineException {
        DefaultGroundCreator fakeGrounds = mock(DefaultGroundCreator.class);
        List<String> map = Arrays.asList("");
        ThunderStorm thunderStorm = mock(ThunderStorm.class);
        when(thunderStorm.getDuration()).thenReturn(5);
        ManageWeather.registerWeather(thunderStorm);


        ManageWeather manageWeather = new ManageWeather("", fakeGrounds, map);
        manageWeather.tickWeatherStatus();

        verify(thunderStorm).setDuration(4);
    }
}