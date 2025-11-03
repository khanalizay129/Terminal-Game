package game.weather;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.Freezable;
import game.capabilities.Freezing;
import game.grounds.Dirt;
import game.grounds.Fire;
import game.grounds.Snow;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class Blizzard implements WeatherStatus {
    private int duration = 0;
    private int intensity = 0;

    private final Random rand = new Random();

    /**
     * apply weather to ground
     *
     * @param location location impacted by blizzard
     */
    @Override
    public void effect(Location location) {
        Ground ground = location.getGround();

        // Higher intensity = greater chance to extinguish fire
        if (switch (ground.getClass().getSimpleName()) {
            case "Fire", "Dirt" -> true;
            default -> false;
        }) {
            if (rand.nextInt(1, 11) <= intensity) {
                location.setGround(new Snow());
            }
        }
    }

    /**
     * apply weather effect to entities
     *
     * @param entity entity impacted by blizzard
     */
    @Override
    public void effect(GameEntity entity) {
        // Only freeze entities that are Freezable
        if (entity instanceof Freezable freezable) {
            int roll = rand.nextInt(1, 11);
            if (roll <= intensity) {
                entity.addStatus(new Freezing(freezable, 1)); // duration 1 turn
            }
        }
    }

    public String toString(){
        return "blizzard";
    }


    public int getDuration() {return duration;}
    public void setDuration(int newDuration) {duration = newDuration;}
    public void setIntensity(int newIntensity) {intensity = newIntensity;}
}
