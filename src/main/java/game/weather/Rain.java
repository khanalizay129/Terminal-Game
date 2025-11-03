package game.weather;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.Burning;
import game.grounds.Dirt;

import java.util.List;
import java.util.Random;

public class Rain implements WeatherStatus {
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
        if (
            switch (ground.getClass().getSimpleName()) {
            case "Fire", "Snow" -> true;
            default -> false;}) {

            if (rand.nextInt(1, 11) <= intensity) {
                location.setGround(new Dirt());
            }
        }
    }



    /**
     * apply weather to game entities
     *
     * @param entity the entity affected by the weather
     */
    @Override
    public void effect(GameEntity entity) {
        // Rain removes burning effect
        if (entity.hasStatus(Burning.class)) {
            List<Burning> statuses = entity.statusesOf(Burning.class);
            for (Burning burning : statuses) {
                entity.removeStatus(burning);
            }
        }
    }

    public String toString(){
        return "raining";
    }

    public int getDuration() {return duration;}
    public void setDuration(int newDuration) {duration = newDuration;}
    public void setIntensity(int newIntensity) {intensity = newIntensity;}
}
