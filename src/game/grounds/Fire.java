package game.grounds;

import edu.monash.fit2099.demo.mars.capabilities.Burning;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;

public class Fire extends Ground {

    private int duration;
    private int damage;

    /**
     * Constructor.
     */
    public Fire(int duration, int damage) {
        super('^', "Fire");
        this.duration = duration;
        this.damage = damage;
    }

    @Override
    public void tick(Location location) {
        if (duration == 0) {
            location.setGround(new Dirt());
        }
        duration--;
        if (location.containsAnActor()) {
            Flammable flammable = location.getActorAs(Flammable.class);
            if(flammable != null){
                location.getActor().addStatus(new Burning(flammable, duration, damage));
            }
        }


    }
}
