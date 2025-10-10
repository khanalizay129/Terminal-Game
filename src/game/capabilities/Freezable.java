package game.capabilities;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actions.Action;

import java.util.Random;

public interface Freezable {
    Action freeze(GameEntity gameEntity);

}
