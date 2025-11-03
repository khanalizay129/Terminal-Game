package game.weather;

import edu.monash.fit2099.engine.positions.Location;
import game.grounds.Fire;

import java.util.Random;

public class ThunderStorm extends Rain implements WeatherStatus {
    private final Random rand = new Random();
    private int duration = 0;
    private int intensity = 0;

    /**
     * Thunderstorm effect: rain effects + a chance to ignite ground
     */
    @Override
    public void effect(Location location) {
        // First, apply rain behavior
        super.effect(location);

        // Chance for lightning to strike and ignite something
        if (rand.nextInt(1, 20) <= intensity) {
            // Only ignite if not already fire
            location.setGround(new Fire(3, 3));
        }
    }
    @Override
    public String toString(){
        return "thunderstorm";
    }

    public int getDuration() {return duration;}
    public void setDuration(int newDuration) {duration = newDuration;}
    public void setIntensity(int newIntensity) {intensity = newIntensity;}
}
