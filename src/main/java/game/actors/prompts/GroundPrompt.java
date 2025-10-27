package game.actors.prompts;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Ground;

public class GroundPrompt extends MonologuePrompt{
    @Override
    public String promptStyle(Actor actor, Item item, Ground ground) {
        return physicalObjectRetrieval(ground.toString());
    }

    @Override
    public String promptMood() {
        return "Comfort, celebrate, rejoice, but speak in" +
                "middle english like shakespeare and medival with thou, thee etc";
    }
}
