package game.capabilities;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

public interface StatefulAnimal{
    Actor getTamer();
    boolean getTamed();
    void setTamer(Actor tamer);
    Location getLocation(GameMap map);
    void enableAbility(Enum<?> ability);
    void disableAbility(Enum<?> ability);
}
