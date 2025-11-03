package game.weather;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;

import java.util.ArrayList;

public interface WeatherStatus {

    /**
     * apply weather to game entity or ground
     */
    public void effect(Location location);
    public void effect(GameEntity entity);


    /**
     * if status is active
     */
    public int getDuration();
    public void setDuration(int duration);
    public void setIntensity(int intensity);
}
