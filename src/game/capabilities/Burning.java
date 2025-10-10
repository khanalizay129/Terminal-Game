package game.capabilities;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;


public class Burning implements Status {

    private int duration;
    private final Flammable flammable;
    private int damage;

    public Burning(Flammable flammable, int duration, int damage) {
        this.flammable = flammable;
        this.duration = duration;
        this.damage = damage;
    }

    @Override
    public void tickStatus(GameEntity gameEntity, Location location) {
        if (flammable != null) {
            flammable.burn(damage);
            duration--;
        }
    }

    @Override
    public boolean isStatusActive() {
        return duration > 0;
    }

    @Override
    public String toString() {
        return " Burning effect: -" + damage + " damage for " + duration + " turns";
    }
}
