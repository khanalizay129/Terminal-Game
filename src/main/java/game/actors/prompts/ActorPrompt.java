package game.actors.prompts;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Ground;

public class ActorPrompt extends MonologuePrompt {

    @Override
    public String promptStyle(Actor actor, Item item, Ground ground) {
        return physicalObjectRetrieval(actor.toString());
    }

    @Override
    public String promptMood() {
        return "Angry, hateful, you absolutely despise him";
    }
}
