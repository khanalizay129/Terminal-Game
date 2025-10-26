package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public class MonologueAction extends Action {
    private final String monologue;

    public MonologueAction(String monologue) {
        this.monologue = monologue;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        return actor + " says: \"" + monologue + "\"";
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " monologues: " + monologue;
    }
}
