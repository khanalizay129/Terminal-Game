package game.capabilities;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.attributes.Statistic;


public class Burning implements Status {

    private int duration;
    private final Flammable flammable;

    public Burning(Flammable flammable, int duration) {
        this.flammable = flammable;
        this.duration = duration;
    }

    @Override
    public void tickStatus(GameEntity gameEntity, Location location) {
        if (flammable != null) {
            flammable.burn(5);
            duration--;
            if (duration <= 0) {
                gameEntity.disableAbility(Statistic.BURNING);
            }
        }
    }

    @Override
    public boolean isStatusActive() {
        return duration > 0;
    }

    @Override
    public String toString() {
        return " Burning effect: " + duration + " turns";
    }

}
