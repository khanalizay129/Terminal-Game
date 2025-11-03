package game.weather;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.positions.Location;

public interface WeatherStatus {

    /**
     * apply weather to game entity or ground
     */
    void effect(Location location);
    void effect(GameEntity entity);


    /**
     * if status is active
     */
    int getDuration();
    void setDuration(int duration);
    void setIntensity(int intensity);
}
