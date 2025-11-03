package game.weather;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.Freezing;
import game.grounds.Dirt;
import game.grounds.Fire;
import game.grounds.Snow;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Sunny implements WeatherStatus {
    private int duration = 0;
    private int intensity = 0;

    private final Random rand = new Random();

    /**
     * apply weather to a location (ground)
     *
     * @param location the location to apply the weather effects to
     */
    @Override
    public void effect(Location location) {
        Ground ground = location.getGround();

        // Higher intensity = greater chance to extinguish fire
        if (ground.getClass().getSimpleName().equals("Snow")) {
            if (rand.nextInt(1, 11) <= intensity) {
                location.setGround(new Dirt());
            }
        }
    }

    /**
     * apply weather to entities
     *
     * @param entity the game entity affected
     */
    @Override
    public void effect(GameEntity entity) {
        // If entity is frozen, sunny weather unfreezes it
        if (entity.hasStatus(Freezing.class)) {
            List<Freezing> statuses = entity.statusesOf(Freezing.class);
            for  (Freezing freezing : statuses) {
                entity.removeStatus(freezing);
            }

        }
    }

    public String toString(){
        return "sunny";
    }

    public int getDuration() {return duration;}
    public void setDuration(int newDuration) {duration = newDuration;}
    public void setIntensity(int newIntensity) {intensity = newIntensity;}
}
