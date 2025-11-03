package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.Destroyable;

public class DestroyAction extends Action {

    private Destroyable destroyable;

    public DestroyAction(Destroyable destroyable) {
        this.destroyable = destroyable;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        return destroyable.destroyBy(actor, map);
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " destroys " + destroyable;
    }
}
