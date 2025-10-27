package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.MonologueAction;
import game.actors.prompts.ActorPrompt;
import game.actors.prompts.BasePrompt;
import game.actors.prompts.GroundPrompt;
import game.actors.prompts.ItemPrompt;

public class MonologueBehaviour implements Behaviour {

    private boolean isSpecialGround(Location location) {
        String groundName = location.getGround().getClass().getSimpleName();
        return !groundName.equals("Snow");
    }

    @Override
    public Action generateAction(Actor actor, GameMap map) {
        Location here = map.locationOf(actor);
        Item item = null;
        Ground ground = null;

        for (Exit exit : here.getExits()) {
            Location destination = exit.getDestination();

            if (destination.containsAnActor()) {
                Actor otherActor = destination.getActor();
                String prompt = new ActorPrompt().buildPrompt(otherActor, item, ground);
            } else if (!destination.getItems().isEmpty()) {
                item = destination.getItems().get(0);
                String prompt = new ItemPrompt().buildPrompt(actor, item, ground);
            } else if (isSpecialGround(here)) {
                String prompt = new GroundPrompt().buildPrompt(actor, item, ground);
            }
            else {
                String prompt = new BasePrompt().promptStyle(actor, item, ground);
            }
        }
        String monologue = GeminiApi.getMonologue(prompt);
        return new MonologueAction(monologue);
    }
}
