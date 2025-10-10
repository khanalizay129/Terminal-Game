package game.grounds;

import edu.monash.fit2099.demo.mars.capabilities.Flammable;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.BurnStatus;

public class Fire extends Ground {

    private int duration;

    private int damage;
    /**
     * Constructor.
     *
     * @param duration character to display for this type of terrain
     * @param damage
     */
    public Fire(int duration, int damage) {
        super('^', "Fire");
        this.duration = duration;
        this.damage = damage;
    }

    public void tick(Location location) {
        if (duration == 0) {
            location.setGround(new Dirt());
        }
        duration--;
        if (location.containsAnActor()) {
            Flammable flammable = location.getActorAs(Flammable.class);
            if (flammable != null) {
                location.getActor().addStatus(new BurnStatus(location.getActor(), duration, damage));
            }
        }
    }


}
